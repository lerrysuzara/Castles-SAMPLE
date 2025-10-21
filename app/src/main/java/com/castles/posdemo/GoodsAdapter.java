package com.castles.posdemo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class GoodsAdapter extends RecyclerView.Adapter<GoodsAdapter.GoodHolder> {

    private final List<Good> goods;
    private final Runnable buttonEvent;
    private final String currency;

    public GoodsAdapter(List<Good> goods, Runnable buttonEvent, String currency) {
        this.goods = goods;
        this.buttonEvent = buttonEvent;
        this.currency = currency;
    }

    @NonNull
    @Override
    public GoodsAdapter.GoodHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_good, parent, false);
        return new GoodHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GoodsAdapter.GoodHolder holder, int position) {
        Good good = goods.get(position);
        holder.good_image.setImageResource(good.getDrawableId());
        holder.good_description.setText(good.getDescription());
        BigDecimal bdPrice = new BigDecimal(good.getPrice()).setScale(2, RoundingMode.HALF_UP);
        String newPrice =currency +  bdPrice.toString() ;
        holder.good_price.setText(newPrice);
        holder.good_quantity.setText(String.valueOf(good.getQuantity()));

        holder.good_minus.setOnClickListener(view -> {
            int quantity = good.getQuantity();
            if(quantity > 0) {
                quantity--;
                good.setQuantity(quantity);
            }
            notifyDataSetChanged();
            buttonEvent.run();
        });

        holder.good_plus.setOnClickListener(view -> {
            int quantity = good.getQuantity();
            if(quantity < 99) {
                quantity++;
                good.setQuantity(quantity);
            }
            notifyDataSetChanged();
            buttonEvent.run();
        });
    }

    @Override
    public int getItemCount() {
        return goods.size();
    }

    static class GoodHolder extends RecyclerView.ViewHolder {

        public ImageView good_image;
        public TextView good_description;
        public TextView good_price;
        public TextView good_quantity;
        public ImageButton good_minus;
        public ImageButton good_plus;

        public GoodHolder(@NonNull View itemView) {
            super(itemView);

            good_image = itemView.findViewById(R.id.good_image);
            good_description = itemView.findViewById(R.id.good_description);
            good_price = itemView.findViewById(R.id.good_price);
            good_quantity = itemView.findViewById(R.id.good_quantity);
            good_minus = itemView.findViewById(R.id.good_minus);
            good_plus = itemView.findViewById(R.id.good_plus);
        }
    }
}
