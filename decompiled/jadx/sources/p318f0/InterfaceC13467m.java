package p318f0;

import p022b0.InterfaceC1378i2;
import p022b0.InterfaceC1420t0;

/* JADX INFO: renamed from: f0.m */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13467m<T> extends InterfaceC1378i2 {

    /* JADX INFO: renamed from: F */
    public static final InterfaceC1420t0.a<String> f75433F = InterfaceC1420t0.a.m7581a("camerax.core.target.name", String.class);

    /* JADX INFO: renamed from: G */
    public static final InterfaceC1420t0.a<Class<?>> f75434G = InterfaceC1420t0.a.m7581a("camerax.core.target.class", Class.class);

    /* JADX INFO: renamed from: P */
    default String m72094P() {
        return (String) mo7351f(f75433F);
    }

    /* JADX INFO: renamed from: t */
    default String m72095t(String str) {
        return (String) mo7353h(f75433F, str);
    }
}
