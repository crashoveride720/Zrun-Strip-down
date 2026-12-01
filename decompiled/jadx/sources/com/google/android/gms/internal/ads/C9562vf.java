package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9562vf implements InterfaceC8817be {

    /* JADX INFO: renamed from: a */
    public final rq2 f58449a = new rq2();

    /* JADX INFO: renamed from: b */
    public final C9226mf f58450b = new C9226mf();

    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        rq2 rq2Var = this.f58449a;
        rq2Var.m55232A(bArr, i11 + i10);
        rq2Var.m55238G(i10);
        ArrayList arrayList = new ArrayList();
        try {
            int iM55237F = rq2Var.m55237F();
            Charset charset = StandardCharsets.UTF_8;
            String strM55270n = rq2Var.m55270n(charset);
            if (strM55270n == null || !strM55270n.startsWith("WEBVTT")) {
                rq2Var.m55238G(iM55237F);
                throw C8896dj.m48237b("Expected WEBVTT. Got ".concat(String.valueOf(rq2Var.m55270n(charset))), null);
            }
            while (!TextUtils.isEmpty(rq2Var.m55270n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                byte b10 = -1;
                int iM55237F2 = 0;
                while (b10 == -1) {
                    iM55237F2 = rq2Var.m55237F();
                    String strM55270n2 = rq2Var.m55270n(StandardCharsets.UTF_8);
                    if (strM55270n2 == null) {
                        b10 = 0;
                    } else if ("STYLE".equals(strM55270n2)) {
                        b10 = 2;
                    } else {
                        b10 = strM55270n2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                rq2Var.m55238G(iM55237F2);
                if (b10 == 0) {
                    C9560vd.m56931a(new C9711zf(arrayList2), c8779ae, ev1Var);
                    return;
                }
                if (b10 == 1) {
                    while (!TextUtils.isEmpty(rq2Var.m55270n(StandardCharsets.UTF_8))) {
                    }
                } else if (b10 != 2) {
                    C9301of c9301ofM56570a = C9525uf.m56570a(rq2Var, arrayList);
                    if (c9301ofM56570a != null) {
                        arrayList2.add(c9301ofM56570a);
                    }
                } else if (!arrayList2.isEmpty()) {
                    C16412h0.m82600a("A style block was found after the first cue.");
                    return;
                } else {
                    rq2Var.m55270n(StandardCharsets.UTF_8);
                    arrayList.addAll(this.f58450b.m52784a(rq2Var));
                }
            }
        } catch (C8896dj e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
