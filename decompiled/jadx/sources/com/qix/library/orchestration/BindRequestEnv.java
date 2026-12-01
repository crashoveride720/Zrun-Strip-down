package com.qix.library.orchestration;

import android.content.Context;
import android.text.format.DateFormat;
import com.qix.library.utils.DeviceIdFactory;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public interface BindRequestEnv {
    static BindRequestEnv android(Context context) {
        final Context applicationContext = context.getApplicationContext();
        return new BindRequestEnv() { // from class: com.qix.library.orchestration.BindRequestEnv.2
            @Override // com.qix.library.orchestration.BindRequestEnv
            public long deviceId() {
                return DeviceIdFactory.current();
            }

            @Override // com.qix.library.orchestration.BindRequestEnv
            public int hourSystem() {
                return !DateFormat.is24HourFormat(applicationContext) ? 1 : 0;
            }

            @Override // com.qix.library.orchestration.BindRequestEnv
            public int languageCode() {
                return !"zh".equals(Locale.getDefault().getLanguage()) ? 1 : 0;
            }
        };
    }

    static BindRequestEnv systemDefault() {
        return new BindRequestEnv() { // from class: com.qix.library.orchestration.BindRequestEnv.1
            @Override // com.qix.library.orchestration.BindRequestEnv
            public long deviceId() {
                return DeviceIdFactory.current();
            }

            @Override // com.qix.library.orchestration.BindRequestEnv
            public int hourSystem() {
                return 0;
            }

            @Override // com.qix.library.orchestration.BindRequestEnv
            public int languageCode() {
                return !"zh".equals(Locale.getDefault().getLanguage()) ? 1 : 0;
            }
        };
    }

    long deviceId();

    int hourSystem();

    int languageCode();
}
