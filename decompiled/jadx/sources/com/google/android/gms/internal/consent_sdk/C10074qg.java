package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.qg */
/* JADX INFO: loaded from: classes4.dex */
public final class C10074qg extends AbstractC9972le implements RandomAccess, InterfaceC9812dg {

    /* JADX INFO: renamed from: d */
    public static final long[] f62031d;

    /* JADX INFO: renamed from: b */
    public long[] f62032b;

    /* JADX INFO: renamed from: c */
    public int f62033c;

    static {
        long[] jArr = new long[0];
        f62031d = jArr;
        new C10074qg(jArr, 0, false);
    }

    public C10074qg() {
        this(f62031d, 0, true);
    }

    /* JADX INFO: renamed from: h */
    private static int m59295h(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: i */
    private final String m59296i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f62033c;
    }

    /* JADX INFO: renamed from: j */
    private final void m59297j(int i10) {
        if (i10 < 0 || i10 >= this.f62033c) {
            C17356a.m84810a(m59296i(i10));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9812dg
    /* JADX INFO: renamed from: T0 */
    public final /* bridge */ /* synthetic */ InterfaceC9812dg mo58956T0(int i10) {
        if (i10 >= this.f62033c) {
            return new C10074qg(i10 == 0 ? f62031d : Arrays.copyOf(this.f62032b, i10), this.f62033c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m59185e();
        if (i10 < 0 || i10 > (i11 = this.f62033c)) {
            C17356a.m84810a(m59296i(i10));
            return;
        }
        int i12 = i10 + 1;
        long[] jArr = this.f62032b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[m59295h(length)];
            System.arraycopy(this.f62032b, 0, jArr2, 0, i10);
            System.arraycopy(this.f62032b, i10, jArr2, i12, this.f62033c - i10);
            this.f62032b = jArr2;
        }
        this.f62032b[i10] = jLongValue;
        this.f62033c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m59185e();
        Charset charset = C9833eg.f61743a;
        collection.getClass();
        if (!(collection instanceof C10074qg)) {
            return super.addAll(collection);
        }
        C10074qg c10074qg = (C10074qg) collection;
        int i10 = c10074qg.f62033c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f62033c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f62032b;
        if (i12 > jArr.length) {
            this.f62032b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c10074qg.f62032b, 0, this.f62032b, this.f62033c, c10074qg.f62033c);
        this.f62033c = i12;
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
        if (!(obj instanceof C10074qg)) {
            return super.equals(obj);
        }
        C10074qg c10074qg = (C10074qg) obj;
        if (this.f62033c != c10074qg.f62033c) {
            return false;
        }
        long[] jArr = c10074qg.f62032b;
        for (int i10 = 0; i10 < this.f62033c; i10++) {
            if (this.f62032b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final long m59298g(int i10) {
        m59297j(i10);
        return this.f62032b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        m59297j(i10);
        return Long.valueOf(this.f62032b[i10]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f62033c; i11++) {
            long j10 = this.f62032b[i11];
            Charset charset = C9833eg.f61743a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f62033c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f62032b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        m59185e();
        m59297j(i10);
        long[] jArr = this.f62032b;
        long j10 = jArr[i10];
        int i11 = this.f62033c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f62033c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m59185e();
        if (i11 < i10) {
            C17356a.m84810a("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.f62032b;
        System.arraycopy(jArr, i11, jArr, i10, this.f62033c - i11);
        this.f62033c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m59185e();
        m59297j(i10);
        long[] jArr = this.f62032b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f62033c;
    }

    public C10074qg(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f62032b = jArr;
        this.f62033c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m59185e();
        int i10 = this.f62033c;
        int length = this.f62032b.length;
        if (i10 == length) {
            long[] jArr = new long[m59295h(length)];
            System.arraycopy(this.f62032b, 0, jArr, 0, this.f62033c);
            this.f62032b = jArr;
        }
        long[] jArr2 = this.f62032b;
        int i11 = this.f62033c;
        this.f62033c = i11 + 1;
        jArr2[i11] = jLongValue;
        return true;
    }
}
