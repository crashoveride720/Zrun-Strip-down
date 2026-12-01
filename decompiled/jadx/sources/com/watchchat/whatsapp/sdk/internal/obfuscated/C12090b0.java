package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.DirectAuthorization;
import com.watchchat.whatsapp.sdk.WaAuthorizationStatus;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaInstallationIdentity;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12090b0 implements DirectAuthorization.NativeLeaseBinding, InterfaceC12091c {

    /* JADX INFO: renamed from: a */
    public final WaTypes.AccountSlot f69074a;

    /* JADX INFO: renamed from: b */
    public final WaEnvironment f69075b;

    /* JADX INFO: renamed from: c */
    public final C12103i f69076c;

    /* JADX INFO: renamed from: d */
    public final Context f69077d;

    /* JADX INFO: renamed from: e */
    public final DirectAuthorization f69078e;

    /* JADX INFO: renamed from: f */
    public volatile int f69079f;

    /* JADX INFO: renamed from: g */
    public volatile String f69080g = "wa-lease-600000-120000-v1";

    /* JADX INFO: renamed from: h */
    public volatile String f69081h = "";

    /* JADX INFO: renamed from: i */
    public volatile String f69082i = "";

    /* JADX INFO: renamed from: j */
    public volatile boolean f69083j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f69084k;

    public C12090b0(Context context, WaEnvironment waEnvironment, DirectAuthorization directAuthorization, WaTypes.AccountSlot accountSlot) {
        this.f69074a = accountSlot;
        this.f69075b = waEnvironment;
        this.f69077d = context;
        this.f69078e = directAuthorization;
        this.f69079f = directAuthorization == null ? 2 : 3;
        this.f69076c = new C12103i(context, waEnvironment, true);
    }

    /* JADX INFO: renamed from: a */
    public static JsonObject m66502a(String str) {
        WaErrorCode waErrorCode;
        long j10;
        JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
        if (asJsonObject.has("ok") && asJsonObject.get("ok").getAsBoolean()) {
            return asJsonObject;
        }
        String asString = asJsonObject.has("code") ? asJsonObject.get("code").getAsString() : "E_NATIVE_AUTH_REQUIRED";
        if (asString.startsWith("E_NATIVE_AUTH_MODE_") && !asString.equals("E_NATIVE_AUTH_MODE_IDENTITY")) {
            throw new WaException(WaErrorCode.NOT_READY, asString, true, 3000L, null);
        }
        boolean zEquals = asString.equals("E_NATIVE_AUTH_EXPIRED");
        boolean z10 = asString.equals("E_NATIVE_AUTH_BUSY") || asString.equals("E_NATIVE_AUTH_STOP_PENDING") || asString.equals("E_NATIVE_AUTH_OWNER_BUSY") || asString.equals("E_NATIVE_AUTH_SHUTDOWN");
        boolean z11 = asString.equals("E_NATIVE_AUTH_STORAGE") || asString.equals("E_NATIVE_AUTH_FENCE");
        boolean z12 = z10;
        if (zEquals) {
            waErrorCode = WaErrorCode.NETWORK;
        } else {
            waErrorCode = (z12 || z11) ? WaErrorCode.NOT_READY : WaErrorCode.UNAUTHORIZED;
        }
        boolean z13 = zEquals || z12;
        if (zEquals) {
            j10 = 1000;
        } else {
            j10 = z12 ? 3000L : 0L;
        }
        throw new WaException(waErrorCode, asString, z13, j10, null);
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final String authorizationModeChallenge(String str) {
        if (this.f69078e == null) {
            return null;
        }
        JsonObject jsonObjectM66503a = m66503a();
        if (this.f69084k) {
            return m66502a(NativeWaPoc.nativeAuthorizationModeChallenge(this.f69074a.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId), jsonObjectM66503a.get("client_device_id").getAsString(), jsonObjectM66503a.get("accountEpoch").getAsString(), jsonObjectM66503a.get("installationGeneration").getAsString(), this.f69074a.deviceMac, this.f69080g, this.f69081h, str)).get("request").getAsString();
        }
        return null;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final boolean authorizationModePolling() {
        if (this.f69078e != null) {
            return !this.f69083j || this.f69084k;
        }
        return false;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final String challenge() {
        int i10;
        String strNativeLicenseChallengeV4;
        if (this.f69078e == null) {
            return m66502a(NativeWaPoc.nativeLicenseChallenge(this.f69074a.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId))).get("challenge").getAsString();
        }
        JsonObject jsonObjectM66503a = m66503a();
        String str = WaInstallationIdentity.getOrCreate(this.f69077d).clientDeviceId;
        boolean zHas = jsonObjectM66503a.has("whatsappNativeLease");
        String asString = zHas ? jsonObjectM66503a.getAsJsonObject("whatsappNativeLease").get("policyId").getAsString() : "";
        boolean zEquals = (this.f69075b == WaEnvironment.PRODUCTION ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1").equals(asString);
        if (("wa-test-no-renewal-v1".equals(asString) || "wa-production-no-renewal-v1".equals(asString)) && !zEquals) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_NATIVE_AUTH_ENVIRONMENT");
            return null;
        }
        boolean z10 = "wa-lease-3600000-900000-v1".equals(asString) || zEquals;
        if (zEquals) {
            i10 = 5;
        } else {
            i10 = zHas ? 4 : 3;
        }
        this.f69079f = i10;
        this.f69080g = asString;
        if (z10) {
            strNativeLicenseChallengeV4 = NativeWaPoc.nativeLicenseChallengePolicy(this.f69074a.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId), str, jsonObjectM66503a.get("accountEpoch").getAsString(), jsonObjectM66503a.get("installationGeneration").getAsString(), this.f69074a.deviceMac, asString, jsonObjectM66503a.getAsJsonObject("nativeAuthorizationPolicy").get("revision").getAsString());
        } else {
            WaTypes.AccountSlot accountSlot = this.f69074a;
            strNativeLicenseChallengeV4 = zHas ? NativeWaPoc.nativeLicenseChallengeV4(accountSlot.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId), str, jsonObjectM66503a.get("accountEpoch").getAsString(), jsonObjectM66503a.get("installationGeneration").getAsString(), this.f69074a.deviceMac) : NativeWaPoc.nativeLicenseChallengeV3(accountSlot.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId), str, jsonObjectM66503a.get("accountEpoch").getAsString(), jsonObjectM66503a.get("installationGeneration").getAsString());
        }
        return m66502a(strNativeLicenseChallengeV4).get("challenge").getAsString();
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final void install(String str) {
        m66502a(NativeWaPoc.nativeLicenseInstall(this.f69074a.slotId, str));
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final WaAuthorizationStatus installAuthorizationMode(String str) {
        WaErrorCode waErrorCode;
        String str2;
        JsonObject jsonObjectM66502a = m66502a(NativeWaPoc.nativeAuthorizationModeInstall(this.f69074a.slotId, str));
        if (this.f69074a.partnerId.equals(jsonObjectM66502a.get("partnerId").getAsString()) && this.f69074a.serverSn.equals(jsonObjectM66502a.get("sn").getAsString())) {
            this.f69082i = jsonObjectM66502a.get("requirementPolicyRevision").getAsString();
            String asString = jsonObjectM66502a.get("authorizationMode").getAsString();
            if ("native_required".equals(asString)) {
                return null;
            }
            if ("business_only".equals(asString) && jsonObjectM66502a.get("refreshIntervalMs").getAsLong() == 900000) {
                this.f69079f = 6;
                this.f69080g = "wa-android-native-requirement-v1";
                return new WaAuthorizationStatus(true, 6, this.f69080g, true, Long.valueOf(jsonObjectM66502a.get("remainingMs").getAsLong()), 900000L);
            }
            waErrorCode = WaErrorCode.NOT_READY;
            str2 = "E_NATIVE_AUTH_MODE_INVALID";
        } else {
            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
            str2 = "E_NATIVE_AUTH_MODE_IDENTITY";
        }
        C0315s1.m1252a(waErrorCode, str2);
        return null;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final void invalidate() {
        m66502a(NativeWaPoc.nativeLicenseInvalidate(this.f69074a.slotId));
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final String nativeLeasePolicyId() {
        return this.f69080g;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final String nativeLeasePolicyRevision() {
        return this.f69081h;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final int nativeProtocolVersion() {
        return this.f69079f;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final void reject() {
        m66502a(NativeWaPoc.nativeLicenseReject(this.f69074a.slotId));
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final String requirementPolicyRevision() {
        return this.f69082i;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final WaAuthorizationStatus restoreTestPermit() {
        Long lValueOf = null;
        if (this.f69078e != null && this.f69076c.m66539e(this.f69074a.slotId)) {
            JsonObject jsonObjectM66502a = m66502a(NativeWaPoc.nativeLicenseRestoreTest(this.f69074a.slotId, this.f69075b.origin(), this.f69076c.m66541g(this.f69074a.slotId), WaInstallationIdentity.getOrCreate(this.f69077d).clientDeviceId, this.f69074a.deviceMac));
            if (jsonObjectM66502a.has("restored") && jsonObjectM66502a.get("restored").getAsBoolean()) {
                if (jsonObjectM66502a.has("leasePolicyId")) {
                    WaEnvironment waEnvironment = this.f69075b;
                    WaEnvironment waEnvironment2 = WaEnvironment.PRODUCTION;
                    if ((waEnvironment == waEnvironment2 ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1").equals(jsonObjectM66502a.get("leasePolicyId").getAsString())) {
                        this.f69079f = 5;
                        this.f69080g = this.f69075b == waEnvironment2 ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1";
                        this.f69081h = (!jsonObjectM66502a.has("nativePolicyRevision") || jsonObjectM66502a.get("nativePolicyRevision").isJsonNull()) ? "" : jsonObjectM66502a.get("nativePolicyRevision").getAsString();
                        String str = this.f69080g;
                        if (jsonObjectM66502a.has("remainingMs") && !jsonObjectM66502a.get("remainingMs").isJsonNull()) {
                            lValueOf = Long.valueOf(jsonObjectM66502a.get("remainingMs").getAsLong());
                        }
                        return new WaAuthorizationStatus(true, 5, str, false, lValueOf, null);
                    }
                }
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_NATIVE_AUTH_ENVIRONMENT");
                return null;
            }
        }
        return null;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.NativeLeaseBinding
    public final void verify() {
        String strNativeLicenseCheck = NativeWaPoc.nativeLicenseCheck(this.f69074a.slotId);
        String str = this.f69082i;
        try {
            m66502a(strNativeLicenseCheck);
        } catch (WaException e10) {
            if (str != null && !str.isEmpty() && "E_NATIVE_AUTH_REQUIRED".equals(e10.getMessage())) {
                throw new WaException(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_MODE_REQUIRED", true, 1000L, null);
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66503a() {
        JsonObject jsonObjectInstallationState = this.f69078e.installationState(this.f69074a);
        String str = WaInstallationIdentity.getOrCreate(this.f69077d).clientDeviceId;
        if (!jsonObjectInstallationState.has("client_device_id") || !str.equals(jsonObjectInstallationState.get("client_device_id").getAsString())) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "native installation UUID mismatch");
            return null;
        }
        boolean zHas = jsonObjectInstallationState.has("whatsappNativeLease");
        int i10 = 4;
        if (this.f69079f >= 4 && !zHas) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_NATIVE_AUTH_VERSION");
            return null;
        }
        String asString = zHas ? jsonObjectInstallationState.getAsJsonObject("whatsappNativeLease").get("policyId").getAsString() : "";
        boolean zEquals = (this.f69075b == WaEnvironment.PRODUCTION ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1").equals(asString);
        if (("wa-test-no-renewal-v1".equals(asString) || "wa-production-no-renewal-v1".equals(asString)) && !zEquals) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_NATIVE_AUTH_ENVIRONMENT");
            return null;
        }
        if (zEquals) {
            i10 = 5;
        } else if (!zHas) {
            i10 = 3;
        }
        this.f69079f = i10;
        this.f69080g = asString;
        this.f69081h = jsonObjectInstallationState.has("nativeAuthorizationPolicy") ? jsonObjectInstallationState.getAsJsonObject("nativeAuthorizationPolicy").get("revision").getAsString() : "";
        this.f69084k = zHas && jsonObjectInstallationState.has("whatsappAuthorizationMode");
        this.f69083j = true;
        return jsonObjectInstallationState;
    }

    /* JADX INFO: renamed from: a */
    public final WaAuthorizationStatus m66504a(JsonObject jsonObject) {
        m66503a();
        this.f69082i = jsonObject.get("requirementPolicyRevision").getAsString();
        if ("native_required".equals(jsonObject.get("authorizationMode").getAsString())) {
            return null;
        }
        if (!"business_only".equals(jsonObject.get("authorizationMode").getAsString())) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_MODE_INVALID");
            return null;
        }
        verify();
        this.f69079f = 6;
        this.f69080g = "wa-android-native-requirement-v1";
        return new WaAuthorizationStatus(true, 6, this.f69080g, true, Long.valueOf(jsonObject.get("remainingMs").getAsLong()), 900000L);
    }
}
