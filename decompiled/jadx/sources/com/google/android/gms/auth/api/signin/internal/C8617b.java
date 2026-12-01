package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.internal.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8617b {

    /* JADX INFO: renamed from: c */
    public static final Lock f42189c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static C8617b f42190d;

    /* JADX INFO: renamed from: a */
    public final Lock f42191a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f42192b;

    @VisibleForTesting
    public C8617b(Context context) {
        this.f42192b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C8617b m45585a(Context context) {
        C8690k.m45797i(context);
        f42189c.lock();
        try {
            if (f42190d == null) {
                f42190d = new C8617b(context.getApplicationContext());
            }
            return f42190d;
        } finally {
            f42189c.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m45586d(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public GoogleSignInAccount m45587b() {
        String strM45588c;
        String strM45588c2 = m45588c("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM45588c2) && (strM45588c = m45588c(m45586d("googleSignInAccount", strM45588c2))) != null) {
            try {
                return GoogleSignInAccount.zab(strM45588c);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m45588c(String str) {
        this.f42191a.lock();
        try {
            return this.f42192b.getString(str, null);
        } finally {
            this.f42191a.unlock();
        }
    }
}
