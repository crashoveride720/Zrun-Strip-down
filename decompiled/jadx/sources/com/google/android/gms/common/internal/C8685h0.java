package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import p641te.C18881c;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8685h0 {

    /* JADX INFO: renamed from: a */
    public static final Object f42327a = new Object();

    /* JADX INFO: renamed from: b */
    public static boolean f42328b;

    /* JADX INFO: renamed from: c */
    public static String f42329c;

    /* JADX INFO: renamed from: d */
    public static int f42330d;

    /* JADX INFO: renamed from: a */
    public static int m45783a(Context context) {
        m45784b(context);
        return f42330d;
    }

    /* JADX INFO: renamed from: b */
    public static void m45784b(Context context) {
        synchronized (f42327a) {
            try {
                if (f42328b) {
                    return;
                }
                f42328b = true;
                try {
                    Bundle bundle = C18881c.m91789a(context).m91784c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f42329c = bundle.getString("com.google.app.id");
                    f42330d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
