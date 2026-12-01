package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.iu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9092iu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public static volatile Long f50060h;

    /* JADX INFO: renamed from: i */
    public static final Object f50061i = new Object();

    public C9092iu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        super(c9203lt, "/JTivgRoct9ikgssPIiQVzCI0kNPYiayO78jO5/dem1ZrF7Yt5UwETss7pIj1ois", "vigwgBhnlQhzvrsrA0nJteS1TlzLnPhKS3FDHvdvPUw=", c9497to, i10, 22);
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        if (f50060h == null) {
            synchronized (f50061i) {
                try {
                    if (f50060h == null) {
                        f50060h = (Long) this.f44744e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56279z0(f50060h.longValue());
        }
    }
}
