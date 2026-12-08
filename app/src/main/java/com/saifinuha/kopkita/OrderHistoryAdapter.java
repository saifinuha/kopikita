package com.saifinuha.kopkita;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrderHistoryAdapter extends RecyclerView.Adapter<OrderHistoryAdapter.ViewHolder> {

    public interface OnOrderHistoryClickListener {
        void onItemClick(SavedOrder order);
        void onDeleteClick(SavedOrder order);
    }

    private Context context;
    private List<SavedOrder> orderList;
    private OnOrderHistoryClickListener listener;

    public OrderHistoryAdapter(Context context, List<SavedOrder> orderList, OnOrderHistoryClickListener listener) {
        this.context = context;
        this.orderList = orderList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SavedOrder order = orderList.get(position);
        holder.tvOrderId.setText(order.getId());
        holder.tvOrderCustomer.setText(context.getString(R.string.label_order_customer, order.getCustomerName()));
        holder.tvOrderSnippet.setText(order.getSummaryText());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(order);
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteClick(order);
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvOrderCustomer, tvOrderSnippet;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tv_order_id);
            tvOrderCustomer = itemView.findViewById(R.id.tv_order_customer);
            tvOrderSnippet = itemView.findViewById(R.id.tv_order_snippet);
            btnDelete = itemView.findViewById(R.id.btn_delete_order);
        }
    }
}
