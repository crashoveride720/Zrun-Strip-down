package p001a0;

import java.util.List;
import p022b0.C1412r0;

/* JADX INFO: renamed from: a0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0032l {

    /* JADX INFO: renamed from: a */
    public final List<C1412r0> f55a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0053v0 f56b;

    public C0032l(List<C1412r0> list, InterfaceC0053v0 interfaceC0053v0) {
        this.f55a = list;
        this.f56b = interfaceC0053v0;
    }

    /* JADX INFO: renamed from: a */
    public List<C1412r0> m99a() {
        return this.f55a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m100b() {
        return this.f56b.isAborted();
    }
}
