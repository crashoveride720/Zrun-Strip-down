package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C7744e {

    /* JADX INFO: renamed from: a */
    protected static UUID f37521a;

    public C7744e(Context context) {
        try {
            if (f37521a != null || context == null) {
                return;
            }
            synchronized (C7744e.class) {
                try {
                    if (f37521a == null) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("bd_plugin_ar_device_id.xml", 0);
                        String string = sharedPreferences.getString("device_id", null);
                        if (string != null) {
                            f37521a = UUID.fromString(string);
                        } else {
                            f37521a = UUID.randomUUID();
                            sharedPreferences.edit().putString("device_id", f37521a.toString()).commit();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            C7740a.m41416a("DeviceUuidFactory exception: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public UUID m41421a() {
        return f37521a;
    }
}
