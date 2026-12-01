package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class m95 extends n75 implements RandomAccess, t95, za5 {

    /* JADX INFO: renamed from: d */
    public static final int[] f52504d;

    /* JADX INFO: renamed from: e */
    public static final m95 f52505e;

    /* JADX INFO: renamed from: b */
    public int[] f52506b;

    /* JADX INFO: renamed from: c */
    public int f52507c;

    static {
        int[] iArr = new int[0];
        f52504d = iArr;
        f52505e = new m95(iArr, 0, false);
    }

    public m95() {
        this(f52504d, 0, true);
    }

    /* JADX INFO: renamed from: h */
    public static m95 m52745h() {
        return f52505e;
    }

    @Override // com.google.android.gms.internal.ads.t95
    /* JADX INFO: renamed from: B */
    public final void mo52746B(int i10) {
        m53305g();
        int i11 = this.f52507c;
        int length = this.f52506b.length;
        if (i11 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f52506b, 0, iArr, 0, this.f52507c);
            this.f52506b = iArr;
        }
        int[] iArr2 = this.f52506b;
        int i12 = this.f52507c;
        this.f52507c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f52507c)) {
            C17356a.m84810a(m52752q(i10));
            return;
        }
        int i12 = i10 + 1;
        int[] iArr = this.f52506b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f52506b, 0, iArr2, 0, i10);
            System.arraycopy(this.f52506b, i10, iArr2, i12, this.f52507c - i10);
            this.f52506b = iArr2;
        }
        this.f52506b[i10] = iIntValue;
        this.f52507c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m53305g();
        collection.getClass();
        if (!(collection instanceof m95)) {
            return super.addAll(collection);
        }
        m95 m95Var = (m95) collection;
        int i10 = m95Var.f52507c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f52507c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f52506b;
        if (i12 > iArr.length) {
            this.f52506b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(m95Var.f52506b, 0, this.f52506b, this.f52507c, m95Var.f52507c);
        this.f52507c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final t95 mo46118d(int i10) {
        if (i10 >= this.f52507c) {
            return new m95(i10 == 0 ? f52504d : Arrays.copyOf(this.f52506b, i10), this.f52507c, true);
        }
        C18246q0.m88765a();
        return null;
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
        if (!(obj instanceof m95)) {
            return super.equals(obj);
        }
        m95 m95Var = (m95) obj;
        if (this.f52507c != m95Var.f52507c) {
            return false;
        }
        int[] iArr = m95Var.f52506b;
        for (int i10 = 0; i10 < this.f52507c; i10++) {
            if (this.f52506b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m52751o(i10);
        return Integer.valueOf(this.f52506b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f52507c; i11++) {
            i10 = (i10 * 31) + this.f52506b[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final int m52748i(int i10) {
        m52751o(i10);
        return this.f52506b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f52507c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f52506b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m52749j(int i10, int i11) {
        m53305g();
        m52751o(i10);
        int[] iArr = this.f52506b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    /* JADX INFO: renamed from: m */
    public final void m52750m(int i10) {
        int length = this.f52506b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f52506b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f52506b = Arrays.copyOf(this.f52506b, length);
    }

    /* JADX INFO: renamed from: o */
    public final void m52751o(int i10) {
        if (i10 < 0 || i10 >= this.f52507c) {
            C17356a.m84810a(m52752q(i10));
        }
    }

    /* JADX INFO: renamed from: q */
    public final String m52752q(int i10) {
        int i11 = this.f52507c;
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
        m52751o(i10);
        int[] iArr = this.f52506b;
        int i11 = iArr[i10];
        int i12 = this.f52507c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f52507c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m53305g();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.f52506b;
        System.arraycopy(iArr, i11, iArr, i10, this.f52507c - i11);
        this.f52507c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        return Integer.valueOf(m52749j(i10, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f52507c;
    }

    public m95(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f52506b = iArr;
        this.f52507c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        mo52746B(((Integer) obj).intValue());
        return true;
    }
}
