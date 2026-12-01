package p603rc;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p438kd.InterfaceC15313k0;
import p456ld.C15678a;
import p640tb.AbstractC18809l3;
import p655ub.C19027o1;

/* JADX INFO: renamed from: rc.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18048a implements InterfaceC18082r {

    /* JADX INFO: renamed from: a */
    public final ArrayList<InterfaceC18082r.c> f92716a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b */
    public final HashSet<InterfaceC18082r.c> f92717b = new HashSet<>(1);

    /* JADX INFO: renamed from: c */
    public final InterfaceC18089x.a f92718c = new InterfaceC18089x.a();

    /* JADX INFO: renamed from: d */
    public final InterfaceC8539e.a f92719d = new InterfaceC8539e.a();

    /* JADX INFO: renamed from: e */
    public Looper f92720e;

    /* JADX INFO: renamed from: f */
    public AbstractC18809l3 f92721f;

    /* JADX INFO: renamed from: g */
    public C19027o1 f92722g;

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: g */
    public final void mo87982g(InterfaceC18082r.c cVar) {
        this.f92716a.remove(cVar);
        if (!this.f92716a.isEmpty()) {
            mo87983h(cVar);
            return;
        }
        this.f92720e = null;
        this.f92721f = null;
        this.f92722g = null;
        this.f92717b.clear();
        mo88000z();
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: h */
    public final void mo87983h(InterfaceC18082r.c cVar) {
        boolean zIsEmpty = this.f92717b.isEmpty();
        this.f92717b.remove(cVar);
        if (zIsEmpty || !this.f92717b.isEmpty()) {
            return;
        }
        mo87994t();
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: j */
    public final void mo87984j(Handler handler, InterfaceC8539e interfaceC8539e) {
        C15678a.m80393e(handler);
        C15678a.m80393e(interfaceC8539e);
        this.f92719d.m45171g(handler, interfaceC8539e);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: k */
    public final void mo87985k(InterfaceC18082r.c cVar) {
        C15678a.m80393e(this.f92720e);
        boolean zIsEmpty = this.f92717b.isEmpty();
        this.f92717b.add(cVar);
        if (zIsEmpty) {
            mo87995u();
        }
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: l */
    public final void mo87986l(InterfaceC8539e interfaceC8539e) {
        this.f92719d.m45178n(interfaceC8539e);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: m */
    public final void mo87987m(InterfaceC18089x interfaceC18089x) {
        this.f92718c.m88247r(interfaceC18089x);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: n */
    public final void mo87988n(InterfaceC18082r.c cVar, InterfaceC15313k0 interfaceC15313k0, C19027o1 c19027o1) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f92720e;
        C15678a.m80389a(looper == null || looper == looperMyLooper);
        this.f92722g = c19027o1;
        AbstractC18809l3 abstractC18809l3 = this.f92721f;
        this.f92716a.add(cVar);
        if (this.f92720e == null) {
            this.f92720e = looperMyLooper;
            this.f92717b.add(cVar);
            mo87998x(interfaceC15313k0);
        } else if (abstractC18809l3 != null) {
            mo87985k(cVar);
            cVar.mo88080a(this, abstractC18809l3);
        }
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: o */
    public final void mo87989o(Handler handler, InterfaceC18089x interfaceC18089x) {
        C15678a.m80393e(handler);
        C15678a.m80393e(interfaceC18089x);
        this.f92718c.m88235f(handler, interfaceC18089x);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC8539e.a m87990p(int i10, InterfaceC18082r.b bVar) {
        return this.f92719d.m45179o(i10, bVar);
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC8539e.a m87991q(InterfaceC18082r.b bVar) {
        return this.f92719d.m45179o(0, bVar);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC18089x.a m87992r(int i10, InterfaceC18082r.b bVar, long j10) {
        return this.f92718c.m88248s(i10, bVar, j10);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC18089x.a m87993s(InterfaceC18082r.b bVar) {
        return this.f92718c.m88248s(0, bVar, 0L);
    }

    /* JADX INFO: renamed from: t */
    public void mo87994t() {
    }

    /* JADX INFO: renamed from: u */
    public void mo87995u() {
    }

    /* JADX INFO: renamed from: v */
    public final C19027o1 m87996v() {
        return (C19027o1) C15678a.m80396h(this.f92722g);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m87997w() {
        return !this.f92717b.isEmpty();
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo87998x(InterfaceC15313k0 interfaceC15313k0);

    /* JADX INFO: renamed from: y */
    public final void m87999y(AbstractC18809l3 abstractC18809l3) {
        this.f92721f = abstractC18809l3;
        Iterator<InterfaceC18082r.c> it = this.f92716a.iterator();
        while (it.hasNext()) {
            it.next().mo88080a(this, abstractC18809l3);
        }
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo88000z();
}
