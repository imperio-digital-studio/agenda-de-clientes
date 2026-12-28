package de.georgsieber.customerdb;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

// Lembrete no WhatsApp: abre a conversa com o cliente com texto pronto.
// Numero brasileiro sem codigo do pais ganha o 55 na frente.
public class WhatsAppHelper {
    public static void open(Context context, String phone, String text) {
        if (phone == null) return;
        String digits = phone.replaceAll("[^\\d]", "");
        if (digits.startsWith("0")) digits = digits.substring(1);
        if (digits.length() == 10 || digits.length() == 11) digits = "55" + digits;
        if (digits.isEmpty()) return;
        String url = "https://wa.me/" + digits + "?text=" + Uri.encode(text == null ? "" : text);
        try {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception ignored) {}
    }
}
