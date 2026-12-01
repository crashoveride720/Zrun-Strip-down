package p368hc;

import com.umeng.analytics.pro.C11759a0;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p679vb.C19287b0;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C14224k implements InterfaceC14227m {

    /* JADX INFO: renamed from: b */
    public final String f78493b;

    /* JADX INFO: renamed from: c */
    public String f78494c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20606y f78495d;

    /* JADX INFO: renamed from: f */
    public int f78497f;

    /* JADX INFO: renamed from: g */
    public int f78498g;

    /* JADX INFO: renamed from: h */
    public long f78499h;

    /* JADX INFO: renamed from: i */
    public C18822o1 f78500i;

    /* JADX INFO: renamed from: j */
    public int f78501j;

    /* JADX INFO: renamed from: a */
    public final C15681b0 f78492a = new C15681b0(new byte[18]);

    /* JADX INFO: renamed from: e */
    public int f78496e = 0;

    /* JADX INFO: renamed from: k */
    public long f78502k = -9223372036854775807L;

    public C14224k(String str) {
        this.f78493b = str;
    }

    /* JADX INFO: renamed from: b */
    private boolean m74795b(C15681b0 c15681b0, byte[] bArr, int i10) {
        int iMin = Math.min(c15681b0.m80436a(), i10 - this.f78497f);
        c15681b0.m80445j(bArr, this.f78497f, iMin);
        int i11 = this.f78497f + iMin;
        this.f78497f = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: g */
    private void m74796g() {
        byte[] bArrM80439d = this.f78492a.m80439d();
        if (this.f78500i == null) {
            C18822o1 c18822o1M93173g = C19287b0.m93173g(bArrM80439d, this.f78494c, this.f78493b, null);
            this.f78500i = c18822o1M93173g;
            this.f78495d.mo88149e(c18822o1M93173g);
        }
        this.f78501j = C19287b0.m93167a(bArrM80439d);
        this.f78499h = (int) ((((long) C19287b0.m93172f(bArrM80439d)) * 1000000) / ((long) this.f78500i.f95628z));
    }

    /* JADX INFO: renamed from: h */
    private boolean m74797h(C15681b0 c15681b0) {
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78498g << 8;
            this.f78498g = i10;
            int iM80422D = i10 | c15681b0.m80422D();
            this.f78498g = iM80422D;
            if (C19287b0.m93170d(iM80422D)) {
                byte[] bArrM80439d = this.f78492a.m80439d();
                int i11 = this.f78498g;
                bArrM80439d[0] = (byte) ((i11 >> 24) & 255);
                bArrM80439d[1] = (byte) ((i11 >> 16) & 255);
                bArrM80439d[2] = (byte) ((i11 >> 8) & 255);
                bArrM80439d[3] = (byte) (i11 & 255);
                this.f78497f = 4;
                this.f78498g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78496e = 0;
        this.f78497f = 0;
        this.f78498g = 0;
        this.f78502k = -9223372036854775807L;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78495d);
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78496e;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        C11759a0.m64510a();
                        return;
                    }
                    int iMin = Math.min(c15681b0.m80436a(), this.f78501j - this.f78497f);
                    this.f78495d.m97150a(c15681b0, iMin);
                    int i11 = this.f78497f + iMin;
                    this.f78497f = i11;
                    int i12 = this.f78501j;
                    if (i11 == i12) {
                        long j10 = this.f78502k;
                        if (j10 != -9223372036854775807L) {
                            this.f78495d.mo88146b(j10, 1, i12, 0, null);
                            this.f78502k += this.f78499h;
                        }
                        this.f78496e = 0;
                    }
                } else if (m74795b(c15681b0, this.f78492a.m80439d(), 18)) {
                    m74796g();
                    this.f78492a.m80434P(0);
                    this.f78495d.m97150a(this.f78492a, 18);
                    this.f78496e = 2;
                }
            } else if (m74797h(c15681b0)) {
                this.f78496e = 1;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78502k = j10;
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
        this.f78494c = dVar.m74784b();
        this.f78495d = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
    }
}
