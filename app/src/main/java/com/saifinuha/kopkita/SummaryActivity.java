package com.saifinuha.kopkita;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.zxing.WriterException;
import java.util.ArrayList;
import java.util.List;

public class SummaryActivity extends AppCompatActivity {

    private static final String TAG = SummaryActivity.class.getSimpleName();
    private String summaryText;
    private Bitmap qrBitmap;
    private boolean isFromHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);
        Log.d(TAG, "onCreate: Initializing SummaryActivity");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Intent intent = getIntent();
        isFromHistory = intent.getBooleanExtra("IS_FROM_HISTORY", false);

        if (isFromHistory) {
            summaryText = intent.getStringExtra("SUMMARY_TEXT");
        } else {
            String name    = intent.getStringExtra("CUSTOMER_NAME");
            String payment = intent.getStringExtra("PAYMENT_METHOD");
            String date    = intent.getStringExtra("PICKUP_DATE");

            // Ambil semua item dari keranjang lalu bersihkan
            List<CartItem> items = new ArrayList<>(Cart.getInstance().getItems());
            Cart.getInstance().clear();

            int grandTotal = 0;
            StringBuilder sb = new StringBuilder();
            sb.append("Rincian Pesanan KopiKita\n");
            sb.append("========================\n");
            sb.append("Nama       : ").append(name != null ? name : "-").append("\n");
            sb.append("Pembayaran : ").append(payment != null ? payment : "-").append("\n");
            sb.append("Ambil      : ").append((date == null || date.isEmpty()) ? "-" : date).append("\n\n");
            sb.append("--- Daftar Minuman ---\n");

            for (int i = 0; i < items.size(); i++) {
                CartItem item = items.get(i);
                sb.append(i + 1).append(". ")
                  .append(item.getProductName()).append(" (").append(item.getSizeLabel()).append(")\n");
                sb.append("   Topping : ").append(item.getToppingsDescription()).append("\n");
                sb.append("   Harga   : Rp ")
                  .append(String.format("%,d", item.getTotalPrice()).replace(',', '.')).append("\n");
                grandTotal += item.getTotalPrice();
            }

            sb.append("----------------------\n");
            sb.append("Total: Rp ").append(String.format("%,d", grandTotal).replace(',', '.'));

            summaryText = sb.toString();

            // Simpan riwayat pesanan ke lokal
            String orderId = "ORD-" + System.currentTimeMillis();
            SavedOrder savedOrder = new SavedOrder(orderId, (name != null ? name : "Pelanggan"), summaryText, System.currentTimeMillis());
            OrderHistoryManager.saveOrder(this, savedOrder);
        }

        // Handle back button press via OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isFromHistory) {
                    finish();
                } else {
                    returnToHome();
                }
            }
        });

        ImageView ivQrCode = findViewById(R.id.iv_qr_code);
        try {
            if (summaryText != null && !summaryText.isEmpty()) {
                qrBitmap = QRCodeGenerator.generateQRCode(summaryText, 400, 400);
                ivQrCode.setImageBitmap(qrBitmap);
            }
        } catch (WriterException e) {
            Log.e(TAG, "Failed to generate QR Code", e);
        }

        TextView tvSummary = findViewById(R.id.tv_summary_details);
        tvSummary.setText(summaryText != null ? summaryText : "");

        Button btnSaveQr = findViewById(R.id.btn_save_qr);
        btnSaveQr.setOnClickListener(v -> saveQrToGallery());

        Button btnShare = findViewById(R.id.btn_share_summary);
        btnShare.setOnClickListener(v -> shareTransaction());

        Button btnBackToHome = findViewById(R.id.btn_back_to_home);
        btnBackToHome.setOnClickListener(v -> returnToHome());
    }

    private void saveQrToGallery() {
        if (qrBitmap != null) {
            boolean success = ImageUtils.saveBitmapToGallery(this, qrBitmap, "KopKita_QR");
            if (success) {
                Toast.makeText(this, getString(R.string.msg_qr_saved), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, getString(R.string.msg_qr_save_failed), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void returnToHome() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            if (isFromHistory) {
                getOnBackPressedDispatcher().onBackPressed();
            } else {
                returnToHome();
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void shareTransaction() {
        Log.d(TAG, "Sharing transaction via Implicit Intent");
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, summaryText);
        if (shareIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(Intent.createChooser(shareIntent, getString(R.string.title_chooser_share)));
        }
    }
}
