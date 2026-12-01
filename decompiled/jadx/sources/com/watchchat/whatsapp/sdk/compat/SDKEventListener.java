package com.watchchat.whatsapp.sdk.compat;

import com.watchchat.whatsapp.sdk.WaExistingSessionSnapshot;
import com.watchchat.whatsapp.sdk.WaExitResult;

/* JADX INFO: loaded from: classes5.dex */
public interface SDKEventListener {
    default void onAccountExitResult(WaExitResult waExitResult) {
    }

    default void onConnectionStateChanged(boolean z10) {
    }

    default void onContactsResult(boolean z10, String str, String str2) {
    }

    default void onExistingSession(WaExistingSessionSnapshot waExistingSessionSnapshot) {
    }

    default void onHistoryMessages(String str, String str2) {
    }

    default void onLinkedDevicesResult(boolean z10, String str, String str2) {
    }

    default void onLogError(String str) {
    }

    default void onLogWarn(String str) {
    }

    default void onLoginResult(boolean z10, String str) {
    }

    default void onLogoutResult(boolean z10, String str) {
    }

    default void onMessageHistoryLoaded(String str, boolean z10, String str2) {
    }

    default void onMessageReceiptDetail(String str) {
    }

    default void onMessageStatusUpdated(String str, String str2, String str3) {
    }

    default void onNewMessage(String str, String str2) {
    }

    default void onPasskeyConfirmation(String str, boolean z10) {
    }

    default void onPasskeyError(String str) {
    }

    default void onPasskeyRequest(String str) {
    }

    default void onQRCodeReceived(String str, String str2) {
    }

    default void onSyncMessageHistoryComplete(boolean z10) {
    }

    default void onSyncProgress(int i10, int i11, int i12) {
    }

    default void onUserInfoReady(String str, String str2) {
    }
}
