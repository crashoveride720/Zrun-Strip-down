package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ce */
/* JADX INFO: loaded from: classes4.dex */
public final class C8853ce implements InterfaceC8919e6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8919e6 f45260a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9709zd f45261b;

    /* JADX INFO: renamed from: c */
    public final SparseArray f45262c = new SparseArray();

    /* JADX INFO: renamed from: d */
    public boolean f45263d;

    public C8853ce(InterfaceC8919e6 interfaceC8919e6, InterfaceC9709zd interfaceC9709zd) {
        this.f45260a = interfaceC8919e6;
        this.f45261b = interfaceC9709zd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: w */
    public final void mo46051w() {
        this.f45260a.mo46051w();
        if (!this.f45263d) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f45262c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            ((C8927ee) sparseArray.valueAt(i10)).m48678h(true);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: y */
    public final InterfaceC9293o7 mo46052y(int i10, int i11) {
        if (i11 != 3 && i11 != 5) {
            this.f45263d = true;
        }
        if (i11 != 3) {
            return this.f45260a.mo46052y(i10, i11);
        }
        SparseArray sparseArray = this.f45262c;
        C8927ee c8927ee = (C8927ee) sparseArray.get(i10);
        if (c8927ee != null) {
            return c8927ee;
        }
        C8927ee c8927ee2 = new C8927ee(this.f45260a.mo46052y(i10, 3), this.f45261b);
        sparseArray.put(i10, c8927ee2);
        return c8927ee2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: z */
    public final void mo46053z(InterfaceC8920e7 interfaceC8920e7) {
        this.f45260a.mo46053z(interfaceC8920e7);
    }
}
