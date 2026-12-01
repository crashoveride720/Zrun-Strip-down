package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.s2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10100s2 extends AbstractC10040p2 {

    /* JADX INFO: renamed from: c */
    public final AbstractC10140u2 f62054c;

    public C10100s2(AbstractC10140u2 abstractC10140u2, int i10) {
        super(abstractC10140u2.size(), i10);
        this.f62054c = abstractC10140u2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10040p2
    /* JADX INFO: renamed from: a */
    public final Object mo59246a(int i10) {
        return this.f62054c.get(i10);
    }
}
