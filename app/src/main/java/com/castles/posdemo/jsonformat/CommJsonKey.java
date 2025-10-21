package com.castles.posdemo.jsonformat;

import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Map;

/*
* Name: CommJsonKey
* Description: This json bean present all variables in CASWARE format message
*              both in request and response, you can use Gson to package/un-pack from String
* Date: 2024/11/25
*
* Copied from:
* Repo: s1u2-testmain-source-code
* Commit SHA: 6718ec5aa6cbb7ea961736ea5318b8f94f3a2dbd [6718ec5]
*
* Wayne
* */

public class CommJsonKey {

    @SerializedName("txnResult")
    @Expose
    private String txnResult;

    @SerializedName("txnProcessingCode")
    @Expose
    private String txnProcessingCode;

    @SerializedName("txnReturnCode")
    @Expose
    private String txnReturnCode;

    @SerializedName("txnSubReturnCode1")
    @Expose
    private String txnSubReturnCode1;

    @SerializedName("txnSubReturnCode2")
    @Expose
    private String txnSubReturnCode2;

    @SerializedName("txnSubReturnCode3")
    @Expose
    private String txnSubReturnCode3;

    @SerializedName("txnStan")
    @Expose
    private String txnStan;

    @SerializedName("txnRrn")
    @Expose
    private String txnRrn;

    @SerializedName("txnBatchNum")
    @Expose
    private String txnBatchNum;

    @SerializedName("txnInvoiceNum")
    @Expose
    private String txnInvoiceNum;

    @SerializedName("txnApprovalCode")
    @Expose
    private String txnApprovalCode;

    @SerializedName("txnTotalSaleAmt")
    @Expose
    private String txnTotalSaleAmt;

    @SerializedName("txnTotalSaleCnt")
    @Expose
    private String txnTotalSaleCnt;

    @SerializedName("txnTotalVoidSaleAmt")
    @Expose
    private String txnTotalVoidSaleAmt;

    @SerializedName("txnTotalVoidSaleCnt")
    @Expose
    private String txnTotalVoidSaleCnt;

    @SerializedName("txnTotalRefundAmt")
    @Expose
    private String txnTotalRefundAmt;

    @SerializedName("txnTotalRefundCnt")
    @Expose
    private String txnTotalRefundCnt;

    @SerializedName("txnTotalVoidRefundAmt")
    @Expose
    private String txnTotalVoidRefundAmt;

    @SerializedName("txnTotalVoidRefundCnt")
    @Expose
    private String txnTotalVoidRefundCnt;

    @SerializedName("txnTotalTopupAmt")
    @Expose
    private String txnTotalTopupAmt;

    @SerializedName("txnTotalTopupCnt")
    @Expose
    private String txnTotalTopupCnt;

    @SerializedName("txnTotalVoidTopupAmt")
    @Expose
    private String txnTotalVoidTopupAmt;

    @SerializedName("txnTotalVoidTopupCnt")
    @Expose
    private String txnTotalVoidTopupCnt;

    @SerializedName("txnTotalVoucherAmt")
    @Expose
    private String txnTotalVoucherAmt;

    @SerializedName("txnTotalVoucherCnt")
    @Expose
    private String txnTotalVoucherCnt;

    @SerializedName("txnTotalVoidVoucherAmt")
    @Expose
    private String txnTotalVoidVoucherAmt;

    @SerializedName("txnTotalVoidVoucherCnt")
    @Expose
    private String txnTotalVoidVoucherCnt;

    @SerializedName("txnTotalRedeemAmt")
    @Expose
    private String txnTotalRedeemAmt;

    @SerializedName("txnTotalRedeemCnt")
    @Expose
    private String txnTotalRedeemCnt;

    @SerializedName("txnTotalCouponAmt")
    @Expose
    private String txnTotalCouponAmt;

    @SerializedName("txnTotalCouponCnt")
    @Expose
    private String txnTotalCouponCnt;

    @SerializedName("txnTotalPointAmt")
    @Expose
    private String txnTotalPointAmt;

    @SerializedName("txnTotalPointCnt")
    @Expose
    private String txnTotalPointCnt;

    @SerializedName("txnTotalSettleAmt")
    @Expose
    private String txnTotalSettleAmt;

    @SerializedName("txnTotalSettleCnt")
    @Expose
    private String txnTotalSettleCnt;

    @SerializedName("txnTotalAbsoluteAmt")
    @Expose
    private String txnTotalAbsoluteAmt;

    @SerializedName("txnTotalAbsoluteCnt")
    @Expose
    private String txnTotalAbsoluteCnt;

    @SerializedName("txnTotalActivateCardAmt")
    @Expose
    private String txnTotalActivateCardAmt;

    @SerializedName("txnTotalActivateCardCnt")
    @Expose
    private String txnTotalActivateCardCnt;

    @SerializedName("txnTotalAutoloadAmt")
    @Expose
    private String txnTotalAutoloadAmt;

    @SerializedName("txnTotalAutoloadCnt")
    @Expose
    private String txnTotalAutoloadCnt;

    @SerializedName("txnMaskedCardNum")
    @Expose
    private String txnMaskedCardNum;

    @SerializedName("txnType")
    @Expose
    private String txnType;

    @SerializedName("txnAmtAuth")
    @Expose
    private String txnAmtAuth;

    @SerializedName("txnAmtOther")
    @Expose
    private String txnAmtOther;

    @SerializedName("txnAmt")
    @Expose
    private String txnAmt;

    @SerializedName("txnAmtRedeem")
    @Expose
    private String txnAmtRedeem;

    @SerializedName("txnAmtAfterRedeem")
    @Expose
    private String txnAmtAfterRedeem;

    @SerializedName("txnAmtCoupon")
    @Expose
    private String txnAmtCoupon;

    @SerializedName("txnAmtPoint")
    @Expose
    private String txnAmtPoint;

    @SerializedName("txnAmtBase")
    @Expose
    private String txnAmtBase;

    @SerializedName("txnAmtTip")
    @Expose
    private String txnAmtTip;

    @SerializedName("txnAmtTrans")
    @Expose
    private String txnAmtTrans;

    @SerializedName("txnAmtUnRedeem")
    @Expose
    private String txnAmtUnRedeem;

    @SerializedName("txnUnRedeemReason")
    @Expose
    private String txnUnRedeemReason;

    @SerializedName("txnAmtNoPoint")
    @Expose
    private String txnAmtNoPoint;

    @SerializedName("txnNoPointReason")
    @Expose
    private String txnNoPointReason;

    @SerializedName("txnAmtInvoice")
    @Expose
    private String txnAmtInvoice;

    @SerializedName("txnPayType")
    @Expose
    private String txnPayType;

    @SerializedName("txnCardBrand")
    @Expose
    private String txnCardBrand;

    @SerializedName("txnCardExist")
    @Expose
    private String txnCardExist;

    @SerializedName("txnDate")
    @Expose
    private String txnDate;

    @SerializedName("txnTime")
    @Expose
    private String txnTime;

    @SerializedName("txnDateTime")
    @Expose
    private String txnDateTime;

    @SerializedName("txnEntryMode")
    @Expose
    private String txnEntryMode;

    @SerializedName("txnEncElectricInvoiceNum")
    @Expose
    private String txnEncElectricInvoiceNum;

    @SerializedName("txnCustomerId")
    @Expose
    private String txnCustomerId;

    @SerializedName("txnTid")
    @Expose
    private String txnTid;

    @SerializedName("txnMid")
    @Expose
    private String txnMid;

    @SerializedName("txnStoreId")
    @Expose
    private String txnStoreId;

    @SerializedName("txnDeviceId")
    @Expose
    private String txnDeviceId;

    @SerializedName("txnPosId")
    @Expose
    private String txnPosId;

    @SerializedName("txnSamId")
    @Expose
    private String txnSamId;

    @SerializedName("txnCashierId")
    @Expose
    private String txnCashierId;

    @SerializedName("txnSigImgFile")
    @Expose
    private String txnSigImgFile;

    @SerializedName("txnSigResult")
    @Expose
    private String txnSigResult;

    @SerializedName("txnBalanceBefore")
    @Expose
    private String txnBalanceBefore;

    @SerializedName("txnBalanceAfter")
    @Expose
    private String txnBalanceAfter;

    @SerializedName("txnPointBefore")
    @Expose
    private String txnPointBefore;

    @SerializedName("txnPointAfter")
    @Expose
    private String txnPointAfter;

    @SerializedName("txnAutoloadAmt")
    @Expose
    private String txnAutoloadAmt;

    @SerializedName("txnCardNum")
    @Expose
    private String txnCardNum;

    @SerializedName("txnLog1")
    @Expose
    private String txnLog1;

    @SerializedName("txnLog2")
    @Expose
    private String txnLog2;

    @SerializedName("txnLog3")
    @Expose
    private String txnLog3;

    @SerializedName("txnLog4")
    @Expose
    private String txnLog4;

    @SerializedName("txnPollCardTimeout")
    @Expose
    private String txnPollCardTimeout;

    @SerializedName("txnCarrierType")
    @Expose
    private String txnCarrierType;

    @SerializedName("txnCarrierNum")
    @Expose
    private String txnCarrierNum;

    @SerializedName("txnCardType")
    @Expose
    private String txnCardType;

    @SerializedName("txnCardKind")
    @Expose
    private String txnCardKind;

    @SerializedName("txnBankId")
    @Expose
    private String txnBankId;

    @SerializedName("txnAutoloadFlag")
    @Expose
    private String txnAutoloadFlag;

    @SerializedName("txnVmSelection")
    @Expose
    private String txnVmSelection;

    @SerializedName("txnDailyCumulativeAmt")
    @Expose
    private String txnDailyCumulativeAmt;

    @SerializedName("txnEncData")
    @Expose
    private String txnEncData;

    @SerializedName("txnFtpIp")
    @Expose
    private String txnFtpIp;

    @SerializedName("txnFtpPort")
    @Expose
    private String txnFtpPort;

    @SerializedName("txnFtpId")
    @Expose
    private String txnFtpId;

    @SerializedName("txnFtpPwd")
    @Expose
    private String txnFtpPwd;

    @SerializedName("txnFtpPath")
    @Expose
    private String txnFtpPath;

    @SerializedName("txnHostDate")
    @Expose
    private String txnHostDate;

    @SerializedName("txnHostTime")
    @Expose
    private String txnHostTime;

    @SerializedName("txnCurrencyAmtAuth")
    @Expose
    private String txnCurrencyAmtAuth;

    @SerializedName("txnCurrencyAmt")
    @Expose
    private String txnCurrencyAmt;

    @SerializedName("txnCurrencyRate")
    @Expose
    private String txnCurrencyRate;

    @SerializedName("txnCurrencyType")
    @Expose
    private String txnCurrencyType;

    @SerializedName("txnTaiwanTime")
    @Expose
    private String txnTaiwanTime;

    @SerializedName("txnTaiwanDate")
    @Expose
    private String txnTaiwanDate;

    @SerializedName("txnNewPosId")
    @Expose
    private String txnNewPosId;

    @SerializedName("txnCustomKey")
    @Expose
    private String txnCustomKey;

    @SerializedName("txnMsgLine1")
    @Expose
    private String txnMsgLine1;

    @SerializedName("txnMsgLine2")
    @Expose
    private String txnMsgLine2;

    @SerializedName("txnMsgLine3")
    @Expose
    private String txnMsgLine3;

    @SerializedName("txnMsgLine4")
    @Expose
    private String txnMsgLine4;

    @SerializedName("txnMsgLine5")
    @Expose
    private String txnMsgLine5;

    @SerializedName("txnMsgLine6")
    @Expose
    private String txnMsgLine6;

    @SerializedName("txnMsgLine7")
    @Expose
    private String txnMsgLine7;

    @SerializedName("txnMsgLine8")
    @Expose
    private String txnMsgLine8;

    @SerializedName("txnImgFile")
    @Expose
    private String txnImgFile;

    @SerializedName("txnBarcode")
    @Expose
    private String txnBarcode;

    @SerializedName("eccResponse")
    @Expose
    private JsonObject eccResponse;

    @SerializedName("ipassResponse")
    @Expose
    private JsonObject ipassResponse;

    @SerializedName("icashResponse")
    @Expose
    private JsonObject icashResponse;

    @SerializedName("yhdpResponse")
    @Expose
    private JsonObject yhdpResponse;

    @SerializedName("qrgwResponse")
    @Expose
    private Map<String, Object> qrgwResponse;

    @SerializedName("linepayResponse")
    @Expose
    private String linepayResponse;

    @SerializedName("jkosResponse")
    @Expose
    private String jkosResponse;

    @SerializedName("creditResponse")
    @Expose
    private JsonObject creditResponse;

    @SerializedName("txnTotalSaleAmt2")
    @Expose
    private String txnTotalSaleAmt2;

    @SerializedName("txnTotalSaleCnt2")
    @Expose
    private String txnTotalSaleCnt2;

    @SerializedName("txnTotalRefundAmt2")
    @Expose
    private String txnTotalRefundAmt2;

    @SerializedName("txnTotalRefundCnt2")
    @Expose
    private String txnTotalRefundCnt2;

    @SerializedName("txnPosTxnId")
    @Expose
    private String txnPosTxnId;

    @SerializedName("txnPosTxnDateTime")
    @Expose
    private String txnPosTxnDateTime;

    @SerializedName("txnQRCodeData")
    @Expose
    private String txnQRCodeData;

    @SerializedName("txnQRCodeX")
    @Expose
    private String txnQRCodeX;

    @SerializedName("txnQRCodeY")
    @Expose
    private String txnQRCodeY;

    @SerializedName("txnQRCodeLevel")
    @Expose
    private String txnQRCodeLevel;

    @SerializedName("txnQRCodeVersion")
    @Expose
    private String txnQRCodeVersion;

    @SerializedName("txnQRCodeSize")
    @Expose
    private String txnQRCodeSize;

    @SerializedName("txnCSN")
    @Expose
    private String txnCSN;

    @SerializedName("einvType")
    @Expose
    private String einvType;

    @SerializedName("einvDetails")
    @Expose
    private String einvDetails;

    @SerializedName("einvDescription")
    @Expose
    private String einvDescription;

    @SerializedName("einvQuantity")
    @Expose
    private String einvQuantity;

    @SerializedName("einvUnitPrice")
    @Expose
    private String einvUnitPrice;

    @SerializedName("einvSequenceNumber")
    @Expose
    private String einvSequenceNumber;

    @SerializedName("einvAmount")
    @Expose
    private String einvAmount;

    @SerializedName("einvBuyerId")
    @Expose
    private String einvBuyerId;

    @SerializedName("einvDonateNum")
    @Expose
    private String einvDonateNum;

    @SerializedName("einvCarrierNum")
    @Expose
    private String einvCarrierNum;

    @SerializedName("einvCarrierType")
    @Expose
    private String einvCarrierType;

    @SerializedName("einvReason")
    @Expose
    private String einvReason;

    @SerializedName("einvPosOrderNo")
    @Expose
    private String einvPosOrderNo;

    @SerializedName("einvInvoiceNumber")
    @Expose
    private String einvInvoiceNumber;

    @SerializedName("einvInvoiceTerm")
    @Expose
    private String einvInvoiceTerm;

    @SerializedName("einvVersion")
    @Expose
    private String einvVersion;

    @SerializedName("einvCode")
    @Expose
    private String einvCode;

    @SerializedName("einvMsg")
    @Expose
    private String einvMsg;

    @SerializedName("einvAppID")
    @Expose
    private String einvAppID;

    @SerializedName("einvSerial")
    @Expose
    private String einvSerial;

    @SerializedName("einvSysDate")
    @Expose
    private String einvSysDate;

    @SerializedName("einvSysTime")
    @Expose
    private String einvSysTime;

    @SerializedName("einvCheckMacValue")
    @Expose
    private String einvCheckMacValue;

    @SerializedName("einvSalesAmount")
    @Expose
    private String einvSalesAmount;

    @SerializedName("einvTaxAmount")
    @Expose
    private String einvTaxAmount;

    @SerializedName("einvTotalQuantity")
    @Expose
    private String einvTotalQuantity;

    @SerializedName("einvTotalAmount")
    @Expose
    private String einvTotalAmount;

    @SerializedName("einvRandomNumber")
    @Expose
    private String einvRandomNumber;

    @SerializedName("einvFreeTaxSalesAmount")
    @Expose
    private String einvFreeTaxSalesAmount;

    @SerializedName("einvZeroTaxSalesAmount")
    @Expose
    private String einvZeroTaxSalesAmount;

    @SerializedName("einvCheckInvoiceValue")
    @Expose
    private String einvCheckInvoiceValue;

    @SerializedName("einvInvoiceDate")
    @Expose
    private String einvInvoiceDate;

    @SerializedName("INFO_BAT_PERCENT")
    @Expose
    private String INFO_BAT_PERCENT;

    @SerializedName("INFO_RECEIPT_PRINT_LEN")
    @Expose
    private String INFO_RECEIPT_PRINT_LEN;

    @SerializedName("INFO_RTC")
    @Expose
    private String INFO_RTC;

    @SerializedName("INFO_SERIAL_NUM")
    @Expose
    private String INFO_SERIAL_NUM;

    @SerializedName("INFO_MODEL_NAME")
    @Expose
    private String INFO_MODEL_NAME;

    @SerializedName("INFO_MAC")
    @Expose
    private String INFO_MAC;

    @SerializedName("INFO_TCPIP_IP")
    @Expose
    private String INFO_TCPIP_IP;

    @SerializedName("INFO_TCPIP_PORT")
    @Expose
    private String INFO_TCPIP_PORT;

    @SerializedName("INFO_TCPIP_GATEWAY")
    @Expose
    private String INFO_TCPIP_GATEWAY;

    @SerializedName("INFO_TCPIP_MASK")
    @Expose
    private String INFO_TCPIP_MASK;

    @SerializedName("INFO_AP_VERSION")
    @Expose
    private String INFO_AP_VERSION;

    @SerializedName("INFO_ETICKET_IF_VERSION")
    @Expose
    private String INFO_ETICKET_IF_VERSION;

    @SerializedName("INFO_ECC_VERSION")
    @Expose
    private String INFO_ECC_VERSION;

    @SerializedName("INFO_ECC_KER_VERSION")
    @Expose
    private String INFO_ECC_KER_VERSION;

    @SerializedName("INFO_ECC_ICER_VERSION")
    @Expose
    private String INFO_ECC_ICER_VERSION;

    @SerializedName("INFO_ECC_HAL_VERSION")
    @Expose
    private String INFO_ECC_HAL_VERSION;

    @SerializedName("INFO_ICASH_VERSION")
    @Expose
    private String INFO_ICASH_VERSION;

    @SerializedName("INFO_IPASS_G2_VERSION")
    @Expose
    private String INFO_IPASS_G2_VERSION;

    @SerializedName("INFO_YHDP_HAL_VERSION")
    @Expose
    private String INFO_YHDP_HAL_VERSION;

    @SerializedName("INFO_YHDP_KERNEL_VERSION")
    @Expose
    private String INFO_YHDP_KERNEL_VERSION;

    @SerializedName("INFO_YHDP_TXN_VERSION")
    @Expose
    private String INFO_YHDP_TXN_VERSION;

    @SerializedName("INFO_UTIL_VERSION")
    @Expose
    private String INFO_UTIL_VERSION;

    @SerializedName("INFO_SFTP_VERSION")
    @Expose
    private String INFO_SFTP_VERSION;

    @SerializedName("INFO_WALLET_VERSION")
    @Expose
    private String INFO_WALLET_VERSION;

    @SerializedName("INFO_QRGW_VERSION")
    @Expose
    private String INFO_QRGW_VERSION;

    @SerializedName("INFO_LINEPAY_VERSION")
    @Expose
    private String INFO_LINEPAY_VERSION;

    @SerializedName("INFO_JKOS_VERSION")
    @Expose
    private String INFO_JKOS_VERSION;

    @SerializedName("INFO_EMV_VERSION")
    @Expose
    private String INFO_EMV_VERSION;

    @SerializedName("INFO_EMVCL_VERSION")
    @Expose
    private String INFO_EMVCL_VERSION;

    @SerializedName("INFO_ROOTFS_VERSION")
    @Expose
    private String INFO_ROOTFS_VERSION;

    @SerializedName("INFO_SHARE_FILES_VERSION")
    @Expose
    private String INFO_SHARE_FILES_VERSION;

    @SerializedName("INFO_SHARE_LIB_VERSION")
    @Expose
    private String INFO_SHARE_LIB_VERSION;

    @SerializedName("INFO_AP_LIB_VERSION")
    @Expose
    private String INFO_AP_LIB_VERSION;

    @SerializedName("INFO_AP_DATA_VERSION")
    @Expose
    private String INFO_AP_DATA_VERSION;

    @SerializedName("INFO_PARAM_FILE_VERSION")
    @Expose
    private String INFO_PARAM_FILE_VERSION;

    @SerializedName("txnBypassIf")
    @Expose
    private String txnBypassIf;

    @SerializedName("txnBypassTxTimeout")
    @Expose
    private String txnBypassTxTimeout;

    @SerializedName("txnBypassRxTimeout")
    @Expose
    private String txnBypassRxTimeout;

    @SerializedName("txnBypassIp")
    @Expose
    private String txnBypassIp;

    @SerializedName("txnBypassPort")
    @Expose
    private String txnBypassPort;

    @SerializedName("txnBypassTxData")
    @Expose
    private String txnBypassTxData;

    @SerializedName("txnBypassRxLen")
    @Expose
    private String txnBypassRxLen;

    @SerializedName("txnBypassRxData")
    @Expose
    private String txnBypassRxData;

    @SerializedName("txnClearDispFlag")
    @Expose
    private String txnClearDispFlag;

    @SerializedName("txnTouchFlag")
    @Expose
    private String txnTouchFlag;

    @SerializedName("txnTouchCfgIdx")
    @Expose
    private String txnTouchCfgIdx;

    @SerializedName("txnSoundFlag")
    @Expose
    private String txnSoundFlag;

    @SerializedName("txnSoundFile")
    @Expose
    private String txnSoundFile;

    @SerializedName("txnCheckcardFlag")
    @Expose
    private String txnCheckcardFlag;

    @SerializedName("txnCheckcardInterval")
    @Expose
    private String txnCheckcardInterval;

    @SerializedName("txnCheckCtlsFlag")
    @Expose
    private String txnCheckCtlsFlag;

    @SerializedName("TxnCheckChipFlag")
    @Expose
    private String txnCheckChipFlag;

    @SerializedName("txnCheckMsrFlag")
    @Expose
    private String txnCheckMsrFlag;

    @SerializedName("TxnCheckBarcodeFlag")
    @Expose
    private String txnCheckBarcodeFlag;

    @SerializedName("txnAcquirerName")
    @Expose
    private String txnAcquirerName;

    @SerializedName("eticketSingleResponse")
    @Expose
    private JsonObject eticketSingleResponse;

    @SerializedName("txnCheckcardReturnCode")
    @Expose
    private String txnCheckcardReturnCode;

    @SerializedName("txnAmtAuthComplete")
    @Expose
    private String txnAmtAuthComplete;

    @SerializedName("txnAmtPreAuth")
    @Expose
    private String txnAmtPreAuth;

    @SerializedName("txnTimeout")
    @Expose
    private String txnTimeout;

    @SerializedName("txnBarcodeData")
    @Expose
    private String txnBarcodeData;

    @SerializedName("txnEmvTagValues")
    @Expose
    private String txnEmvTagValues;

    private String isComeFrom3rdApp = "false";

    public String getTxnBarcodeData() {
        return txnBarcodeData;
    }

    public void setTxnBarcodeData(String txnBarcodeData) {
        this.txnBarcodeData = txnBarcodeData;
    }

    public String getTxnTimeout() {
        return txnTimeout;
    }

    public void setTxnTimeout(String txnTimeout) {
        this.txnTimeout = txnTimeout;
    }

    public String getTxnCheckcardReturnCode() {
        return txnCheckcardReturnCode;
    }

    public void setTxnCheckcardReturnCode(String txnCheckcardReturnCode) {
        this.txnCheckcardReturnCode = txnCheckcardReturnCode;
    }

    public String getTxnAmtAuthComplete() {
        return txnAmtAuthComplete;
    }

    public void setTxnAmtAuthComplete(String txnAmtAuthComplete) {
        this.txnAmtAuthComplete = txnAmtAuthComplete;
    }


    public String getTxnAmtPreAuth() {
        return txnAmtPreAuth;
    }

    public void setTxnAmtPreAuth(String txnAmtPreAuth) {
        this.txnAmtPreAuth = txnAmtPreAuth;
    }


    public JsonObject getEticketSingleResponse() {
        return eticketSingleResponse;
    }

    public void setEticketSingleResponse(JsonObject eticketSingleResponse) {
        this.eticketSingleResponse = eticketSingleResponse;
    }

    public String getTxnAcquirerName() {
        return txnAcquirerName;
    }

    public void setTxnAcquirerName(String txnAcquirerName) {
        this.txnAcquirerName = txnAcquirerName;
    }

    public String getTxnCheckcardFlag() {
        return txnCheckcardFlag;
    }

    public void setTxnCheckcardFlag(String txnCheckcardFlag) {
        this.txnCheckcardFlag = txnCheckcardFlag;
    }

    public String getTxnCheckcardInterval() {
        return txnCheckcardInterval;
    }

    public void setTxnCheckcardInterval(String txnCheckcardInterval) {
        this.txnCheckcardInterval = txnCheckcardInterval;
    }

    public String getTxnCheckCtlsFlag() {
        return txnCheckCtlsFlag;
    }

    public void setTxnCheckCtlsFlag(String txnCheckCtlsFlag) {
        this.txnCheckCtlsFlag = txnCheckCtlsFlag;
    }

    public String getTxnCheckChipFlag() {
        return txnCheckChipFlag;
    }

    public void setTxnCheckChipFlag(String txnCheckChipFlag) {
        this.txnCheckChipFlag = txnCheckChipFlag;
    }

    public String getTxnCheckMsrFlag() {
        return txnCheckMsrFlag;
    }

    public void setTxnCheckMsrFlag(String txnCheckMsrFlag) {
        this.txnCheckMsrFlag = txnCheckMsrFlag;
    }

    public String getTxnCheckBarcodeFlag() {
        return txnCheckBarcodeFlag;
    }

    public void setTxnCheckBarcodeFlag(String txnCheckBarcodeFlag) {
        this.txnCheckBarcodeFlag = txnCheckBarcodeFlag;
    }

    public String getTxnClearDispFlag() {
        return txnClearDispFlag;
    }

    public void setTxnClearDispFlag(String txnClearDispFlag) {
        this.txnClearDispFlag = txnClearDispFlag;
    }

    public String getTxnTouchFlag() {
        return txnTouchFlag;
    }

    public void setTxnTouchFlag(String txnTouchFlag) {
        this.txnTouchFlag = txnTouchFlag;
    }

    public String getTxnTouchCfgIdx() {
        return txnTouchCfgIdx;
    }

    public void setTxnTouchCfgIdx(String txnTouchCfgIdx) {
        this.txnTouchCfgIdx = txnTouchCfgIdx;
    }

    public String getTxnSoundFlag() {
        return txnSoundFlag;
    }

    public void setTxnSoundFlag(String txnSoundFlag) {
        this.txnSoundFlag = txnSoundFlag;
    }

    public String getTxnSoundFile() {
        return txnSoundFile;
    }

    public void setTxnSoundFile(String txnSoundFile) {
        this.txnSoundFile = txnSoundFile;
    }

    public String getTxnBypassRxData() {
        return txnBypassRxData;
    }

    public void setTxnBypassRxData(String txnBypassRxData) {
        this.txnBypassRxData = txnBypassRxData;
    }

    public String getTxnBypassIf() {
        return txnBypassIf;
    }

    public void setTxnBypassIf(String txnBypassIf) {
        this.txnBypassIf = txnBypassIf;
    }

    public String getTxnBypassTxTimeout() {
        return txnBypassTxTimeout;
    }

    public void setTxnBypassTxTimeout(String txnBypassTxTimeout) {
        this.txnBypassTxTimeout = txnBypassTxTimeout;
    }

    public String getTxnBypassRxTimeout() {
        return txnBypassRxTimeout;
    }

    public void setTxnBypassRxTimeout(String txnBypassRxTimeout) {
        this.txnBypassRxTimeout = txnBypassRxTimeout;
    }

    public String getTxnBypassIp() {
        return txnBypassIp;
    }

    public void setTxnBypassIp(String txnBypassIp) {
        this.txnBypassIp = txnBypassIp;
    }

    public String getTxnBypassPort() {
        return txnBypassPort;
    }

    public void setTxnBypassPort(String txnBypassPort) {
        this.txnBypassPort = txnBypassPort;
    }

    public String getTxnBypassTxData() {
        return txnBypassTxData;
    }

    public void setTxnBypassTxData(String txnBypassTxData) {
        this.txnBypassTxData = txnBypassTxData;
    }

    public String getTxnBypassRxLen() {
        return txnBypassRxLen;
    }

    public void setTxnBypassRxLen(String txnBypassRxLen) {
        this.txnBypassRxLen = txnBypassRxLen;
    }

    public boolean isComeFrom3rdApp() {
        return "true".equalsIgnoreCase(isComeFrom3rdApp);
    }

    public void setComeFrom3rdApp(boolean comeFrom3rdApp) {
        if (comeFrom3rdApp) {
            isComeFrom3rdApp = "true";
        } else {
            isComeFrom3rdApp = "false";
        }
        //isComeFrom3rdApp = comeFrom3rdApp;
    }

    public String getTxnResult() {
        return txnResult;
    }

    public void setTxnResult(String txnResult) {
        this.txnResult = txnResult;
    }

    public String getTxnProcessingCode() {
        return txnProcessingCode;
    }

    public void setTxnProcessingCode(String txnProcessingCode) {
        this.txnProcessingCode = txnProcessingCode;
    }

    public String getTxnReturnCode() {
        return txnReturnCode;
    }

    public void setTxnReturnCode(String txnReturnCode) {
        this.txnReturnCode = txnReturnCode;
    }

    public String getTxnSubReturnCode1() {
        return txnSubReturnCode1;
    }

    public void setTxnSubReturnCode1(String txnSubReturnCode1) {
        this.txnSubReturnCode1 = txnSubReturnCode1;
    }

    public String getTxnSubReturnCode2() {
        return txnSubReturnCode2;
    }

    public void setTxnSubReturnCode2(String txnSubReturnCode2) {
        this.txnSubReturnCode2 = txnSubReturnCode2;
    }

    public String getTxnSubReturnCode3() {
        return txnSubReturnCode3;
    }

    public void setTxnSubReturnCode3(String txnSubReturnCode3) {
        this.txnSubReturnCode3 = txnSubReturnCode3;
    }

    public String getTxnStan() {
        return txnStan;
    }

    public void setTxnStan(String txnStan) {
        this.txnStan = txnStan;
    }

    public String getTxnRrn() {
        return txnRrn;
    }

    public void setTxnRrn(String txnRrn) {
        this.txnRrn = txnRrn;
    }

    public String getTxnBatchNum() {
        return txnBatchNum;
    }

    public void setTxnBatchNum(String txnBatchNum) {
        this.txnBatchNum = txnBatchNum;
    }

    public String getTxnInvoiceNum() {
        return txnInvoiceNum;
    }

    public void setTxnInvoiceNum(String txnInvoiceNum) {
        this.txnInvoiceNum = txnInvoiceNum;
    }

    public String getTxnApprovalCode() {
        return txnApprovalCode;
    }

    public void setTxnApprovalCode(String txnApprovalCode) {
        this.txnApprovalCode = txnApprovalCode;
    }

    public String getTxnTotalSaleAmt() {
        return txnTotalSaleAmt;
    }

    public void setTxnTotalSaleAmt(String txnTotalSaleAmt) {
        this.txnTotalSaleAmt = txnTotalSaleAmt;
    }

    public String getTxnTotalSaleCnt() {
        return txnTotalSaleCnt;
    }

    public void setTxnTotalSaleCnt(String txnTotalSaleCnt) {
        this.txnTotalSaleCnt = txnTotalSaleCnt;
    }

    public String getTxnTotalVoidSaleAmt() {
        return txnTotalVoidSaleAmt;
    }

    public void setTxnTotalVoidSaleAmt(String txnTotalVoidSaleAmt) {
        this.txnTotalVoidSaleAmt = txnTotalVoidSaleAmt;
    }

    public String getTxnTotalVoidSaleCnt() {
        return txnTotalVoidSaleCnt;
    }

    public void setTxnTotalVoidSaleCnt(String txnTotalVoidSaleCnt) {
        this.txnTotalVoidSaleCnt = txnTotalVoidSaleCnt;
    }

    public String getTxnTotalRefundAmt() {
        return txnTotalRefundAmt;
    }

    public void setTxnTotalRefundAmt(String txnTotalRefundAmt) {
        this.txnTotalRefundAmt = txnTotalRefundAmt;
    }

    public String getTxnTotalRefundCnt() {
        return txnTotalRefundCnt;
    }

    public void setTxnTotalRefundCnt(String txnTotalRefundCnt) {
        this.txnTotalRefundCnt = txnTotalRefundCnt;
    }

    public String getTxnTotalVoidRefundAmt() {
        return txnTotalVoidRefundAmt;
    }

    public void setTxnTotalVoidRefundAmt(String txnTotalVoidRefundAmt) {
        this.txnTotalVoidRefundAmt = txnTotalVoidRefundAmt;
    }

    public String getTxnTotalVoidRefundCnt() {
        return txnTotalVoidRefundCnt;
    }

    public void setTxnTotalVoidRefundCnt(String txnTotalVoidRefundCnt) {
        this.txnTotalVoidRefundCnt = txnTotalVoidRefundCnt;
    }

    public String getTxnTotalTopupAmt() {
        return txnTotalTopupAmt;
    }

    public void setTxnTotalTopupAmt(String txnTotalTopupAmt) {
        this.txnTotalTopupAmt = txnTotalTopupAmt;
    }

    public String getTxnTotalTopupCnt() {
        return txnTotalTopupCnt;
    }

    public void setTxnTotalTopupCnt(String txnTotalTopupCnt) {
        this.txnTotalTopupCnt = txnTotalTopupCnt;
    }

    public String getTxnTotalVoidTopupAmt() {
        return txnTotalVoidTopupAmt;
    }

    public void setTxnTotalVoidTopupAmt(String txnTotalVoidTopupAmt) {
        this.txnTotalVoidTopupAmt = txnTotalVoidTopupAmt;
    }

    public String getTxnTotalVoidTopupCnt() {
        return txnTotalVoidTopupCnt;
    }

    public void setTxnTotalVoidTopupCnt(String txnTotalVoidTopupCnt) {
        this.txnTotalVoidTopupCnt = txnTotalVoidTopupCnt;
    }

    public String getTxnTotalVoucherAmt() {
        return txnTotalVoucherAmt;
    }

    public void setTxnTotalVoucherAmt(String txnTotalVoucherAmt) {
        this.txnTotalVoucherAmt = txnTotalVoucherAmt;
    }

    public String getTxnTotalVoucherCnt() {
        return txnTotalVoucherCnt;
    }

    public void setTxnTotalVoucherCnt(String txnTotalVoucherCnt) {
        this.txnTotalVoucherCnt = txnTotalVoucherCnt;
    }

    public String getTxnTotalVoidVoucherAmt() {
        return txnTotalVoidVoucherAmt;
    }

    public void setTxnTotalVoidVoucherAmt(String txnTotalVoidVoucherAmt) {
        this.txnTotalVoidVoucherAmt = txnTotalVoidVoucherAmt;
    }

    public String getTxnTotalVoidVoucherCnt() {
        return txnTotalVoidVoucherCnt;
    }

    public void setTxnTotalVoidVoucherCnt(String txnTotalVoidVoucherCnt) {
        this.txnTotalVoidVoucherCnt = txnTotalVoidVoucherCnt;
    }

    public String getTxnTotalRedeemAmt() {
        return txnTotalRedeemAmt;
    }

    public void setTxnTotalRedeemAmt(String txnTotalRedeemAmt) {
        this.txnTotalRedeemAmt = txnTotalRedeemAmt;
    }

    public String getTxnTotalRedeemCnt() {
        return txnTotalRedeemCnt;
    }

    public void setTxnTotalRedeemCnt(String txnTotalRedeemCnt) {
        this.txnTotalRedeemCnt = txnTotalRedeemCnt;
    }

    public String getTxnTotalCouponAmt() {
        return txnTotalCouponAmt;
    }

    public void setTxnTotalCouponAmt(String txnTotalCouponAmt) {
        this.txnTotalCouponAmt = txnTotalCouponAmt;
    }

    public String getTxnTotalCouponCnt() {
        return txnTotalCouponCnt;
    }

    public void setTxnTotalCouponCnt(String txnTotalCouponCnt) {
        this.txnTotalCouponCnt = txnTotalCouponCnt;
    }

    public String getTxnTotalPointAmt() {
        return txnTotalPointAmt;
    }

    public void setTxnTotalPointAmt(String txnTotalPointAmt) {
        this.txnTotalPointAmt = txnTotalPointAmt;
    }

    public String getTxnTotalPointCnt() {
        return txnTotalPointCnt;
    }

    public void setTxnTotalPointCnt(String txnTotalPointCnt) {
        this.txnTotalPointCnt = txnTotalPointCnt;
    }

    public String getTxnTotalSettleAmt() {
        return txnTotalSettleAmt;
    }

    public void setTxnTotalSettleAmt(String txnTotalSettleAmt) {
        this.txnTotalSettleAmt = txnTotalSettleAmt;
    }

    public String getTxnTotalSettleCnt() {
        return txnTotalSettleCnt;
    }

    public void setTxnTotalSettleCnt(String txnTotalSettleCnt) {
        this.txnTotalSettleCnt = txnTotalSettleCnt;
    }

    public String getTxnTotalAbsoluteAmt() {
        return txnTotalAbsoluteAmt;
    }

    public void setTxnTotalAbsoluteAmt(String txnTotalAbsoluteAmt) {
        this.txnTotalAbsoluteAmt = txnTotalAbsoluteAmt;
    }

    public String getTxnTotalAbsoluteCnt() {
        return txnTotalAbsoluteCnt;
    }

    public void setTxnTotalAbsoluteCnt(String txnTotalAbsoluteCnt) {
        this.txnTotalAbsoluteCnt = txnTotalAbsoluteCnt;
    }

    public String getTxnTotalActivateCardAmt() {
        return txnTotalActivateCardAmt;
    }

    public void setTxnTotalActivateCardAmt(String txnTotalActivateCardAmt) {
        this.txnTotalActivateCardAmt = txnTotalActivateCardAmt;
    }

    public String getTxnTotalActivateCardCnt() {
        return txnTotalActivateCardCnt;
    }

    public void setTxnTotalActivateCardCnt(String txnTotalActivateCardCnt) {
        this.txnTotalActivateCardCnt = txnTotalActivateCardCnt;
    }

    public String getTxnTotalAutoloadAmt() {
        return txnTotalAutoloadAmt;
    }

    public void setTxnTotalAutoloadAmt(String txnTotalAutoloadAmt) {
        this.txnTotalAutoloadAmt = txnTotalAutoloadAmt;
    }

    public String getTxnTotalAutoloadCnt() {
        return txnTotalAutoloadCnt;
    }

    public void setTxnTotalAutoloadCnt(String txnTotalAutoloadCnt) {
        this.txnTotalAutoloadCnt = txnTotalAutoloadCnt;
    }

    public String getTxnMaskedCardNum() {
        return txnMaskedCardNum;
    }

    public void setTxnMaskedCardNum(String txnMaskedCardNum) {
        this.txnMaskedCardNum = txnMaskedCardNum;
    }

    public String getTxnType() {
        return txnType;
    }

    public void setTxnType(String txnType) {
        this.txnType = txnType;
    }

    public String getTxnAmtAuth() {
        return txnAmtAuth;
    }

    public void setTxnAmtAuth(String txnAmtAuth) {
        this.txnAmtAuth = txnAmtAuth;
    }

    public String getTxnAmtOther() {
        return txnAmtOther;
    }

    public void setTxnAmtOther(String txnAmtOther) {
        this.txnAmtOther = txnAmtOther;
    }

    public String getTxnAmt() {
        return txnAmt;
    }

    public void setTxnAmt(String txnAmt) {
        this.txnAmt = txnAmt;
    }

    public String getTxnAmtRedeem() {
        return txnAmtRedeem;
    }

    public void setTxnAmtRedeem(String txnAmtRedeem) {
        this.txnAmtRedeem = txnAmtRedeem;
    }

    public String getTxnAmtAfterRedeem() {
        return txnAmtAfterRedeem;
    }

    public void setTxnAmtAfterRedeem(String txnAmtAfterRedeem) {
        this.txnAmtAfterRedeem = txnAmtAfterRedeem;
    }

    public String getTxnAmtCoupon() {
        return txnAmtCoupon;
    }

    public void setTxnAmtCoupon(String txnAmtCoupon) {
        this.txnAmtCoupon = txnAmtCoupon;
    }

    public String getTxnAmtPoint() {
        return txnAmtPoint;
    }

    public void setTxnAmtPoint(String txnAmtPoint) {
        this.txnAmtPoint = txnAmtPoint;
    }

    public String getTxnAmtTip() {
        return txnAmtTip;
    }

    public void setTxnAmtTip(String txnAmtTip) {
        this.txnAmtTip = txnAmtTip;
    }

    public String getTxnAmtBase() {
        return txnAmtBase;
    }

    public void setTxnAmtBase(String txnAmtBase) {
        this.txnAmtBase = txnAmtBase;
    }

    public String getTxnAmtTrans() {
        return txnAmtTrans;
    }

    public void setTxnAmtTrans(String txnAmtTrans) {
        this.txnAmtTrans = txnAmtTrans;
    }

    public String getTxnAmtUnRedeem() {
        return txnAmtUnRedeem;
    }

    public void setTxnAmtUnRedeem(String txnAmtUnRedeem) {
        this.txnAmtUnRedeem = txnAmtUnRedeem;
    }

    public String getTxnUnRedeemReason() {
        return txnUnRedeemReason;
    }

    public void setTxnUnRedeemReason(String txnUnRedeemReason) {
        this.txnUnRedeemReason = txnUnRedeemReason;
    }

    public String getTxnAmtNoPoint() {
        return txnAmtNoPoint;
    }

    public void setTxnAmtNoPoint(String txnAmtNoPoint) {
        this.txnAmtNoPoint = txnAmtNoPoint;
    }

    public String getTxnNoPointReason() {
        return txnNoPointReason;
    }

    public void setTxnNoPointReason(String txnNoPointReason) {
        this.txnNoPointReason = txnNoPointReason;
    }

    public String getTxnAmtInvoice() {
        return txnAmtInvoice;
    }

    public void setTxnAmtInvoice(String txnAmtInvoice) {
        this.txnAmtInvoice = txnAmtInvoice;
    }

    public String getTxnPayType() {
        return txnPayType;
    }

    public void setTxnPayType(String txnPayType) {
        this.txnPayType = txnPayType;
    }

    public String getTxnCardBrand() {
        return txnCardBrand;
    }

    public void setTxnCardBrand(String txnCardBrand) {
        this.txnCardBrand = txnCardBrand;
    }

    public String getTxnCardExist() {
        return txnCardExist;
    }

    public void setTxnCardExist(String txnCardExist) {
        this.txnCardExist = txnCardExist;
    }

    public String getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(String txnDate) {
        this.txnDate = txnDate;
    }

    public String getTxnTime() {
        return txnTime;
    }

    public void setTxnTime(String txnTime) {
        this.txnTime = txnTime;
    }

    public String getTxnDateTime() {
        return txnDateTime;
    }

    public void setTxnDateTime(String txnDateTime) {
        this.txnDateTime = txnDateTime;
    }

    public String getTxnEntryMode() {
        return txnEntryMode;
    }

    public void setTxnEntryMode(String txnEntryMode) {
        this.txnEntryMode = txnEntryMode;
    }

    public String getTxnEncElectricInvoiceNum() {
        return txnEncElectricInvoiceNum;
    }

    public void setTxnEncElectricInvoiceNum(String txnEncElectricInvoiceNum) {
        this.txnEncElectricInvoiceNum = txnEncElectricInvoiceNum;
    }

    public String getTxnCustomerId() {
        return txnCustomerId;
    }

    public void setTxnCustomerId(String txnCustomerId) {
        this.txnCustomerId = txnCustomerId;
    }

    public String getTxnTid() {
        return txnTid;
    }

    public void setTxnTid(String txnTid) {
        this.txnTid = txnTid;
    }

    public String getTxnMid() {
        return txnMid;
    }

    public void setTxnMid(String txnMid) {
        this.txnMid = txnMid;
    }

    public String getTxnStoreId() {
        return txnStoreId;
    }

    public void setTxnStoreId(String txnStoreId) {
        this.txnStoreId = txnStoreId;
    }

    public String getTxnDeviceId() {
        return txnDeviceId;
    }

    public void setTxnDeviceId(String txnDeviceId) {
        this.txnDeviceId = txnDeviceId;
    }

    public String getTxnPosId() {
        return txnPosId;
    }

    public void setTxnPosId(String txnPosId) {
        this.txnPosId = txnPosId;
    }

    public String getTxnSamId() {
        return txnSamId;
    }

    public void setTxnSamId(String txnSamId) {
        this.txnSamId = txnSamId;
    }

    public String getTxnCashierId() {
        return txnCashierId;
    }

    public void setTxnCashierId(String txnCashierId) {
        this.txnCashierId = txnCashierId;
    }

    public String getTxnSigImgFile() {
        return txnSigImgFile;
    }

    public void setTxnSigImgFile(String txnSigImgFile) {
        this.txnSigImgFile = txnSigImgFile;
    }

    public String getTxnSigResult() {
        return txnSigResult;
    }

    public void setTxnSigResult(String txnSigResult) {
        this.txnSigResult = txnSigResult;
    }

    public String getTxnBalanceBefore() {
        return txnBalanceBefore;
    }

    public void setTxnBalanceBefore(String txnBalanceBefore) {
        this.txnBalanceBefore = txnBalanceBefore;
    }

    public String getTxnBalanceAfter() {
        return txnBalanceAfter;
    }

    public void setTxnBalanceAfter(String txnBalanceAfter) {
        this.txnBalanceAfter = txnBalanceAfter;
    }

    public String getTxnPointBefore() {
        return txnPointBefore;
    }

    public void setTxnPointBefore(String txnPointBefore) {
        this.txnPointBefore = txnPointBefore;
    }

    public String getTxnPointAfter() {
        return txnPointAfter;
    }

    public void setTxnPointAfter(String txnPointAfter) {
        this.txnPointAfter = txnPointAfter;
    }

    public String getTxnAutoloadAmt() {
        return txnAutoloadAmt;
    }

    public void setTxnAutoloadAmt(String txnAutoloadAmt) {
        this.txnAutoloadAmt = txnAutoloadAmt;
    }

    public String getTxnCardNum() {
        return txnCardNum;
    }

    public void setTxnCardNum(String txnCardNum) {
        this.txnCardNum = txnCardNum;
    }

    public String getTxnLog1() {
        return txnLog1;
    }

    public void setTxnLog1(String txnLog1) {
        this.txnLog1 = txnLog1;
    }

    public String getTxnLog2() {
        return txnLog2;
    }

    public void setTxnLog2(String txnLog2) {
        this.txnLog2 = txnLog2;
    }

    public String getTxnLog3() {
        return txnLog3;
    }

    public void setTxnLog3(String txnLog3) {
        this.txnLog3 = txnLog3;
    }

    public String getTxnLog4() {
        return txnLog4;
    }

    public void setTxnLog4(String txnLog4) {
        this.txnLog4 = txnLog4;
    }

    public String getTxnPollCardTimeout() {
        return txnPollCardTimeout;
    }

    public void setTxnPollCardTimeout(String txnPollCardTimeout) {
        this.txnPollCardTimeout = txnPollCardTimeout;
    }

    public String getTxnCarrierType() {
        return txnCarrierType;
    }

    public void setTxnCarrierType(String txnCarrierType) {
        this.txnCarrierType = txnCarrierType;
    }

    public String getTxnCarrierNum() {
        return txnCarrierNum;
    }

    public void setTxnCarrierNum(String txnCarrierNum) {
        this.txnCarrierNum = txnCarrierNum;
    }

    public String getTxnCardType() {
        return txnCardType;
    }

    public void setTxnCardType(String txnCardType) {
        this.txnCardType = txnCardType;
    }

    public String getTxnCardKind() {
        return txnCardKind;
    }

    public void setTxnCardKind(String txnCardKind) {
        this.txnCardKind = txnCardKind;
    }

    public String getTxnBankId() {
        return txnBankId;
    }

    public void setTxnBankId(String txnBankId) {
        this.txnBankId = txnBankId;
    }

    public String getTxnAutoloadFlag() {
        return txnAutoloadFlag;
    }

    public void setTxnAutoloadFlag(String txnAutoloadFlag) {
        this.txnAutoloadFlag = txnAutoloadFlag;
    }

    public String getTxnVmSelection() {
        return txnVmSelection;
    }

    public void setTxnVmSelection(String txnVmSelection) {
        this.txnVmSelection = txnVmSelection;
    }

    public String getTxnDailyCumulativeAmt() {
        return txnDailyCumulativeAmt;
    }

    public void setTxnDailyCumulativeAmt(String txnDailyCumulativeAmt) {
        this.txnDailyCumulativeAmt = txnDailyCumulativeAmt;
    }

    public String getTxnEncData() {
        return txnEncData;
    }

    public void setTxnEncData(String txnEncData) {
        this.txnEncData = txnEncData;
    }

    public String getTxnFtpIp() {
        return txnFtpIp;
    }

    public void setTxnFtpIp(String txnFtpIp) {
        this.txnFtpIp = txnFtpIp;
    }

    public String getTxnFtpPort() {
        return txnFtpPort;
    }

    public void setTxnFtpPort(String txnFtpPort) {
        this.txnFtpPort = txnFtpPort;
    }

    public String getTxnFtpId() {
        return txnFtpId;
    }

    public void setTxnFtpId(String txnFtpId) {
        this.txnFtpId = txnFtpId;
    }

    public String getTxnFtpPwd() {
        return txnFtpPwd;
    }

    public void setTxnFtpPwd(String txnFtpPwd) {
        this.txnFtpPwd = txnFtpPwd;
    }

    public String getTxnFtpPath() {
        return txnFtpPath;
    }

    public void setTxnFtpPath(String txnFtpPath) {
        this.txnFtpPath = txnFtpPath;
    }

    public String getTxnHostDate() {
        return txnHostDate;
    }

    public void setTxnHostDate(String txnHostDate) {
        this.txnHostDate = txnHostDate;
    }

    public String getTxnHostTime() {
        return txnHostTime;
    }

    public void setTxnHostTime(String txnHostTime) {
        this.txnHostTime = txnHostTime;
    }

    public String getTxnCurrencyAmtAuth() {
        return txnCurrencyAmtAuth;
    }

    public void setTxnCurrencyAmtAuth(String txnCurrencyAmtAuth) {
        this.txnCurrencyAmtAuth = txnCurrencyAmtAuth;
    }

    public String getTxnCurrencyAmt() {
        return txnCurrencyAmt;
    }

    public void setTxnCurrencyAmt(String txnCurrencyAmt) {
        this.txnCurrencyAmt = txnCurrencyAmt;
    }

    public String getTxnCurrencyRate() {
        return txnCurrencyRate;
    }

    public void setTxnCurrencyRate(String txnCurrencyRate) {
        this.txnCurrencyRate = txnCurrencyRate;
    }

    public String getTxnCurrencyType() {
        return txnCurrencyType;
    }

    public void setTxnCurrencyType(String txnCurrencyType) {
        this.txnCurrencyType = txnCurrencyType;
    }

    public String getTxnTaiwanTime() {
        return txnTaiwanTime;
    }

    public void setTxnTaiwanTime(String txnTaiwanTime) {
        this.txnTaiwanTime = txnTaiwanTime;
    }

    public String getTxnTaiwanDate() {
        return txnTaiwanDate;
    }

    public void setTxnTaiwanDate(String txnTaiwanDate) {
        this.txnTaiwanDate = txnTaiwanDate;
    }

    public String getTxnNewPosId() {
        return txnNewPosId;
    }

    public void setTxnNewPosId(String txnNewPosId) {
        this.txnNewPosId = txnNewPosId;
    }

    public String getTxnCustomKey() {
        return txnCustomKey;
    }

    public void setTxnCustomKey(String txnCustomKey) {
        this.txnCustomKey = txnCustomKey;
    }

    public String getTxnMsgLine1() {
        return txnMsgLine1;
    }

    public void setTxnMsgLine1(String txnMsgLine1) {
        this.txnMsgLine1 = txnMsgLine1;
    }

    public String getTxnMsgLine2() {
        return txnMsgLine2;
    }

    public void setTxnMsgLine2(String txnMsgLine2) {
        this.txnMsgLine2 = txnMsgLine2;
    }

    public String getTxnMsgLine3() {
        return txnMsgLine3;
    }

    public void setTxnMsgLine3(String txnMsgLine3) {
        this.txnMsgLine3 = txnMsgLine3;
    }

    public String getTxnMsgLine4() {
        return txnMsgLine4;
    }

    public void setTxnMsgLine4(String txnMsgLine4) {
        this.txnMsgLine4 = txnMsgLine4;
    }

    public String getTxnMsgLine5() {
        return txnMsgLine5;
    }

    public void setTxnMsgLine5(String txnMsgLine5) {
        this.txnMsgLine5 = txnMsgLine5;
    }

    public String getTxnMsgLine6() {
        return txnMsgLine6;
    }

    public void setTxnMsgLine6(String txnMsgLine6) {
        this.txnMsgLine6 = txnMsgLine6;
    }

    public String getTxnMsgLine7() {
        return txnMsgLine7;
    }

    public void setTxnMsgLine7(String txnMsgLine7) {
        this.txnMsgLine7 = txnMsgLine7;
    }

    public String getTxnMsgLine8() {
        return txnMsgLine8;
    }

    public void setTxnMsgLine8(String txnMsgLine8) {
        this.txnMsgLine8 = txnMsgLine8;
    }

    public String getTxnImgFile() {
        return txnImgFile;
    }

    public void setTxnImgFile(String txnImgFile) {
        this.txnImgFile = txnImgFile;
    }

    public String getTxnBarcode() {
        return txnBarcode;
    }

    public void setTxnBarcode(String txnBarcode) {
        this.txnBarcode = txnBarcode;
    }

    public JsonObject getEccResponse() {
        return eccResponse;
    }

    public void setEccResponse(JsonObject eccResponse) {
        this.eccResponse = eccResponse;
    }

    public JsonObject getIpassResponse() {
        return ipassResponse;
    }

    public void setIpassResponse(JsonObject ipassResponse) {
        this.ipassResponse = ipassResponse;
    }

    public JsonObject getIcashResponse() {
        return icashResponse;
    }

    public void setIcashResponse(JsonObject icashResponse) {
        this.icashResponse = icashResponse;
    }

    public JsonObject getYhdpResponse() {
        return yhdpResponse;
    }

    public void setYhdpResponse(JsonObject yhdpResponse) {
        this.yhdpResponse = yhdpResponse;
    }

    public Map<String, Object> getQrgwResponse() {
        return qrgwResponse;
    }

    public void setQrgwResponse(Map<String, Object> qrgwResponse) {
        this.qrgwResponse = qrgwResponse;
    }

    public String getLinepayResponse() {
        return linepayResponse;
    }

    public void setLinepayResponse(String linepayResponse) {
        this.linepayResponse = linepayResponse;
    }

    public String getJkosResponse() {
        return jkosResponse;
    }

    public void setJkosResponse(String jkosResponse) {
        this.jkosResponse = jkosResponse;
    }

    public JsonObject getCreditResponse() {
        return creditResponse;
    }

    public void setCreditResponse(JsonObject creditResponse) {
        this.creditResponse = creditResponse;
    }

    public String getTxnTotalSaleAmt2() {
        return txnTotalSaleAmt2;
    }

    public void setTxnTotalSaleAmt2(String txnTotalSaleAmt2) {
        this.txnTotalSaleAmt2 = txnTotalSaleAmt2;
    }

    public String getTxnTotalSaleCnt2() {
        return txnTotalSaleCnt2;
    }

    public void setTxnTotalSaleCnt2(String txnTotalSaleCnt2) {
        this.txnTotalSaleCnt2 = txnTotalSaleCnt2;
    }

    public String getTxnTotalRefundAmt2() {
        return txnTotalRefundAmt2;
    }

    public void setTxnTotalRefundAmt2(String txnTotalRefundAmt2) {
        this.txnTotalRefundAmt2 = txnTotalRefundAmt2;
    }

    public String getTxnTotalRefundCnt2() {
        return txnTotalRefundCnt2;
    }

    public void setTxnTotalRefundCnt2(String txnTotalRefundCnt2) {
        this.txnTotalRefundCnt2 = txnTotalRefundCnt2;
    }

    public String getTxnPosTxnId() {
        return txnPosTxnId;
    }

    public void setTxnPosTxnId(String txnPosTxnId) {
        this.txnPosTxnId = txnPosTxnId;
    }

    public String getTxnPosTxnDateTime() {
        return txnPosTxnDateTime;
    }

    public void setTxnPosTxnDateTime(String txnPosTxnDateTime) {
        this.txnPosTxnDateTime = txnPosTxnDateTime;
    }

    public String getTxnQRCodeData() {
        return txnQRCodeData;
    }

    public void setTxnQRCodeData(String txnQRCodeData) {
        this.txnQRCodeData = txnQRCodeData;
    }

    public String getTxnQRCodeX() {
        return txnQRCodeX;
    }

    public void setTxnQRCodeX(String txnQRCodeX) {
        this.txnQRCodeX = txnQRCodeX;
    }

    public String getTxnQRCodeY() {
        return txnQRCodeY;
    }

    public void setTxnQRCodeY(String txnQRCodeY) {
        this.txnQRCodeY = txnQRCodeY;
    }

    public String getTxnQRCodeLevel() {
        return txnQRCodeLevel;
    }

    public void setTxnQRCodeLevel(String txnQRCodeLevel) {
        this.txnQRCodeLevel = txnQRCodeLevel;
    }

    public String getTxnQRCodeVersion() {
        return txnQRCodeVersion;
    }

    public void setTxnQRCodeVersion(String txnQRCodeVersion) {
        this.txnQRCodeVersion = txnQRCodeVersion;
    }

    public String getTxnQRCodeSize() {
        return txnQRCodeSize;
    }

    public void setTxnQRCodeSize(String txnQRCodeSize) {
        this.txnQRCodeSize = txnQRCodeSize;
    }

    public String getTxnCSN() {
        return txnCSN;
    }

    public void setTxnCSN(String txnCSN) {
        this.txnCSN = txnCSN;
    }

    public String getEinvType() {
        return einvType;
    }

    public void setEinvType(String einvType) {
        this.einvType = einvType;
    }

    public String getEinvDetails() {
        return einvDetails;
    }

    public void setEinvDetails(String einvDetails) {
        this.einvDetails = einvDetails;
    }

    public String getEinvDescription() {
        return einvDescription;
    }

    public void setEinvDescription(String einvDescription) {
        this.einvDescription = einvDescription;
    }

    public String getEinvQuantity() {
        return einvQuantity;
    }

    public void setEinvQuantity(String einvQuantity) {
        this.einvQuantity = einvQuantity;
    }

    public String getEinvUnitPrice() {
        return einvUnitPrice;
    }

    public void setEinvUnitPrice(String einvUnitPrice) {
        this.einvUnitPrice = einvUnitPrice;
    }

    public String getEinvSequenceNumber() {
        return einvSequenceNumber;
    }

    public void setEinvSequenceNumber(String einvSequenceNumber) {
        this.einvSequenceNumber = einvSequenceNumber;
    }

    public String getEinvAmount() {
        return einvAmount;
    }

    public void setEinvAmount(String einvAmount) {
        this.einvAmount = einvAmount;
    }

    public String getEinvBuyerId() {
        return einvBuyerId;
    }

    public void setEinvBuyerId(String einvBuyerId) {
        this.einvBuyerId = einvBuyerId;
    }

    public String getEinvDonateNum() {
        return einvDonateNum;
    }

    public void setEinvDonateNum(String einvDonateNum) {
        this.einvDonateNum = einvDonateNum;
    }

    public String getEinvCarrierNum() {
        return einvCarrierNum;
    }

    public void setEinvCarrierNum(String einvCarrierNum) {
        this.einvCarrierNum = einvCarrierNum;
    }

    public String getEinvCarrierType() {
        return einvCarrierType;
    }

    public void setEinvCarrierType(String einvCarrierType) {
        this.einvCarrierType = einvCarrierType;
    }

    public String getEinvReason() {
        return einvReason;
    }

    public void setEinvReason(String einvReason) {
        this.einvReason = einvReason;
    }

    public String getEinvPosOrderNo() {
        return einvPosOrderNo;
    }

    public void setEinvPosOrderNo(String einvPosOrderNo) {
        this.einvPosOrderNo = einvPosOrderNo;
    }

    public String getEinvInvoiceNumber() {
        return einvInvoiceNumber;
    }

    public void setEinvInvoiceNumber(String einvInvoiceNumber) {
        this.einvInvoiceNumber = einvInvoiceNumber;
    }

    public String getEinvInvoiceTerm() {
        return einvInvoiceTerm;
    }

    public void setEinvInvoiceTerm(String einvInvoiceTerm) {
        this.einvInvoiceTerm = einvInvoiceTerm;
    }

    public String getEinvVersion() {
        return einvVersion;
    }

    public void setEinvVersion(String einvVersion) {
        this.einvVersion = einvVersion;
    }

    public String getEinvCode() {
        return einvCode;
    }

    public void setEinvCode(String einvCode) {
        this.einvCode = einvCode;
    }

    public String getEinvMsg() {
        return einvMsg;
    }

    public void setEinvMsg(String einvMsg) {
        this.einvMsg = einvMsg;
    }

    public String getEinvAppID() {
        return einvAppID;
    }

    public void setEinvAppID(String einvAppID) {
        this.einvAppID = einvAppID;
    }

    public String getEinvSerial() {
        return einvSerial;
    }

    public void setEinvSerial(String einvSerial) {
        this.einvSerial = einvSerial;
    }

    public String getEinvSysDate() {
        return einvSysDate;
    }

    public void setEinvSysDate(String einvSysDate) {
        this.einvSysDate = einvSysDate;
    }

    public String getEinvSysTime() {
        return einvSysTime;
    }

    public void setEinvSysTime(String einvSysTime) {
        this.einvSysTime = einvSysTime;
    }

    public String getEinvCheckMacValue() {
        return einvCheckMacValue;
    }

    public void setEinvCheckMacValue(String einvCheckMacValue) {
        this.einvCheckMacValue = einvCheckMacValue;
    }

    public String getEinvSalesAmount() {
        return einvSalesAmount;
    }

    public void setEinvSalesAmount(String einvSalesAmount) {
        this.einvSalesAmount = einvSalesAmount;
    }

    public String getEinvTaxAmount() {
        return einvTaxAmount;
    }

    public void setEinvTaxAmount(String einvTaxAmount) {
        this.einvTaxAmount = einvTaxAmount;
    }

    public String getEinvTotalQuantity() {
        return einvTotalQuantity;
    }

    public void setEinvTotalQuantity(String einvTotalQuantity) {
        this.einvTotalQuantity = einvTotalQuantity;
    }

    public String getEinvTotalAmount() {
        return einvTotalAmount;
    }

    public void setEinvTotalAmount(String einvTotalAmount) {
        this.einvTotalAmount = einvTotalAmount;
    }

    public String getEinvRandomNumber() {
        return einvRandomNumber;
    }

    public void setEinvRandomNumber(String einvRandomNumber) {
        this.einvRandomNumber = einvRandomNumber;
    }

    public String getEinvFreeTaxSalesAmount() {
        return einvFreeTaxSalesAmount;
    }

    public void setEinvFreeTaxSalesAmount(String einvFreeTaxSalesAmount) {
        this.einvFreeTaxSalesAmount = einvFreeTaxSalesAmount;
    }

    public String getEinvZeroTaxSalesAmount() {
        return einvZeroTaxSalesAmount;
    }

    public void setEinvZeroTaxSalesAmount(String einvZeroTaxSalesAmount) {
        this.einvZeroTaxSalesAmount = einvZeroTaxSalesAmount;
    }

    public String getEinvCheckInvoiceValue() {
        return einvCheckInvoiceValue;
    }

    public void setEinvCheckInvoiceValue(String einvCheckInvoiceValue) {
        this.einvCheckInvoiceValue = einvCheckInvoiceValue;
    }

    public String getEinvInvoiceDate() {
        return einvInvoiceDate;
    }

    public void setEinvInvoiceDate(String einvInvoiceDate) {
        this.einvInvoiceDate = einvInvoiceDate;
    }

    public String getINFO_BAT_PERCENT() {
        return INFO_BAT_PERCENT;
    }

    public void setINFO_BAT_PERCENT(String INFO_BAT_PERCENT) {
        this.INFO_BAT_PERCENT = INFO_BAT_PERCENT;
    }

    public String getINFO_RECEIPT_PRINT_LEN() {
        return INFO_RECEIPT_PRINT_LEN;
    }

    public void setINFO_RECEIPT_PRINT_LEN(String INFO_RECEIPT_PRINT_LEN) {
        this.INFO_RECEIPT_PRINT_LEN = INFO_RECEIPT_PRINT_LEN;
    }

    public String getINFO_RTC() {
        return INFO_RTC;
    }

    public void setINFO_RTC(String INFO_RTC) {
        this.INFO_RTC = INFO_RTC;
    }

    public String getINFO_SERIAL_NUM() {
        return INFO_SERIAL_NUM;
    }

    public void setINFO_SERIAL_NUM(String INFO_SERIAL_NUM) {
        this.INFO_SERIAL_NUM = INFO_SERIAL_NUM;
    }

    public String getINFO_MODEL_NAME() {
        return INFO_MODEL_NAME;
    }

    public void setINFO_MODEL_NAME(String INFO_MODEL_NAME) {
        this.INFO_MODEL_NAME = INFO_MODEL_NAME;
    }

    public String getINFO_MAC() {
        return INFO_MAC;
    }

    public void setINFO_MAC(String INFO_MAC) {
        this.INFO_MAC = INFO_MAC;
    }

    public String getINFO_TCPIP_IP() {
        return INFO_TCPIP_IP;
    }

    public void setINFO_TCPIP_IP(String INFO_TCPIP_IP) {
        this.INFO_TCPIP_IP = INFO_TCPIP_IP;
    }

    public String getINFO_TCPIP_PORT() {
        return INFO_TCPIP_PORT;
    }

    public void setINFO_TCPIP_PORT(String INFO_TCPIP_PORT) {
        this.INFO_TCPIP_PORT = INFO_TCPIP_PORT;
    }

    public String getINFO_TCPIP_GATEWAY() {
        return INFO_TCPIP_GATEWAY;
    }

    public void setINFO_TCPIP_GATEWAY(String INFO_TCPIP_GATEWAY) {
        this.INFO_TCPIP_GATEWAY = INFO_TCPIP_GATEWAY;
    }

    public String getINFO_TCPIP_MASK() {
        return INFO_TCPIP_MASK;
    }

    public void setINFO_TCPIP_MASK(String INFO_TCPIP_MASK) {
        this.INFO_TCPIP_MASK = INFO_TCPIP_MASK;
    }

    public String getINFO_AP_VERSION() {
        return INFO_AP_VERSION;
    }

    public void setINFO_AP_VERSION(String INFO_AP_VERSION) {
        this.INFO_AP_VERSION = INFO_AP_VERSION;
    }

    public String getINFO_ETICKET_IF_VERSION() {
        return INFO_ETICKET_IF_VERSION;
    }

    public void setINFO_ETICKET_IF_VERSION(String INFO_ETICKET_IF_VERSION) {
        this.INFO_ETICKET_IF_VERSION = INFO_ETICKET_IF_VERSION;
    }

    public String getINFO_ECC_VERSION() {
        return INFO_ECC_VERSION;
    }

    public void setINFO_ECC_VERSION(String INFO_ECC_VERSION) {
        this.INFO_ECC_VERSION = INFO_ECC_VERSION;
    }

    public String getINFO_ECC_KER_VERSION() {
        return INFO_ECC_KER_VERSION;
    }

    public void setINFO_ECC_KER_VERSION(String INFO_ECC_KER_VERSION) {
        this.INFO_ECC_KER_VERSION = INFO_ECC_KER_VERSION;
    }

    public String getINFO_ECC_ICER_VERSION() {
        return INFO_ECC_ICER_VERSION;
    }

    public void setINFO_ECC_ICER_VERSION(String INFO_ECC_ICER_VERSION) {
        this.INFO_ECC_ICER_VERSION = INFO_ECC_ICER_VERSION;
    }

    public String getINFO_ECC_HAL_VERSION() {
        return INFO_ECC_HAL_VERSION;
    }

    public void setINFO_ECC_HAL_VERSION(String INFO_ECC_HAL_VERSION) {
        this.INFO_ECC_HAL_VERSION = INFO_ECC_HAL_VERSION;
    }

    public String getINFO_ICASH_VERSION() {
        return INFO_ICASH_VERSION;
    }

    public void setINFO_ICASH_VERSION(String INFO_ICASH_VERSION) {
        this.INFO_ICASH_VERSION = INFO_ICASH_VERSION;
    }

    public String getINFO_IPASS_G2_VERSION() {
        return INFO_IPASS_G2_VERSION;
    }

    public void setINFO_IPASS_G2_VERSION(String INFO_IPASS_G2_VERSION) {
        this.INFO_IPASS_G2_VERSION = INFO_IPASS_G2_VERSION;
    }

    public String getINFO_YHDP_HAL_VERSION() {
        return INFO_YHDP_HAL_VERSION;
    }

    public void setINFO_YHDP_HAL_VERSION(String INFO_YHDP_HAL_VERSION) {
        this.INFO_YHDP_HAL_VERSION = INFO_YHDP_HAL_VERSION;
    }

    public String getINFO_YHDP_KERNEL_VERSION() {
        return INFO_YHDP_KERNEL_VERSION;
    }

    public void setINFO_YHDP_KERNEL_VERSION(String INFO_YHDP_KERNEL_VERSION) {
        this.INFO_YHDP_KERNEL_VERSION = INFO_YHDP_KERNEL_VERSION;
    }

    public String getINFO_YHDP_TXN_VERSION() {
        return INFO_YHDP_TXN_VERSION;
    }

    public void setINFO_YHDP_TXN_VERSION(String INFO_YHDP_TXN_VERSION) {
        this.INFO_YHDP_TXN_VERSION = INFO_YHDP_TXN_VERSION;
    }

    public String getINFO_UTIL_VERSION() {
        return INFO_UTIL_VERSION;
    }

    public void setINFO_UTIL_VERSION(String INFO_UTIL_VERSION) {
        this.INFO_UTIL_VERSION = INFO_UTIL_VERSION;
    }

    public String getINFO_SFTP_VERSION() {
        return INFO_SFTP_VERSION;
    }

    public void setINFO_SFTP_VERSION(String INFO_SFTP_VERSION) {
        this.INFO_SFTP_VERSION = INFO_SFTP_VERSION;
    }

    public String getINFO_EMV_VERSION() {
        return INFO_EMV_VERSION;
    }

    public void setINFO_EMV_VERSION(String INFO_EMV_VERSION) {
        this.INFO_EMV_VERSION = INFO_EMV_VERSION;
    }

    public String getINFO_EMVCL_VERSION() {
        return INFO_EMVCL_VERSION;
    }

    public void setINFO_EMVCL_VERSION(String INFO_EMVCL_VERSION) {
        this.INFO_EMVCL_VERSION = INFO_EMVCL_VERSION;
    }

    public String getINFO_ROOTFS_VERSION() {
        return INFO_ROOTFS_VERSION;
    }

    public void setINFO_ROOTFS_VERSION(String INFO_ROOTFS_VERSION) {
        this.INFO_ROOTFS_VERSION = INFO_ROOTFS_VERSION;
    }

    public String getINFO_SHARE_FILES_VERSION() {
        return INFO_SHARE_FILES_VERSION;
    }

    public void setINFO_SHARE_FILES_VERSION(String INFO_SHARE_FILES_VERSION) {
        this.INFO_SHARE_FILES_VERSION = INFO_SHARE_FILES_VERSION;
    }

    public String getINFO_SHARE_LIB_VERSION() {
        return INFO_SHARE_LIB_VERSION;
    }

    public void setINFO_SHARE_LIB_VERSION(String INFO_SHARE_LIB_VERSION) {
        this.INFO_SHARE_LIB_VERSION = INFO_SHARE_LIB_VERSION;
    }

    public String getINFO_AP_LIB_VERSION() {
        return INFO_AP_LIB_VERSION;
    }

    public void setINFO_AP_LIB_VERSION(String INFO_AP_LIB_VERSION) {
        this.INFO_AP_LIB_VERSION = INFO_AP_LIB_VERSION;
    }

    public String getINFO_AP_DATA_VERSION() {
        return INFO_AP_DATA_VERSION;
    }

    public void setINFO_AP_DATA_VERSION(String INFO_AP_DATA_VERSION) {
        this.INFO_AP_DATA_VERSION = INFO_AP_DATA_VERSION;
    }

    public String getINFO_PARAM_FILE_VERSION() {
        return INFO_PARAM_FILE_VERSION;
    }

    public void setINFO_PARAM_FILE_VERSION(String INFO_PARAM_FILE_VERSION) {
        this.INFO_PARAM_FILE_VERSION = INFO_PARAM_FILE_VERSION;
    }

    public String getINFO_WALLET_VERSION() {
        return INFO_WALLET_VERSION;
    }

    public void setINFO_WALLET_VERSION(String INFO_WALLET_VERSION) {
        this.INFO_WALLET_VERSION = INFO_WALLET_VERSION;
    }

    public String getINFO_QRGW_VERSION() {
        return INFO_QRGW_VERSION;
    }

    public void setINFO_QRGW_VERSION(String INFO_QRGW_VERSION) {
        this.INFO_QRGW_VERSION = INFO_QRGW_VERSION;
    }

    public String getINFO_LINEPAY_VERSION() {
        return INFO_LINEPAY_VERSION;
    }

    public void setINFO_LINEPAY_VERSION(String INFO_LINEPAY_VERSION) {
        this.INFO_LINEPAY_VERSION = INFO_LINEPAY_VERSION;
    }

    public String getINFO_JKOS_VERSION() {
        return INFO_JKOS_VERSION;
    }

    public void setINFO_JKOS_VERSION(String INFO_JKOS_VERSION) {
        this.INFO_JKOS_VERSION = INFO_JKOS_VERSION;
    }

    public String getTxnEmvTagValues() {
        return this.txnEmvTagValues;
    }

    public void setTxnEmvTagValues(String txnEmvTagValues) {
        this.txnEmvTagValues = txnEmvTagValues;
    }
}
