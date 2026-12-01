package androidx.room;

import p406j5.C14766j;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: androidx.room.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1196g<T> {
    /* JADX INFO: renamed from: a */
    public abstract void mo6496a(InterfaceC15635d interfaceC15635d, T t10);

    /* JADX INFO: renamed from: b */
    public abstract String mo6497b();

    /* JADX INFO: renamed from: c */
    public final void m6498c(InterfaceC15633b interfaceC15633b, Iterable<? extends T> iterable) throws Exception {
        interfaceC15633b.getClass();
        if (iterable == null) {
            return;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(mo6497b());
        try {
            for (T t10 : iterable) {
                if (t10 != null) {
                    mo6496a(interfaceC15635dMo73562t1, t10);
                    interfaceC15635dMo73562t1.mo73568r1();
                    interfaceC15635dMo73562t1.reset();
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6499d(InterfaceC15633b interfaceC15633b, T t10) throws Exception {
        interfaceC15633b.getClass();
        if (t10 == null) {
            return;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(mo6497b());
        try {
            mo6496a(interfaceC15635dMo73562t1, t10);
            interfaceC15635dMo73562t1.mo73568r1();
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m6500e(InterfaceC15633b interfaceC15633b, T t10) throws Exception {
        interfaceC15633b.getClass();
        if (t10 == null) {
            return -1L;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(mo6497b());
        try {
            mo6496a(interfaceC15635dMo73562t1, t10);
            interfaceC15635dMo73562t1.mo73568r1();
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return C14766j.m76541a(interfaceC15633b);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }
}
