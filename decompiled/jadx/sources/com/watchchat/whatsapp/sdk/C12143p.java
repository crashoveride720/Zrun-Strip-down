package com.watchchat.whatsapp.sdk;

import java.io.OutputStream;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C12143p implements WhatsAppEngine {
    /* JADX INFO: renamed from: a */
    public static WaFuture m66602a() {
        return WaFuture.failedFuture(new WaException(WaErrorCode.NOT_READY, "Phone-side WhatsApp engine is not integrated; no QR or WA session is available"));
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture capabilities() {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture chats(WaTypes.PageRequest pageRequest) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture contacts(WaTypes.PageRequest pageRequest) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture downloadMedia(WaTypes.MediaRef mediaRef, OutputStream outputStream) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture groups(WaTypes.PageRequest pageRequest) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture history(WaTypes.ChatTarget chatTarget, WaTypes.PageRequest pageRequest) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture loginStatus() {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture logout() {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture lookupContact(String str) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture markRead(WaTypes.ChatTarget chatTarget, String str) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture profile() {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture react(WaTypes.ChatTarget chatTarget, String str, String str2) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture revoke(WaTypes.ChatTarget chatTarget, String str) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture sendMedia(WaTypes.ChatTarget chatTarget, WaTypes.MediaKind mediaKind, WaTypes.MediaSource mediaSource, String str, String str2, String str3) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture sendText(WaTypes.ChatTarget chatTarget, String str, String str2, String str3) {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final void setEvents(WhatsAppEngine.Events events) {
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture startLogin() {
        return m66602a();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WhatsAppEngine.Status status() {
        return WhatsAppEngine.Status.NOT_READY;
    }
}
