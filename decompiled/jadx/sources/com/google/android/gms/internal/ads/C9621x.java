package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x */
/* JADX INFO: loaded from: classes4.dex */
public final class C9621x extends k40 {

    /* JADX INFO: renamed from: A */
    public boolean f59446A;

    /* JADX INFO: renamed from: B */
    public boolean f59447B;

    /* JADX INFO: renamed from: C */
    public boolean f59448C;

    /* JADX INFO: renamed from: D */
    public final SparseArray f59449D;

    /* JADX INFO: renamed from: E */
    public final SparseBooleanArray f59450E;

    /* JADX INFO: renamed from: w */
    public boolean f59451w;

    /* JADX INFO: renamed from: x */
    public boolean f59452x;

    /* JADX INFO: renamed from: y */
    public boolean f59453y;

    /* JADX INFO: renamed from: z */
    public boolean f59454z;

    public /* synthetic */ C9621x(C9658y c9658y, byte[] bArr) {
        super(c9658y);
        this.f59451w = c9658y.f60005J;
        this.f59452x = c9658y.f60007L;
        this.f59453y = c9658y.f60009N;
        this.f59454z = c9658y.f60014S;
        this.f59446A = c9658y.f60015T;
        this.f59447B = c9658y.f60016U;
        this.f59448C = c9658y.f60018W;
        SparseArray sparseArrayM58047e = c9658y.m58047e();
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < sparseArrayM58047e.size(); i10++) {
            sparseArray.put(sparseArrayM58047e.keyAt(i10), new HashMap((Map) sparseArrayM58047e.valueAt(i10)));
        }
        this.f59449D = sparseArray;
        this.f59450E = c9658y.m58048f().clone();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ boolean m57657A() {
        return this.f59454z;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ boolean m57658B() {
        return this.f59446A;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ boolean m57659C() {
        return this.f59447B;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ boolean m57660D() {
        return this.f59448C;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ SparseArray m57661E() {
        return this.f59449D;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ SparseBooleanArray m57662F() {
        return this.f59450E;
    }

    /* JADX INFO: renamed from: G */
    public final C9621x m57663G(l50 l50Var) {
        super.m51621a(l50Var);
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final C9621x m57664H(int i10, boolean z10) {
        SparseBooleanArray sparseBooleanArray = this.f59450E;
        if (sparseBooleanArray.get(i10) == z10) {
            return this;
        }
        if (z10) {
            sparseBooleanArray.put(i10, true);
            return this;
        }
        sparseBooleanArray.delete(i10);
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ boolean m57665I() {
        return this.f59451w;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ boolean m57666y() {
        return this.f59452x;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ boolean m57667z() {
        return this.f59453y;
    }

    public C9621x() {
        this.f59449D = new SparseArray();
        this.f59450E = new SparseBooleanArray();
        this.f59451w = true;
        this.f59452x = true;
        this.f59453y = true;
        this.f59454z = true;
        this.f59446A = true;
        this.f59447B = true;
        this.f59448C = true;
    }
}
