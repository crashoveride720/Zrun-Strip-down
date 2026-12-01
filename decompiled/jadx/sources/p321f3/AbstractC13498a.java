package p321f3;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p025b3.InterfaceC1507t;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p671v2.InterfaceC19176a0;
import p771z2.C20942a4;

/* JADX INFO: renamed from: f3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13498a implements InterfaceC13505c0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList<InterfaceC13505c0.c> f75556a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b */
    public final HashSet<InterfaceC13505c0.c> f75557b = new HashSet<>(1);

    /* JADX INFO: renamed from: c */
    public final InterfaceC13526j0.a f75558c = new InterfaceC13526j0.a();

    /* JADX INFO: renamed from: d */
    public final InterfaceC1507t.a f75559d = new InterfaceC1507t.a();

    /* JADX INFO: renamed from: e */
    public Looper f75560e;

    /* JADX INFO: renamed from: f */
    public AbstractC17569k0 f75561f;

    /* JADX INFO: renamed from: g */
    public C20942a4 f75562g;

    /* JADX INFO: renamed from: A */
    public abstract void mo72232A();

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: e */
    public final void mo72233e(InterfaceC1507t interfaceC1507t) {
        this.f75559d.m7970n(interfaceC1507t);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: g */
    public final void mo72234g(Handler handler, InterfaceC13526j0 interfaceC13526j0) {
        C18598a.m90016e(handler);
        C18598a.m90016e(interfaceC13526j0);
        this.f75558c.m72381g(handler, interfaceC13526j0);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: i */
    public final void mo72235i(InterfaceC13526j0 interfaceC13526j0) {
        this.f75558c.m72393s(interfaceC13526j0);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: j */
    public final void mo72236j(InterfaceC13505c0.c cVar) {
        C18598a.m90016e(this.f75560e);
        boolean zIsEmpty = this.f75557b.isEmpty();
        this.f75557b.add(cVar);
        if (zIsEmpty) {
            mo72246v();
        }
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: l */
    public final void mo72237l(InterfaceC13505c0.c cVar, InterfaceC19176a0 interfaceC19176a0, C20942a4 c20942a4) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f75560e;
        C18598a.m90012a(looper == null || looper == looperMyLooper);
        this.f75562g = c20942a4;
        AbstractC17569k0 abstractC17569k0 = this.f75561f;
        this.f75556a.add(cVar);
        if (this.f75560e == null) {
            this.f75560e = looperMyLooper;
            this.f75557b.add(cVar);
            mo72249y(interfaceC19176a0);
        } else if (abstractC17569k0 != null) {
            mo72236j(cVar);
            cVar.mo72296a(this, abstractC17569k0);
        }
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: m */
    public final void mo72238m(InterfaceC13505c0.c cVar) {
        boolean zIsEmpty = this.f75557b.isEmpty();
        this.f75557b.remove(cVar);
        if (zIsEmpty || !this.f75557b.isEmpty()) {
            return;
        }
        mo72245u();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: n */
    public final void mo72239n(Handler handler, InterfaceC1507t interfaceC1507t) {
        C18598a.m90016e(handler);
        C18598a.m90016e(interfaceC1507t);
        this.f75559d.m7963g(handler, interfaceC1507t);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: p */
    public final void mo72240p(InterfaceC13505c0.c cVar) {
        this.f75556a.remove(cVar);
        if (!this.f75556a.isEmpty()) {
            mo72238m(cVar);
            return;
        }
        this.f75560e = null;
        this.f75561f = null;
        this.f75562g = null;
        this.f75557b.clear();
        mo72232A();
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC1507t.a m72241q(int i10, InterfaceC13505c0.b bVar) {
        return this.f75559d.m7971o(i10, bVar);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC1507t.a m72242r(InterfaceC13505c0.b bVar) {
        return this.f75559d.m7971o(0, bVar);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC13526j0.a m72243s(int i10, InterfaceC13505c0.b bVar) {
        return this.f75558c.m72394t(i10, bVar);
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC13526j0.a m72244t(InterfaceC13505c0.b bVar) {
        return this.f75558c.m72394t(0, bVar);
    }

    /* JADX INFO: renamed from: u */
    public void mo72245u() {
    }

    /* JADX INFO: renamed from: v */
    public void mo72246v() {
    }

    /* JADX INFO: renamed from: w */
    public final C20942a4 m72247w() {
        return (C20942a4) C18598a.m90020i(this.f75562g);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m72248x() {
        return !this.f75557b.isEmpty();
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo72249y(InterfaceC19176a0 interfaceC19176a0);

    /* JADX INFO: renamed from: z */
    public final void m72250z(AbstractC17569k0 abstractC17569k0) {
        this.f75561f = abstractC17569k0;
        Iterator<InterfaceC13505c0.c> it = this.f75556a.iterator();
        while (it.hasNext()) {
            it.next().mo72296a(this, abstractC17569k0);
        }
    }
}
