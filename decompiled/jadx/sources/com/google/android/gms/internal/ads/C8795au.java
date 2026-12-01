package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.au */
/* JADX INFO: loaded from: classes4.dex */
public final class C8795au extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: i */
    public static final C8870cv f43023i = new C8870cv();

    /* JADX INFO: renamed from: h */
    public final Context f43024h;

    public C8795au(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, Context context) {
        super(c9203lt, "1bSMI9gtrb/6DFih4hkOd9khQZ24/v9AA5GSj7Q51UAxl5p5xEQJQqApre3l/qe1", "sKQcJmt2Y5CCra93mMKp8imJbWnEO7kxeAvbY1EsgKo=", c9497to, i10, 29);
        this.f43024h = context;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        this.f44743d.m56221C0("E");
        Context context = this.f43024h;
        AtomicReference atomicReferenceM47954a = f43023i.m47954a(context.getPackageName());
        if (atomicReferenceM47954a.get() == null) {
            synchronized (atomicReferenceM47954a) {
                try {
                    if (atomicReferenceM47954a.get() == null) {
                        atomicReferenceM47954a.set((String) this.f44744e.invoke(null, context));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String str = (String) atomicReferenceM47954a.get();
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            c9497to.m56221C0(C9536uq.m56671a(str.getBytes(), true));
        }
    }
}
