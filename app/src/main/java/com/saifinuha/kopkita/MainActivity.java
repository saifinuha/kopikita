package com.saifinuha.kopkita;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = MainActivity.class.getSimpleName();
    private RecyclerView rvProducts;
    private Button       btnGoToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: Initializing MainActivity");

        rvProducts = findViewById(R.id.rv_products);
        rvProducts.setLayoutManager(new LinearLayoutManager(this));

        List<Product> products = new ArrayList<>();
        products.add(new Product("Kopi Kenangan Mantan", "Espresso manis dengan gula aren asli", 18000));
        products.add(new Product("Americano Ice", "Espresso ganda disajikan dingin segar", 15000));
        products.add(new Product("Caramel Macchiato", "Paduan espresso, susu, dan sirup karamel", 24000));

        ProductAdapter adapter = new ProductAdapter(this, products);
        rvProducts.setAdapter(adapter);

        btnGoToCart = findViewById(R.id.btn_go_to_cart);
        btnGoToCart.setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        Button btnHistory = findViewById(R.id.btn_menu_history);
        Button btnLocation = findViewById(R.id.btn_menu_location);
        Button btnAbout = findViewById(R.id.btn_menu_about);

        btnHistory.setOnClickListener(v -> startActivity(new Intent(this, OrderHistoryActivity.class)));
        btnLocation.setOnClickListener(v -> openLocationMap());
        btnAbout.setOnClickListener(v -> Toast.makeText(this, R.string.msg_about_app, Toast.LENGTH_LONG).show());

        updateCartButton();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: MainActivity resumed");
        updateCartButton(); // refresh jumlah item setiap kali kembali ke layar ini
    }

    private void updateCartButton() {
        int count = Cart.getInstance().getItemCount();
        btnGoToCart.setText("Lihat Keranjang (" + count + " item)");
        btnGoToCart.setEnabled(count > 0);
    }

    private void openLocationMap() {
        Uri locationUri = Uri.parse("geo:-6.200000,106.816666?q=Kopi+Shop");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Log.w(TAG, "No app available to handle map intent");
            Toast.makeText(this, R.string.msg_error_no_map_app, Toast.LENGTH_SHORT).show();
        }
    }
}
