package com.saifinuha.kopkita;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class ImageUtils {

    private static final String TAG = "ImageUtils";

    public static boolean saveBitmapToGallery(Context context, Bitmap bitmap, String title) {
        if (bitmap == null) return false;
        String filename = title + "_" + System.currentTimeMillis() + ".png";
        OutputStream fos = null;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentResolver resolver = context.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put(MediaStore.MediaColumns.DISPLAY_NAME, filename);
                contentValues.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
                contentValues.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/KopKita");

                Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (imageUri != null) {
                    fos = resolver.openOutputStream(imageUri);
                }
            } else {
                File picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                File kopKitaDir = new File(picturesDir, "KopKita");
                if (!kopKitaDir.exists()) {
                    kopKitaDir.mkdirs();
                }
                File imageFile = new File(kopKitaDir, filename);
                fos = new FileOutputStream(imageFile);
            }

            if (fos != null) {
                boolean saved = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                fos.close();
                return saved;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error saving bitmap to gallery", e);
        }
        return false;
    }
}
