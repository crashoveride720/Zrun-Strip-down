package com.watchchat.whatsapp.sdk;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaAuthorizationStatus {
    public final boolean nativeLicenseRequired;
    public final int nativeLicenseVersion;
    public final Long nextRenewalMillis;
    public final String policyId;
    public final Long remainingMillis;
    public final boolean renewalRequired;
    public final String requirementPolicyRevision;
    public final boolean verified;

    public WaAuthorizationStatus(boolean z10, int i10, String str, boolean z11, Long l10, Long l11, boolean z12, String str2) {
        if ((l10 != null && l10.longValue() < 0) || (l11 != null && l11.longValue() < 0)) {
            C16412h0.m82600a("negative authorization observation");
            throw null;
        }
        this.verified = z10;
        this.nativeLicenseVersion = i10;
        this.policyId = str == null ? "" : str;
        this.renewalRequired = z11;
        this.remainingMillis = l10;
        this.nextRenewalMillis = l11;
        this.nativeLicenseRequired = z12;
        this.requirementPolicyRevision = str2 == null ? "" : str2;
    }

    public WaAuthorizationStatus(boolean z10, int i10, String str, boolean z11, Long l10, Long l11) {
        this(z10, i10, str, z11, l10, l11, i10 != 6, "");
    }
}
