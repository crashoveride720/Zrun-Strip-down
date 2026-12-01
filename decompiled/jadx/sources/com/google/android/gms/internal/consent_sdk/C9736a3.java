package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.a3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9736a3 extends AbstractC10160v2 {

    /* JADX INFO: renamed from: c */
    public final transient Object f61634c;

    public C9736a3(Object obj) {
        obj.getClass();
        this.f61634c = obj;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f61634c.equals(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10080r2
    /* JADX INFO: renamed from: e */
    public final int mo58861e(Object[] objArr, int i10) {
        objArr[0] = this.f61634c;
        return 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10160v2, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f61634c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C10180w2(this.f61634c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f61634c.toString() + "]";
    }
}
