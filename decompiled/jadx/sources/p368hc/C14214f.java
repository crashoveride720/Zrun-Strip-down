package p368hc;

import com.qix.library.command.CommandCode;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p679vb.C19288c;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C14214f implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final C15679a0 f78394a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78395b;

    /* JADX INFO: renamed from: c */
    public final String f78396c;

    /* JADX INFO: renamed from: d */
    public String f78397d;

    /* JADX INFO: renamed from: e */
    public InterfaceC20606y f78398e;

    /* JADX INFO: renamed from: f */
    public int f78399f;

    /* JADX INFO: renamed from: g */
    public int f78400g;

    /* JADX INFO: renamed from: h */
    public boolean f78401h;

    /* JADX INFO: renamed from: i */
    public boolean f78402i;

    /* JADX INFO: renamed from: j */
    public long f78403j;

    /* JADX INFO: renamed from: k */
    public C18822o1 f78404k;

    /* JADX INFO: renamed from: l */
    public int f78405l;

    /* JADX INFO: renamed from: m */
    public long f78406m;

    public C14214f(String str) {
        C15679a0 c15679a0 = new C15679a0(new byte[16]);
        this.f78394a = c15679a0;
        this.f78395b = new C15681b0(c15679a0.f83766a);
        this.f78399f = 0;
        this.f78400g = 0;
        this.f78401h = false;
        this.f78402i = false;
        this.f78406m = -9223372036854775807L;
        this.f78396c = str;
    }

    /* JADX INFO: renamed from: b */
    private boolean m74723b(C15681b0 c15681b0, byte[] bArr, int i10) {
        int iMin = Math.min(c15681b0.m80436a(), i10 - this.f78400g);
        c15681b0.m80445j(bArr, this.f78400g, iMin);
        int i11 = this.f78400g + iMin;
        this.f78400g = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: g */
    private void m74724g() {
        this.f78394a.m80413p(0);
        C19288c.b bVarM93177d = C19288c.m93177d(this.f78394a);
        C18822o1 c18822o1 = this.f78404k;
        if (c18822o1 == null || bVarM93177d.f97447c != c18822o1.f95627y || bVarM93177d.f97446b != c18822o1.f95628z || !"audio/ac4".equals(c18822o1.f95614l)) {
            C18822o1 c18822o1M91448E = new C18822o1.b().m91462S(this.f78397d).m91474e0("audio/ac4").m91451H(bVarM93177d.f97447c).m91475f0(bVarM93177d.f97446b).m91465V(this.f78396c).m91448E();
            this.f78404k = c18822o1M91448E;
            this.f78398e.mo88149e(c18822o1M91448E);
        }
        this.f78405l = bVarM93177d.f97448d;
        this.f78403j = (((long) bVarM93177d.f97449e) * 1000000) / ((long) this.f78404k.f95628z);
    }

    /* JADX INFO: renamed from: h */
    private boolean m74725h(C15681b0 c15681b0) {
        while (true) {
            if (c15681b0.m80436a() <= 0) {
                return false;
            }
            if (this.f78401h) {
                int iM80422D = c15681b0.m80422D();
                this.f78401h = iM80422D == 172;
                if (iM80422D == 64 || iM80422D == 65) {
                    this.f78402i = iM80422D == 65;
                    return true;
                }
            } else {
                this.f78401h = c15681b0.m80422D() == 172;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78399f = 0;
        this.f78400g = 0;
        this.f78401h = false;
        this.f78402i = false;
        this.f78406m = -9223372036854775807L;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78398e);
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78399f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c15681b0.m80436a(), this.f78405l - this.f78400g);
                        this.f78398e.m97150a(c15681b0, iMin);
                        int i11 = this.f78400g + iMin;
                        this.f78400g = i11;
                        int i12 = this.f78405l;
                        if (i11 == i12) {
                            long j10 = this.f78406m;
                            if (j10 != -9223372036854775807L) {
                                this.f78398e.mo88146b(j10, 1, i12, 0, null);
                                this.f78406m += this.f78403j;
                            }
                            this.f78399f = 0;
                        }
                    }
                } else if (m74723b(c15681b0, this.f78395b.m80439d(), 16)) {
                    m74724g();
                    this.f78395b.m80434P(0);
                    this.f78398e.m97150a(this.f78395b, 16);
                    this.f78399f = 2;
                }
            } else if (m74725h(c15681b0)) {
                this.f78399f = 1;
                this.f78395b.m80439d()[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
                this.f78395b.m80439d()[1] = (byte) (this.f78402i ? 65 : 64);
                this.f78400g = 2;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78406m = j10;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78397d = dVar.m74784b();
        this.f78398e = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
    }

    public C14214f() {
        this(null);
    }
}
