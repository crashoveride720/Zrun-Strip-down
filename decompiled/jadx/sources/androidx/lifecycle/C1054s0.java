package androidx.lifecycle;

import bo.InterfaceC2014e;
import java.io.Closeable;
import no.InterfaceC16571p;
import p512oa.C16732b;
import p739xn.C20221e0;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.lifecycle.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1054s0 {
    /* JADX INFO: renamed from: a */
    public static final C16732b m5351a(AbstractC1062w0 abstractC1062w0, AbstractC20858j0 abstractC20858j0, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        abstractC1062w0.getClass();
        abstractC20858j0.getClass();
        interfaceC16571p.getClass();
        C16732b c16732bM83792c0 = new C16732b(null, null, abstractC20858j0, 3, null).m83792c0(interfaceC16571p);
        abstractC1062w0.addCloseable((Closeable) c16732bM83792c0);
        return c16732bM83792c0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C16732b m5352b(AbstractC1062w0 abstractC1062w0, AbstractC20858j0 abstractC20858j0, InterfaceC16571p interfaceC16571p, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            abstractC20858j0 = C20834e1.m97805c();
        }
        return m5351a(abstractC1062w0, abstractC20858j0, interfaceC16571p);
    }
}
