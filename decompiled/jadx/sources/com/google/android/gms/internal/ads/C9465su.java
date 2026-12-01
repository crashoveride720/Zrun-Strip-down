package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.su */
/* JADX INFO: loaded from: classes4.dex */
public final class C9465su extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final StackTraceElement[] f56599h;

    public C9465su(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, StackTraceElement[] stackTraceElementArr) {
        super(c9203lt, "GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", c9497to, i10, 45);
        this.f56599h = stackTraceElementArr;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        StackTraceElement[] stackTraceElementArr = this.f56599h;
        if (stackTraceElementArr != null) {
            C8832bt c8832bt = new C8832bt((String) this.f44744e.invoke(null, stackTraceElementArr));
            C9497to c9497to = this.f44743d;
            synchronized (c9497to) {
                try {
                    c9497to.m56220C(c8832bt.f44682b.longValue());
                    if (c8832bt.f44683c.booleanValue()) {
                        c9497to.m56235K(c8832bt.f44684d.booleanValue() ? EnumC9015gq.ENUM_FALSE : EnumC9015gq.ENUM_TRUE);
                    } else {
                        c9497to.m56235K(EnumC9015gq.ENUM_FAILURE);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
