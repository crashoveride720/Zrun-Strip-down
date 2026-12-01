package p022b0;

import p630t1.C18595i;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.j1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1381j1 extends InterfaceC1378i2 {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1420t0.a<Integer> f6377h = InterfaceC1420t0.a.m7581a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    /* JADX INFO: renamed from: i */
    public static final InterfaceC1420t0.a<C20286d0> f6378i = InterfaceC1420t0.a.m7581a("camerax.core.imageInput.inputDynamicRange", C20286d0.class);

    /* JADX INFO: renamed from: F */
    default C20286d0 m7370F() {
        return (C20286d0) C18595i.m90007g((C20286d0) mo7353h(f6378i, C20286d0.f100102c));
    }

    /* JADX INFO: renamed from: c */
    default int mo7212c() {
        return ((Integer) mo7351f(f6377h)).intValue();
    }
}
