package com.watchchat.whatsapp.sdk;

import com.baidu.location.LocationConst;
import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaExistingSessionSnapshot implements WaTypes.Scoped {
    public final long nativeGeneration;
    public final long observationSequence;
    public final WaTypes.AccountSlot slot;
    public final State state;
    public final boolean strictNoPairing;

    public enum State {
        AUTHENTICATED,
        RESTORING,
        NO_SAVED_SESSION,
        PAIRING_REQUIRED,
        REVOKED,
        UNCONFIRMED
    }

    public WaExistingSessionSnapshot(WaTypes.AccountSlot accountSlot, State state, boolean z10, long j10, long j11) {
        Objects.requireNonNull(accountSlot, "slot");
        this.slot = accountSlot;
        Objects.requireNonNull(state, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        this.state = state;
        this.strictNoPairing = z10;
        if (j10 < 0 || j11 < 0) {
            C16412h0.m82600a("negative native observation");
            throw null;
        }
        this.nativeGeneration = j10;
        this.observationSequence = j11;
    }

    public boolean requiresPairing() {
        State state = this.state;
        return state == State.NO_SAVED_SESSION || state == State.PAIRING_REQUIRED || state == State.REVOKED;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
    public WaTypes.AccountSlot slot() {
        return this.slot;
    }
}
