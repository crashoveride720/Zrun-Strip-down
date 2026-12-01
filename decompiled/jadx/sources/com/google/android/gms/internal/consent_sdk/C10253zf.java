package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.zf */
/* JADX INFO: loaded from: classes4.dex */
public final class C10253zf extends AbstractC9972le implements RandomAccess, InterfaceC9791cg {

    /* JADX INFO: renamed from: d */
    public static final int[] f62203d;

    /* JADX INFO: renamed from: e */
    public static final C10253zf f62204e;

    /* JADX INFO: renamed from: b */
    public int[] f62205b;

    /* JADX INFO: renamed from: c */
    public int f62206c;

    static {
        int[] iArr = new int[0];
        f62203d = iArr;
        f62204e = new C10253zf(iArr, 0, false);
    }

    public C10253zf() {
        this(f62203d, 0, true);
    }

    /* JADX INFO: renamed from: h */
    public static C10253zf m59499h() {
        return f62204e;
    }

    /* JADX INFO: renamed from: i */
    public static int m59500i(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: B */
    public final void m59501B(int i10) {
        if (i10 < 0 || i10 >= this.f62206c) {
            C17356a.m84810a(m59503j(i10));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9812dg
    /* JADX INFO: renamed from: T0 */
    public final /* bridge */ /* synthetic */ InterfaceC9812dg mo58956T0(int i10) {
        if (i10 >= this.f62206c) {
            return new C10253zf(i10 == 0 ? f62203d : Arrays.copyOf(this.f62205b, i10), this.f62206c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        m59185e();
        if (i10 < 0 || i10 > (i11 = this.f62206c)) {
            C17356a.m84810a(m59503j(i10));
            return;
        }
        int i12 = i10 + 1;
        int[] iArr = this.f62205b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[m59500i(length)];
            System.arraycopy(this.f62205b, 0, iArr2, 0, i10);
            System.arraycopy(this.f62205b, i10, iArr2, i12, this.f62206c - i10);
            this.f62205b = iArr2;
        }
        this.f62205b[i10] = iIntValue;
        this.f62206c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m59185e();
        Charset charset = C9833eg.f61743a;
        collection.getClass();
        if (!(collection instanceof C10253zf)) {
            return super.addAll(collection);
        }
        C10253zf c10253zf = (C10253zf) collection;
        int i10 = c10253zf.f62206c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f62206c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f62205b;
        if (i12 > iArr.length) {
            this.f62205b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c10253zf.f62205b, 0, this.f62205b, this.f62206c, c10253zf.f62206c);
        this.f62206c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10253zf)) {
            return super.equals(obj);
        }
        C10253zf c10253zf = (C10253zf) obj;
        if (this.f62206c != c10253zf.f62206c) {
            return false;
        }
        int[] iArr = c10253zf.f62205b;
        for (int i10 = 0; i10 < this.f62206c; i10++) {
            if (this.f62205b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int m59502g(int i10) {
        m59501B(i10);
        return this.f62205b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m59501B(i10);
        return Integer.valueOf(this.f62205b[i10]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f62206c; i11++) {
            i10 = (i10 * 31) + this.f62205b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f62206c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f62205b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final String m59503j(int i10) {
        return "Index:" + i10 + ", Size:" + this.f62206c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m59185e();
        m59501B(i10);
        int[] iArr = this.f62205b;
        int i11 = iArr[i10];
        int i12 = this.f62206c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f62206c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m59185e();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.f62205b;
        System.arraycopy(iArr, i11, iArr, i10, this.f62206c - i11);
        this.f62206c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m59185e();
        m59501B(i10);
        int[] iArr = this.f62205b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f62206c;
    }

    public C10253zf(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f62205b = iArr;
        this.f62206c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m59185e();
        int i10 = this.f62206c;
        int length = this.f62205b.length;
        if (i10 == length) {
            int[] iArr = new int[m59500i(length)];
            System.arraycopy(this.f62205b, 0, iArr, 0, this.f62206c);
            this.f62205b = iArr;
        }
        int[] iArr2 = this.f62205b;
        int i11 = this.f62206c;
        this.f62206c = i11 + 1;
        iArr2[i11] = iIntValue;
        return true;
    }
}
