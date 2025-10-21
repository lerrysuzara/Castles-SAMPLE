package com.castles.posdemo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.castles.posdemo.comm.SocketComm;
import com.castles.posdemo.jsonformat.CommJsonKey;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private final String TAG = MainActivity.class.getSimpleName();
    private ArrayList<Good> goods;
    private RecyclerView recyclerView;
    private GoodsAdapter goodsAdapter;
    private TextView totalAmount;
    private ImageButton shopping;
    private ImageButton option;
    private Gson gson = new GsonBuilder().disableHtmlEscaping().create();
    private int messageCounter = 0;
    private  String remoteIp = "127.0.0.1";
    private  String remotePort = "8080";
    private LoadingDialog loadingDialog = null;
    private ResultDialog resultDialog = null;
    private boolean activityIsShowed = false;
    private Thread connectToTerminalThread = null;
    private Thread showResultThread = null;
    double finalAmount = 0;

    //optionBar
    private LinearLayout optionBar;
    private LinearLayout ButtonSetting;
    private LinearLayout ButtonOther;
    private LinearLayout ButtonHome;
    private LinearLayout layoutpaytype;

    //CommSetting
    private ScrollView commSetting;
    private EditText state_ip;
    private EditText state_port;
    private TextView txtv_no;
    private TextView txtv_yes;

    //other transaction
    ScrollView layoutOtherTrans;
    Spinner spinner;
    ArrayAdapter<String> spinnerAdapter;
    TextView tvPayType;
    Spinner spinner_paytype;
    ArrayAdapter<String> spinnerAdapter_paytype;
    EditText etParam1;
    EditText etParam2;
    EditText etParam3;
    EditText etParam4;
    EditText etParam5;
    TextView tvParam1;
    TextView tvParam2;
    TextView tvParam3;
    TextView tvParam4;
    TextView tvParam5;
    LinearLayout extraSetting;
    Spinner barcodeFormat;
    String selectTxn;
    String selectPayType;
    public static List<String> behaviourList;
    public static List<String> payTypeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.goods);

        goods = new ArrayList<>();


        // Free images
        // https://cc0.wfublog.com <- search web
//        goods.add(new Good(R.drawable.food9, "牛肉堡", 45));
//        goods.add(new Good(R.drawable.food10, "牛肉堡配薯條", 95));
//        goods.add(new Good(R.drawable.food11, "芝士香腸披薩", 200));
//        goods.add(new Good(R.drawable.food12, "炸雞", 100));
//        goods.add(new Good(R.drawable.food13, "義大利麵", 150));
//        goods.add(new Good(R.drawable.food14, "壽司", 300));
//        goods.add(new Good(R.drawable.food15, "火鍋", 700));
//        goods.add(new Good(R.drawable.food16, "墨西哥捲餅", 80));
//        goods.add(new Good(R.drawable.food17, "蕎麥麵", 90));
//        goods.add(new Good(R.drawable.food18, "牛排", 135));
//        goods.add(new Good(R.drawable.food19, "果醬派", 105));
//        goods.add(new Good(R.drawable.snack4, "蛋糕", 300));
//        goods.add(new Good(R.drawable.snack5, "牛角麵包", 30));
//        goods.add(new Good(R.drawable.snack6, "小餐包", 15));
//        goods.add(new Good(R.drawable.drink6, "綠茶", 30));
//        goods.add(new Good(R.drawable.drink7, "紅茶", 30));
//        goods.add(new Good(R.drawable.drink8, "珍珠奶茶", 50));

        // English for UK
        goods.add(new Good(R.drawable.food9, "Hamburger", 0.99));
        goods.add(new Good(R.drawable.food10, "Hamburger & Fries", 1.49));
        goods.add(new Good(R.drawable.food11, "Pizza", 6.56));
        goods.add(new Good(R.drawable.food12, "Fried Chicken", 6.49));
        goods.add(new Good(R.drawable.food13, "Spaghetti", 4.99));
        goods.add(new Good(R.drawable.food14, "Sushi", 5.99));
        goods.add(new Good(R.drawable.food15, "Hot pot", 9.99));
        goods.add(new Good(R.drawable.food16, "Burritos", 1.99));
        goods.add(new Good(R.drawable.food17, "Soba", 2.99));
        goods.add(new Good(R.drawable.food18, "Steak", 4.99));
        goods.add(new Good(R.drawable.food19, "Pie", 2.99));
        goods.add(new Good(R.drawable.snack4, "Cake", 4.99));
        goods.add(new Good(R.drawable.snack5, "Croissants", 1.0));
        goods.add(new Good(R.drawable.snack6, "Bread", 0.5));
        goods.add(new Good(R.drawable.drink6, "Green Tea", 1.0));
        goods.add(new Good(R.drawable.drink7, "Black Tea", 1.0));
        goods.add(new Good(R.drawable.drink8, "Bubble Milk Tea", 1.2));

        goodsAdapter = new GoodsAdapter(goods, this::updateAmount, getString(R.string.currency)+" ");

        recyclerView.setAdapter(goodsAdapter);

        totalAmount = findViewById(R.id.total_amount);
        updateAmount();

        shopping = findViewById(R.id.shopping);
        shopping.setOnClickListener(view -> {
            shopping();
        });

        loadingDialog = new LoadingDialog(this, R.style.LoadingDialog);
        optionBar = findViewById(R.id.layout_option);
        option = findViewById(R.id.option);
        option.setOnClickListener(view -> {
            switchOptionBar();
        });


        ButtonSetting= findViewById(R.id.layout_comm_setting_buttons);
        ButtonSetting.setOnClickListener(view -> {
            switchCommSetting(true);
        });
        ButtonOther= findViewById(R.id.layout_other_trans_buttons);
        ButtonOther.setOnClickListener(view -> {
            switchOtherTrans(true);
        });
        ButtonHome= findViewById(R.id.layout_back);
        ButtonHome.setOnClickListener(view -> {
            switchOptionBar();
        });
        commSetting = findViewById(R.id.layout_setting);
        state_ip = findViewById(R.id.state_ip);
        state_port = findViewById(R.id.state_port);

        txtv_no= findViewById(R.id.txtv_no);
        txtv_no.setOnClickListener(view -> {
            cancelSettingChange();
        });
        txtv_yes= findViewById(R.id.txtv_yes);
        txtv_yes.setOnClickListener(view -> {
            confirmSettingChange();
        });


        layoutOtherTrans = findViewById(R.id.layout_other_trans);

        etParam1 = findViewById(R.id.state_param1);
        etParam2 = findViewById(R.id.state_param2);
        etParam3 = findViewById(R.id.state_param3);
        etParam4 = findViewById(R.id.state_param4);
        etParam5 = findViewById(R.id.state_param5);
        tvParam1 = findViewById(R.id.title_param1);
        tvParam2 = findViewById(R.id.title_param2);
        tvParam3 = findViewById(R.id.title_param3);
        tvParam4 = findViewById(R.id.title_param4);
        tvParam5 = findViewById(R.id.title_param5);

        extraSetting = findViewById(R.id.layout_display_extra_param);

        //add txn type to choose
        behaviourList = new ArrayList<String>();
        behaviourList.add("sale");
        behaviourList.add("refund");
        behaviourList.add("preAuth");
        behaviourList.add("authComplete");
        behaviourList.add("settlement");
        behaviourList.add("getData");
        behaviourList.add("display");
        behaviourList.add("return2Idle");
        behaviourList.add("hwReset");
        behaviourList.add("triggerPaymentSale");
        behaviourList.add("triggerPaymentRefund");
        behaviourList.add("continuePaymentNfc");

        payTypeList = new ArrayList<String>();
        payTypeList.add("auto");
        payTypeList.add("eticket");
        payTypeList.add("credit");
        payTypeList.add("wallet");

        //init spinner
        spinner = findViewById(R.id.spinner);
        spinnerAdapter = new ArrayAdapter<String>(this.getApplicationContext(), R.layout.spinner_item, behaviourList);
        spinnerAdapter.setDropDownViewResource(R.layout.spinner_item);
        spinner.setAdapter(spinnerAdapter);
        spinner.setSelection(0);
        spinner.setOnItemSelectedListener(MainActivity.this);

        tvPayType = findViewById(R.id.paytype_title);
        spinner_paytype = findViewById(R.id.spinner_paytype);
        spinnerAdapter_paytype = new ArrayAdapter<String>(this.getApplicationContext(), R.layout.spinner_item, payTypeList);
        spinnerAdapter_paytype.setDropDownViewResource(R.layout.spinner_item);
        spinner_paytype.setAdapter(spinnerAdapter_paytype);
        spinner_paytype.setSelection(0);
        spinner_paytype.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                selectPayType = payTypeList.get(i);
                etParam1.setText("");
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        layoutpaytype = findViewById(R.id.layout_paytype);
        layoutpaytype.setVisibility(View.GONE);
        selectPayType = "credit";
    }

    @Override
    protected void onStart() {
        super.onStart();
        activityIsShowed = true;
        // when activity is visible, try to consume result dialog
        consumeResultDialog();
    }



    @Override
    protected void onStop() {
        activityIsShowed = false;

        super.onStop();
    }

    @Override
    protected void onDestroy() {
        // stop background threads
        if (connectToTerminalThread != null) {
            connectToTerminalThread.interrupt();
            try {
                // if the thread is running, wait for it
                connectToTerminalThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (showResultThread != null) {
            showResultThread.interrupt();
            try {
                // if the thread is running, wait for it
                showResultThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // In here, we don't have running background thread!!
        super.onDestroy();
    }

    // Calculate total amount of all goods
    private void updateAmount() {
        double amount = 0;
        for (int i = 0; i < goods.size(); i++) {
            Good good = goods.get(i);
            amount += good.getPrice() * good.getQuantity();
        }
        BigDecimal bdAmount = new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP);
        String amountString = getString(R.string.total) + getString(R.string.currency) +" "+ bdAmount.toString();
        totalAmount.setText(amountString);
    }

    private void shopping() {
        if(layoutOtherTrans!=null&&layoutOtherTrans.getVisibility()!=View.VISIBLE) {
            double amount = 0;
            for (int i = 0; i < goods.size(); i++) {
                Good good = goods.get(i);
                amount += good.getPrice() * good.getQuantity();
            }

            if (amount == 0) {
                return;
            }
            finalAmount = amount;
        }
        // show loading dialog
        loadingDialog.show();

        connectToTerminalThread = new Thread(() -> {
            SocketComm socketComm = new SocketComm();

            //try to connect host
            try {
                int ret = socketComm.clientSocketOpen(remoteIp, remotePort, 1000 * 5);
                Log.d("sock", "clientSocketOpen ret:" + ret);
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    Toast.makeText(getApplicationContext(), "Payment not ready", Toast.LENGTH_SHORT).show();
                    loadingDialog.dismiss();
                });
                clearGoodsInAnotherThread();
                return;
            }

            //write request json
            CommJsonKey req = new CommJsonKey();
            if(layoutOtherTrans.getVisibility()==View.VISIBLE){
                req = generateMsg(selectTxn);
            }else{
                req = generateSaleRequest(finalAmount);
            }
            Log.i("test request",gson.toJson(req));
            byte[] msg = gson.toJson(req).getBytes();

            int ret = socketComm.write(msg, msg.length);
            Log.d("test response", ret + "");


            //reading response
            byte[] byInputBuf = new byte[4096];
            int len = socketComm.read(byInputBuf);
            Log.d("test response", len + "");
            if (len <= -1) {
                try {
                    socketComm.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                runOnUiThread(loadingDialog::dismiss);
                return;
            } else {
                String outString = new String(byInputBuf);
                outString = outString.trim();
                Log.d("test response", outString);
                CommJsonKey posResponseBean = gson.fromJson(outString, CommJsonKey.class);

                runOnUiThread(loadingDialog::dismiss);
                boolean approval;
                if ("00000000".equals(posResponseBean.getTxnReturnCode())) {
                    // Approval
                    approval = true;
                } else {
                    // Declined
                    approval = false;
                }

                if ("triggerPaymentSale".equals(posResponseBean.getTxnType()) || "triggerPaymentRefund".equals(posResponseBean.getTxnType())) {
                    runOnUiThread(() -> {
                        int index = behaviourList.indexOf("continuePaymentNfc");
                        if (index != -1) {
                            spinner.setSelection(index);
                        }
                        etParam1.setText(posResponseBean.getTxnEmvTagValues());
                    });

                    try {
                        socketComm.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    clearGoodsInAnotherThread();
                    return;
                }

                // User cancel, don't show anything
                if ("E0000004".equals(posResponseBean.getTxnReturnCode())) {
                    try {
                        socketComm.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    clearGoodsInAnotherThread();
                    return;
                }

                // User cancel, don't show anything
                if ("E0000008".equals(posResponseBean.getTxnReturnCode())) {
                    try {
                        socketComm.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    clearGoodsInAnotherThread();
                    return;
                }

                // show result dialog
                boolean finalApproval = approval;
                runOnUiThread(() -> {
                    resultDialog = new ResultDialog(this, R.style.LoadingDialog, finalApproval);
                    // May switch to another application to do payment
                    // Check activity is showed or wait onStart() function
                    if (activityIsShowed) {
                        consumeResultDialog();
                    }

                    connectToTerminalThread = null;
                });

                try {
                    socketComm.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        connectToTerminalThread.start();
    }

    private CommJsonKey generateSaleRequest(double amount) {
        CommJsonKey requestBean = new CommJsonKey();
        requestBean.setTxnType("sale");

        requestBean.setTxnPosTxnId(String.format("%06d", messageCounter++));
        messageCounter = messageCounter% 999999;

        BigDecimal bdAmount = new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP);
        requestBean.setTxnAmtBase(bdAmount.toString());
        requestBean.setTxnPayType("credit");
        return requestBean;
    }

    CommJsonKey generateMsg(String type) {
        CommJsonKey requestBean = new CommJsonKey();
        requestBean.setTxnType(type);

        requestBean.setTxnPosTxnId(String.format("%06d", messageCounter++));
        messageCounter = messageCounter % 999999;

        switch (type) {
            case "sale":
                requestBean.setTxnAmtBase(etParam1.getText().toString());
                requestBean.setTxnAmtTip(etParam2.getText().toString());
                requestBean.setTxnPayType(selectPayType);
                break;
            case "preAuth":
            case "triggerPaymentSale":
                requestBean.setTxnAmtBase(etParam1.getText().toString());
                requestBean.setTxnPayType(selectPayType);
                break;
            case "refund":
                requestBean.setTxnAmtTrans(etParam1.getText().toString());
                requestBean.setTxnPayType(selectPayType);
                break;
            case "triggerPaymentRefund":
                requestBean.setTxnAmtBase(etParam1.getText().toString());
                requestBean.setTxnPayType(selectPayType);
                requestBean.setTxnRrn(etParam3.getText().toString());
                break;
            case "continuePaymentNfc":
                requestBean.setTxnPayType(selectPayType);
                requestBean.setTxnEmvTagValues(etParam1.getText().toString());
                break;
            case "authComplete":
                requestBean.setTxnPayType(selectPayType);
                requestBean.setTxnAmtPreAuth(etParam1.getText().toString());
                requestBean.setTxnAmtAuthComplete(etParam2.getText().toString());
                requestBean.setTxnRrn(etParam3.getText().toString());
                break;
            case "cancel":
            case "hwReset":
            case "getData":
                break;
            case "settlement":
                requestBean.setTxnPayType(selectPayType);
                break;
            case "checkCard":
                requestBean.setTxnCheckcardFlag(etParam1.getText().toString());
                requestBean.setTxnCheckCtlsFlag(etParam2.getText().toString());
                requestBean.setTxnCheckChipFlag(etParam3.getText().toString());
                requestBean.setTxnCheckMsrFlag(etParam4.getText().toString());
                requestBean.setTxnCheckBarcodeFlag(etParam5.getText().toString());
                break;
            case "display":
                requestBean.setTxnImgFile(etParam1.getText().toString());
                requestBean.setTxnSoundFlag(etParam2.getText().toString());
                requestBean.setTxnSoundFile(etParam3.getText().toString());
                requestBean.setTxnClearDispFlag(etParam4.getText().toString());
                requestBean.setTxnTimeout(etParam5.getText().toString());
                EditText msg = (EditText) findViewById(R.id.msg1_state);
                requestBean.setTxnMsgLine1(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg1_state);
                requestBean.setTxnMsgLine1(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg2_state);
                requestBean.setTxnMsgLine2(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg3_state);
                requestBean.setTxnMsgLine3(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg4_state);
                requestBean.setTxnMsgLine4(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg5_state);
                requestBean.setTxnMsgLine5(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg6_state);
                requestBean.setTxnMsgLine6(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg7_state);
                requestBean.setTxnMsgLine7(msg.getText().toString());

                msg = (EditText) findViewById(R.id.msg8_state);
                requestBean.setTxnMsgLine8(msg.getText().toString());


                break;
            case "scanBarcode":
                String txnTimeout = etParam3.getText().toString();
                requestBean.setTxnTimeout(txnTimeout);
                break;
        }

        return requestBean;
    }


    private void consumeResultDialog() {
        if (resultDialog != null) {
            resultDialog.show();

            showResultThread = new Thread(() -> {
                try {
                    Thread.sleep(5 * 1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                }
                runOnUiThread(() -> {
                    resultDialog.dismiss();
                    resultDialog = null;
                });

                clearGoodsInAnotherThread();
            });

            showResultThread.start();
        }
    }

    private void clearGoodsInAnotherThread() {
        // Clear quantity of goods
        for (int i = 0; i < goods.size(); i++) {
            Good good = goods.get(i);
            good.setQuantity(0);
        }
        runOnUiThread(() -> {
            goodsAdapter.notifyDataSetChanged();
            // Set to zero
            updateAmount();
            showResultThread = null;
        });
    }

    public void switchOptionBar(){
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if(optionBar!=null){
                    if(optionBar.getVisibility()!= View.VISIBLE){
                        optionBar.setVisibility(View.VISIBLE);
                        commSetting.setVisibility(View.GONE);
                    }else{
                        optionBar.setVisibility(View.GONE);
                        commSetting.setVisibility(View.GONE);
                        layoutOtherTrans.setVisibility(View.GONE);
                    }
                }
            }
        });
    }

    public void switchCommSetting(boolean flag){
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if(commSetting!=null){
                    if(flag){
                        commSetting.setVisibility(View.VISIBLE);
                        optionBar.setVisibility(View.GONE);
                        state_ip.requestFocus();
                        InputMethodManager imm = (InputMethodManager) state_ip.getContext()
                                .getSystemService(Context.INPUT_METHOD_SERVICE);
                        imm.showSoftInput(state_ip, InputMethodManager.SHOW_IMPLICIT);
                    }else{
                        commSetting.setVisibility(View.GONE);

                    }
                }
            }
        });
    }

    public void switchOtherTrans(boolean flag){
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if(layoutOtherTrans!=null){
                    if(flag){
                        layoutOtherTrans.setVisibility(View.VISIBLE);
                        optionBar.setVisibility(View.GONE);
                    }else{
                        layoutOtherTrans.setVisibility(View.GONE);

                    }
                }
            }
        });
    }

    public void confirmSettingChange(){
        remoteIp = state_ip.getText().toString();
        remotePort = state_port.getText().toString();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if(state_ip.hasFocus()){
                    closeInputPad(state_ip);
                }
                if(state_port.hasFocus()){
                    closeInputPad(state_port);
                }

                commSetting.setVisibility(View.GONE);
            }
        });

    }

    public void cancelSettingChange(){
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                state_ip.setText(remoteIp);
                state_port.setText(remotePort);
                if(state_ip.hasFocus()){
                    closeInputPad(state_ip);
                }
                if(state_port.hasFocus()){
                    closeInputPad(state_port);
                }
                commSetting.setVisibility(View.GONE);
            }
        });
    }

    public void closeInputPad(EditText editText){
        InputMethodManager imm = (InputMethodManager) editText.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    void setParam(String txnType) {
        hideAllParam();

        switch (txnType) {
            case "sale":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnAmt);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvParam2.setVisibility(View.VISIBLE);
                etParam2.setVisibility(View.VISIBLE);
                tvParam2.setText(R.string.txnAmtTip);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                break;
            case "preAuth":
            case "triggerPaymentSale":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnAmt);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                break;
            case "continuePaymentNfc":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnEmvTagValues);
                etParam1.setInputType(InputType.TYPE_CLASS_TEXT);
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                break;
            case "refund":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnAmt);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                break;
            case "triggerPaymentRefund":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnAmt);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                tvParam2.setVisibility(View.VISIBLE);
                etParam2.setVisibility(View.VISIBLE);
                tvParam2.setText(R.string.txnRrn);
                etParam2.setInputType(InputType.TYPE_CLASS_NUMBER);
                break;
            case "authComplete":
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnAmtPreAuth);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvParam2.setVisibility(View.VISIBLE);
                etParam2.setVisibility(View.VISIBLE);
                tvParam2.setText(R.string.txnAmtAuthComplete);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                tvParam3.setVisibility(View.VISIBLE);
                etParam3.setVisibility(View.VISIBLE);
                tvParam3.setText(R.string.txnRrn);
                etParam3.setInputType(InputType.TYPE_CLASS_NUMBER);
                break;
            case "cancel":
            case "hwReset":
            case "getData":
                break;
            case "settlement":
                tvPayType.setVisibility(View.VISIBLE);
                spinner_paytype.setVisibility(View.VISIBLE);
                break;
            case "checkCard":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnCheckcardFlag);
                etParam1.setInputType(InputType.TYPE_CLASS_NUMBER);
                tvParam2.setVisibility(View.VISIBLE);
                etParam2.setVisibility(View.VISIBLE);
                tvParam2.setText(R.string.txnCheckCtlsFlag);
                etParam2.setInputType(InputType.TYPE_CLASS_NUMBER);
                tvParam3.setVisibility(View.VISIBLE);
                etParam3.setVisibility(View.VISIBLE);
                tvParam3.setText(R.string.txnCheckChipFlag);
                etParam3.setInputType(InputType.TYPE_CLASS_NUMBER);
                tvParam4.setVisibility(View.VISIBLE);
                etParam4.setVisibility(View.VISIBLE);
                tvParam4.setText(R.string.txnCheckMsrFlag);
                etParam4.setInputType(InputType.TYPE_CLASS_NUMBER);
                tvParam5.setVisibility(View.VISIBLE);
                etParam5.setVisibility(View.VISIBLE);
                tvParam5.setText(R.string.txnCheckBarcodeFlag);
                etParam5.setInputType(InputType.TYPE_CLASS_NUMBER);
                break;
            case "display":
                tvParam1.setVisibility(View.VISIBLE);
                etParam1.setVisibility(View.VISIBLE);
                tvParam1.setText(R.string.txnImgFile);
                etParam1.setInputType(InputType.TYPE_CLASS_TEXT);
                tvParam2.setVisibility(View.VISIBLE);
                etParam2.setVisibility(View.VISIBLE);
                tvParam2.setText(R.string.txnSoundFlag);
                etParam2.setInputType(InputType.TYPE_CLASS_NUMBER);
                tvParam3.setVisibility(View.VISIBLE);
                etParam3.setVisibility(View.VISIBLE);
                tvParam3.setText(R.string.txnSoundFile);
                etParam3.setInputType(InputType.TYPE_CLASS_TEXT);
                tvParam4.setVisibility(View.VISIBLE);
                etParam4.setVisibility(View.VISIBLE);
                tvParam4.setText(R.string.txnClearDispFlag);
                etParam4.setInputType(InputType.TYPE_CLASS_NUMBER);
                extraSetting.setVisibility(View.VISIBLE);
                tvParam5.setVisibility(View.VISIBLE);
                etParam5.setVisibility(View.VISIBLE);
                tvParam5.setText(R.string.txnTimeout);
                etParam5.setInputType(InputType.TYPE_CLASS_NUMBER);
                break;
        }

    }

    void hideAllParam() {
        tvParam1.setVisibility(View.GONE);
        etParam1.setVisibility(View.GONE);
        tvPayType.setVisibility(View.GONE);
        spinner_paytype.setVisibility(View.GONE);
        tvParam2.setVisibility(View.GONE);
        etParam2.setVisibility(View.GONE);
        tvParam3.setVisibility(View.GONE);
        etParam3.setVisibility(View.GONE);
        tvParam4.setVisibility(View.GONE);
        etParam4.setVisibility(View.GONE);
        tvParam5.setVisibility(View.GONE);
        etParam5.setVisibility(View.GONE);
        extraSetting.setVisibility(View.GONE);
    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        selectTxn = behaviourList.get(i);
        setParam(selectTxn);
        if (!"continuePaymentNfc".equals(selectTxn)) {
            etParam1.setText("");
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}