package p029b7;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1022d;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.concurrent.CancellationException;
import p277d7.InterfaceC13023d;
import p348g7.C13895r;
import p490n6.InterfaceC16424r;
import p739xn.C20221e0;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: b7.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1542w implements InterfaceC1537r, InterfaceC1022d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16424r f7136a;

    /* JADX INFO: renamed from: b */
    public final C1525f f7137b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13023d<?> f7138c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1035j f7139d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20820b2 f7140e;

    public C1542w(InterfaceC16424r interfaceC16424r, C1525f c1525f, InterfaceC13023d<?> interfaceC13023d, AbstractC1035j abstractC1035j, InterfaceC20820b2 interfaceC20820b2) {
        this.f7136a = interfaceC16424r;
        this.f7137b = c1525f;
        this.f7138c = interfaceC13023d;
        this.f7139d = abstractC1035j;
        this.f7140e = interfaceC20820b2;
    }

    @Override // p029b7.InterfaceC1537r
    /* JADX INFO: renamed from: a */
    public void mo8131a() {
        if (this.f7138c.getView().isAttachedToWindow()) {
            return;
        }
        C1544y.m8141a(this.f7138c.getView()).m8140c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // p029b7.InterfaceC1537r
    /* JADX INFO: renamed from: e */
    public Object mo8117e(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM73679a;
        AbstractC1035j abstractC1035j = this.f7139d;
        return (abstractC1035j == null || (objM73679a = C13895r.m73679a(abstractC1035j, interfaceC2014e)) != C2524c.m10689f()) ? C20221e0.f100007a : objM73679a;
    }

    /* JADX INFO: renamed from: f */
    public void m8136f() {
        AbstractC1035j abstractC1035j;
        InterfaceC20820b2.a.m97774a(this.f7140e, null, 1, null);
        InterfaceC13023d<?> interfaceC13023d = this.f7138c;
        if ((interfaceC13023d instanceof InterfaceC1047p) && (abstractC1035j = this.f7139d) != null) {
            abstractC1035j.mo5296d((InterfaceC1047p) interfaceC13023d);
        }
        AbstractC1035j abstractC1035j2 = this.f7139d;
        if (abstractC1035j2 != null) {
            abstractC1035j2.mo5296d(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8137g() {
        this.f7136a.mo82643d(this.f7137b);
    }

    @Override // androidx.lifecycle.InterfaceC1022d
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        C1544y.m8141a(this.f7138c.getView()).m8138a();
    }

    @Override // p029b7.InterfaceC1537r
    public void start() {
        AbstractC1035j abstractC1035j;
        AbstractC1035j abstractC1035j2 = this.f7139d;
        if (abstractC1035j2 != null) {
            abstractC1035j2.mo5293a(this);
        }
        InterfaceC13023d<?> interfaceC13023d = this.f7138c;
        if ((interfaceC13023d instanceof InterfaceC1047p) && (abstractC1035j = this.f7139d) != null) {
            C13895r.m73680b(abstractC1035j, (InterfaceC1047p) interfaceC13023d);
        }
        C1544y.m8141a(this.f7138c.getView()).m8140c(this);
    }
}
