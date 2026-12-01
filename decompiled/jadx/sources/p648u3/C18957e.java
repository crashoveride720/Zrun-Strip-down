package p648u3;

import p472m3.C15860a0;
import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;

/* JADX INFO: renamed from: u3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18957e implements InterfaceC15893r {

    /* JADX INFO: renamed from: a */
    public final long f96357a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15893r f96358b;

    /* JADX INFO: renamed from: u3.e$a */
    public class a extends C15860a0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15878j0 f96359b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC15878j0 interfaceC15878j0, InterfaceC15878j0 interfaceC15878j1) {
            super(interfaceC15878j0);
            this.f96359b = interfaceC15878j1;
        }

        @Override // p472m3.C15860a0, p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0.a mo72628b(long j10) {
            InterfaceC15878j0.a aVarMo72628b = this.f96359b.mo72628b(j10);
            C15880k0 c15880k0 = aVarMo72628b.f84263a;
            C15880k0 c15880k1 = new C15880k0(c15880k0.f84268a, c15880k0.f84269b + C18957e.this.f96357a);
            C15880k0 c15880k2 = aVarMo72628b.f84264b;
            return new InterfaceC15878j0.a(c15880k1, new C15880k0(c15880k2.f84268a, c15880k2.f84269b + C18957e.this.f96357a));
        }
    }

    public C18957e(long j10, InterfaceC15893r interfaceC15893r) {
        this.f96357a = j10;
        this.f96358b = interfaceC15893r;
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: j */
    public void mo72500j() {
        this.f96358b.mo72500j();
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: l */
    public InterfaceC15888o0 mo72503l(int i10, int i11) {
        return this.f96358b.mo72503l(i10, i11);
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: u */
    public void mo72505u(InterfaceC15878j0 interfaceC15878j0) {
        this.f96358b.mo72505u(new a(interfaceC15878j0, interfaceC15878j0));
    }
}
