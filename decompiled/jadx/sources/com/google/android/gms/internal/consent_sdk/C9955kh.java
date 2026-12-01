package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import org.bouncycastle.util.C17356a;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.kh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9955kh extends AbstractC9972le implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f61890d;

    /* JADX INFO: renamed from: e */
    public static final C9955kh f61891e;

    /* JADX INFO: renamed from: b */
    public Object[] f61892b;

    /* JADX INFO: renamed from: c */
    public int f61893c;

    static {
        Object[] objArr = new Object[0];
        f61890d = objArr;
        f61891e = new C9955kh(objArr, 0, false);
    }

    public C9955kh(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f61892b = objArr;
        this.f61893c = i10;
    }

    /* JADX INFO: renamed from: g */
    public static C9955kh m59176g() {
        return f61891e;
    }

    /* JADX INFO: renamed from: h */
    private static int m59177h(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: i */
    private final String m59178i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f61893c;
    }

    /* JADX INFO: renamed from: j */
    private final void m59179j(int i10) {
        if (i10 < 0 || i10 >= this.f61893c) {
            C17356a.m84810a(m59178i(i10));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9812dg
    /* JADX INFO: renamed from: T0 */
    public final /* bridge */ /* synthetic */ InterfaceC9812dg mo58956T0(int i10) {
        if (i10 >= this.f61893c) {
            return new C9955kh(i10 == 0 ? f61890d : Arrays.copyOf(this.f61892b, i10), this.f61893c, true);
        }
        C18246q0.m88765a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        m59185e();
        if (i10 < 0 || i10 > (i11 = this.f61893c)) {
            C17356a.m84810a(m59178i(i10));
            return;
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f61892b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[m59177h(length)];
            System.arraycopy(this.f61892b, 0, objArr2, 0, i10);
            System.arraycopy(this.f61892b, i10, objArr2, i12, this.f61893c - i10);
            this.f61892b = objArr2;
        }
        this.f61892b[i10] = obj;
        this.f61893c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        m59179j(i10);
        return this.f61892b[i10];
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9972le, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m59185e();
        m59179j(i10);
        Object[] objArr = this.f61892b;
        Object obj = objArr[i10];
        int i11 = this.f61893c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f61893c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        m59185e();
        m59179j(i10);
        Object[] objArr = this.f61892b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f61893c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m59185e();
        int i10 = this.f61893c;
        int length = this.f61892b.length;
        if (i10 == length) {
            this.f61892b = Arrays.copyOf(this.f61892b, m59177h(length));
        }
        Object[] objArr = this.f61892b;
        int i11 = this.f61893c;
        this.f61893c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
