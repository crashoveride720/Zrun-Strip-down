package cc;

import p754yb.C20605x;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: cc.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C2165d implements InterfaceC20591j {

    /* JADX INFO: renamed from: a */
    public final long f9835a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20591j f9836b;

    /* JADX INFO: renamed from: cc.d$a */
    public class a implements InterfaceC20604w {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20604w f9837a;

        public a(InterfaceC20604w interfaceC20604w) {
            this.f9837a = interfaceC20604w;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: b */
        public InterfaceC20604w.a mo9217b(long j10) {
            InterfaceC20604w.a aVarMo9217b = this.f9837a.mo9217b(j10);
            C20605x c20605x = aVarMo9217b.f101370a;
            C20605x c20605x2 = new C20605x(c20605x.f101375a, c20605x.f101376b + C2165d.this.f9835a);
            C20605x c20605x3 = aVarMo9217b.f101371b;
            return new InterfaceC20604w.a(c20605x2, new C20605x(c20605x3.f101375a, c20605x3.f101376b + C2165d.this.f9835a));
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: d */
        public boolean mo9218d() {
            return this.f9837a.mo9218d();
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: f */
        public long mo9219f() {
            return this.f9837a.mo9219f();
        }
    }

    public C2165d(long j10, InterfaceC20591j interfaceC20591j) {
        this.f9835a = j10;
        this.f9836b = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: j */
    public void mo9214j() {
        this.f9836b.mo9214j();
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: l */
    public InterfaceC20606y mo9215l(int i10, int i11) {
        return this.f9836b.mo9215l(i10, i11);
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: u */
    public void mo9216u(InterfaceC20604w interfaceC20604w) {
        this.f9836b.mo9216u(new a(interfaceC20604w));
    }
}
