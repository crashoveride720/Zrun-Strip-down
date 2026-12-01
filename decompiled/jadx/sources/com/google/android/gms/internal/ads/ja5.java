package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ja5 extends n75 implements RandomAccess, v95, za5 {

    /* JADX INFO: renamed from: d */
    public static final long[] f50695d;

    /* JADX INFO: renamed from: e */
    public static final ja5 f50696e;

    /* JADX INFO: renamed from: b */
    public long[] f50697b;

    /* JADX INFO: renamed from: c */
    public int f50698c;

    static {
        long[] jArr = new long[0];
        f50695d = jArr;
        f50696e = new ja5(jArr, 0, false);
    }

    public ja5() {
        this(f50695d, 0, true);
    }

    /* JADX INFO: renamed from: j */
    public static ja5 m51206j() {
        return f50696e;
    }

    /* JADX INFO: renamed from: m */
    private final void m51207m(int i10) {
        if (i10 < 0 || i10 >= this.f50698c) {
            C17356a.m84810a(m51208o(i10));
        }
    }

    /* JADX INFO: renamed from: o */
    private final String m51208o(int i10) {
        int i11 = this.f50698c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 13 + String.valueOf(i11).length());
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public final void m51209B(int i10) {
        int length = this.f50697b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f50697b = new long[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f50697b = Arrays.copyOf(this.f50697b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f50698c)) {
            C17356a.m84810a(m51208o(i10));
            return;
        }
        int i12 = i10 + 1;
        long[] jArr = this.f50697b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f50697b, 0, jArr2, 0, i10);
            System.arraycopy(this.f50697b, i10, jArr2, i12, this.f50698c - i10);
            this.f50697b = jArr2;
        }
        this.f50697b[i10] = jLongValue;
        this.f50698c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m53305g();
        collection.getClass();
        if (!(collection instanceof ja5)) {
            return super.addAll(collection);
        }
        ja5 ja5Var = (ja5) collection;
        int i10 = ja5Var.f50698c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f50698c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f50697b;
        if (i12 > jArr.length) {
            this.f50697b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(ja5Var.f50697b, 0, this.f50697b, this.f50698c, ja5Var.f50698c);
        this.f50698c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final v95 mo46118d(int i10) {
        if (i10 >= this.f50698c) {
            return new ja5(i10 == 0 ? f50695d : Arrays.copyOf(this.f50697b, i10), this.f50698c, true);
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
        if (!(obj instanceof ja5)) {
            return super.equals(obj);
        }
        ja5 ja5Var = (ja5) obj;
        if (this.f50698c != ja5Var.f50698c) {
            return false;
        }
        long[] jArr = ja5Var.f50697b;
        for (int i10 = 0; i10 < this.f50698c; i10++) {
            if (this.f50697b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.v95
    /* JADX INFO: renamed from: f */
    public final void mo51211f(long j10) {
        m53305g();
        int i10 = this.f50698c;
        int length = this.f50697b.length;
        if (i10 == length) {
            long[] jArr = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f50697b, 0, jArr, 0, this.f50698c);
            this.f50697b = jArr;
        }
        long[] jArr2 = this.f50697b;
        int i11 = this.f50698c;
        this.f50698c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m51207m(i10);
        return Long.valueOf(this.f50697b[i10]);
    }

    /* JADX INFO: renamed from: h */
    public final long m51212h(int i10) {
        m51207m(i10);
        return this.f50697b[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f50698c; i11++) {
            long j10 = this.f50697b[i11];
            byte[] bArr = x95.f59669a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final long m51213i(int i10, long j10) {
        m53305g();
        m51207m(i10);
        long[] jArr = this.f50697b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f50698c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f50697b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m53305g();
        m51207m(i10);
        long[] jArr = this.f50697b;
        long j10 = jArr[i10];
        int i11 = this.f50698c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f50698c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m53305g();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.f50697b;
        System.arraycopy(jArr, i11, jArr, i10, this.f50698c - i11);
        this.f50698c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        return Long.valueOf(m51213i(i10, ((Long) obj).longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f50698c;
    }

    public ja5(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f50697b = jArr;
        this.f50698c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        mo51211f(((Long) obj).longValue());
        return true;
    }
}
