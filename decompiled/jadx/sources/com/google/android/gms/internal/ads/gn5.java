package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class gn5 extends xi5 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f48426k = 0;

    /* JADX INFO: renamed from: d */
    public final int f48427d;

    /* JADX INFO: renamed from: e */
    public final int f48428e;

    /* JADX INFO: renamed from: f */
    public final int[] f48429f;

    /* JADX INFO: renamed from: g */
    public final int[] f48430g;

    /* JADX INFO: renamed from: h */
    public final AbstractC9653xv[] f48431h;

    /* JADX INFO: renamed from: i */
    public final Object[] f48432i;

    /* JADX INFO: renamed from: j */
    public final HashMap f48433j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn5(AbstractC9653xv[] abstractC9653xvArr, Object[] objArr, g06 g06Var) {
        super(false, g06Var);
        int i10 = 0;
        this.f48431h = abstractC9653xvArr;
        int length = abstractC9653xvArr.length;
        this.f48429f = new int[length];
        this.f48430g = new int[length];
        this.f48432i = objArr;
        this.f48433j = new HashMap();
        int iMo47985a = 0;
        int iMo47986c = 0;
        int i11 = 0;
        while (i10 < abstractC9653xvArr.length) {
            AbstractC9653xv abstractC9653xv = abstractC9653xvArr[i10];
            this.f48431h[i11] = abstractC9653xv;
            this.f48430g[i11] = iMo47985a;
            this.f48429f[i11] = iMo47986c;
            iMo47985a += abstractC9653xv.mo47985a();
            iMo47986c += this.f48431h[i11].mo47986c();
            this.f48433j.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f48427d = iMo47985a;
        this.f48428e = iMo47986c;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: a */
    public final int mo47985a() {
        return this.f48427d;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: c */
    public final int mo47986c() {
        return this.f48428e;
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: p */
    public final int mo49801p(int i10) {
        return m93.m52693N(this.f48429f, i10 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: q */
    public final int mo49802q(int i10) {
        return m93.m52693N(this.f48430g, i10 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: r */
    public final int mo49803r(Object obj) {
        Integer num = (Integer) this.f48433j.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: s */
    public final AbstractC9653xv mo49804s(int i10) {
        return this.f48431h[i10];
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: t */
    public final int mo49805t(int i10) {
        return this.f48429f[i10];
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: u */
    public final int mo49806u(int i10) {
        return this.f48430g[i10];
    }

    @Override // com.google.android.gms.internal.ads.xi5
    /* JADX INFO: renamed from: v */
    public final Object mo49807v(int i10) {
        return this.f48432i[i10];
    }

    /* JADX INFO: renamed from: y */
    public final List m49808y() {
        return Arrays.asList(this.f48431h);
    }

    /* JADX INFO: renamed from: z */
    public final gn5 m49809z(g06 g06Var) {
        AbstractC9653xv[] abstractC9653xvArr = this.f48431h;
        AbstractC9653xv[] abstractC9653xvArr2 = new AbstractC9653xv[abstractC9653xvArr.length];
        for (int i10 = 0; i10 < abstractC9653xvArr.length; i10++) {
            abstractC9653xvArr2[i10] = new fn5(this, abstractC9653xvArr[i10]);
        }
        return new gn5(abstractC9653xvArr2, this.f48432i, g06Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gn5(Collection collection, g06 g06Var) {
        AbstractC9653xv[] abstractC9653xvArr = new AbstractC9653xv[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            abstractC9653xvArr[i11] = ((nm5) it.next()).mo49778p();
            i11++;
        }
        Object[] objArr = new Object[collection.size()];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr[i10] = ((nm5) it2.next()).mo49777k();
            i10++;
        }
        this(abstractC9653xvArr, objArr, g06Var);
    }
}
