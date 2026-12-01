package com.watchchat.whatsapp.sdk;

import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaExitResult {

    @Deprecated
    public final String claimCode;

    @Deprecated
    public final long claimExpiresAtMillis;
    public final Phase cleanupAcknowledgement;
    public final String forceRebindMode;
    public final Phase localCleanup;
    public final WaErrorCode localError;
    public final Long nativeResidualMillis;
    public final Boolean nativeStopConfirmed;
    public final Boolean previousNativeLeaseMayRemain;
    public final Boolean previousNativeLeaseUnbounded;
    public final Long previousNativeLeaseValidUntilMillis;
    public final long rebindAvailableAtMillis;
    public final Boolean rebindReady;
    public final long rebindRetryAfterMillis;
    public final boolean remoteAttempted;
    public final String resetId;
    public final WaErrorCode serverError;
    public final Phase serverUnbind;
    public final Phase thirdPartyLogout;

    public enum Phase {
        NOT_REQUESTED,
        COMPLETE,
        PENDING,
        UNCONFIRMED,
        FAILED
    }

    public WaExitResult(Phase phase, Phase phase2, Phase phase3, WaErrorCode waErrorCode, WaErrorCode waErrorCode2, boolean z10, Phase phase4, String str, String str2, long j10, Boolean bool, Boolean bool2, long j11, long j12, String str3, Boolean bool3, Boolean bool4, Long l10, Long l11) {
        Objects.requireNonNull(phase);
        this.localCleanup = phase;
        Objects.requireNonNull(phase2);
        this.serverUnbind = phase2;
        Objects.requireNonNull(phase3);
        this.thirdPartyLogout = phase3;
        this.localError = waErrorCode;
        this.serverError = waErrorCode2;
        this.remoteAttempted = z10;
        Objects.requireNonNull(phase4);
        this.cleanupAcknowledgement = phase4;
        this.resetId = str == null ? "" : str;
        this.claimCode = str2 == null ? "" : str2;
        this.claimExpiresAtMillis = j10;
        if (j11 < 0 || j12 < 0) {
            C16412h0.m82600a("negative rebind timing");
            throw null;
        }
        this.nativeStopConfirmed = bool;
        this.rebindReady = bool2;
        this.rebindAvailableAtMillis = j11;
        this.rebindRetryAfterMillis = j12;
        if ((l10 != null && l10.longValue() < 0) || (l11 != null && l11.longValue() < 0)) {
            C16412h0.m82600a("negative residual timing");
            throw null;
        }
        this.forceRebindMode = "immediate".equals(str3) ? str3 : "";
        this.previousNativeLeaseMayRemain = bool3;
        this.previousNativeLeaseUnbounded = bool4;
        this.previousNativeLeaseValidUntilMillis = l10;
        this.nativeResidualMillis = l11;
    }

    public boolean complete() {
        Phase phase = this.localCleanup;
        Phase phase2 = Phase.COMPLETE;
        if (phase != phase2 || this.serverUnbind != phase2 || this.thirdPartyLogout != phase2) {
            return false;
        }
        Phase phase3 = this.cleanupAcknowledgement;
        return phase3 == phase2 || phase3 == Phase.NOT_REQUESTED;
    }

    public WaExitResult(Phase phase, Phase phase2, Phase phase3, WaErrorCode waErrorCode, WaErrorCode waErrorCode2, boolean z10, Phase phase4, String str, String str2, long j10) {
        this(phase, phase2, phase3, waErrorCode, waErrorCode2, z10, phase4, str, str2, j10, null, null, 0L, 0L);
    }

    public WaExitResult(Phase phase, Phase phase2, Phase phase3, WaErrorCode waErrorCode, WaErrorCode waErrorCode2, boolean z10, Phase phase4, String str, String str2, long j10, Boolean bool, Boolean bool2, long j11, long j12) {
        this(phase, phase2, phase3, waErrorCode, waErrorCode2, z10, phase4, str, str2, j10, bool, bool2, j11, j12, "", null, null, null, null);
    }

    public WaExitResult(Phase phase, Phase phase2, Phase phase3, WaErrorCode waErrorCode, WaErrorCode waErrorCode2, boolean z10) {
        this(phase, phase2, phase3, waErrorCode, waErrorCode2, z10, Phase.NOT_REQUESTED, "", "", 0L);
    }
}
