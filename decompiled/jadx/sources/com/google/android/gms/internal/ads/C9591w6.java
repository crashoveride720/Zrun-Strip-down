package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9591w6 {

    /* JADX INFO: renamed from: a */
    public final rq2 f58936a = new rq2(10);

    /* JADX INFO: renamed from: a */
    public final C9524ue m57255a(InterfaceC8845c6 interfaceC8845c6, InterfaceC9444s9 interfaceC9444s9, int i10) throws IOException {
        C9524ue c9524ueM56868b = null;
        int i11 = 0;
        while (m57256b(interfaceC8845c6, i10)) {
            rq2 rq2Var = this.f58936a;
            int iM55237F = rq2Var.m55237F();
            rq2Var.m55241J(6);
            int iM55263g = rq2Var.m55263g();
            int i12 = iM55263g + 10;
            if (interfaceC8845c6.mo47645P0() != -1 && interfaceC8845c6.mo47643M0() + ((long) iM55263g) > interfaceC8845c6.mo47645P0()) {
                long jMo47645P0 = interfaceC8845c6.mo47645P0();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 59 + String.valueOf(jMo47645P0).length());
                sb2.append("Skipping ID3 tag with tagLength=");
                sb2.append(i12);
                sb2.append(" greater than input length=");
                sb2.append(jMo47645P0);
                t82.m56035c("Id3Peeker", sb2.toString());
                break;
            }
            if (c9524ueM56868b == null) {
                byte[] bArr = new byte[i12];
                System.arraycopy(rq2Var.m55239H(), iM55237F, bArr, 0, 10);
                interfaceC8845c6.mo47651Y0(bArr, 10, iM55263g);
                c9524ueM56868b = C9556v9.m56868b(bArr, i12, interfaceC9444s9, new C8960f9());
            } else {
                interfaceC8845c6.mo47646S0(iM55263g);
            }
            i11 += i12;
        }
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47646S0(i11);
        return c9524ueM56868b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57256b(InterfaceC8845c6 interfaceC8845c6, int i10) throws IOException {
        int i11;
        int i12 = 0;
        do {
            int i13 = i12 % 10;
            if (i13 == 0) {
                if (i12 != 0) {
                    rq2 rq2Var = this.f58936a;
                    System.arraycopy(rq2Var.m55239H(), 10, rq2Var.m55239H(), 0, 9);
                }
                i11 = 0;
            } else {
                i11 = i13;
            }
            int i14 = i12 != 0 ? 1 : 10;
            try {
                rq2 rq2Var2 = this.f58936a;
                int i15 = i13 + 10;
                interfaceC8845c6.mo47651Y0(rq2Var2.m55239H(), i15 - i14, i14);
                rq2Var2.m55238G(i11);
                rq2Var2.m55236E(i15);
                if (rq2Var2.m55247P() != 4801587) {
                    if (C9702z6.m58529a(rq2Var2.m55248Q()) == -1) {
                        break;
                    }
                    break;
                }
                rq2Var2.m55241J(3);
                if (C9556v9.m56867a(rq2Var2.m55249R())) {
                    this.f58936a.m55238G(i11);
                    return true;
                }
                if (i12 == 0) {
                    rq2Var2.m55233B(20);
                }
                i12++;
            } catch (EOFException unused) {
            }
        } while (i12 <= i10);
        return false;
    }
}
