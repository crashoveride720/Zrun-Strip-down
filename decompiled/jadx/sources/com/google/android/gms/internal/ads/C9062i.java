package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i */
/* JADX INFO: loaded from: classes4.dex */
public class C9062i implements InterfaceC9248n0 {

    /* JADX INFO: renamed from: f */
    public static final Comparator f49548f = new Comparator() { // from class: com.google.android.gms.internal.ads.h
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return Integer.compare(((lv5) obj2).f52275j, ((lv5) obj).f52275j);
        }
    };

    /* JADX INFO: renamed from: a */
    public final C9691yw f49549a;

    /* JADX INFO: renamed from: b */
    public final int f49550b;

    /* JADX INFO: renamed from: c */
    public final int[] f49551c;

    /* JADX INFO: renamed from: d */
    public final lv5[] f49552d;

    /* JADX INFO: renamed from: e */
    public int f49553e;

    public C9062i(C9691yw c9691yw, int[] iArr, int i10, Comparator comparator) {
        lv5[] lv5VarArr;
        int length = iArr.length;
        g64.m49637h(length > 0);
        c9691yw.getClass();
        this.f49549a = c9691yw;
        this.f49550b = length;
        this.f49552d = new lv5[length];
        int i11 = 0;
        while (true) {
            int length2 = iArr.length;
            lv5VarArr = this.f49552d;
            if (i11 >= length2) {
                break;
            }
            lv5VarArr[i11] = c9691yw.m58391a(iArr[i11]);
            i11++;
        }
        comparator.getClass();
        Arrays.sort(lv5VarArr, comparator);
        this.f49551c = new int[this.f49550b];
        for (int i12 = 0; i12 < this.f49550b; i12++) {
            this.f49551c[i12] = c9691yw.m58392b(this.f49552d[i12]);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9248n0
    /* JADX INFO: renamed from: H0 */
    public final int mo50506H0() {
        return this.f49551c[0];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: b */
    public final lv5 mo50507b(int i10) {
        return this.f49552d[i10];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: c */
    public final int mo50508c(int i10) {
        return this.f49551c[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C9062i c9062i = (C9062i) obj;
            if (this.f49549a.equals(c9062i.f49549a) && Arrays.equals(this.f49551c, c9062i.f49551c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f49553e;
        if (i10 != 0) {
            return i10;
        }
        int iIdentityHashCode = (System.identityHashCode(this.f49549a) * 31) + Arrays.hashCode(this.f49551c);
        this.f49553e = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: i */
    public final int mo50509i() {
        return this.f49551c.length;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: k */
    public final C9691yw mo50510k() {
        return this.f49549a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: r0 */
    public final int mo50511r0(int i10) {
        for (int i11 = 0; i11 < this.f49550b; i11++) {
            if (this.f49551c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9248n0
    public final lv5 zzc() {
        return this.f49552d[0];
    }
}
