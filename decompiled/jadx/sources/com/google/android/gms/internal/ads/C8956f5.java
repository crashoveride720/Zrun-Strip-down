package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.f5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8956f5 {

    /* JADX INFO: renamed from: a */
    public final List f47337a;

    /* JADX INFO: renamed from: b */
    public final int f47338b;

    /* JADX INFO: renamed from: c */
    public final int f47339c;

    /* JADX INFO: renamed from: d */
    public final int f47340d;

    /* JADX INFO: renamed from: e */
    public final int f47341e;

    /* JADX INFO: renamed from: f */
    public final int f47342f;

    /* JADX INFO: renamed from: g */
    public final int f47343g;

    /* JADX INFO: renamed from: h */
    public final int f47344h;

    /* JADX INFO: renamed from: i */
    public final int f47345i;

    /* JADX INFO: renamed from: j */
    public final int f47346j;

    /* JADX INFO: renamed from: k */
    public final float f47347k;

    /* JADX INFO: renamed from: l */
    public final String f47348l;

    public C8956f5(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f47337a = list;
        this.f47338b = i10;
        this.f47339c = i11;
        this.f47340d = i12;
        this.f47341e = i13;
        this.f47342f = i14;
        this.f47343g = i15;
        this.f47344h = i16;
        this.f47345i = i17;
        this.f47346j = i18;
        this.f47347k = f10;
        this.f47348l = str;
    }

    /* JADX INFO: renamed from: a */
    public static C8956f5 m49054a(rq2 rq2Var) throws C8896dj {
        String strM47251b;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            rq2Var.m55241J(4);
            int iM55249R = (rq2Var.m55249R() & 3) + 1;
            if (iM55249R == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM55249R2 = rq2Var.m55249R() & 31;
            for (int i18 = 0; i18 < iM55249R2; i18++) {
                arrayList.add(m49055b(rq2Var));
            }
            int iM55249R3 = rq2Var.m55249R();
            for (int i19 = 0; i19 < iM55249R3; i19++) {
                arrayList.add(m49055b(rq2Var));
            }
            if (iM55249R2 > 0) {
                byte[] bArr = (byte[]) arrayList.get(0);
                byte[] bArr2 = (byte[]) arrayList.get(0);
                byte[] bArr3 = g54.f48158a;
                f44 f44VarM49613e = g54.m49613e(bArr2, 5, bArr.length);
                int i20 = f44VarM49613e.f47328e;
                int i21 = f44VarM49613e.f47329f;
                int i22 = f44VarM49613e.f47331h + 8;
                int i23 = f44VarM49613e.f47332i + 8;
                int i24 = f44VarM49613e.f47333j;
                int i25 = f44VarM49613e.f47334k;
                int i26 = f44VarM49613e.f47335l;
                int i27 = f44VarM49613e.f47336m;
                float f11 = f44VarM49613e.f47330g;
                strM47251b = bs1.m47251b(f44VarM49613e.f47324a, f44VarM49613e.f47325b, f44VarM49613e.f47326c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strM47251b = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C8956f5(arrayList, iM55249R, i10, i11, i12, i13, i16, i17, i14, i15, f10, strM47251b);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C8896dj.m48237b("Error parsing AVC config", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m49055b(rq2 rq2Var) {
        int iM55250S = rq2Var.m55250S();
        int iM55237F = rq2Var.m55237F();
        rq2Var.m55241J(iM55250S);
        return bs1.m47257h(rq2Var.m55239H(), iM55237F, iM55250S);
    }
}
