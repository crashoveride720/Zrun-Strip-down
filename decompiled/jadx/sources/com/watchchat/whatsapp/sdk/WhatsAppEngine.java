package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.WhatsAppEngine;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface WhatsAppEngine extends AutoCloseable {

    public interface Events {
        void onError(WaException waException);

        default void onExistingSession(WaExistingSessionSnapshot waExistingSessionSnapshot) {
        }

        void onLogin(WaTypes.LoginSnapshot loginSnapshot);

        default void onMediaPending(WaTypes.MediaPending mediaPending) {
        }

        void onMessage(WaTypes.Message message);

        default void onPasskeyConfirmation(String str, boolean z10) {
        }

        default void onPasskeyError(String str) {
        }

        default void onPasskeyRequest(String str) {
        }

        void onQr(WaTypes.QrChallenge qrChallenge);

        default void onQrProgress(WaTypes.QrProgress qrProgress) {
        }

        void onReceipt(WaTypes.Receipt receipt);

        default void onSync(WaTypes.SyncProgress syncProgress) {
        }
    }

    public interface Factory {
        WhatsAppEngine create(WaTypes.AccountSlot accountSlot);
    }

    public enum Status {
        NOT_READY,
        READY
    }

    /* JADX INFO: renamed from: a */
    static WaExitResult m66257a(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        WaExitResult.Phase phase = WaExitResult.Phase.COMPLETE;
        return new WaExitResult(phase, WaExitResult.Phase.NOT_REQUESTED, zBooleanValue ? phase : WaExitResult.Phase.UNCONFIRMED, null, null, false);
    }

    WaFuture<WaTypes.Capabilities> capabilities();

    WaFuture<WaTypes.Page<WaTypes.Chat>> chats(WaTypes.PageRequest pageRequest);

    @Override // java.lang.AutoCloseable
    void close();

    default WaFuture<Void> confirmPasskeyPairing() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "Passkey pairing is not implemented by this engine"));
    }

    default WaFuture<String> contactQrUrl(boolean z10) {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "contact QR is not implemented by this engine"));
    }

    WaFuture<WaTypes.Page<WaTypes.Contact>> contacts(WaTypes.PageRequest pageRequest);

    default WaFuture<Void> disconnect() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "disconnect is not implemented"));
    }

    WaFuture<Void> downloadMedia(WaTypes.MediaRef mediaRef, OutputStream outputStream);

    default WaTypes.EventPumpSnapshot eventPumpSnapshot() {
        return null;
    }

    WaFuture<WaTypes.Page<WaTypes.Group>> groups(WaTypes.PageRequest pageRequest);

    WaFuture<WaTypes.Page<WaTypes.Message>> history(WaTypes.ChatTarget chatTarget, WaTypes.PageRequest pageRequest);

    default WaFuture<WaExistingSessionSnapshot> inspectExistingSession() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_UNSUPPORTED"));
    }

    default WaFuture<WaTypes.Page<WaTypes.LinkedDevice>> linkedDevices(WaTypes.PageRequest pageRequest) {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "linked-device discovery is not implemented"));
    }

    WaFuture<WaTypes.LoginSnapshot> loginStatus();

    WaFuture<Void> logout();

    default WaFuture<WaExitResult> logoutAndClear() {
        return logoutWithRemoteConfirmation().thenApply(new WaFuture.Mapper() { // from class: ak.q1
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return WhatsAppEngine.m66257a((Boolean) obj);
            }
        });
    }

    default WaFuture<Boolean> logoutWithRemoteConfirmation() {
        return logout().thenApply(new WaFuture.Mapper() { // from class: ak.p1
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        });
    }

    WaFuture<WaTypes.Contact> lookupContact(String str);

    WaFuture<Void> markRead(WaTypes.ChatTarget chatTarget, String str);

    default void prepareExit() {
        setEventPolling(false);
    }

    WaFuture<WaTypes.AccountProfile> profile();

    WaFuture<Void> react(WaTypes.ChatTarget chatTarget, String str, String str2);

    default WaFuture<Void> relinkForInternalTest() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "internal re-pair is not implemented"));
    }

    default WaFuture<WaExistingSessionSnapshot> restoreExistingSession() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_UNSUPPORTED"));
    }

    WaFuture<Void> revoke(WaTypes.ChatTarget chatTarget, String str);

    WaFuture<WaTypes.Receipt> sendMedia(WaTypes.ChatTarget chatTarget, WaTypes.MediaKind mediaKind, WaTypes.MediaSource mediaSource, String str, String str2, String str3);

    WaFuture<WaTypes.Receipt> sendText(WaTypes.ChatTarget chatTarget, String str, String str2, String str3);

    default void setEventPolling(boolean z10) {
    }

    void setEvents(Events events);

    WaFuture<WaTypes.LoginSnapshot> startLogin();

    Status status();

    default WaFuture<Void> submitPasskeyResponse(String str) {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "Passkey pairing is not implemented by this engine"));
    }
}
