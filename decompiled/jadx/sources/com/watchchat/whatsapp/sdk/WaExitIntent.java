package com.watchchat.whatsapp.sdk;

import com.google.gson.JsonObject;
import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaExitIntent {

    /* JADX INFO: renamed from: a */
    public final JsonObject f68860a;
    public final Mode mode;
    public final String requestId;
    public final WaExitResult result;

    public enum Mode {
        LOGOUT,
        UNBIND
    }

    public WaExitIntent(Mode mode, String str, WaExitResult waExitResult, JsonObject jsonObject) {
        Objects.requireNonNull(mode);
        this.mode = mode;
        if (str == null || !str.matches("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")) {
            C16412h0.m82600a("bounded exit request id required");
            throw null;
        }
        this.requestId = str;
        Objects.requireNonNull(waExitResult);
        this.result = waExitResult;
        this.f68860a = jsonObject.deepCopy();
    }

    /* JADX INFO: renamed from: a */
    public final WaExitIntent m66199a(WaExitResult waExitResult) {
        return new WaExitIntent(this.mode, this.requestId, waExitResult, this.f68860a);
    }

    public WaExitIntent(Mode mode, String str, WaExitResult waExitResult) {
        this(mode, str, waExitResult, new JsonObject());
    }
}
