package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public final class i06 {

    /* JADX INFO: renamed from: c */
    public final ev1 f49570c;

    /* JADX INFO: renamed from: b */
    public final SparseArray f49569b = new SparseArray();

    /* JADX INFO: renamed from: a */
    public int f49568a = -1;

    public i06(ev1 ev1Var) {
        this.f49570c = ev1Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m50546a(int i10) {
        SparseArray sparseArray;
        if (this.f49568a == -1) {
            this.f49568a = 0;
        }
        while (true) {
            int i11 = this.f49568a;
            if (i11 <= 0 || i10 >= this.f49569b.keyAt(i11)) {
                break;
            }
            this.f49568a--;
        }
        while (true) {
            int i12 = this.f49568a;
            sparseArray = this.f49569b;
            if (i12 >= sparseArray.size() - 1 || i10 < sparseArray.keyAt(this.f49568a + 1)) {
                break;
            }
            this.f49568a++;
        }
        return sparseArray.valueAt(this.f49568a);
    }

    /* JADX INFO: renamed from: b */
    public final void m50547b(int i10, Object obj) {
        if (this.f49568a == -1) {
            g64.m49637h(this.f49569b.size() == 0);
            this.f49568a = 0;
        }
        SparseArray sparseArray = this.f49569b;
        if (sparseArray.size() > 0) {
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            g64.m49630a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                this.f49570c.mo48188a(sparseArray.valueAt(sparseArray.size() - 1));
            }
        }
        sparseArray.append(i10, obj);
    }

    /* JADX INFO: renamed from: c */
    public final Object m50548c() {
        SparseArray sparseArray = this.f49569b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: d */
    public final void m50549d(int i10) {
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.f49569b;
            if (i11 >= sparseArray.size() - 1) {
                return;
            }
            int i12 = i11 + 1;
            if (i10 < sparseArray.keyAt(i12)) {
                return;
            }
            this.f49570c.mo48188a(sparseArray.valueAt(i11));
            sparseArray.removeAt(i11);
            int i13 = this.f49568a;
            if (i13 > 0) {
                this.f49568a = i13 - 1;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m50550e(int i10) {
        SparseArray sparseArray = this.f49569b;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            this.f49570c.mo48188a(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        this.f49568a = sparseArray.size() > 0 ? Math.min(this.f49568a, sparseArray.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: f */
    public final void m50551f() {
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f49569b;
            if (i10 >= sparseArray.size()) {
                this.f49568a = -1;
                sparseArray.clear();
                return;
            } else {
                this.f49570c.mo48188a(sparseArray.valueAt(i10));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m50552g() {
        return this.f49569b.size() == 0;
    }
}
