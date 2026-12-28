package de.georgsieber.customerdb;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

// Area fixa de doacao da Imperio Digital: campanha unica, botao + QR Code,
// nenhuma funcao travada e sem pop-up insistente (so abre quando a pessoa toca).
public class DonateDialog {
    public static final String DONATE_URL = "https://www.doativa.com/ajude-a-manter-o-orcamento-rapido-gratis-para-autonomos";

    public static Bitmap qrBitmap(String text, int size) {
        try {
            BitMatrix matrix = new QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size);
            Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
            for (int x = 0; x < size; x++)
                for (int y = 0; y < size; y++)
                    bmp.setPixel(x, y, matrix.get(x, y) ? Color.BLACK : Color.WHITE);
            return bmp;
        } catch (Exception e) {
            return null;
        }
    }

    public static void show(Activity activity) {
        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * activity.getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);
        TextView text = new TextView(activity);
        text.setText(activity.getString(R.string.donate_text));
        layout.addView(text);
        ImageView qr = new ImageView(activity);
        qr.setImageBitmap(qrBitmap(DONATE_URL, 640));
        qr.setContentDescription(activity.getString(R.string.donate_title));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                (int) (220 * activity.getResources().getDisplayMetrics().density),
                (int) (220 * activity.getResources().getDisplayMetrics().density));
        lp.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        lp.topMargin = pad;
        qr.setLayoutParams(lp);
        layout.addView(qr);
        new AlertDialog.Builder(activity)
                .setTitle(R.string.donate_title)
                .setView(layout)
                .setPositiveButton(R.string.donate_button, (dialog, which) -> {
                    try {
                        activity.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(DONATE_URL)));
                    } catch (Exception ignored) {}
                })
                .setNegativeButton(R.string.close, null)
                .show();
    }
}
