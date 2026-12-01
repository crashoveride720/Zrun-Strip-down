package com.baidu.p051a.p052a.p053a.p054a;

import android.content.Context;
import com.baidu.p057b.C3542c;
import com.baidu.p057b.C3576f;
import com.baidu.p057b.C3580g;
import com.baidu.p057b.C3581h;
import com.baidu.p057b.p066e.C3575a;

/* JADX INFO: renamed from: com.baidu.a.a.a.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2885a {

    /* JADX INFO: renamed from: a */
    private static volatile C2885a f13594a;

    /* JADX INFO: renamed from: b */
    private final Context f13595b;

    /* JADX INFO: renamed from: c */
    private C3581h f13596c;

    /* JADX INFO: renamed from: d */
    private C3580g f13597d;

    /* JADX INFO: renamed from: e */
    private C3542c f13598e;

    /* JADX INFO: renamed from: f */
    private C3581h.a f13599f;

    /* JADX INFO: renamed from: g */
    private C3581h.a f13600g;

    /* JADX INFO: renamed from: h */
    private long f13601h;

    private C2885a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f13595b = applicationContext;
        this.f13598e = new C3542c();
        this.f13596c = new C3581h(applicationContext, new C3575a(applicationContext), this.f13598e);
        this.f13597d = new C3580g(applicationContext, this.f13598e);
    }

    /* JADX INFO: renamed from: a */
    private C3581h.a m12622a() {
        C3581h.a aVar = this.f13600g;
        if (aVar != null) {
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f13601h) > 3600000) {
            this.f13600g = m12626b();
            this.f13601h = jCurrentTimeMillis;
        }
        C3581h.a aVar2 = this.f13600g;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f13599f == null) {
            this.f13600g = m12629d(null);
        }
        return this.f13600g;
    }

    /* JADX INFO: renamed from: b */
    public static C2885a m12625b(Context context) {
        C2885a c2885a;
        synchronized (C3576f.class) {
            try {
                if (f13594a == null) {
                    f13594a = new C2885a(context);
                }
                c2885a = f13594a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2885a;
    }

    /* JADX INFO: renamed from: c */
    private C3581h.a m12628c(String str) {
        C3576f c3576fM15495a = this.f13597d.m15495a(str);
        if (c3576fM15495a != null) {
            return this.f13596c.m15503a(c3576fM15495a);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private C3581h.a m12629d(String str) {
        return this.f13596c.m15504c(str);
    }

    /* JADX INFO: renamed from: b */
    private C3581h.a m12626b() {
        return m12627b((String) null);
    }

    /* JADX INFO: renamed from: b */
    private C3581h.a m12627b(String str) {
        C3581h.a aVarM15502a = this.f13596c.m15502a();
        return aVarM15502a == null ? m12628c(str) : aVarM15502a;
    }

    /* JADX INFO: renamed from: a */
    public static String m12623a(Context context) {
        String strM15513b;
        synchronized (C2885a.class) {
            strM15513b = m12625b(context).m12622a().m15513b();
        }
        return strM15513b;
    }

    /* JADX INFO: renamed from: a */
    public static void m12624a(String str) {
        C3581h.m15500b(str);
    }
}
