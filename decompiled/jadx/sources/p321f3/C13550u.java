package p321f3;

import p025b3.InterfaceC1510w;
import p384i3.InterfaceC14464b;
import p384i3.InterfaceC14472j;
import p567q2.C17590w;
import p631t2.C18598a;
import p671v2.InterfaceC19176a0;

/* JADX INFO: renamed from: f3.u */
/* JADX INFO: loaded from: classes.dex */
public final class C13550u extends AbstractC13498a {

    /* JADX INFO: renamed from: h */
    public final InterfaceC13546s f75876h;

    /* JADX INFO: renamed from: i */
    public final long f75877i;

    /* JADX INFO: renamed from: j */
    public C17590w f75878j;

    /* JADX INFO: renamed from: f3.u$b */
    public static final class b implements InterfaceC13505c0.a {

        /* JADX INFO: renamed from: c */
        public final long f75879c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13546s f75880d;

        public b(long j10, InterfaceC13546s interfaceC13546s) {
            this.f75879c = j10;
            this.f75880d = interfaceC13546s;
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C13550u mo72290f(C17590w c17590w) {
            return new C13550u(c17590w, this.f75879c, this.f75880d);
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: e */
        public InterfaceC13505c0.a mo72289e(InterfaceC14472j interfaceC14472j) {
            return this;
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: g */
        public InterfaceC13505c0.a mo72291g(InterfaceC1510w interfaceC1510w) {
            return this;
        }
    }

    public C13550u(C17590w c17590w, long j10, InterfaceC13546s interfaceC13546s) {
        this.f75878j = c17590w;
        this.f75877i = j10;
        this.f75876h = interfaceC13546s;
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: a */
    public synchronized C17590w mo72280a() {
        return this.f75878j;
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() {
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        ((C13548t) interfaceC13502b0).m72457q();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: k */
    public InterfaceC13502b0 mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        C17590w c17590wMo72280a = mo72280a();
        C18598a.m90016e(c17590wMo72280a.f89736b);
        C18598a.m90017f(c17590wMo72280a.f89736b.f89832b, "Externally loaded mediaItems require a MIME type.");
        C17590w.h hVar = c17590wMo72280a.f89736b;
        return new C13548t(hVar.f89831a, hVar.f89832b, this.f75876h);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: o */
    public synchronized void mo72286o(C17590w c17590w) {
        this.f75878j = c17590w;
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: y */
    public void mo72249y(InterfaceC19176a0 interfaceC19176a0) {
        m72250z(new C13506c1(this.f75877i, true, false, false, null, mo72280a()));
    }
}
