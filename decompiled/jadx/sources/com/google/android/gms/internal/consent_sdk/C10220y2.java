package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.y2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10220y2 extends AbstractC10160v2 {

    /* JADX INFO: renamed from: h */
    public static final Object[] f62187h;

    /* JADX INFO: renamed from: i */
    public static final C10220y2 f62188i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f62189c;

    /* JADX INFO: renamed from: d */
    public final transient int f62190d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f62191e;

    /* JADX INFO: renamed from: f */
    public final transient int f62192f;

    /* JADX INFO: renamed from: g */
    public final transient int f62193g;

    static {
        Object[] objArr = new Object[0];
        f62187h = objArr;
        f62188i = new C10220y2(objArr, 0, objArr, 0, 0);
    }

    public C10220y2(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f62189c = objArr;
        this.f62190d = i10;
        this.f62191e = objArr2;
        this.f62192f = i11;
        this.f62193g = i12;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f62191e;
            if (objArr.length != 0) {
                int iM59287a = C10060q2.m59287a(obj.hashCode());
                while (true) {
                    int i10 = iM59287a & this.f62192f;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM59287a = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: e */
    public final int mo58861e(Object[] objArr, int i10) {
        Object[] objArr2 = this.f62189c;
        int i11 = this.f62193g;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: g */
    public final int mo59311g() {
        return this.f62193g;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: h */
    public final int mo59312h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10160v2, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f62190d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: i */
    public final Object[] mo59313i() {
        return this.f62189c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return m59390m().listIterator(0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10160v2
    /* JADX INFO: renamed from: o */
    public final AbstractC10140u2 mo59391o() {
        return AbstractC10140u2.m59369m(this.f62189c, this.f62193g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f62193g;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10160v2
    /* JADX INFO: renamed from: t */
    public final boolean mo59392t() {
        return true;
    }
}
