package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum mb3 implements p95 {
    SCAR_REQUEST_TYPE_ADMOB(0),
    SCAR_REQUEST_TYPE_UNSPECIFIED(-1),
    SCAR_REQUEST_TYPE_INBOUND_MEDIATION(1),
    SCAR_REQUEST_TYPE_GBID(2),
    SCAR_REQUEST_TYPE_GOLDENEYE(3),
    SCAR_REQUEST_TYPE_YAVIN(4),
    SCAR_REQUEST_TYPE_UNITY(5),
    SCAR_REQUEST_TYPE_PAW(6),
    SCAR_REQUEST_TYPE_GUILDER(7),
    SCAR_REQUEST_TYPE_GAM_S2S(8),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f52544a;

    mb3(int i10) {
        this.f52544a = i10;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this == UNRECOGNIZED ? x95.m57777a() : this.f52544a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f52544a);
    }
}
