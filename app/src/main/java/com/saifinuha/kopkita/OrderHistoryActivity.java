package com.saifinuha.kopkita;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class OrderHistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private TextView tvEmptyHistory;
    private Button btnClearAll;
    private OrderHistoryAdapter adapter;
    private List<SavedOrder> orderList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        rvHistory = findViewById(R.id.rv_order_history);
        tvEmptyHistory = findViewById(R.id.tv_empty_history);
        btnClearAll = findViewById(R.id.btn_clear_all_history);

        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        adapter = new OrderHistoryAdapter(this, orderList, new OrderHistoryAdapter.OnOrderHistoryClickListener() {
            @Override
            public void onItemClick(SavedOrder order) {
                Intent intent = new Intent(OrderHistoryActivity.this, SummaryActivity.class);
                intent.putExtra("IS_FROM_HISTORY", true);
                intent.putExtra("SUMMARY_TEXT", order.getSummaryText());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(SavedOrder order) {
                confirmDeleteOrder(order);
            }
        });
        rvHistory.setAdapter(adapter);

        btnClearAll.setOnClickListener(v -> confirmClearAllOrders());

        loadHistoryData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHistoryData();
    }

    private void loadHistoryData() {
        orderList.clear();
        orderList.addAll(OrderHistoryManager.getSavedOrders(this));
        adapter.notifyDataSetChanged();

        if (orderList.isEmpty()) {
            tvEmptyHistory.setVisibility(View.VISIBLE);
            rvHistory.setVisibility(View.GONE);
            btnClearAll.setVisibility(View.GONE);
        } else {
            tvEmptyHistory.setVisibility(View.GONE);
            rvHistory.setVisibility(View.VISIBLE);
            btnClearAll.setVisibility(View.VISIBLE);
        }
    }

    private void confirmDeleteOrder(SavedOrder order) {
        new AlertDialog.Builder(this)
            .setTitle(R.string.dialog_delete_title)
            .setMessage(R.string.dialog_delete_message)
            .setPositiveButton(R.string.btn_yes, (dialog, which) -> {
                OrderHistoryManager.deleteOrder(OrderHistoryActivity.this, order.getId());
                loadHistoryData();
            })
            .setNegativeButton(R.string.btn_no, null)
            .show();
    }

    private void confirmClearAllOrders() {
        new AlertDialog.Builder(this)
            .setTitle(R.string.dialog_delete_title)
            .setMessage(R.string.dialog_delete_all_message)
            .setPositiveButton(R.string.btn_yes, (dialog, which) -> {
                OrderHistoryManager.clearAllOrders(OrderHistoryActivity.this);
                loadHistoryData();
            })
            .setNegativeButton(R.string.btn_no, null)
            .show();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
