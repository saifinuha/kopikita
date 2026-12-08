package com.saifinuha.kopkita;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    private final List<CartItem>      cartItems;
    private final OnItemRemovedListener listener;

    public CartAdapter(List<CartItem> cartItems, OnItemRemovedListener listener) {
        this.cartItems = cartItems;
        this.listener  = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        holder.tvName.setText(item.getProductName() + " – " + item.getSizeLabel());
        holder.tvToppings.setText(item.getToppingsDescription());
        holder.tvPrice.setText("Rp " + String.format("%,d", item.getTotalPrice()).replace(',', '.'));

        holder.btnRemove.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_ID) return;
            Cart.getInstance().removeItem(pos);
            cartItems.remove(pos);
            notifyItemRemoved(pos);
            notifyItemRangeChanged(pos, cartItems.size());
            listener.onItemRemoved();
        });
    }

    @Override
    public int getItemCount() { return cartItems.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvToppings, tvPrice;
        Button   btnRemove;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName     = itemView.findViewById(R.id.tv_cart_item_name);
            tvToppings = itemView.findViewById(R.id.tv_cart_item_toppings);
            tvPrice    = itemView.findViewById(R.id.tv_cart_item_price);
            btnRemove  = itemView.findViewById(R.id.btn_remove_item);
        }
    }
}

