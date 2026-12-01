package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9228mh implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: e */
    public boolean f52603e;

    /* JADX INFO: renamed from: f */
    public boolean f52604f;

    /* JADX INFO: renamed from: g */
    public boolean f52605g;

    /* JADX INFO: renamed from: h */
    public long f52606h;

    /* JADX INFO: renamed from: i */
    public C9080ih f52607i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8919e6 f52608j;

    /* JADX INFO: renamed from: k */
    public boolean f52609k;

    /* JADX INFO: renamed from: a */
    public final k63 f52599a = new k63(0);

    /* JADX INFO: renamed from: c */
    public final rq2 f52601c = new rq2(4096);

    /* JADX INFO: renamed from: b */
    public final SparseArray f52600b = new SparseArray();

    /* JADX INFO: renamed from: d */
    public final C9116jh f52602d = new C9116jh();

    static {
        int i10 = C9191lh.f51984a;
    }

    /* JADX INFO: renamed from: b */
    private final void m52788b() {
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f52600b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            ((C9153kh) sparseArray.valueAt(i10)).m51803c();
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        k63 k63Var = this.f52599a;
        if (k63Var.m51671c() != -9223372036854775807L) {
            long jM51669a = k63Var.m51669a();
            if (jM51669a != -9223372036854775807L && jM51669a != 0 && jM51669a != j11) {
                k63Var.m51672d(j11);
            }
        } else {
            k63Var.m51672d(j11);
        }
        C9080ih c9080ih = this.f52607i;
        int i10 = 0;
        if (c9080ih != null) {
            c9080ih.m53272b(j11);
        }
        while (true) {
            SparseArray sparseArray = this.f52600b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            ((C9153kh) sparseArray.valueAt(i10)).m51801a();
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC8845c6.mo47651Y0(bArr, 0, 14);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & CommandCode.COMMAND_REQ_UPDATE_CON) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC8845c6.mo47646S0(bArr[13] & 7);
        interfaceC8845c6.mo47651Y0(bArr, 0, 3);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        InterfaceC9227mg c9302og;
        InterfaceC8919e6 interfaceC8919e6 = this.f52608j;
        interfaceC8919e6.getClass();
        long jMo47645P0 = interfaceC8845c6.mo47645P0();
        if (jMo47645P0 != -1) {
            C9116jh c9116jh = this.f52602d;
            if (!c9116jh.m51353a()) {
                return c9116jh.m51355c(interfaceC8845c6, c8810b7);
            }
        }
        if (!this.f52609k) {
            this.f52609k = true;
            C9116jh c9116jh2 = this.f52602d;
            if (c9116jh2.m51356d() != -9223372036854775807L) {
                C9080ih c9080ih = new C9080ih(c9116jh2.m51354b(), c9116jh2.m51356d(), jMo47645P0);
                this.f52607i = c9080ih;
                this.f52608j.mo46053z(c9080ih.m53271a());
            } else {
                interfaceC8919e6.mo46053z(new C8884d7(c9116jh2.m51356d(), 0L));
            }
        }
        C9080ih c9080ih2 = this.f52607i;
        if (c9080ih2 != null && c9080ih2.m53273c()) {
            return c9080ih2.m53274d(interfaceC8845c6, c8810b7);
        }
        interfaceC8845c6.mo47642K0();
        long jMo47643M0 = jMo47645P0 != -1 ? jMo47645P0 - interfaceC8845c6.mo47643M0() : -1L;
        if (jMo47643M0 != -1 && jMo47643M0 < 4) {
            m52788b();
            return -1;
        }
        rq2 rq2Var = this.f52601c;
        if (!interfaceC8845c6.mo47649W0(rq2Var.m55239H(), 0, 4, true)) {
            m52788b();
            return -1;
        }
        rq2Var.m55238G(0);
        int iM55258b = rq2Var.m55258b();
        if (iM55258b == 441) {
            m52788b();
            return -1;
        }
        if (iM55258b == 442) {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 10);
            rq2Var.m55238G(9);
            interfaceC8845c6.mo47654c((rq2Var.m55249R() & 7) + 14);
            return 0;
        }
        if (iM55258b == 443) {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
            rq2Var.m55238G(0);
            interfaceC8845c6.mo47654c(rq2Var.m55250S() + 6);
            return 0;
        }
        if ((iM55258b >> 8) != 1) {
            interfaceC8845c6.mo47654c(1);
            return 0;
        }
        int i10 = iM55258b & 255;
        SparseArray sparseArray = this.f52600b;
        C9153kh c9153kh = (C9153kh) sparseArray.get(i10);
        if (!this.f52603e) {
            if (c9153kh == null) {
                if (i10 == 189) {
                    c9302og = new C8855cg(null, 0, "video/mp2p");
                    this.f52604f = true;
                    this.f52606h = interfaceC8845c6.mo47644O0();
                } else if ((iM55258b & 224) == 192) {
                    c9302og = new C9712zg(null, 0, "video/mp2p");
                    this.f52604f = true;
                    this.f52606h = interfaceC8845c6.mo47644O0();
                } else if ((iM55258b & 240) == 224) {
                    c9302og = new C9302og(null, "video/mp2p");
                    this.f52605g = true;
                    this.f52606h = interfaceC8845c6.mo47644O0();
                } else {
                    c9302og = null;
                }
                if (c9302og != null) {
                    c9302og.mo46237c(this.f52608j, new C8857ci(Integer.MIN_VALUE, i10, 256));
                    C9153kh c9153kh2 = new C9153kh(c9302og, this.f52599a, i10 == 189, null);
                    sparseArray.put(i10, c9153kh2);
                    c9153kh = c9153kh2;
                }
            }
            boolean z10 = this.f52604f;
            long j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (z10 && this.f52605g) {
                j10 = PlaybackStateCompat.ACTION_PLAY_FROM_URI + this.f52606h;
            }
            if (interfaceC8845c6.mo47644O0() > j10) {
                this.f52603e = true;
                this.f52608j.mo46051w();
            }
        }
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
        rq2Var.m55238G(0);
        int iM55250S = rq2Var.m55250S() + 6;
        if (c9153kh == null) {
            interfaceC8845c6.mo47654c(iM55250S);
        } else {
            rq2Var.m55279z(iM55250S);
            interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, iM55250S);
            rq2Var.m55238G(6);
            c9153kh.m51802b(rq2Var);
            rq2Var.m55236E(rq2Var.m55240I());
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f52608j = interfaceC8919e6;
    }
}
