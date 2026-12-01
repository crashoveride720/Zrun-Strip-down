package p029b7;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1022d;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import co.C2524c;
import p348g7.C13895r;
import p739xn.C20221e0;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: b7.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1532m implements InterfaceC1537r, InterfaceC1022d {

    /* JADX INFO: renamed from: a */
    public final AbstractC1035j f7113a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20820b2 f7114b;

    public C1532m(AbstractC1035j abstractC1035j, InterfaceC20820b2 interfaceC20820b2) {
        this.f7113a = abstractC1035j;
        this.f7114b = interfaceC20820b2;
    }

    @Override // p029b7.InterfaceC1537r
    /* JADX INFO: renamed from: d */
    public void mo8116d() {
        this.f7113a.mo5296d(this);
    }

    @Override // p029b7.InterfaceC1537r
    /* JADX INFO: renamed from: e */
    public Object mo8117e(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        Object objM73679a = C13895r.m73679a(this.f7113a, interfaceC2014e);
        return objM73679a == C2524c.m10689f() ? objM73679a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public void m8118f() {
        InterfaceC20820b2.a.m97774a(this.f7114b, null, 1, null);
    }

    @Override // androidx.lifecycle.InterfaceC1022d
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        m8118f();
    }

    @Override // p029b7.InterfaceC1537r
    public void start() {
        this.f7113a.mo5293a(this);
    }
}
