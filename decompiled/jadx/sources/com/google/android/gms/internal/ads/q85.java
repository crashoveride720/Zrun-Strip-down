package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class q85 extends n75 implements RandomAccess, o95, za5 {

    /* JADX INFO: renamed from: d */
    public static final double[] f54866d;

    /* JADX INFO: renamed from: e */
    public static final q85 f54867e;

    /* JADX INFO: renamed from: b */
    public double[] f54868b;

    /* JADX INFO: renamed from: c */
    public int f54869c;

    static {
        double[] dArr = new double[0];
        f54866d = dArr;
        f54867e = new q85(dArr, 0, false);
    }

    public q85() {
        this(f54866d, 0, true);
    }

    /* JADX INFO: renamed from: m */
    private final void m54626m(int i10) {
        if (i10 < 0 || i10 >= this.f54869c) {
            C17356a.m84810a(m54631o(i10));
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m54627B(int i10) {
        int length = this.f54868b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f54868b = new double[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f54868b = Arrays.copyOf(this.f54868b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f54869c)) {
            C17356a.m84810a(m54631o(i10));
            return;
        }
        int i12 = i10 + 1;
        double[] dArr = this.f54868b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f54868b, 0, dArr2, 0, i10);
            System.arraycopy(this.f54868b, i10, dArr2, i12, this.f54869c - i10);
            this.f54868b = dArr2;
        }
        this.f54868b[i10] = dDoubleValue;
        this.f54869c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m53305g();
        collection.getClass();
        if (!(collection instanceof q85)) {
            return super.addAll(collection);
        }
        q85 q85Var = (q85) collection;
        int i10 = q85Var.f54869c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f54869c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f54868b;
        if (i12 > dArr.length) {
            this.f54868b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(q85Var.f54868b, 0, this.f54868b, this.f54869c, q85Var.f54869c);
        this.f54869c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q85)) {
            return super.equals(obj);
        }
        q85 q85Var = (q85) obj;
        if (this.f54869c != q85Var.f54869c) {
            return false;
        }
        double[] dArr = q85Var.f54868b;
        for (int i10 = 0; i10 < this.f54869c; i10++) {
            if (Double.doubleToLongBits(this.f54868b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m54626m(i10);
        return Double.valueOf(this.f54868b[i10]);
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final o95 mo46118d(int i10) {
        if (i10 >= this.f54869c) {
            return new q85(i10 == 0 ? f54866d : Arrays.copyOf(this.f54868b, i10), this.f54869c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f54869c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f54868b[i11]);
            byte[] bArr = x95.f59669a;
            i10 = (i10 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final double m54629i(int i10) {
        m54626m(i10);
        return this.f54868b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f54869c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f54868b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m54630j(double d10) {
        m53305g();
        int i10 = this.f54869c;
        int length = this.f54868b.length;
        if (i10 == length) {
            double[] dArr = new double[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f54868b, 0, dArr, 0, this.f54869c);
            this.f54868b = dArr;
        }
        double[] dArr2 = this.f54868b;
        int i11 = this.f54869c;
        this.f54869c = i11 + 1;
        dArr2[i11] = d10;
    }

    /* JADX INFO: renamed from: o */
    public final String m54631o(int i10) {
        int i11 = this.f54869c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 13 + String.valueOf(i11).length());
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m53305g();
        m54626m(i10);
        double[] dArr = this.f54868b;
        double d10 = dArr[i10];
        int i11 = this.f54869c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f54869c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m53305g();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.f54868b;
        System.arraycopy(dArr, i11, dArr, i10, this.f54869c - i11);
        this.f54869c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m53305g();
        m54626m(i10);
        double[] dArr = this.f54868b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54869c;
    }

    public q85(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f54868b = dArr;
        this.f54869c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m54630j(((Double) obj).doubleValue());
        return true;
    }
}
