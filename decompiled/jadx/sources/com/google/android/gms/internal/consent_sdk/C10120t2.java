package com.google.android.gms.internal.consent_sdk;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.t2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10120t2 extends AbstractC10140u2 {

    /* JADX INFO: renamed from: c */
    public final transient int f62120c;

    /* JADX INFO: renamed from: d */
    public final transient int f62121d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC10140u2 f62122e;

    public C10120t2(AbstractC10140u2 abstractC10140u2, int i10, int i11) {
        Objects.requireNonNull(abstractC10140u2);
        this.f62122e = abstractC10140u2;
        this.f62120c = i10;
        this.f62121d = i11;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: g */
    public final int mo59311g() {
        return this.f62122e.mo59312h() + this.f62120c + this.f62121d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C9901i2.m59116a(i10, this.f62121d, "index");
        return this.f62122e.get(i10 + this.f62120c);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: h */
    public final int mo59312h() {
        return this.f62122e.mo59312h() + this.f62120c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: i */
    public final Object[] mo59313i() {
        return this.f62122e.mo59313i();
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10140u2
    /* JADX INFO: renamed from: j */
    public final AbstractC10140u2 subList(int i10, int i11) {
        C9901i2.m59118c(i10, i11, this.f62121d);
        int i12 = this.f62120c;
        return this.f62122e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f62121d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10140u2, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
