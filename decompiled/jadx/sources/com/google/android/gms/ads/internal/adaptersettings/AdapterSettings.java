package com.google.android.gms.ads.internal.adaptersettings;

import com.google.android.gms.internal.ads.k30;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes3.dex */
class AdapterSettings {
    private static volatile AdapterSettings instance;
    private final k30 adapterSettingsInternal = C19327a0.m93452d();

    private boolean getBoolean(String str, boolean z10) {
        return this.adapterSettingsInternal.m51603f(str, z10);
    }

    private float getFloat(String str, float f10) {
        return this.adapterSettingsInternal.m51602e(str, f10);
    }

    public static AdapterSettings getInstance() {
        if (instance == null) {
            synchronized (AdapterSettings.class) {
                try {
                    if (instance == null) {
                        instance = new AdapterSettings();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private int getInt(String str, int i10) {
        return this.adapterSettingsInternal.m51601d(str, i10);
    }

    private long getLong(String str, long j10) {
        return this.adapterSettingsInternal.m51600c(str, j10);
    }

    private String getString(String str, String str2) {
        return this.adapterSettingsInternal.m51599b(str, str2);
    }
}
