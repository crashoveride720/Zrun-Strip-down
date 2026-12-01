package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class s75 extends n75 implements RandomAccess, n95, za5 {

    /* JADX INFO: renamed from: d */
    public static final boolean[] f56282d;

    /* JADX INFO: renamed from: e */
    public static final s75 f56283e;

    /* JADX INFO: renamed from: b */
    public boolean[] f56284b;

    /* JADX INFO: renamed from: c */
    public int f56285c;

    static {
        boolean[] zArr = new boolean[0];
        f56282d = zArr;
        f56283e = new s75(zArr, 0, false);
    }

    public s75() {
        this(f56282d, 0, true);
    }

    /* JADX INFO: renamed from: B */
    private final void m55564B(int i10) {
        if (i10 < 0 || i10 >= this.f56285c) {
            C17356a.m84810a(m55568m(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f56285c)) {
            C17356a.m84810a(m55568m(i10));
            return;
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f56284b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f56284b, 0, zArr2, 0, i10);
            System.arraycopy(this.f56284b, i10, zArr2, i12, this.f56285c - i10);
            this.f56284b = zArr2;
        }
        this.f56284b[i10] = zBooleanValue;
        this.f56285c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m53305g();
        collection.getClass();
        if (!(collection instanceof s75)) {
            return super.addAll(collection);
        }
        s75 s75Var = (s75) collection;
        int i10 = s75Var.f56285c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f56285c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f56284b;
        if (i12 > zArr.length) {
            this.f56284b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(s75Var.f56284b, 0, this.f56284b, this.f56285c, s75Var.f56285c);
        this.f56285c = i12;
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
        if (!(obj instanceof s75)) {
            return super.equals(obj);
        }
        s75 s75Var = (s75) obj;
        if (this.f56285c != s75Var.f56285c) {
            return false;
        }
        boolean[] zArr = s75Var.f56284b;
        for (int i10 = 0; i10 < this.f56285c; i10++) {
            if (this.f56284b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m55564B(i10);
        return Boolean.valueOf(this.f56284b[i10]);
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final n95 mo46118d(int i10) {
        if (i10 >= this.f56285c) {
            return new s75(i10 == 0 ? f56282d : Arrays.copyOf(this.f56284b, i10), this.f56285c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM57778b = 1;
        for (int i10 = 0; i10 < this.f56285c; i10++) {
            iM57778b = (iM57778b * 31) + x95.m57778b(this.f56284b[i10]);
        }
        return iM57778b;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m55566i(int i10) {
        m55564B(i10);
        return this.f56284b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f56285c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f56284b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m55567j(boolean z10) {
        m53305g();
        int i10 = this.f56285c;
        int length = this.f56284b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f56284b, 0, zArr, 0, this.f56285c);
            this.f56284b = zArr;
        }
        boolean[] zArr2 = this.f56284b;
        int i11 = this.f56285c;
        this.f56285c = i11 + 1;
        zArr2[i11] = z10;
    }

    /* JADX INFO: renamed from: m */
    public final String m55568m(int i10) {
        int i11 = this.f56285c;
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
        m55564B(i10);
        boolean[] zArr = this.f56284b;
        boolean z10 = zArr[i10];
        int i11 = this.f56285c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f56285c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m53305g();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.f56284b;
        System.arraycopy(zArr, i11, zArr, i10, this.f56285c - i11);
        this.f56285c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m53305g();
        m55564B(i10);
        boolean[] zArr = this.f56284b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56285c;
    }

    public s75(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f56284b = zArr;
        this.f56285c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m55567j(((Boolean) obj).booleanValue());
        return true;
    }
}
