package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class az5 extends px5 {

    /* JADX INFO: renamed from: s */
    public static final C9332p9 f43145s;

    /* JADX INFO: renamed from: k */
    public final ky5[] f43146k;

    /* JADX INFO: renamed from: l */
    public final List f43147l;

    /* JADX INFO: renamed from: m */
    public final AbstractC9653xv[] f43148m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f43149n;

    /* JADX INFO: renamed from: o */
    public int f43150o = -1;

    /* JADX INFO: renamed from: p */
    public long[][] f43151p;

    /* JADX INFO: renamed from: q */
    public yy5 f43152q;

    /* JADX INFO: renamed from: r */
    public final sx5 f43153r;

    static {
        qz5 qz5Var = new qz5();
        qz5Var.m54901a("MergingMediaSource");
        f43145s = qz5Var.m54903c();
    }

    public az5(boolean z10, boolean z11, sx5 sx5Var, ky5... ky5VarArr) {
        this.f43146k = ky5VarArr;
        this.f43153r = sx5Var;
        this.f43149n = new ArrayList(Arrays.asList(ky5VarArr));
        this.f43147l = new ArrayList(ky5VarArr.length);
        int i10 = 0;
        while (true) {
            int length = ky5VarArr.length;
            if (i10 >= length) {
                this.f43148m = new AbstractC9653xv[length];
                this.f43151p = new long[0][];
                new HashMap();
                cb4.m47709a(8).m46903b(2).mo46158c();
                return;
            }
            this.f43147l.add(new ArrayList());
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.px5
    /* JADX INFO: renamed from: B */
    public final /* bridge */ /* synthetic */ void mo46741B(Object obj, ky5 ky5Var, AbstractC9653xv abstractC9653xv) {
        int iMo47986c;
        Integer num = (Integer) obj;
        if (this.f43152q != null) {
            return;
        }
        if (this.f43150o == -1) {
            iMo47986c = abstractC9653xv.mo47986c();
            this.f43150o = iMo47986c;
        } else {
            int iMo47986c2 = abstractC9653xv.mo47986c();
            int i10 = this.f43150o;
            if (iMo47986c2 != i10) {
                this.f43152q = new yy5(0);
                return;
            }
            iMo47986c = i10;
        }
        if (this.f43151p.length == 0) {
            this.f43151p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iMo47986c, this.f43148m.length);
        }
        ArrayList arrayList = this.f43149n;
        arrayList.remove(ky5Var);
        AbstractC9653xv[] abstractC9653xvArr = this.f43148m;
        abstractC9653xvArr[num.intValue()] = abstractC9653xv;
        if (arrayList.isEmpty()) {
            m50959t(abstractC9653xvArr[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.px5
    /* JADX INFO: renamed from: F */
    public final /* bridge */ /* synthetic */ iy5 mo46742F(Object obj, iy5 iy5Var) {
        int iIntValue = ((Integer) obj).intValue();
        List list = this.f43147l;
        List list2 = (List) list.get(iIntValue);
        for (int i10 = 0; i10 < list2.size(); i10++) {
            if (((zy5) list2.get(i10)).m58843a().equals(iy5Var)) {
                return ((zy5) ((List) list.get(0)).get(i10)).m58843a();
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: a */
    public final void mo46743a(gy5 gy5Var) {
        xy5 xy5Var = (xy5) gy5Var;
        int i10 = 0;
        while (true) {
            ky5[] ky5VarArr = this.f43146k;
            if (i10 >= ky5VarArr.length) {
                return;
            }
            List list = (List) this.f43147l.get(i10);
            gy5 gy5VarM58020e = xy5Var.m58020e(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (((zy5) list.get(i11)).m58844b().equals(gy5VarM58020e)) {
                    list.remove(i11);
                    break;
                }
            }
            ky5VarArr[i10].mo46743a(xy5Var.m58020e(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: j */
    public final void mo46744j(C9332p9 c9332p9) {
        this.f43146k[0].mo46744j(c9332p9);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: l */
    public final gy5 mo46745l(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10) {
        AbstractC9653xv[] abstractC9653xvArr = this.f43148m;
        ky5[] ky5VarArr = this.f43146k;
        int length = ky5VarArr.length;
        gy5[] gy5VarArr = new gy5[length];
        int iMo47405e = abstractC9653xvArr[0].mo47405e(iy5Var.f50140a);
        for (int i10 = 0; i10 < length; i10++) {
            iy5 iy5VarM50981a = iy5Var.m50981a(abstractC9653xvArr[i10].mo47406f(iMo47405e));
            gy5VarArr[i10] = ky5VarArr[i10].mo46745l(iy5VarM50981a, interfaceC9659y0, j10 - this.f43151p[iMo47405e][i10]);
            ((List) this.f43147l.get(i10)).add(new zy5(iy5VarM50981a, gy5VarArr[i10], null));
        }
        return new xy5(this.f43153r, this.f43151p[iMo47405e], gy5VarArr);
    }

    @Override // com.google.android.gms.internal.ads.px5, com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: m */
    public final void mo46746m() throws IOException {
        yy5 yy5Var = this.f43152q;
        if (yy5Var != null) {
            throw yy5Var;
        }
        super.mo46746m();
    }

    @Override // com.google.android.gms.internal.ads.px5, com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: p */
    public final void mo46747p(ni5 ni5Var) {
        super.mo46747p(ni5Var);
        int i10 = 0;
        while (true) {
            ky5[] ky5VarArr = this.f43146k;
            if (i10 >= ky5VarArr.length) {
                return;
            }
            m54479C(Integer.valueOf(i10), ky5VarArr[i10]);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: r */
    public final C9332p9 mo46748r() {
        ky5[] ky5VarArr = this.f43146k;
        return ky5VarArr.length > 0 ? ky5VarArr[0].mo46748r() : f43145s;
    }

    @Override // com.google.android.gms.internal.ads.px5, com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: s */
    public final void mo46749s() {
        super.mo46749s();
        Arrays.fill(this.f43148m, (Object) null);
        this.f43150o = -1;
        this.f43152q = null;
        ArrayList arrayList = this.f43149n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f43146k);
    }
}
