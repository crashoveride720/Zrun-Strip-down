package com.google.android.gms.internal.consent_sdk;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.x2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10200x2 extends AbstractC10140u2 {

    /* JADX INFO: renamed from: e */
    public static final AbstractC10140u2 f62178e = new C10200x2(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f62179c;

    /* JADX INFO: renamed from: d */
    public final transient int f62180d;

    public C10200x2(Object[] objArr, int i10) {
        this.f62179c = objArr;
        this.f62180d = i10;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10140u2, com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: e */
    public final int mo58861e(Object[] objArr, int i10) {
        Object[] objArr2 = this.f62179c;
        int i11 = this.f62180d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: g */
    public final int mo59311g() {
        return this.f62180d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C9901i2.m59116a(i10, this.f62180d, "index");
        Object obj = this.f62179c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: h */
    public final int mo59312h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: i */
    public final Object[] mo59313i() {
        return this.f62179c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f62180d;
    }
}
