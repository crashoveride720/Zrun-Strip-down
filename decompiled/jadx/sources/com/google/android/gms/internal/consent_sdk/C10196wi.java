package com.google.android.gms.internal.consent_sdk;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.wi */
/* JADX INFO: loaded from: classes4.dex */
public final class C10196wi implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final Object f62171a;

    public C10196wi(Object obj) {
        this.f62171a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10176vi m59447a(Object obj) {
        if (obj != null) {
            return new C10196wi(obj);
        }
        C3582i.m15514a("instance cannot be null");
        return null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final Object mo58863p() {
        return this.f62171a;
    }
}
