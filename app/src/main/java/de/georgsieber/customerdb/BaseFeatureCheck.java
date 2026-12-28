package de.georgsieber.customerdb;

import android.content.Context;
import android.content.SharedPreferences;

// Agenda de Clientes (Imperio Digital): versao brasileira gratuita do
// CustomerDB-Android, codigo aberto sob GPL-3.0. Todas as funcoes estao
// liberadas, sem compra dentro do app e sem funcao travada.
class BaseFeatureCheck {

    protected Context mContext;
    protected SharedPreferences mSettings;

    BaseFeatureCheck(Context c) {
        mContext = c;
    }

    protected featureCheckReadyListener listener = null;
    public interface featureCheckReadyListener {
        void featureCheckReady(boolean fetchSuccess);
    }
    void setFeatureCheckReadyListener(featureCheckReadyListener listener) {
        this.listener = listener;
    }

    void init() {
        mSettings = mContext.getSharedPreferences(MainActivity.PREFS_NAME, 0);
        unlockedCommercialUsage = true;
        unlockedLargeCompany = true;
        unlockedInputOnlyMode = true;
        unlockedDesignOptions = true;
        unlockedCustomFields = true;
        unlockedFiles = true;
        unlockedCalendar = true;
        activeSync = false;
    }

    boolean isReady = false;
    boolean unlockedCommercialUsage = true;
    boolean unlockedLargeCompany = true;
    boolean unlockedInputOnlyMode = true;
    boolean unlockedDesignOptions = true;
    boolean unlockedCustomFields = true;
    boolean unlockedFiles = true;
    boolean unlockedCalendar = true;
    boolean activeSync = false;

    protected void unlockPurchase(String sku) {
        // nada para desbloquear: tudo ja esta liberado e gratis
    }
}
