package p351gc;

import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p754yb.C20592k;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: gc.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13936f {

    /* JADX INFO: renamed from: a */
    public int f77299a;

    /* JADX INFO: renamed from: b */
    public int f77300b;

    /* JADX INFO: renamed from: c */
    public long f77301c;

    /* JADX INFO: renamed from: d */
    public long f77302d;

    /* JADX INFO: renamed from: e */
    public long f77303e;

    /* JADX INFO: renamed from: f */
    public long f77304f;

    /* JADX INFO: renamed from: g */
    public int f77305g;

    /* JADX INFO: renamed from: h */
    public int f77306h;

    /* JADX INFO: renamed from: i */
    public int f77307i;

    /* JADX INFO: renamed from: j */
    public final int[] f77308j = new int[255];

    /* JADX INFO: renamed from: k */
    public final C15681b0 f77309k = new C15681b0(255);

    /* JADX INFO: renamed from: a */
    public boolean m73738a(InterfaceC20590i interfaceC20590i, boolean z10) throws IOException {
        m73739b();
        this.f77309k.m80430L(27);
        if (!C20592k.m97109b(interfaceC20590i, this.f77309k.m80439d(), 0, 27, z10) || this.f77309k.m80424F() != 1332176723) {
            return false;
        }
        int iM80422D = this.f77309k.m80422D();
        this.f77299a = iM80422D;
        if (iM80422D != 0) {
            if (z10) {
                return false;
            }
            throw C18798j2.m91186c("unsupported bit stream revision");
        }
        this.f77300b = this.f77309k.m80422D();
        this.f77301c = this.f77309k.m80453r();
        this.f77302d = this.f77309k.m80455t();
        this.f77303e = this.f77309k.m80455t();
        this.f77304f = this.f77309k.m80455t();
        int iM80422D2 = this.f77309k.m80422D();
        this.f77305g = iM80422D2;
        this.f77306h = iM80422D2 + 27;
        this.f77309k.m80430L(iM80422D2);
        if (!C20592k.m97109b(interfaceC20590i, this.f77309k.m80439d(), 0, this.f77305g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f77305g; i10++) {
            this.f77308j[i10] = this.f77309k.m80422D();
            this.f77307i += this.f77308j[i10];
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m73739b() {
        this.f77299a = 0;
        this.f77300b = 0;
        this.f77301c = 0L;
        this.f77302d = 0L;
        this.f77303e = 0L;
        this.f77304f = 0L;
        this.f77305g = 0;
        this.f77306h = 0;
        this.f77307i = 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m73740c(InterfaceC20590i interfaceC20590i) throws IOException {
        return m73741d(interfaceC20590i, -1L);
    }

    /* JADX INFO: renamed from: d */
    public boolean m73741d(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
        C15678a.m80389a(interfaceC20590i.getPosition() == interfaceC20590i.mo9212f());
        this.f77309k.m80430L(4);
        while (true) {
            if ((j10 != -1 && interfaceC20590i.getPosition() + 4 >= j10) || !C20592k.m97109b(interfaceC20590i, this.f77309k.m80439d(), 0, 4, true)) {
                break;
            }
            this.f77309k.m80434P(0);
            if (this.f77309k.m80424F() == 1332176723) {
                interfaceC20590i.mo97090d();
                return true;
            }
            interfaceC20590i.mo97094i(1);
        }
        do {
            if (j10 != -1 && interfaceC20590i.getPosition() >= j10) {
                break;
            }
        } while (interfaceC20590i.mo97088a(1) != -1);
        return false;
    }
}
