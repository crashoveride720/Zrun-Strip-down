package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dd */
/* JADX INFO: loaded from: classes4.dex */
public final class C8890dd implements InterfaceC9149kd {

    /* JADX INFO: renamed from: a */
    public final C9112jd f45884a;

    /* JADX INFO: renamed from: b */
    public final long f45885b;

    /* JADX INFO: renamed from: c */
    public final long f45886c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9299od f45887d;

    /* JADX INFO: renamed from: e */
    public int f45888e;

    /* JADX INFO: renamed from: f */
    public long f45889f;

    /* JADX INFO: renamed from: g */
    public long f45890g;

    /* JADX INFO: renamed from: h */
    public long f45891h;

    /* JADX INFO: renamed from: i */
    public long f45892i;

    /* JADX INFO: renamed from: j */
    public long f45893j;

    /* JADX INFO: renamed from: k */
    public long f45894k;

    /* JADX INFO: renamed from: l */
    public long f45895l;

    public C8890dd(AbstractC9299od abstractC9299od, long j10, long j11, long j12, long j13, boolean z10) {
        g64.m49630a(j10 >= 0 && j11 > j10);
        this.f45887d = abstractC9299od;
        this.f45885b = j10;
        this.f45886c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f45889f = j13;
            this.f45888e = 4;
        } else {
            this.f45888e = 0;
        }
        this.f45884a = new C9112jd();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long m48177a() {
        return this.f45885b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    /* JADX INFO: renamed from: b */
    public final void mo48178b(long j10) {
        long j11 = this.f45889f - 1;
        String str = m93.f52494a;
        this.f45891h = Math.max(0L, Math.min(j10, j11));
        this.f45888e = 2;
        this.f45892i = this.f45885b;
        this.f45893j = this.f45886c;
        this.f45894k = 0L;
        this.f45895l = this.f45889f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    /* JADX INFO: renamed from: c */
    public final long mo48179c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        long j10;
        long j11;
        long j12;
        int i10 = this.f45888e;
        long jMax = -1;
        if (i10 == 0) {
            j10 = 0;
            long jMo47644O0 = interfaceC8845c6.mo47644O0();
            this.f45890g = jMo47644O0;
            this.f45888e = 1;
            long j13 = this.f45886c - 65307;
            if (j13 > jMo47644O0) {
                return j13;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long j14 = this.f45892i;
                long j15 = this.f45893j;
                if (j14 == j15) {
                    j12 = -1;
                    j11 = 2;
                } else {
                    long jMo47644O1 = interfaceC8845c6.mo47644O0();
                    C9112jd c9112jd = this.f45884a;
                    if (c9112jd.m51261b(interfaceC8845c6, j15)) {
                        c9112jd.m51262c(interfaceC8845c6, false);
                        interfaceC8845c6.mo47642K0();
                        long j16 = this.f45891h;
                        j11 = 2;
                        long j17 = c9112jd.f50719b;
                        long j18 = j16 - j17;
                        int i11 = c9112jd.f50721d + c9112jd.f50722e;
                        if (j18 < 0 || j18 >= 72000) {
                            if (j18 < 0) {
                                this.f45893j = jMo47644O1;
                                this.f45895l = j17;
                            } else {
                                this.f45892i = ((long) i11) + interfaceC8845c6.mo47644O0();
                                this.f45894k = j17;
                            }
                            long j19 = this.f45893j;
                            long j20 = this.f45892i;
                            long j21 = j19 - j20;
                            if (j21 < 100000) {
                                this.f45893j = j20;
                                j12 = -1;
                                jMax = j20;
                            } else {
                                long jMo47644O2 = interfaceC8845c6.mo47644O0() - (((long) i11) * (j18 <= 0 ? 2L : 1L));
                                j12 = -1;
                                String str = m93.f52494a;
                                jMax = Math.max(j20, Math.min(jMo47644O2 + ((j18 * j21) / (this.f45895l - this.f45894k)), j19 - 1));
                            }
                        } else {
                            j12 = -1;
                        }
                    } else {
                        long j22 = this.f45892i;
                        if (j22 == jMo47644O1) {
                            C2923a0.m12816a("No ogg page can be found.");
                            return 0L;
                        }
                        j12 = -1;
                        j11 = 2;
                        jMax = j22;
                    }
                }
                if (jMax != j12) {
                    return jMax;
                }
                this.f45888e = 3;
            } else {
                if (i10 != 3) {
                    return -1L;
                }
                j12 = -1;
                j11 = 2;
            }
            while (true) {
                C9112jd c9112jd2 = this.f45884a;
                c9112jd2.m51261b(interfaceC8845c6, j12);
                c9112jd2.m51262c(interfaceC8845c6, false);
                if (c9112jd2.f50719b > this.f45891h) {
                    interfaceC8845c6.mo47642K0();
                    this.f45888e = 4;
                    return -(this.f45894k + j11);
                }
                interfaceC8845c6.mo47654c(c9112jd2.f50721d + c9112jd2.f50722e);
                this.f45892i = interfaceC8845c6.mo47644O0();
                this.f45894k = c9112jd2.f50719b;
                j12 = -1;
            }
        } else {
            j10 = 0;
        }
        C9112jd c9112jd3 = this.f45884a;
        c9112jd3.m51260a();
        if (!c9112jd3.m51261b(interfaceC8845c6, -1L)) {
            C18221f.m88573a();
            return j10;
        }
        c9112jd3.m51262c(interfaceC8845c6, false);
        interfaceC8845c6.mo47654c(c9112jd3.f50721d + c9112jd3.f50722e);
        long j23 = c9112jd3.f50719b;
        while ((c9112jd3.f50718a & 4) != 4 && c9112jd3.m51261b(interfaceC8845c6, -1L) && interfaceC8845c6.mo47644O0() < this.f45886c && c9112jd3.m51262c(interfaceC8845c6, true) && C8957f6.m49065d(interfaceC8845c6, c9112jd3.f50721d + c9112jd3.f50722e)) {
            j23 = c9112jd3.f50719b;
        }
        this.f45889f = j23;
        this.f45888e = 4;
        return this.f45890g;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long m48180d() {
        return this.f45886c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC9299od m48181e() {
        return this.f45887d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m48182f() {
        return this.f45889f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    public final /* bridge */ /* synthetic */ InterfaceC8920e7 zzc() {
        byte[] bArr = null;
        if (this.f45889f != 0) {
            return new C8852cd(this, bArr);
        }
        return null;
    }
}
