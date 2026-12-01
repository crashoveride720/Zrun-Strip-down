package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.WaExitResult;
import com.watchchat.whatsapp.sdk.WaFuture;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppAccount;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bouncycastle.i18n.TextBundle;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppAccount implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final WaTypes.AccountSlot f68885a;

    /* JADX INFO: renamed from: b */
    public final WhatsAppEngine f68886b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f68887c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d */
    public volatile boolean f68888d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f68889e;

    public interface Listener {
        default void onError(WaTypes.AccountSlot accountSlot, WaException waException) {
        }

        default void onExistingSession(WaTypes.AccountSlot accountSlot, WaExistingSessionSnapshot waExistingSessionSnapshot) {
        }

        default void onLogin(WaTypes.AccountSlot accountSlot, WaTypes.LoginSnapshot loginSnapshot) {
        }

        default void onMediaPending(WaTypes.AccountSlot accountSlot, WaTypes.MediaPending mediaPending) {
        }

        default void onMessage(WaTypes.AccountSlot accountSlot, WaTypes.Message message) {
        }

        default void onPasskeyConfirmation(WaTypes.AccountSlot accountSlot, String str, boolean z10) {
        }

        default void onPasskeyError(WaTypes.AccountSlot accountSlot, String str) {
        }

        default void onPasskeyRequest(WaTypes.AccountSlot accountSlot, String str) {
        }

        default void onQr(WaTypes.AccountSlot accountSlot, WaTypes.QrChallenge qrChallenge) {
        }

        default void onQrProgress(WaTypes.AccountSlot accountSlot, WaTypes.QrProgress qrProgress) {
        }

        default void onReceipt(WaTypes.AccountSlot accountSlot, WaTypes.Receipt receipt) {
        }

        default void onSync(WaTypes.AccountSlot accountSlot, WaTypes.SyncProgress syncProgress) {
        }
    }

    public WhatsAppAccount(WaTypes.AccountSlot accountSlot, WhatsAppEngine whatsAppEngine) {
        Objects.requireNonNull(accountSlot, "slot");
        this.f68885a = accountSlot;
        this.f68886b = whatsAppEngine;
        whatsAppEngine.setEvents(new C12146s(this, accountSlot));
    }

    /* JADX INFO: renamed from: a */
    public static void m66214a(WhatsAppAccount whatsAppAccount, WaTypes.Scoped scoped, InterfaceC12147t interfaceC12147t) {
        if (whatsAppAccount.f68888d || whatsAppAccount.f68889e) {
            return;
        }
        try {
            whatsAppAccount.m66238b(scoped);
            Iterator it = whatsAppAccount.f68887c.iterator();
            while (it.hasNext()) {
                try {
                    interfaceC12147t.mo1246a((Listener) it.next());
                } catch (RuntimeException unused) {
                }
            }
        } catch (WaException e10) {
            if (whatsAppAccount.f68888d || whatsAppAccount.f68889e) {
                return;
            }
            Iterator it2 = whatsAppAccount.f68887c.iterator();
            while (it2.hasNext()) {
                try {
                    ((Listener) it2.next()).onError(whatsAppAccount.f68885a, e10);
                } catch (RuntimeException unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static WaTypes.Receipt m66216b(WaTypes.ChatTarget chatTarget, String str, WaTypes.Receipt receipt) {
        if (chatTarget.equals(receipt.target) && str.equals(receipt.clientMessageId)) {
            return receipt;
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "send receipt does not match the requested target or message ID");
        return null;
    }

    public void addListener(Listener listener) {
        if (this.f68888d || this.f68889e) {
            C0315s1.m1252a(WaErrorCode.CLOSED, "account is closed");
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f68887c;
        Objects.requireNonNull(listener, "listener");
        copyOnWriteArrayList.addIfAbsent(listener);
    }

    /* JADX INFO: renamed from: c */
    public final WaFuture m66241c(InterfaceC12134x0 interfaceC12134x0) {
        return m66225a(interfaceC12134x0).thenApply(new WaFuture.Mapper() { // from class: ak.o0
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return this.f1092a.m66229a((WaTypes.Scoped) obj);
            }
        });
    }

    public WaFuture<WaTypes.Capabilities> capabilities() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.d1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1020a.m66217a();
            }
        });
    }

    public WaFuture<WaTypes.Page<WaTypes.Chat>> chats(final WaTypes.PageRequest pageRequest) {
        Objects.requireNonNull(pageRequest, "request");
        return m66235b(new InterfaceC12134x0() { // from class: ak.v0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1125a.m66224a(pageRequest);
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f68888d) {
            return;
        }
        this.f68888d = true;
        try {
            this.f68886b.close();
            this.f68887c.clear();
        } catch (Throwable th2) {
            this.f68887c.clear();
            throw th2;
        }
    }

    public WaFuture<Void> confirmPasskeyPairing() {
        return m66225a(new InterfaceC12134x0() { // from class: ak.w0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1130a.m66232b();
            }
        });
    }

    public WaFuture<String> contactQrUrl(final boolean z10) {
        return m66225a(new InterfaceC12134x0() { // from class: ak.n0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1084a.m66227a(z10);
            }
        });
    }

    public WaFuture<WaTypes.Page<WaTypes.Contact>> contacts(final WaTypes.PageRequest pageRequest) {
        Objects.requireNonNull(pageRequest, "request");
        return m66235b(new InterfaceC12134x0() { // from class: ak.u0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1122a.m66234b(pageRequest);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WaFuture m66242d() {
        return this.f68886b.inspectExistingSession();
    }

    public WaFuture<Void> disconnect() {
        return m66225a(new InterfaceC12134x0() { // from class: ak.e1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1026a.m66239c();
            }
        });
    }

    public WaFuture<Void> downloadMedia(final WaTypes.MediaRef mediaRef, final OutputStream outputStream) {
        Objects.requireNonNull(mediaRef, "reference");
        m66238b(mediaRef);
        Objects.requireNonNull(outputStream, "destination");
        return m66225a(new InterfaceC12134x0() { // from class: ak.h1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1041a.m66223a(mediaRef, outputStream);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ WaFuture m66244e() {
        return this.f68886b.loginStatus();
    }

    public WhatsAppEngine.Status engineStatus() {
        return this.f68888d ? WhatsAppEngine.Status.NOT_READY : this.f68886b.status();
    }

    public WaTypes.EventPumpSnapshot eventPumpSnapshot() {
        WaErrorCode waErrorCode;
        String str;
        if (this.f68888d) {
            waErrorCode = WaErrorCode.CLOSED;
            str = "account is closed";
        } else {
            WaTypes.EventPumpSnapshot eventPumpSnapshot = this.f68886b.eventPumpSnapshot();
            if (eventPumpSnapshot == null || this.f68885a.equals(eventPumpSnapshot.slot)) {
                return eventPumpSnapshot;
            }
            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
            str = "diagnostic slot mismatch";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ WaFuture m66245f() {
        return this.f68886b.logout();
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ WaFuture m66246g() {
        return this.f68886b.logoutWithRemoteConfirmation();
    }

    public WaFuture<WaTypes.Page<WaTypes.Group>> groups(final WaTypes.PageRequest pageRequest) {
        Objects.requireNonNull(pageRequest, "request");
        return m66235b(new InterfaceC12134x0() { // from class: ak.m0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1076a.m66240c(pageRequest);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ WaFuture m66247h() {
        return this.f68886b.profile();
    }

    public WaFuture<WaTypes.Page<WaTypes.Message>> history(final WaTypes.ChatTarget chatTarget, final WaTypes.PageRequest pageRequest) {
        Objects.requireNonNull(chatTarget, "target");
        Objects.requireNonNull(pageRequest, "request");
        return m66235b(new InterfaceC12134x0() { // from class: ak.l1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1073a.m66219a(chatTarget, pageRequest);
            }
        }).thenApply(new WaFuture.Mapper() { // from class: ak.m1
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return WhatsAppAccount.m66212a(chatTarget, (WaTypes.Page) obj);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ WaFuture m66248i() {
        return this.f68886b.relinkForInternalTest();
    }

    public WaFuture<WaExistingSessionSnapshot> inspectExistingSession() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.t0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1118a.m66242d();
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ WaFuture m66249j() {
        return this.f68886b.restoreExistingSession();
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ WaFuture m66250k() {
        return this.f68886b.startLogin();
    }

    public WaFuture<WaTypes.Page<WaTypes.LinkedDevice>> linkedDevices(final WaTypes.PageRequest pageRequest) {
        Objects.requireNonNull(pageRequest, "request");
        return m66235b(new InterfaceC12134x0() { // from class: ak.b1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1010a.m66243d(pageRequest);
            }
        });
    }

    public WaFuture<WaTypes.LoginSnapshot> loginStatus() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.h0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1040a.m66244e();
            }
        });
    }

    public WaFuture<Void> logout() {
        return m66225a(new InterfaceC12134x0() { // from class: ak.k0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1065a.m66245f();
            }
        });
    }

    public synchronized WaFuture<WaExitResult> logoutAndClear() {
        if (this.f68888d) {
            return WaFuture.failedFuture(new WaException(WaErrorCode.CLOSED, "account is closed"));
        }
        this.f68888d = true;
        this.f68889e = true;
        this.f68887c.clear();
        try {
            return this.f68886b.logoutAndClear().whenComplete(new WaFuture.Completion() { // from class: ak.k1
                @Override // com.watchchat.whatsapp.sdk.WaFuture.Completion
                public final void accept(Object obj, Throwable th2) {
                    this.f1066a.m66231a((WaExitResult) obj, th2);
                }
            });
        } catch (RuntimeException e10) {
            this.f68886b.close();
            return WaFuture.failedFuture(e10);
        }
    }

    public WaFuture<Boolean> logoutWithRemoteConfirmation() {
        return m66225a(new InterfaceC12134x0() { // from class: ak.f1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1030a.m66246g();
            }
        });
    }

    public WaFuture<WaTypes.Contact> lookupContact(final String str) {
        m66215a(str, "phoneOrJid");
        return m66241c(new InterfaceC12134x0() { // from class: ak.s0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1112a.m66226a(str);
            }
        });
    }

    public WaFuture<Void> markRead(final WaTypes.ChatTarget chatTarget, final String str) {
        Objects.requireNonNull(chatTarget, "target");
        m66215a(str, "messageId");
        return m66225a(new InterfaceC12134x0() { // from class: ak.x0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1132a.m66220a(chatTarget, str);
            }
        });
    }

    public final synchronized void prepareExit() {
        if (this.f68888d) {
            return;
        }
        this.f68889e = true;
        this.f68887c.clear();
        this.f68886b.prepareExit();
    }

    public WaFuture<WaTypes.AccountProfile> profile() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.a1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1006a.m66247h();
            }
        });
    }

    public WaFuture<Void> react(final WaTypes.ChatTarget chatTarget, final String str, final String str2) {
        Objects.requireNonNull(chatTarget, "target");
        m66215a(str, "messageId");
        m66215a(str2, "emoji");
        return m66225a(new InterfaceC12134x0() { // from class: ak.n1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1086a.m66221a(chatTarget, str, str2);
            }
        });
    }

    public WaFuture<Void> relinkForInternalTest() {
        return m66225a(new InterfaceC12134x0() { // from class: ak.j1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1061a.m66248i();
            }
        });
    }

    public void removeListener(Listener listener) {
        this.f68887c.remove(listener);
    }

    public WaFuture<WaTypes.LoginSnapshot> restartConnection() {
        return disconnect().thenCompose(new WaFuture.Mapper() { // from class: ak.c1
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return this.f1014a.m66237b((Void) obj);
            }
        });
    }

    public WaFuture<WaExistingSessionSnapshot> restoreExistingSession() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.y0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1137a.m66249j();
            }
        });
    }

    public WaFuture<WaTypes.LoginSnapshot> resumeConnection() {
        return startLogin();
    }

    public WaFuture<Void> revoke(final WaTypes.ChatTarget chatTarget, final String str) {
        Objects.requireNonNull(chatTarget, "target");
        m66215a(str, "messageId");
        return m66225a(new InterfaceC12134x0() { // from class: ak.l0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1070a.m66233b(chatTarget, str);
            }
        });
    }

    public WaFuture<WaTypes.Receipt> sendMedia(final WaTypes.ChatTarget chatTarget, final WaTypes.MediaKind mediaKind, final WaTypes.MediaSource mediaSource, final String str, final String str2, final String str3) {
        Objects.requireNonNull(chatTarget, "target");
        Objects.requireNonNull(mediaKind, "kind");
        Objects.requireNonNull(mediaSource, "source");
        m66215a(mediaSource.mimeType(), "mimeType");
        if (mediaSource.contentLength() >= -1) {
            m66215a(str2, "clientMessageId");
            return m66241c(new InterfaceC12134x0() { // from class: ak.q0
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
                public final WaFuture run() {
                    return this.f1095a.m66218a(chatTarget, mediaKind, mediaSource, str, str2, str3);
                }
            }).thenApply(new WaFuture.Mapper() { // from class: ak.r0
                @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                public final Object apply(Object obj) {
                    return WhatsAppAccount.m66213a(chatTarget, str2, (WaTypes.Receipt) obj);
                }
            });
        }
        C16412h0.m82600a("invalid media length");
        return null;
    }

    public WaFuture<WaTypes.Receipt> sendText(final WaTypes.ChatTarget chatTarget, final String str, final String str2, final String str3) {
        Objects.requireNonNull(chatTarget, "target");
        m66215a(str, TextBundle.TEXT_ENTRY);
        m66215a(str2, "clientMessageId");
        return m66241c(new InterfaceC12134x0() { // from class: ak.i0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1050a.m66222a(chatTarget, str, str2, str3);
            }
        }).thenApply(new WaFuture.Mapper() { // from class: ak.j0
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return WhatsAppAccount.m66216b(chatTarget, str2, (WaTypes.Receipt) obj);
            }
        });
    }

    public WaFuture<WaTypes.Receipt> sendWatchReplyText(WaTypes.ChatTarget chatTarget, String str, String str2, String str3) {
        Objects.requireNonNull(chatTarget, "target");
        m66215a(str, TextBundle.TEXT_ENTRY);
        m66215a(str2, "clientMessageId");
        if (str.indexOf(91) >= 0) {
            StringBuilder sb2 = new StringBuilder(str.length());
            int i10 = 0;
            while (i10 < str.length()) {
                int iIndexOf = str.indexOf(91, i10);
                if (iIndexOf < 0) {
                    sb2.append((CharSequence) str, i10, str.length());
                    break;
                }
                sb2.append((CharSequence) str, i10, iIndexOf);
                int i11 = 0;
                int i12 = iIndexOf;
                while (true) {
                    if (i12 >= str.length()) {
                        i12 = -1;
                        break;
                    }
                    char cCharAt = str.charAt(i12);
                    if (cCharAt != '[') {
                        if (cCharAt == ']' && (i11 = i11 - 1) == 0) {
                            break;
                        }
                    } else {
                        i11++;
                    }
                    i12++;
                }
                if (i12 < 0) {
                    sb2.append((CharSequence) str, iIndexOf, str.length());
                    break;
                }
                i10 = i12 + 1;
                String strSubstring = str.substring(iIndexOf, i10);
                String str4 = strSubstring.indexOf(91, 1) < 0 ? (String) WaEmojiCatalog.m66196a().f69194b.get(strSubstring) : null;
                if (str4 != null) {
                    sb2.append(str4);
                } else {
                    sb2.append((CharSequence) str, iIndexOf, i10);
                }
            }
            str = sb2.toString();
        }
        return sendText(chatTarget, str, str2, str3);
    }

    public void setEventPolling(boolean z10) {
        if (this.f68888d || this.f68889e) {
            return;
        }
        this.f68886b.setEventPolling(z10);
    }

    public WaTypes.AccountSlot slot() {
        return this.f68885a;
    }

    public WaFuture<WaTypes.LoginSnapshot> startLogin() {
        return m66241c(new InterfaceC12134x0() { // from class: ak.p0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1093a.m66250k();
            }
        });
    }

    public WaFuture<Void> submitPasskeyResponse(final String str) {
        m66215a(str, "assertionJson");
        return m66225a(new InterfaceC12134x0() { // from class: ak.i1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12134x0
            public final WaFuture run() {
                return this.f1055a.m66236b(str);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WaFuture m66243d(WaTypes.PageRequest pageRequest) {
        return this.f68886b.linkedDevices(pageRequest);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WaFuture m66240c(WaTypes.PageRequest pageRequest) {
        return this.f68886b.groups(pageRequest);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WaFuture m66239c() {
        return this.f68886b.disconnect();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaFuture m66234b(WaTypes.PageRequest pageRequest) {
        return this.f68886b.contacts(pageRequest);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaFuture m66237b(Void r10) {
        return startLogin();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaFuture m66233b(WaTypes.ChatTarget chatTarget, String str) {
        return this.f68886b.revoke(chatTarget, str);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaFuture m66232b() {
        return this.f68886b.confirmPasskeyPairing();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaFuture m66236b(String str) {
        return this.f68886b.submitPasskeyResponse(str);
    }

    /* JADX INFO: renamed from: b */
    public final WaFuture m66235b(InterfaceC12134x0 interfaceC12134x0) {
        return m66225a(interfaceC12134x0).thenApply(new WaFuture.Mapper() { // from class: ak.z0
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return this.f1142a.m66228a((WaTypes.Page) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m66238b(WaTypes.Scoped scoped) {
        if (scoped == null || !this.f68885a.equals(scoped.slot())) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "engine returned data from another account slot");
        }
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66225a(InterfaceC12134x0 interfaceC12134x0) {
        if (!this.f68888d && !this.f68889e) {
            try {
                WaFuture waFutureRun = interfaceC12134x0.run();
                if (waFutureRun == null) {
                    return WaFuture.failedFuture(new WaException(WaErrorCode.INTERNAL, "engine returned a null future"));
                }
                return waFutureRun.thenApply(new WaFuture.Mapper() { // from class: ak.g1
                    @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                    public final Object apply(Object obj) {
                        return this.f1037a.m66230a(obj);
                    }
                });
            } catch (RuntimeException e10) {
                return WaFuture.failedFuture(e10);
            }
        }
        return WaFuture.failedFuture(new WaException(WaErrorCode.CLOSED, "account is closed"));
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object m66230a(Object obj) {
        if (!this.f68888d && !this.f68889e) {
            return obj;
        }
        C0315s1.m1252a(WaErrorCode.CLOSED, "account closed while request was in flight");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66217a() {
        return this.f68886b.capabilities();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66224a(WaTypes.PageRequest pageRequest) {
        return this.f68886b.chats(pageRequest);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66227a(boolean z10) {
        return this.f68886b.contactQrUrl(z10);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66223a(WaTypes.MediaRef mediaRef, OutputStream outputStream) {
        return this.f68886b.downloadMedia(mediaRef, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66219a(WaTypes.ChatTarget chatTarget, WaTypes.PageRequest pageRequest) {
        return this.f68886b.history(chatTarget, pageRequest);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WaTypes.Page m66212a(WaTypes.ChatTarget chatTarget, WaTypes.Page page) {
        Iterator it = page.items.iterator();
        while (it.hasNext()) {
            if (!chatTarget.equals(((WaTypes.Message) it.next()).target)) {
                C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "history contains a message from another chat");
                return null;
            }
        }
        return page;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66231a(WaExitResult waExitResult, Throwable th2) {
        this.f68886b.close();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66226a(String str) {
        return this.f68886b.lookupContact(str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66220a(WaTypes.ChatTarget chatTarget, String str) {
        return this.f68886b.markRead(chatTarget, str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaTypes.Page m66228a(WaTypes.Page page) {
        if (page == null) {
            C0315s1.m1252a(WaErrorCode.INTERNAL, "null engine page");
            return null;
        }
        Iterator it = page.items.iterator();
        while (it.hasNext()) {
            m66238b((WaTypes.Scoped) it.next());
        }
        return page;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66221a(WaTypes.ChatTarget chatTarget, String str, String str2) {
        return this.f68886b.react(chatTarget, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaTypes.Scoped m66229a(WaTypes.Scoped scoped) {
        m66238b(scoped);
        return scoped;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66218a(WaTypes.ChatTarget chatTarget, WaTypes.MediaKind mediaKind, WaTypes.MediaSource mediaSource, String str, String str2, String str3) {
        return this.f68886b.sendMedia(chatTarget, mediaKind, mediaSource, str == null ? "" : str, str2, str3 == null ? "" : str3);
    }

    /* JADX INFO: renamed from: a */
    public static WaTypes.Receipt m66213a(WaTypes.ChatTarget chatTarget, String str, WaTypes.Receipt receipt) {
        if (chatTarget.equals(receipt.target) && str.equals(receipt.clientMessageId)) {
            return receipt;
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "send receipt does not match the requested target or message ID");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaFuture m66222a(WaTypes.ChatTarget chatTarget, String str, String str2, String str3) {
        WhatsAppEngine whatsAppEngine = this.f68886b;
        if (str3 == null) {
            str3 = "";
        }
        return whatsAppEngine.sendText(chatTarget, str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m66215a(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            C16412h0.m82600a(str2.concat(" is required"));
        }
    }
}
