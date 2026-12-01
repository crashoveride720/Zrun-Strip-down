package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import p382i1.C14455u;
import p641te.C18881c;
import se.C18470i;

/* JADX INFO: renamed from: com.google.android.gms.common.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8648d {

    /* JADX INFO: renamed from: a */
    public static final int f42250a = C8660h.f42257a;

    /* JADX INFO: renamed from: b */
    public static final C8648d f42251b = new C8648d();

    /* JADX INFO: renamed from: f */
    public static C8648d m45663f() {
        return f42251b;
    }

    /* JADX INFO: renamed from: a */
    public int m45664a(Context context) {
        return C8660h.m45671a(context);
    }

    /* JADX INFO: renamed from: b */
    public Intent mo45645b(Context context, int i10, String str) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && C18470i.m89642f(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder("gcore_");
        sb2.append(f42250a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(C18881c.m91789a(context).m91787f(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX INFO: renamed from: c */
    public PendingIntent mo45646c(Context context, int i10, int i11) {
        return m45665d(context, i10, i11, null);
    }

    /* JADX INFO: renamed from: d */
    public PendingIntent m45665d(Context context, int i10, int i11, String str) {
        Intent intentMo45645b = mo45645b(context, i10, str);
        if (intentMo45645b == null) {
            return null;
        }
        return C14455u.m75550b(context, i11, intentMo45645b, 134217728, false);
    }

    /* JADX INFO: renamed from: e */
    public String mo45647e(int i10) {
        return C8660h.m45672b(i10);
    }

    /* JADX INFO: renamed from: g */
    public int mo45648g(Context context) {
        return mo45649h(context, f42250a);
    }

    /* JADX INFO: renamed from: h */
    public int mo45649h(Context context, int i10) {
        int iM45675e = C8660h.m45675e(context, i10);
        if (C8660h.m45676f(context, iM45675e)) {
            return 18;
        }
        return iM45675e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m45666i(Context context, String str) {
        return C8660h.m45679i(context, str);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo45650j(int i10) {
        return C8660h.m45678h(i10);
    }
}
