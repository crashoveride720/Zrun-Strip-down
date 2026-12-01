package com.google.android.gms.internal.ads;

import android.content.Context;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public class ro3 {

    /* JADX INFO: renamed from: h */
    public static final String f55720h = new UUID(0, 0).toString();

    /* JADX INFO: renamed from: a */
    public final String f55721a;

    /* JADX INFO: renamed from: b */
    public final String f55722b;

    /* JADX INFO: renamed from: c */
    public final String f55723c;

    /* JADX INFO: renamed from: d */
    public final String f55724d;

    /* JADX INFO: renamed from: e */
    public final String f55725e;

    /* JADX INFO: renamed from: f */
    public final qo3 f55726f;

    /* JADX INFO: renamed from: g */
    public final oo3 f55727g;

    public ro3(Context context, String str, String str2, String str3) {
        this.f55726f = qo3.m54760a(context);
        this.f55727g = oo3.m53964a(context);
        this.f55721a = str;
        this.f55722b = str.concat("_3p");
        this.f55723c = str2;
        this.f55724d = str2.concat("_3p");
        this.f55725e = str3;
    }

    /* JADX INFO: renamed from: a */
    public final no3 m55178a(String str, String str2, long j10, boolean z10) throws IOException {
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(f55720h)) {
                    String strM55182e = m55182e(true);
                    String strM54762c = this.f55726f.m54762c("paid_3p_hash_key", null);
                    if (strM55182e != null && strM54762c != null && !strM55182e.equals(m55185h(str, str2, strM54762c))) {
                        return m55179b(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new no3();
        }
        boolean z11 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            C18248r0.m88772a(this.f55725e.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        long jM55181d = m55181d(z11);
        if (jM55181d != -1) {
            if (jCurrentTimeMillis < jM55181d) {
                this.f55726f.m54761b(z11 ? this.f55724d : this.f55723c, Long.valueOf(jCurrentTimeMillis));
            } else if (jCurrentTimeMillis >= jM55181d + j10) {
                return m55179b(str, str2);
            }
        }
        String strM55182e2 = m55182e(z11);
        return (strM55182e2 != null || z10) ? new no3(strM55182e2, m55181d(z11)) : m55179b(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final no3 m55179b(String str, String str2) throws IOException {
        if (str == null) {
            return m55183f(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.f55726f.m54761b("paid_3p_hash_key", string);
        return m55183f(m55185h(str, str2, string), true);
    }

    /* JADX INFO: renamed from: c */
    public final void m55180c(boolean z10) throws IOException {
        String str = z10 ? this.f55724d : this.f55723c;
        qo3 qo3Var = this.f55726f;
        qo3Var.m54765f(str);
        qo3Var.m54765f(z10 ? this.f55722b : this.f55721a);
    }

    /* JADX INFO: renamed from: d */
    public final long m55181d(boolean z10) {
        return this.f55726f.m54763d(z10 ? this.f55724d : this.f55723c, -1L);
    }

    /* JADX INFO: renamed from: e */
    public final String m55182e(boolean z10) {
        return this.f55726f.m54762c(z10 ? this.f55722b : this.f55721a, null);
    }

    /* JADX INFO: renamed from: f */
    public final no3 m55183f(String str, boolean z10) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            C18248r0.m88772a(this.f55725e.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        qo3 qo3Var = this.f55726f;
        qo3Var.m54761b(z10 ? this.f55724d : this.f55723c, Long.valueOf(jCurrentTimeMillis));
        qo3Var.m54761b(z10 ? this.f55722b : this.f55721a, str);
        return new no3(str, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m55184g(boolean z10) {
        return this.f55726f.m54766g(this.f55721a);
    }

    /* JADX INFO: renamed from: h */
    public final String m55185h(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            StringBuilder sb2 = new StringBuilder(str.length() + str2.length() + str3.length());
            sb2.append(str);
            sb2.append(str2);
            sb2.append(str3);
            return UUID.nameUUIDFromBytes(sb2.toString().getBytes(StandardCharsets.UTF_8)).toString();
        }
        String str4 = this.f55725e;
        String str5 = str2 == null ? "null" : "not null";
        int length = str5.length();
        String str6 = str3 == null ? "null" : "not null";
        StringBuilder sb3 = new StringBuilder(length + UMErrorCode.E_UM_BE_NOT_MAINPROCESS + str6.length());
        sb3.append(str4);
        sb3.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        sb3.append(str5);
        sb3.append(", hashKey is ");
        sb3.append(str6);
        throw new IllegalArgumentException(sb3.toString());
    }
}
