package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3119f0;
import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9590w5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9552v5 f58910a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f58911b = new AtomicBoolean(false);

    public C9590w5(InterfaceC9552v5 interfaceC9552v5) {
        this.f58910a = interfaceC9552v5;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8809b6 m57247a(Object... objArr) {
        Constructor constructorMo55987k;
        AtomicBoolean atomicBoolean = this.f58911b;
        synchronized (atomicBoolean) {
            try {
                if (!atomicBoolean.get()) {
                    try {
                        constructorMo55987k = this.f58910a.mo55987k();
                    } catch (ClassNotFoundException unused) {
                        this.f58911b.set(true);
                        constructorMo55987k = null;
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating extension", e10);
                    }
                }
                constructorMo55987k = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (constructorMo55987k == null) {
            return null;
        }
        try {
            return (InterfaceC8809b6) constructorMo55987k.newInstance(objArr);
        } catch (Exception e11) {
            C3119f0.m13693a("Unexpected error creating extractor", e11);
            return null;
        }
    }
}
