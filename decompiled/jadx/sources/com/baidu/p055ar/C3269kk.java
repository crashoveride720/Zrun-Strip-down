package com.baidu.p055ar;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.ar.kk */
/* JADX INFO: loaded from: classes.dex */
public final class C3269kk {
    protected static UUID uuid;

    public C3269kk(Context context) {
        if (uuid == null) {
            synchronized (C3269kk.class) {
                try {
                    if (uuid == null) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("bd_plugin_ar_device_id.xml", 0);
                        String string = sharedPreferences.getString("device_id", null);
                        if (string != null) {
                            uuid = UUID.fromString(string);
                        } else {
                            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                            try {
                                if (!"9774d56d682e549c".equals(string2) && !TextUtils.isEmpty(string2)) {
                                    uuid = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                                }
                                if (uuid != null) {
                                    sharedPreferences.edit().putString("device_id", uuid.toString()).apply();
                                }
                            } catch (UnsupportedEncodingException e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: hg */
    public UUID m14471hg() {
        return uuid;
    }
}
