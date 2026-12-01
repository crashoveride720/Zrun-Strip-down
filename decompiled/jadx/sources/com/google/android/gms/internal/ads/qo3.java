package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class qo3 {

    /* JADX INFO: renamed from: c */
    public static qo3 f55084c;

    /* JADX INFO: renamed from: a */
    public final String f55085a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f55086b;

    public qo3(Context context) {
        this.f55085a = context.getPackageName();
        this.f55086b = context.getSharedPreferences("paid_storage_sp", 0);
    }

    /* JADX INFO: renamed from: a */
    public static qo3 m54760a(Context context) {
        if (f55084c == null) {
            f55084c = new qo3(context);
        }
        return f55084c;
    }

    /* JADX INFO: renamed from: b */
    public final void m54761b(String str, Object obj) throws IOException {
        boolean zCommit;
        if (obj instanceof String) {
            zCommit = this.f55086b.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = this.f55086b.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else {
            if (!(obj instanceof Boolean)) {
                if (obj instanceof Integer) {
                    zCommit = this.f55086b.edit().putInt(str, ((Integer) obj).intValue()).commit();
                } else {
                    String strValueOf = String.valueOf(obj.getClass());
                    String str2 = this.f55085a;
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + String.valueOf(str2).length());
                    sb2.append("Unexpected object class ");
                    sb2.append(strValueOf);
                    sb2.append(" for app ");
                    sb2.append(str2);
                    Log.e("GpidLifecycleSPHandler", sb2.toString());
                }
                String str3 = this.f55085a;
                StringBuilder sb3 = new StringBuilder(str.length() + 25 + String.valueOf(str3).length());
                sb3.append("Failed to store ");
                sb3.append(str);
                sb3.append(" for app ");
                sb3.append(str3);
                throw new IOException(sb3.toString());
            }
            zCommit = this.f55086b.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        }
        if (zCommit) {
            return;
        }
        String str4 = this.f55085a;
        StringBuilder sb4 = new StringBuilder(str.length() + 25 + String.valueOf(str4).length());
        sb4.append("Failed to store ");
        sb4.append(str);
        sb4.append(" for app ");
        sb4.append(str4);
        throw new IOException(sb4.toString());
    }

    /* JADX INFO: renamed from: c */
    public final String m54762c(String str, String str2) {
        return this.f55086b.getString(str, null);
    }

    /* JADX INFO: renamed from: d */
    public final long m54763d(String str, long j10) {
        return this.f55086b.getLong(str, -1L);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m54764e(String str, boolean z10) {
        return this.f55086b.getBoolean(str, true);
    }

    /* JADX INFO: renamed from: f */
    public final void m54765f(String str) throws IOException {
        if (this.f55086b.edit().remove(str).commit()) {
            return;
        }
        String str2 = this.f55085a;
        StringBuilder sb2 = new StringBuilder(str.length() + 26 + String.valueOf(str2).length());
        sb2.append("Failed to remove ");
        sb2.append(str);
        sb2.append(" for app ");
        sb2.append(str2);
        throw new IOException(sb2.toString());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m54766g(String str) {
        return this.f55086b.contains(str);
    }
}
