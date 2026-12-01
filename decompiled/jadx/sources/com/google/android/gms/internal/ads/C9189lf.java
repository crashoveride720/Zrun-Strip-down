package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9189lf implements InterfaceC8817be {

    /* JADX INFO: renamed from: a */
    public final rq2 f51963a = new rq2();

    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        g81 g81VarM49088r;
        rq2 rq2Var = this.f51963a;
        rq2Var.m55232A(bArr, i11 + i10);
        rq2Var.m55238G(i10);
        ArrayList arrayList = new ArrayList();
        while (rq2Var.m55234C() > 0) {
            g64.m49631b(rq2Var.m55234C() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM55258b = rq2Var.m55258b() - 8;
            if (rq2Var.m55258b() == 1987343459) {
                CharSequence charSequenceM56572c = null;
                f71 f71VarM56571b = null;
                while (iM55258b > 0) {
                    g64.m49631b(iM55258b >= 8, "Incomplete vtt cue box header found.");
                    int iM55258b2 = rq2Var.m55258b();
                    int iM55258b3 = rq2Var.m55258b();
                    int i12 = iM55258b - 8;
                    int i13 = iM55258b2 - 8;
                    String strM52690K = m93.m52690K(rq2Var.m55239H(), rq2Var.m55237F(), i13);
                    rq2Var.m55241J(i13);
                    if (iM55258b3 == 1937011815) {
                        f71VarM56571b = C9525uf.m56571b(strM52690K);
                    } else if (iM55258b3 == 1885436268) {
                        charSequenceM56572c = C9525uf.m56572c(null, strM52690K.trim(), Collections.EMPTY_LIST);
                    }
                    iM55258b = i12 - i13;
                }
                if (charSequenceM56572c == null) {
                    charSequenceM56572c = "";
                }
                if (f71VarM56571b != null) {
                    f71VarM56571b.m49071a(charSequenceM56572c);
                    g81VarM49088r = f71VarM56571b.m49088r();
                } else {
                    Pattern pattern = C9525uf.f57920a;
                    C9488tf c9488tf = new C9488tf();
                    c9488tf.f56972c = charSequenceM56572c;
                    g81VarM49088r = c9488tf.m56123a().m49088r();
                }
                arrayList.add(g81VarM49088r);
            } else {
                rq2Var.m55241J(iM55258b);
            }
        }
        ev1Var.mo48188a(new C9448sd(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
