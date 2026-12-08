package com.saifinuha.kopkita;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    private static final String TAG = OrderActivity.class.getSimpleName();

    private String    productName;
    private int       basePrice;
    private RadioGroup  rgSize;
    private CheckBox    cbEspresso, cbBoba;
    private TextView    tvProductHeader, tvTotalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);
        Log.d(TAG, "onCreate: Initializing OrderActivity");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        productName = getIntent().getStringExtra("PRODUCT_NAME");
        basePrice   = getIntent().getIntExtra("BASE_PRICE", 0);

        tvProductHeader = findViewById(R.id.tv_selected_product);
        tvProductHeader.setText("Produk: " + productName +
                " (Rp " + String.format("%,d", basePrice).replace(',', '.') + ")");

        rgSize       = findViewById(R.id.rg_size);
        cbEspresso   = findViewById(R.id.cb_espresso);
        cbBoba       = findViewById(R.id.cb_boba);
        tvTotalPrice = findViewById(R.id.tv_total_price);

        // Real-time price update
        rgSize.setOnCheckedChangeListener((group, id) -> updatePriceDisplay());
        cbEspresso.setOnCheckedChangeListener((btn, checked) -> updatePriceDisplay());
        cbBoba.setOnCheckedChangeListener((btn, checked) -> updatePriceDisplay());
        updatePriceDisplay();

        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);
        btnAddToCart.setOnClickListener(v -> addToCart());

        Button btnViewCart = findViewById(R.id.btn_view_cart);
        btnViewCart.setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));
    }

    private void updatePriceDisplay() {
        int total = basePrice + getSizeExtra() + getToppingExtra();
        tvTotalPrice.setText("Total Sementara: Rp " +
                String.format("%,d", total).replace(',', '.'));
    }

    private int getSizeExtra() {
        int id = rgSize.getCheckedRadioButtonId();
        if (id == R.id.rb_medium) return (int)(basePrice * 0.20);
        if (id == R.id.rb_large)  return (int)(basePrice * 0.40);
        return 0;
    }

    private String getSizeLabel() {
        int id = rgSize.getCheckedRadioButtonId();
        if (id == R.id.rb_medium) return "Medium";
        if (id == R.id.rb_large)  return "Large";
        return "Small";
    }

    private int getToppingExtra() {
        int extra = 0;
        if (cbEspresso.isChecked()) extra += 5000;
        if (cbBoba.isChecked())     extra += 4000;
        return extra;
    }

    private void addToCart() {
        CartItem item = new CartItem(
                productName, getSizeLabel(), getSizeExtra(),
                cbEspresso.isChecked(), cbBoba.isChecked(), basePrice);
        Cart.getInstance().addItem(item);

        Log.d(TAG, "Added to cart: " + productName + " " + getSizeLabel() +
                " Total: " + item.getTotalPrice());
        Toast.makeText(this, productName + " ditambahkan ke keranjang!",
                Toast.LENGTH_SHORT).show();
        finish(); // kembali ke MainActivity
    }
}
