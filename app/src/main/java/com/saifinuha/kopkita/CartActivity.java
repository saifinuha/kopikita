package com.saifinuha.kopkita;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CartActivity extends AppCompatActivity implements DatePickerDialog.OnDateSetListener {

    private static final String TAG = CartActivity.class.getSimpleName();

    private CartAdapter cartAdapter;
    private TextView    tvCartTotal;
    private EditText    etCustomerName;
    private Spinner     spPayment;
    private TextView    tvSelectedDate;
    private String      selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        Log.d(TAG, "onCreate: Initializing CartActivity");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etCustomerName = findViewById(R.id.et_customer_name);
        spPayment      = findViewById(R.id.sp_payment_cart);
        tvSelectedDate = findViewById(R.id.tv_selected_date_cart);
        tvCartTotal    = findViewById(R.id.tv_cart_total);

        // Payment spinner
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this, R.array.payment_methods, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPayment.setAdapter(spinnerAdapter);

        // RecyclerView keranjang
        RecyclerView rvCart = findViewById(R.id.rv_cart);
        rvCart.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(Cart.getInstance().getItems(), this::updateCartTotal);
        rvCart.setAdapter(cartAdapter);

        // Date picker
        Button btnPickDate = findViewById(R.id.btn_pick_date_cart);
        btnPickDate.setOnClickListener(v ->
                new DatePickerFragment().show(getSupportFragmentManager(), "datePicker"));

        // Checkout
        Button btnCheckout = findViewById(R.id.btn_checkout);
        btnCheckout.setOnClickListener(v -> processCheckout());

        updateCartTotal();
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
        tvSelectedDate.setText("Tanggal: " + selectedDate);
    }

    private void updateCartTotal() {
        int total = Cart.getInstance().getTotalPrice();
        tvCartTotal.setText("Grand Total: Rp " +
                String.format("%,d", total).replace(',', '.'));
    }

    private void processCheckout() {
        String name = etCustomerName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Nama pemesan wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (Cart.getInstance().getItemCount() == 0) {
            Toast.makeText(this, "Keranjang masih kosong!", Toast.LENGTH_SHORT).show();
            return;
        }
        Log.d(TAG, "Checkout: " + name + " (" + Cart.getInstance().getItemCount() + " item)");

        Intent intent = new Intent(this, SummaryActivity.class);
        intent.putExtra("CUSTOMER_NAME", name);
        intent.putExtra("PAYMENT_METHOD", spPayment.getSelectedItem().toString());
        intent.putExtra("PICKUP_DATE", selectedDate);
        startActivity(intent);
    }
}

