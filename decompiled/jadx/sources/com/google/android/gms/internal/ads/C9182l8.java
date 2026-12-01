package com.google.android.gms.internal.ads;

import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.l8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9182l8 extends AbstractC9406r8 {

    /* JADX INFO: renamed from: e */
    public static final int[] f51880e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    public boolean f51881b;

    /* JADX INFO: renamed from: c */
    public boolean f51882c;

    /* JADX INFO: renamed from: d */
    public int f51883d;

    public C9182l8(InterfaceC9293o7 interfaceC9293o7) {
        super(interfaceC9293o7);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: a */
    public final boolean mo52159a(rq2 rq2Var) throws C9369q8 {
        if (this.f51881b) {
            rq2Var.m55241J(1);
        } else {
            int iM55249R = rq2Var.m55249R();
            int i10 = iM55249R >> 4;
            this.f51883d = i10;
            if (i10 == 2) {
                int i11 = f51880e[(iM55249R >> 2) & 3];
                gt5 gt5Var = new gt5();
                gt5Var.m50020t0("video/x-flv");
                gt5Var.m50022u0("audio/mpeg");
                gt5Var.m49995h(1);
                gt5Var.m49999j(i11);
                this.f55392a.mo47478b(gt5Var.m50013q());
                this.f51882c = true;
            } else if (i10 == 7 || i10 == 8) {
                gt5 gt5Var2 = new gt5();
                gt5Var2.m50020t0("video/x-flv");
                gt5Var2.m50022u0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                gt5Var2.m49995h(1);
                gt5Var2.m49999j(8000);
                this.f55392a.mo47478b(gt5Var2.m50013q());
                this.f51882c = true;
            } else if (i10 != 10) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 28);
                sb2.append("Audio format not supported: ");
                sb2.append(i10);
                throw new C9369q8(sb2.toString());
            }
            this.f51881b = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: b */
    public final boolean mo52160b(rq2 rq2Var, long j10) throws C8896dj {
        if (this.f51883d == 2) {
            int iM55234C = rq2Var.m55234C();
            InterfaceC9293o7 interfaceC9293o7 = this.f55392a;
            interfaceC9293o7.mo49521a(rq2Var, iM55234C);
            interfaceC9293o7.mo47479e(j10, 1, iM55234C, 0, null);
            return true;
        }
        int iM55249R = rq2Var.m55249R();
        if (iM55249R != 0 || this.f51882c) {
            if (this.f51883d == 10 && iM55249R != 1) {
                return false;
            }
            int iM55234C2 = rq2Var.m55234C();
            InterfaceC9293o7 interfaceC9293o8 = this.f55392a;
            interfaceC9293o8.mo49521a(rq2Var, iM55234C2);
            interfaceC9293o8.mo47479e(j10, 1, iM55234C2, 0, null);
            return true;
        }
        int iM55234C3 = rq2Var.m55234C();
        byte[] bArr = new byte[iM55234C3];
        rq2Var.m55243L(bArr, 0, iM55234C3);
        C9626x4 c9626x4M58121a = C9663y4.m58121a(bArr);
        gt5 gt5Var = new gt5();
        gt5Var.m50020t0("video/x-flv");
        gt5Var.m50022u0("audio/mp4a-latm");
        gt5Var.m50014q0(c9626x4M58121a.f59520c);
        gt5Var.m49995h(c9626x4M58121a.f59519b);
        gt5Var.m49999j(c9626x4M58121a.f59518a);
        gt5Var.m50028x0(Collections.singletonList(bArr));
        this.f55392a.mo47478b(gt5Var.m50013q());
        this.f51882c = true;
        return false;
    }
}
