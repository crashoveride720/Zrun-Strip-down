package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class a95 extends n75 implements RandomAccess, s95, za5 {

    /* JADX INFO: renamed from: d */
    public static final float[] f42641d;

    /* JADX INFO: renamed from: e */
    public static final a95 f42642e;

    /* JADX INFO: renamed from: b */
    public float[] f42643b;

    /* JADX INFO: renamed from: c */
    public int f42644c;

    static {
        float[] fArr = new float[0];
        f42641d = fArr;
        f42642e = new a95(fArr, 0, false);
    }

    public a95() {
        this(f42641d, 0, true);
    }

    /* JADX INFO: renamed from: m */
    private final void m46115m(int i10) {
        if (i10 < 0 || i10 >= this.f42644c) {
            C17356a.m84810a(m46116o(i10));
        }
    }

    /* JADX INFO: renamed from: o */
    private final String m46116o(int i10) {
        int i11 = this.f42644c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 13 + String.valueOf(i11).length());
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public final void m46117B(int i10) {
        int length = this.f42643b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f42643b = new float[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f42643b = Arrays.copyOf(this.f42643b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        m53305g();
        if (i10 < 0 || i10 > (i11 = this.f42644c)) {
            C17356a.m84810a(m46116o(i10));
            return;
        }
        int i12 = i10 + 1;
        float[] fArr = this.f42643b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f42643b, 0, fArr2, 0, i10);
            System.arraycopy(this.f42643b, i10, fArr2, i12, this.f42644c - i10);
            this.f42643b = fArr2;
        }
        this.f42643b[i10] = fFloatValue;
        this.f42644c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m53305g();
        collection.getClass();
        if (!(collection instanceof a95)) {
            return super.addAll(collection);
        }
        a95 a95Var = (a95) collection;
        int i10 = a95Var.f42644c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f42644c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f42643b;
        if (i12 > fArr.length) {
            this.f42643b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(a95Var.f42643b, 0, this.f42643b, this.f42644c, a95Var.f42644c);
        this.f42644c = i12;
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
        if (!(obj instanceof a95)) {
            return super.equals(obj);
        }
        a95 a95Var = (a95) obj;
        if (this.f42644c != a95Var.f42644c) {
            return false;
        }
        float[] fArr = a95Var.f42643b;
        for (int i10 = 0; i10 < this.f42644c; i10++) {
            if (Float.floatToIntBits(this.f42643b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m46115m(i10);
        return Float.valueOf(this.f42643b[i10]);
    }

    @Override // com.google.android.gms.internal.ads.w95
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final s95 mo46118d(int i10) {
        if (i10 >= this.f42644c) {
            return new a95(i10 == 0 ? f42641d : Arrays.copyOf(this.f42643b, i10), this.f42644c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f42644c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f42643b[i10]);
        }
        return iFloatToIntBits;
    }

    /* JADX INFO: renamed from: i */
    public final float m46120i(int i10) {
        m46115m(i10);
        return this.f42643b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f42644c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f42643b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m46121j(float f10) {
        m53305g();
        int i10 = this.f42644c;
        int length = this.f42643b.length;
        if (i10 == length) {
            float[] fArr = new float[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f42643b, 0, fArr, 0, this.f42644c);
            this.f42643b = fArr;
        }
        float[] fArr2 = this.f42643b;
        int i11 = this.f42644c;
        this.f42644c = i11 + 1;
        fArr2[i11] = f10;
    }

    @Override // com.google.android.gms.internal.ads.n75, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m53305g();
        m46115m(i10);
        float[] fArr = this.f42643b;
        float f10 = fArr[i10];
        int i11 = this.f42644c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f42644c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m53305g();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.f42643b;
        System.arraycopy(fArr, i11, fArr, i10, this.f42644c - i11);
        this.f42644c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m53305g();
        m46115m(i10);
        float[] fArr = this.f42643b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42644c;
    }

    public a95(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f42643b = fArr;
        this.f42644c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m46121j(((Float) obj).floatValue());
        return true;
    }
}
