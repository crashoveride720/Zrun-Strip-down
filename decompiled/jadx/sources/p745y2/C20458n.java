package p745y2;

import p567q2.C17559f0;
import p631t2.C18598a;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: y2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C20458n implements InterfaceC20527z2 {

    /* JADX INFO: renamed from: a */
    public final C20403d4 f100791a;

    /* JADX INFO: renamed from: b */
    public final a f100792b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20513w3 f100793c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20527z2 f100794d;

    /* JADX INFO: renamed from: e */
    public boolean f100795e = true;

    /* JADX INFO: renamed from: f */
    public boolean f100796f;

    /* JADX INFO: renamed from: y2.n$a */
    public interface a {
        /* JADX INFO: renamed from: s */
        void mo96513s(C17559f0 c17559f0);
    }

    public C20458n(a aVar, InterfaceC18614i interfaceC18614i) {
        this.f100792b = aVar;
        this.f100791a = new C20403d4(interfaceC18614i);
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: B */
    public void mo620B(C17559f0 c17559f0) {
        InterfaceC20527z2 interfaceC20527z2 = this.f100794d;
        if (interfaceC20527z2 != null) {
            interfaceC20527z2.mo620B(c17559f0);
            c17559f0 = this.f100794d.mo634e();
        }
        this.f100791a.mo620B(c17559f0);
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: G */
    public boolean mo622G() {
        return this.f100795e ? this.f100791a.mo622G() : ((InterfaceC20527z2) C18598a.m90016e(this.f100794d)).mo622G();
    }

    /* JADX INFO: renamed from: a */
    public void m96505a(InterfaceC20513w3 interfaceC20513w3) {
        if (interfaceC20513w3 == this.f100793c) {
            this.f100794d = null;
            this.f100793c = null;
            this.f100795e = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96506b(InterfaceC20513w3 interfaceC20513w3) throws C20471p0 {
        InterfaceC20527z2 interfaceC20527z2;
        InterfaceC20527z2 interfaceC20527z2Mo658z = interfaceC20513w3.mo658z();
        if (interfaceC20527z2Mo658z == null || interfaceC20527z2Mo658z == (interfaceC20527z2 = this.f100794d)) {
            return;
        }
        if (interfaceC20527z2 != null) {
            throw C20471p0.m96542f(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f100794d = interfaceC20527z2Mo658z;
        this.f100793c = interfaceC20513w3;
        interfaceC20527z2Mo658z.mo620B(this.f100791a.mo634e());
    }

    /* JADX INFO: renamed from: c */
    public void m96507c(long j10) {
        this.f100791a.m96386a(j10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m96508d(boolean z10) {
        InterfaceC20513w3 interfaceC20513w3 = this.f100793c;
        if (interfaceC20513w3 == null || interfaceC20513w3.mo629a()) {
            return true;
        }
        if (z10 && this.f100793c.getState() != 2) {
            return true;
        }
        if (this.f100793c.mo631c()) {
            return false;
        }
        return z10 || this.f100793c.mo96436i();
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: e */
    public C17559f0 mo634e() {
        InterfaceC20527z2 interfaceC20527z2 = this.f100794d;
        return interfaceC20527z2 != null ? interfaceC20527z2.mo634e() : this.f100791a.mo634e();
    }

    /* JADX INFO: renamed from: f */
    public void m96509f() {
        this.f100796f = true;
        this.f100791a.m96387b();
    }

    /* JADX INFO: renamed from: g */
    public void m96510g() {
        this.f100796f = false;
        this.f100791a.m96388c();
    }

    /* JADX INFO: renamed from: h */
    public long m96511h(boolean z10) {
        m96512i(z10);
        return mo649u();
    }

    /* JADX INFO: renamed from: i */
    public final void m96512i(boolean z10) {
        if (m96508d(z10)) {
            this.f100795e = true;
            if (this.f100796f) {
                this.f100791a.m96387b();
                return;
            }
            return;
        }
        InterfaceC20527z2 interfaceC20527z2 = (InterfaceC20527z2) C18598a.m90016e(this.f100794d);
        long jMo649u = interfaceC20527z2.mo649u();
        if (this.f100795e) {
            if (jMo649u < this.f100791a.mo649u()) {
                this.f100791a.m96388c();
                return;
            } else {
                this.f100795e = false;
                if (this.f100796f) {
                    this.f100791a.m96387b();
                }
            }
        }
        this.f100791a.m96386a(jMo649u);
        C17559f0 c17559f0Mo634e = interfaceC20527z2.mo634e();
        if (c17559f0Mo634e.equals(this.f100791a.mo634e())) {
            return;
        }
        this.f100791a.mo620B(c17559f0Mo634e);
        this.f100792b.mo96513s(c17559f0Mo634e);
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: u */
    public long mo649u() {
        return this.f100795e ? this.f100791a.mo649u() : ((InterfaceC20527z2) C18598a.m90016e(this.f100794d)).mo649u();
    }
}
