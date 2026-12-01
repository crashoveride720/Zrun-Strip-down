package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class bb5 extends n75 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d */
    public static final Object[] f44386d;

    /* JADX INFO: renamed from: e */
    public static final bb5 f44387e;

    /* JADX INFO: renamed from: b */
    public Object[] f44388b;

    /* JADX INFO: renamed from: c */
    public int f44389c;

    static {
        Object[] objArr = new Object[0];
        f44386d = objArr;
        f44387e = new bb5(objArr, 0, false);
    }

    public bb5() {
        this(f44386d, 0, true);
    }

    /* JADX INFO: renamed from: h */
    public static bb5 m46904h() {
        return f44387e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f44389c)) {
            C17356a.m84810a(m46907m(i10));
            return;
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f44388b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f44388b, 0, objArr2, 0, i10);
            System.arraycopy(this.f44388b, i10, objArr2, i12, this.f44389c - i10);
            this.f44388b = objArr2;
        }
        this.f44388b[i10] = obj;
        this.f44389c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ w95 mo46118d(int i10) {
        if (i10 >= this.f44389c) {
            return new bb5(i10 == 0 ? f44386d : Arrays.copyOf(this.f44388b, i10), this.f44389c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f44389c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof bb5)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f44388b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        bb5 bb5Var = (bb5) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f44388b[i12].equals(bb5Var.f44388b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m46906j(i10);
        return this.f44388b[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f44389c;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f44388b[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m46905i(int i10) {
        int length = this.f44388b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f44388b = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f44388b = Arrays.copyOf(this.f44388b, length);
    }

    /* JADX INFO: renamed from: j */
    public final void m46906j(int i10) {
        if (i10 < 0 || i10 >= this.f44389c) {
            C17356a.m84810a(m46907m(i10));
        }
    }

    /* JADX INFO: renamed from: m */
    public final String m46907m(int i10) {
        int i11 = this.f44389c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 13 + String.valueOf(i11).length());
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m53305g();
        m46906j(i10);
        Object[] objArr = this.f44388b;
        Object obj = objArr[i10];
        int i11 = this.f44389c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f44389c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m53305g();
        m46906j(i10);
        Object[] objArr = this.f44388b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f44389c;
    }

    public bb5(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f44388b = objArr;
        this.f44389c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m53305g();
        int i10 = this.f44389c;
        int length = this.f44388b.length;
        if (i10 == length) {
            this.f44388b = Arrays.copyOf(this.f44388b, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f44388b;
        int i11 = this.f44389c;
        this.f44389c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
