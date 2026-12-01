package com.watchchat.whatsapp.sdk.compat;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.WaAuthorizationStatus;
import com.watchchat.whatsapp.sdk.WaDiagnostics;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaExistingSessionSnapshot;
import com.watchchat.whatsapp.sdk.WaExitIntent;
import com.watchchat.whatsapp.sdk.WaExitResult;
import com.watchchat.whatsapp.sdk.WaFuture;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppAccount;
import com.watchchat.whatsapp.sdk.WhatsAppSdk;
import com.watchchat.whatsapp.sdk.compat.SDKEventListener;
import com.watchchat.whatsapp.sdk.compat.WatchChatSDKClient;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12097f;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12114n0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12116o0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12118p0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12120q0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12122r0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12105j;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.HttpUrl;
import p015ak.C0315s1;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public final class WatchChatSDKClient implements AutoCloseable {

    /* JADX INFO: renamed from: j */
    public static final Object f68934j = new Object();

    /* JADX INFO: renamed from: k */
    public static final ExecutorService f68935k = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: l */
    public static final LinkedHashMap f68936l = new LinkedHashMap();

    /* JADX INFO: renamed from: m */
    public static final EnumMap f68937m = new EnumMap(WaEnvironment.class);

    /* JADX INFO: renamed from: n */
    public static InterfaceC12105j f68938n;

    /* JADX INFO: renamed from: a */
    public final InterfaceC12105j f68939a;

    /* JADX INFO: renamed from: b */
    public final WaTypes.AccountSlot f68940b;

    /* JADX INFO: renamed from: c */
    public final WhatsAppAccount f68941c;

    /* JADX INFO: renamed from: d */
    public final String f68942d;

    /* JADX INFO: renamed from: e */
    public final C12114n0 f68943e = new C12114n0();

    /* JADX INFO: renamed from: f */
    public volatile SDKEventListener f68944f;

    /* JADX INFO: renamed from: g */
    public volatile WaTypes.LoginSnapshot f68945g;

    /* JADX INFO: renamed from: h */
    public volatile String f68946h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f68947i;

    public WatchChatSDKClient(InterfaceC12105j interfaceC12105j, WhatsAppAccount whatsAppAccount, String str) {
        this.f68939a = interfaceC12105j;
        this.f68940b = whatsAppAccount.slot();
        this.f68941c = whatsAppAccount;
        this.f68942d = str;
        whatsAppAccount.addListener(new C12116o0(this));
    }

    /* JADX INFO: renamed from: a */
    public static String m66300a(WaTypes.Message message) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("slotId", message.slot.slotId);
        jsonObject.addProperty("messageId", message.messageId);
        jsonObject.addProperty("toDerJid", message.target.chatId);
        jsonObject.addProperty("senderJid", message.senderId);
        if (!message.senderName.isEmpty()) {
            jsonObject.addProperty("senderName", message.senderName);
        }
        jsonObject.addProperty("isFromMe", Boolean.valueOf(message.direction == WaTypes.Direction.OUTBOUND));
        jsonObject.addProperty("messageTime", Long.valueOf(message.timestampMillis / 1000));
        jsonObject.addProperty("messageCont", message.text);
        WaTypes.MessageType messageType = message.type;
        jsonObject.addProperty("messageType", messageType == WaTypes.MessageType.VOICE ? "ptt" : messageType == WaTypes.MessageType.FILE ? "document" : messageType.name().toLowerCase(Locale.ROOT));
        if (!message.replyToMessageId.isEmpty()) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("quotedId", message.replyToMessageId);
            jsonObject.add("quotedInfo", jsonObject2);
        }
        if (message.media != null) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("mediaId", message.messageId);
            jsonObject3.addProperty("mimeType", message.media.mimeType);
            jsonObject3.addProperty("fileLength", Long.valueOf(message.media.contentLength));
            jsonObject3.addProperty("fileName", message.media.fileName);
            jsonObject3.addProperty("downloadMethod", "downloadMedia");
            jsonObject.add("mediaInfo", jsonObject3);
        }
        if (!message.receipts.isEmpty()) {
            JsonArray jsonArray = new JsonArray();
            for (WaTypes.MessageReceipt messageReceipt : message.receipts) {
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("status", messageReceipt.status.name().toLowerCase(Locale.ROOT));
                jsonObject4.addProperty("timestampMillis", Long.valueOf(messageReceipt.timestampMillis));
                jsonObject4.addProperty("participantId", messageReceipt.participantId);
                jsonObject4.addProperty("receiptType", messageReceipt.receiptType);
                jsonObject4.addProperty("failureReason", messageReceipt.failureReason);
                jsonArray.add(jsonObject4);
            }
            jsonObject.add("receipts", jsonArray);
        }
        JsonObject asJsonObject = JsonParser.parseString(message.structuredContentJson).getAsJsonObject();
        String[] strArr = {"contactInfo", "locationInfo", "pollInfo", "reactionInfo"};
        for (int i10 = 0; i10 < 4; i10++) {
            String str = strArr[i10];
            if (asJsonObject.has(str) && asJsonObject.get(str).isJsonObject()) {
                jsonObject.add(str, asJsonObject.get(str).deepCopy());
            }
        }
        return jsonObject.toString();
    }

    public static List<String> accountSlotIds() {
        ArrayList arrayList;
        synchronized (f68934j) {
            arrayList = new ArrayList(f68936l.keySet());
        }
        return arrayList;
    }

    public static void auth(Context context, final WaEnvironment waEnvironment, final String str, final String str2, final String str3, final SDKInitCallback sDKInitCallback) {
        Objects.requireNonNull(context, C11869f.f67397X);
        Objects.requireNonNull(waEnvironment, "environment");
        Objects.requireNonNull(sDKInitCallback, "callback");
        Context applicationContext = context.getApplicationContext();
        final Context context2 = applicationContext == null ? context : applicationContext;
        final Handler handler = new Handler(Looper.getMainLooper());
        f68935k.execute(new Runnable() { // from class: bk.a
            @Override // java.lang.Runnable
            public final void run() {
                WatchChatSDKClient.m66302a(context2, waEnvironment, str, str2, str3, handler, sDKInitCallback);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static WaTypes.ChatTarget m66316c(String str) {
        if (str != null) {
            return new WaTypes.ChatTarget(str, str.endsWith("@g.us") ? WaTypes.TargetType.GROUP : WaTypes.TargetType.DIRECT);
        }
        C16412h0.m82600a("chatJID is required");
        return null;
    }

    public static WaDiagnostics diagnostics() {
        WaDiagnostics waDiagnostics;
        synchronized (f68934j) {
            try {
                InterfaceC12105j interfaceC12105j = f68938n;
                if (interfaceC12105j == null) {
                    throw new IllegalStateException("authorize an SDK client first");
                }
                waDiagnostics = ((C12097f) interfaceC12105j).f69093g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return waDiagnostics;
    }

    public static WatchChatSDKClient getInstance() {
        WatchChatSDKClient watchChatSDKClient;
        synchronized (f68934j) {
            try {
                LinkedHashMap linkedHashMap = f68936l;
                if (linkedHashMap.size() > 1) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "multiple accounts: use getInstance(slotId)");
                }
                watchChatSDKClient = linkedHashMap.isEmpty() ? null : (WatchChatSDKClient) linkedHashMap.values().iterator().next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return watchChatSDKClient;
    }

    public static WatchChatSDKClient getInstanceForMac(String str) {
        WatchChatSDKClient watchChatSDKClientM66297a;
        synchronized (f68934j) {
            try {
                if (str == null) {
                    throw new IllegalArgumentException("MAC is required");
                }
                String upperCase = str.replace(SystemInfoUtil.COLON, "").replace("-", "").toUpperCase(Locale.ROOT);
                if (!upperCase.matches("[0-9A-F]{12}")) {
                    throw new IllegalArgumentException("invalid MAC");
                }
                watchChatSDKClientM66297a = m66297a(upperCase);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return watchChatSDKClientM66297a;
    }

    public static boolean isInitialized() {
        boolean z10;
        synchronized (f68934j) {
            z10 = !f68936l.isEmpty();
        }
        return z10;
    }

    public static String sdkVersion() {
        return WhatsAppSdk.version();
    }

    public WaAuthorizationStatus authorizationStatus() {
        m66334g();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        return ((C12097f) interfaceC12105j).f69091e.leaseStatus(this.f68940b);
    }

    /* JADX INFO: renamed from: b */
    public final void m66326b() {
        try {
            JsonArray jsonArray = new JsonArray();
            String str = "";
            do {
                WaTypes.Page<WaTypes.LinkedDevice> pageJoin = this.f68941c.linkedDevices(new WaTypes.PageRequest(str, 100)).toCompletableFuture().join();
                for (T t10 : pageJoin.items) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("jid", t10.f68879id);
                    jsonObject.addProperty("current", Boolean.valueOf(t10.current));
                    jsonArray.add(jsonObject);
                }
                if (str.equals(pageJoin.nextCursor) && !str.isEmpty()) {
                    throw new WaException(WaErrorCode.INTERNAL, "linked device cursor did not advance");
                }
                str = pageJoin.nextCursor;
                if (str.isEmpty()) {
                    break;
                }
            } while (jsonArray.size() < 2000);
            final String string = jsonArray.toString();
            InterfaceC12124s0 interfaceC12124s0 = new InterfaceC12124s0() { // from class: bk.n
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onLinkedDevicesResult(true, string, "");
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s0);
        } catch (RuntimeException e10) {
            InterfaceC12124s0 interfaceC12124s1 = new InterfaceC12124s0() { // from class: bk.o
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onLinkedDevicesResult(false, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, WatchChatSDKClient.m66301a((Throwable) e10));
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s1);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f68947i) {
            return;
        }
        synchronized (f68934j) {
            try {
                m66335h();
                LinkedHashMap linkedHashMap = f68936l;
                if (linkedHashMap.get(this.f68940b.slotId) == this) {
                    linkedHashMap.remove(this.f68940b.slotId);
                }
                ((C12097f) this.f68939a).m66514a(this.f68940b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void confirmPasskeyPairing() {
        m66334g();
        this.f68941c.confirmPasskeyPairing().toCompletableFuture().join();
    }

    public String createShortLink(String str) {
        m66334g();
        if (this.f68941c.loginStatus().toCompletableFuture().join().state != WaTypes.LoginState.LOGGED_IN) {
            C0315s1.m1252a(WaErrorCode.NOT_LOGGED_IN, "link this WhatsApp account before creating a short link");
            return null;
        }
        InterfaceC12105j interfaceC12105j = this.f68939a;
        ((C12097f) interfaceC12105j).f69091e.verify(this.f68940b);
        InterfaceC12105j interfaceC12105j2 = this.f68939a;
        return ((C12097f) interfaceC12105j2).f69096j.create(this.f68940b, str);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m66331d() {
        try {
            this.f68941c.relinkForInternalTest().toCompletableFuture().join();
            this.f68945g = null;
            synchronized (this.f68943e) {
                this.f68943e.clear();
            }
            this.f68946h = null;
            m66322a(this.f68941c.startLogin().toCompletableFuture().join());
        } catch (RuntimeException e10) {
            m66324a(e10);
        }
    }

    public void downloadMedia(String str, String str2, OutputStream outputStream) {
        WaTypes.MediaRef mediaRef;
        m66334g();
        m66333f();
        synchronized (this.f68943e) {
            mediaRef = (WaTypes.MediaRef) this.f68943e.get(str + "\u0000" + str2);
        }
        if (mediaRef == null) {
            C0315s1.m1252a(WaErrorCode.NOT_FOUND, "load this account's message/history before downloading media");
            return;
        }
        WhatsAppAccount whatsAppAccount = this.f68941c;
        Objects.requireNonNull(outputStream, "destination");
        whatsAppAccount.downloadMedia(mediaRef, outputStream).toCompletableFuture().join();
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m66332e() {
        try {
            m66322a(this.f68941c.restartConnection().toCompletableFuture().join());
        } catch (RuntimeException e10) {
            m66324a(e10);
        }
    }

    public WaEnvironment environment() {
        return ((C12097f) this.f68939a).f69088b;
    }

    /* JADX INFO: renamed from: f */
    public final void m66333f() {
        if (this.f68947i) {
            C0315s1.m1252a(WaErrorCode.CLOSED, "client is closed");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m66334g() {
        m66333f();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        C18248r0.m88772a("blocking compatibility method must run on a worker thread");
    }

    public String getAccountSlotId() {
        return this.f68940b.slotId;
    }

    public String getChatsJSON() {
        m66334g();
        JsonArray jsonArray = new JsonArray();
        String str = "";
        do {
            WaTypes.Page<WaTypes.Chat> pageJoin = this.f68941c.chats(new WaTypes.PageRequest(str, 100)).toCompletableFuture().join();
            for (T t10 : pageJoin.items) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("jid", t10.target.chatId);
                jsonObject.addProperty("name", t10.title);
                jsonObject.addProperty("preview", t10.preview);
                jsonObject.addProperty("unreadCount", Integer.valueOf(t10.unreadCount));
                jsonObject.addProperty("lastMessageTime", Long.valueOf(t10.lastMessageAtMillis / 1000));
                jsonArray.add(jsonObject);
            }
            if (str.equals(pageJoin.nextCursor) && !str.isEmpty()) {
                C0315s1.m1252a(WaErrorCode.INTERNAL, "chat cursor did not advance");
                return null;
            }
            str = pageJoin.nextCursor;
            if (str.isEmpty()) {
                break;
            }
        } while (jsonArray.size() < 2000);
        return jsonArray.toString();
    }

    public void getContacts() {
        m66333f();
        f68935k.execute(new Runnable() { // from class: bk.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f7325a.m66320a();
            }
        });
    }

    public String getCurrentChatJid() {
        return this.f68946h;
    }

    public String getDeviceMac() {
        return this.f68940b.deviceMac;
    }

    public String getGroupsJSON() {
        m66334g();
        JsonArray jsonArray = new JsonArray();
        String str = "";
        do {
            WaTypes.Page<WaTypes.Group> pageJoin = this.f68941c.groups(new WaTypes.PageRequest(str, 100)).toCompletableFuture().join();
            for (T t10 : pageJoin.items) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("jid", t10.f68878id);
                jsonObject.addProperty("name", t10.title);
                jsonObject.addProperty("participantCount", Integer.valueOf(t10.participantCount));
                if (!t10.description.isEmpty()) {
                    jsonObject.addProperty("description", t10.description);
                }
                if (!t10.creatorId.isEmpty()) {
                    jsonObject.addProperty("creatorJid", t10.creatorId);
                }
                long j10 = t10.createdAtMillis;
                if (j10 > 0) {
                    jsonObject.addProperty("creationTime", Long.valueOf(j10 / 1000));
                }
                jsonObject.addProperty("isAnnouncement", Boolean.valueOf(t10.announcement));
                jsonObject.addProperty("isLocked", Boolean.valueOf(t10.locked));
                jsonObject.addProperty("membershipApproval", Boolean.valueOf(t10.membershipApproval));
                JsonArray jsonArray2 = new JsonArray();
                Iterator<String> it = t10.participantIds.iterator();
                while (it.hasNext()) {
                    jsonArray2.add(it.next());
                }
                jsonObject.add("participantJids", jsonArray2);
                jsonArray.add(jsonObject);
            }
            if (str.equals(pageJoin.nextCursor) && !str.isEmpty()) {
                C0315s1.m1252a(WaErrorCode.INTERNAL, "group cursor did not advance");
                return null;
            }
            str = pageJoin.nextCursor;
            if (str.isEmpty()) {
                break;
            }
        } while (jsonArray.size() < 2000);
        return jsonArray.toString();
    }

    public String getHistoryPageJSON(String str, String str2, int i10) {
        m66334g();
        WhatsAppAccount whatsAppAccount = this.f68941c;
        WaTypes.ChatTarget chatTargetM66316c = m66316c(str);
        if (i10 < 1 || i10 > 100) {
            C16412h0.m82600a("history page limit must be 1..100");
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (!str2.isEmpty()) {
            if (!str2.matches("0|[1-9][0-9]{0,4}")) {
                C16412h0.m82600a("invalid history cursor");
                return null;
            }
            if (Integer.parseInt(str2) > 10000) {
                C16412h0.m82600a("history cursor exceeds native range");
                return null;
            }
        }
        WaTypes.Page<WaTypes.Message> pageJoin = whatsAppAccount.history(chatTargetM66316c, new WaTypes.PageRequest(str2, i10)).toCompletableFuture().join();
        Iterator it = pageJoin.items.iterator();
        while (it.hasNext()) {
            m66327b((WaTypes.Message) it.next());
        }
        JsonArray jsonArray = new JsonArray();
        Iterator it2 = pageJoin.items.iterator();
        while (it2.hasNext()) {
            jsonArray.add(JsonParser.parseString(m66300a((WaTypes.Message) it2.next())));
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("messages", jsonArray);
        jsonObject.addProperty("nextCursor", pageJoin.nextCursor);
        return jsonObject.toString();
    }

    public void getLinkedDevices() {
        m66333f();
        f68935k.execute(new Runnable() { // from class: bk.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f7338a.m66326b();
            }
        });
    }

    public String getMyContactQrShortLink(boolean z10) {
        return createShortLink(getMyContactQrUrl(z10));
    }

    public String getMyContactQrUrl(boolean z10) {
        m66334g();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        ((C12097f) interfaceC12105j).f69091e.verify(this.f68940b);
        return this.f68941c.contactQrUrl(z10).toCompletableFuture().join();
    }

    public SDKUserInfo getUserInfo() {
        m66334g();
        WaTypes.AccountProfile accountProfileJoin = this.f68941c.profile().toCompletableFuture().join();
        return new SDKUserInfo(accountProfileJoin.accountId, accountProfileJoin.displayName, accountProfileJoin.phone);
    }

    /* JADX INFO: renamed from: h */
    public final void m66335h() {
        this.f68947i = true;
        this.f68945g = null;
        this.f68946h = null;
        synchronized (this.f68943e) {
            this.f68943e.clear();
        }
        this.f68944f = null;
    }

    public boolean hasCurrentChat() {
        return this.f68946h != null;
    }

    public WaFuture<WaExistingSessionSnapshot> inspectExistingSession() {
        m66333f();
        return this.f68941c.inspectExistingSession();
    }

    public boolean isLoggedIn() {
        WaTypes.LoginSnapshot loginSnapshot = this.f68945g;
        return (this.f68947i || loginSnapshot == null || loginSnapshot.state != WaTypes.LoginState.LOGGED_IN) ? false : true;
    }

    public void loadMessageHistory(final String str) {
        m66333f();
        f68935k.execute(new Runnable() { // from class: bk.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f7313a.m66329b(str);
            }
        });
    }

    public void login() {
        m66333f();
        f68935k.execute(new Runnable() { // from class: bk.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f7326a.m66330c();
            }
        });
    }

    public boolean loginIfNeeded() {
        m66333f();
        if (isLoggedIn()) {
            return false;
        }
        login();
        return true;
    }

    public void logout() {
        m66333f();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        WaTypes.AccountSlot accountSlot = this.f68940b;
        C12097f c12097f = (C12097f) interfaceC12105j;
        m66319a(WaExitIntent.Mode.LOGOUT == WaExitIntent.Mode.UNBIND ? c12097f.f69095i.unbind(accountSlot) : c12097f.f69095i.logout(accountSlot));
    }

    public WaFuture<WaExitResult> logoutDetailed() {
        m66333f();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        WaTypes.AccountSlot accountSlot = this.f68940b;
        C12097f c12097f = (C12097f) interfaceC12105j;
        return m66319a(WaExitIntent.Mode.LOGOUT == WaExitIntent.Mode.UNBIND ? c12097f.f69095i.unbind(accountSlot) : c12097f.f69095i.logout(accountSlot));
    }

    public void relinkAfterUserConfirmation() {
        m66333f();
        f68935k.execute(new Runnable() { // from class: bk.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f7334a.m66331d();
            }
        });
    }

    public void restartConnection() {
        m66333f();
        this.f68945g = null;
        f68935k.execute(new Runnable() { // from class: bk.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f7328a.m66332e();
            }
        });
    }

    public WaFuture<WaExistingSessionSnapshot> restoreExistingSession() {
        m66333f();
        return this.f68941c.restoreExistingSession();
    }

    public void resumeConnection() {
        login();
    }

    public WaFuture<WaExitResult> retryExit() {
        InterfaceC12105j interfaceC12105j = this.f68939a;
        return m66319a(((C12097f) interfaceC12105j).f69095i.retry(this.f68940b));
    }

    public void revalidateAuthorization() {
        m66334g();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        ((C12097f) interfaceC12105j).f69091e.revalidate(this.f68940b);
    }

    public String sendMedia(String str, WaTypes.MediaKind mediaKind, String str2, String str3, String str4) {
        WaErrorCode waErrorCode;
        String str5;
        String str6;
        m66334g();
        if (mediaKind == WaTypes.MediaKind.VOICE) {
            waErrorCode = WaErrorCode.UNSUPPORTED_MEDIA;
            str5 = "use sendVoiceFromAudio or sendOggAudio for voice";
        } else {
            if (mediaKind != WaTypes.MediaKind.STICKER || ("image/webp".equalsIgnoreCase(str3) && (str4 == null || str4.isEmpty()))) {
                Objects.requireNonNull(str2, "filePath");
                File file = new File(str2);
                if (!file.isFile() || file.length() == 0) {
                    str6 = "media file is empty";
                } else {
                    if (str3 != null && !str3.trim().isEmpty()) {
                        C12122r0 c12122r0 = new C12122r0(file, str3);
                        WhatsAppAccount whatsAppAccount = this.f68941c;
                        WaTypes.ChatTarget chatTargetM66316c = m66316c(str);
                        if (str4 == null) {
                            str4 = "";
                        }
                        WaTypes.Receipt receiptJoin = whatsAppAccount.sendMedia(chatTargetM66316c, mediaKind, c12122r0, str4, UUID.randomUUID().toString(), "").toCompletableFuture().join();
                        return receiptJoin.remoteMessageId.isEmpty() ? receiptJoin.clientMessageId : receiptJoin.remoteMessageId;
                    }
                    str6 = "mimeType is required";
                }
                C16412h0.m82600a(str6);
                return null;
            }
            waErrorCode = WaErrorCode.UNSUPPORTED_MEDIA;
            str5 = "sticker requires image/webp and an empty caption";
        }
        C0315s1.m1252a(waErrorCode, str5);
        return null;
    }

    public String sendMessage(String str, String str2) {
        m66334g();
        WaTypes.Receipt receiptJoin = this.f68941c.sendText(m66316c(str), str2, UUID.randomUUID().toString(), "").toCompletableFuture().join();
        return receiptJoin.remoteMessageId.isEmpty() ? receiptJoin.clientMessageId : receiptJoin.remoteMessageId;
    }

    public String sendOggAudio(String str, String str2, long j10) {
        m66334g();
        Objects.requireNonNull(str2, "audioPath");
        File file = new File(str2);
        if (!file.isFile() || !file.getName().toLowerCase(Locale.ROOT).endsWith(".ogg") || j10 < 1 || j10 > 2147483647L) {
            C16412h0.m82600a("OGG/Opus file and positive duration required");
            return null;
        }
        WaTypes.Receipt receiptJoin = this.f68941c.sendMedia(m66316c(str), WaTypes.MediaKind.VOICE, new C12118p0(file, j10), "", UUID.randomUUID().toString(), "").toCompletableFuture().join();
        return receiptJoin.remoteMessageId.isEmpty() ? receiptJoin.clientMessageId : receiptJoin.remoteMessageId;
    }

    public String sendOggAudioToCurrentChat(String str, long j10) {
        String str2 = this.f68946h;
        if (str2 != null) {
            return sendOggAudio(str2, str, j10);
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "current chat is not selected");
        return null;
    }

    public String sendSticker(String str, String str2) {
        return sendMedia(str, WaTypes.MediaKind.STICKER, str2, "image/webp", "");
    }

    public String sendStickerToCurrentChat(String str) {
        String str2 = this.f68946h;
        if (str2 != null) {
            return sendSticker(str2, str);
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "current chat is not selected");
        return null;
    }

    public String sendTextToCurrentChat(String str) {
        String str2 = this.f68946h;
        if (str2 != null) {
            return sendMessage(str2, str);
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "current chat is not selected");
        return null;
    }

    public String sendVoiceFromAudio(String str, String str2) {
        m66334g();
        Objects.requireNonNull(str2, "audioPath");
        File file = new File(str2);
        if (!file.isFile() || file.length() == 0 || file.length() > 16777216) {
            C16412h0.m82600a("audio file is empty or exceeds 16 MiB");
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        int iMax = 1;
        try {
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null) {
                iMax = Math.max(1, (int) Math.min(2147483647L, (Long.parseLong(strExtractMetadata) + 999) / 1000));
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
                throw th2;
            } catch (IOException unused2) {
                throw th2;
            }
        }
        try {
            mediaMetadataRetriever.release();
        } catch (IOException unused3) {
        }
        WaTypes.Receipt receiptJoin = this.f68941c.sendMedia(m66316c(str), WaTypes.MediaKind.VOICE, new C12120q0(file, iMax), "", UUID.randomUUID().toString(), "").toCompletableFuture().join();
        return receiptJoin.remoteMessageId.isEmpty() ? receiptJoin.clientMessageId : receiptJoin.remoteMessageId;
    }

    public String sendVoiceFromAudioToCurrentChat(String str) {
        String str2 = this.f68946h;
        if (str2 != null) {
            return sendVoiceFromAudio(str2, str);
        }
        C0315s1.m1252a(WaErrorCode.INVALID_TARGET, "current chat is not selected");
        return null;
    }

    public String sendWatchReplyText(String str, String str2, String str3, String str4) {
        m66334g();
        WaTypes.Receipt receiptJoin = this.f68941c.sendWatchReplyText(m66316c(str), str2, str3, str4).toCompletableFuture().join();
        return receiptJoin.remoteMessageId.isEmpty() ? receiptJoin.clientMessageId : receiptJoin.remoteMessageId;
    }

    public void setCurrentChatJid(String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        } else {
            m66316c(str);
        }
        this.f68946h = str;
    }

    public void setEventListener(SDKEventListener sDKEventListener) {
        this.f68944f = sDKEventListener;
    }

    public void submitPasskeyResponse(String str) {
        m66334g();
        this.f68941c.submitPasskeyResponse(str).toCompletableFuture().join();
    }

    public WaFuture<WaExitResult> unbind() {
        m66333f();
        InterfaceC12105j interfaceC12105j = this.f68939a;
        return m66319a(((C12097f) interfaceC12105j).f69095i.unbind(this.f68940b));
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m66330c() {
        try {
            m66322a(this.f68941c.startLogin().toCompletableFuture().join());
        } catch (RuntimeException e10) {
            m66324a(e10);
        }
    }

    public String sendWatchReplyText(String str, String str2) {
        return sendWatchReplyText(str, str2, UUID.randomUUID().toString(), "");
    }

    public static void auth(Context context, String str, String str2, String str3, SDKInitCallback sDKInitCallback) {
        auth(context, WaEnvironment.TEST, str, str2, str3, sDKInitCallback);
    }

    public static WatchChatSDKClient getInstance(String str) {
        WatchChatSDKClient watchChatSDKClient;
        synchronized (f68934j) {
            watchChatSDKClient = (WatchChatSDKClient) f68936l.get(str);
        }
        return watchChatSDKClient;
    }

    /* JADX INFO: renamed from: b */
    public final void m66328b(InterfaceC12124s0 interfaceC12124s0) {
        synchronized (f68934j) {
            WatchChatSDKClient watchChatSDKClientM66297a = m66297a(this.f68940b.deviceMac);
            if (f68938n == this.f68939a && (watchChatSDKClientM66297a == null || watchChatSDKClientM66297a == this)) {
                m66323a(interfaceC12124s0);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m66329b(final String str) {
        try {
            WaTypes.Page<WaTypes.Message> pageJoin = this.f68941c.history(m66316c(str), WaTypes.PageRequest.first(100)).toCompletableFuture().join();
            JsonArray jsonArray = new JsonArray();
            for (T t10 : pageJoin.items) {
                m66327b(t10);
                jsonArray.add(JsonParser.parseString(m66300a(t10)));
            }
            final String string = jsonArray.toString();
            InterfaceC12124s0 interfaceC12124s0 = new InterfaceC12124s0() { // from class: bk.v
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onHistoryMessages(str, string);
                }
            };
            if (!this.f68947i) {
                m66323a(interfaceC12124s0);
            }
            InterfaceC12124s0 interfaceC12124s1 = new InterfaceC12124s0() { // from class: bk.w
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onMessageHistoryLoaded(str, true, "");
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s1);
        } catch (RuntimeException e10) {
            InterfaceC12124s0 interfaceC12124s2 = new InterfaceC12124s0() { // from class: bk.b
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onMessageHistoryLoaded(str, false, WatchChatSDKClient.m66301a((Throwable) e10));
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m66327b(WaTypes.Message message) {
        if (message.media == null) {
            return;
        }
        synchronized (this.f68943e) {
            this.f68943e.put(message.target.chatId + "\u0000" + message.messageId, message.media);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66309a(WatchChatSDKClient watchChatSDKClient, InterfaceC12124s0 interfaceC12124s0) {
        if (watchChatSDKClient.f68947i) {
            return;
        }
        watchChatSDKClient.m66323a(interfaceC12124s0);
    }

    /* JADX INFO: renamed from: a */
    public static WatchChatSDKClient m66298a(String str, WaEnvironment waEnvironment, String str2, String str3, CompatRuntime$Factory compatRuntime$Factory) {
        String str4;
        WatchChatSDKClient watchChatSDKClientM66297a;
        Objects.requireNonNull(waEnvironment, "environment");
        if (str2 != null) {
            String upperCase = str2.replace(SystemInfoUtil.COLON, "").replace("-", "").toUpperCase(Locale.ROOT);
            if (upperCase.matches("[0-9A-F]{12}")) {
                if (str3 == null || !str3.matches("[a-f0-9]{32}")) {
                    C16412h0.m82600a("32-character channel is required");
                    return null;
                }
                synchronized (f68934j) {
                    try {
                        InterfaceC12105j interfaceC12105j = f68938n;
                        if (interfaceC12105j != null && !((C12097f) interfaceC12105j).f69089c.equals(str)) {
                            throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "different host AppID");
                        }
                        EnumMap enumMap = f68937m;
                        InterfaceC12105j interfaceC12105jCreate = (InterfaceC12105j) enumMap.get(waEnvironment);
                        if (interfaceC12105jCreate == null) {
                            interfaceC12105jCreate = compatRuntime$Factory.create();
                            if (((C12097f) interfaceC12105jCreate).f69088b != waEnvironment || !((C12097f) interfaceC12105jCreate).f69089c.equals(str)) {
                                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "runtime environment or host mismatch");
                            }
                            enumMap.put(waEnvironment, interfaceC12105jCreate);
                        }
                        if (f68938n != interfaceC12105jCreate) {
                            Iterator it = new ArrayList(f68936l.values()).iterator();
                            while (it.hasNext()) {
                                ((WatchChatSDKClient) it.next()).close();
                            }
                            InterfaceC12105j interfaceC12105j2 = f68938n;
                            if (interfaceC12105j2 != null && !((C12097f) interfaceC12105j2).m66515a()) {
                                throw new WaException(WaErrorCode.NOT_READY, "previous environment connection is still closing", true, 1000L, null);
                            }
                            f68938n = interfaceC12105jCreate;
                        }
                        watchChatSDKClientM66297a = m66297a(upperCase);
                        if (watchChatSDKClientM66297a != null && !watchChatSDKClientM66297a.f68942d.equals(str3)) {
                            throw new WaException(WaErrorCode.UNAUTHORIZED, "channel changed for active account");
                        }
                        WhatsAppAccount whatsAppAccountM66513a = ((C12097f) interfaceC12105jCreate).m66513a(upperCase, str3);
                        if (watchChatSDKClientM66297a == null || watchChatSDKClientM66297a.f68941c != whatsAppAccountM66513a) {
                            if (watchChatSDKClientM66297a != null) {
                                watchChatSDKClientM66297a.m66335h();
                            }
                            watchChatSDKClientM66297a = new WatchChatSDKClient(interfaceC12105jCreate, whatsAppAccountM66513a, str3);
                            f68936l.put(watchChatSDKClientM66297a.f68940b.slotId, watchChatSDKClientM66297a);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return watchChatSDKClientM66297a;
            }
            str4 = "invalid MAC";
        } else {
            str4 = "MAC is required";
        }
        C16412h0.m82600a(str4);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66301a(Throwable th2) {
        while ((th2 instanceof WaFuture.WaFutureException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        if (th2 instanceof WaException) {
            return ((WaException) th2).code().name();
        }
        return th2 instanceof IllegalArgumentException ? "INVALID_ARGUMENT" : "INTERNAL";
    }

    /* JADX INFO: renamed from: a */
    public static JsonObject m66296a(WaTypes.Contact contact) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("jid", contact.f68875id);
        jsonObject.addProperty("name", contact.displayName);
        jsonObject.addProperty("phone", contact.phone);
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = contact.aliases.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next());
        }
        jsonObject.add("aliases", jsonArray);
        return jsonObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m66323a(InterfaceC12124s0 interfaceC12124s0) {
        SDKEventListener sDKEventListener = this.f68944f;
        if (sDKEventListener == null) {
            return;
        }
        try {
            interfaceC12124s0.mo8330a(sDKEventListener);
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66305a(WaTypes.Receipt receipt, SDKEventListener sDKEventListener) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("clientMessageId", receipt.clientMessageId);
        jsonObject.addProperty("remoteMessageId", receipt.remoteMessageId);
        jsonObject.addProperty("chatJID", receipt.target.chatId);
        jsonObject.addProperty("status", receipt.status.name().toLowerCase(Locale.ROOT));
        jsonObject.addProperty("participantId", receipt.participantId);
        jsonObject.addProperty("receiptType", receipt.receiptType);
        jsonObject.addProperty("failureReason", receipt.failureReason);
        jsonObject.addProperty("timestampMillis", Long.valueOf(receipt.timestampMillis));
        try {
            sDKEventListener.onMessageReceiptDetail(jsonObject.toString());
        } catch (RuntimeException unused) {
        }
        if (receipt.participantId.isEmpty()) {
            sDKEventListener.onMessageStatusUpdated(receipt.remoteMessageId.isEmpty() ? receipt.clientMessageId : receipt.remoteMessageId, receipt.target.chatId, receipt.status.name().toLowerCase(Locale.ROOT));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66324a(final RuntimeException runtimeException) {
        InterfaceC12124s0 interfaceC12124s0 = new InterfaceC12124s0() { // from class: bk.p
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onLogError(WatchChatSDKClient.m66301a((Throwable) runtimeException));
            }
        };
        if (this.f68947i) {
            return;
        }
        m66323a(interfaceC12124s0);
    }

    /* JADX INFO: renamed from: a */
    public static WatchChatSDKClient m66297a(String str) {
        for (WatchChatSDKClient watchChatSDKClient : f68936l.values()) {
            if (!watchChatSDKClient.f68947i && watchChatSDKClient.f68940b.deviceMac.equals(str)) {
                return watchChatSDKClient;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66319a(WaFuture waFuture) {
        this.f68947i = true;
        this.f68945g = null;
        this.f68946h = null;
        synchronized (this.f68943e) {
            this.f68943e.clear();
        }
        synchronized (f68934j) {
            try {
                LinkedHashMap linkedHashMap = f68936l;
                if (linkedHashMap.get(this.f68940b.slotId) == this) {
                    linkedHashMap.remove(this.f68940b.slotId);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return waFuture.whenComplete(new WaFuture.Completion() { // from class: bk.r
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Completion
            public final void accept(Object obj, Throwable th3) {
                this.f7335a.m66321a((WaExitResult) obj, th3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m66325a(boolean z10, WaTypes.LoginSnapshot loginSnapshot, SDKEventListener sDKEventListener) {
        WaTypes.AccountProfile accountProfile;
        sDKEventListener.onConnectionStateChanged(z10);
        if (this.f68947i) {
            return;
        }
        sDKEventListener.onLoginResult(z10, loginSnapshot.state.name());
        if (this.f68947i || !z10 || (accountProfile = loginSnapshot.profile) == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("accountId", accountProfile.accountId);
        jsonObject.addProperty("displayName", accountProfile.displayName);
        jsonObject.addProperty("phoneNumber", accountProfile.phone);
        sDKEventListener.onUserInfoReady(jsonObject.toString(), loginSnapshot.profile.phone);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC12105j m66299a(Context context, WaEnvironment waEnvironment, String str) {
        return new C12097f(context, waEnvironment, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m66308a(WatchChatSDKClient watchChatSDKClient, SDKInitCallback sDKInitCallback) {
        synchronized (f68934j) {
            try {
                if (!watchChatSDKClient.f68947i && f68938n == watchChatSDKClient.f68939a && f68936l.get(watchChatSDKClient.f68940b.slotId) == watchChatSDKClient) {
                    sDKInitCallback.onSuccess(0);
                } else {
                    sDKInitCallback.onError(WaErrorCode.CLOSED.name());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66302a(final Context context, final WaEnvironment waEnvironment, String str, String str2, final String str3, Handler handler, final SDKInitCallback sDKInitCallback) {
        try {
            final WatchChatSDKClient watchChatSDKClientM66298a = m66298a(context.getPackageName(), waEnvironment, str, str2, new CompatRuntime$Factory() { // from class: bk.d
                @Override // com.watchchat.whatsapp.sdk.compat.CompatRuntime$Factory
                public final InterfaceC12105j create() {
                    return WatchChatSDKClient.m66299a(context, waEnvironment, str3);
                }
            });
            handler.post(new Runnable() { // from class: bk.e
                @Override // java.lang.Runnable
                public final void run() {
                    WatchChatSDKClient.m66308a(this.f7318a, sDKInitCallback);
                }
            });
        } catch (RuntimeException e10) {
            final String strM66301a = m66301a((Throwable) e10);
            handler.post(new Runnable() { // from class: bk.f
                @Override // java.lang.Runnable
                public final void run() {
                    sDKInitCallback.onError(strM66301a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66321a(final WaExitResult waExitResult, Throwable th2) {
        final String str;
        if (th2 != null) {
            m66328b(new InterfaceC12124s0() { // from class: bk.j
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onLogoutResult(false, "EXIT_PENDING");
                }
            });
            return;
        }
        m66328b(new InterfaceC12124s0() { // from class: bk.k
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onAccountExitResult(waExitResult);
            }
        });
        WaErrorCode waErrorCode = waExitResult.localError;
        if (waErrorCode == WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE) {
            str = "LOCAL_CLEARED_NATIVE_KEY_PENDING";
        } else if (waErrorCode == WaErrorCode.LOCAL_CLEANUP_INCOMPLETE) {
            str = "LOCAL_CLEARED_SEND_JOURNAL_PENDING";
        } else {
            WaExitResult.Phase phase = waExitResult.localCleanup;
            WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
            if (phase != phase2) {
                str = "EXIT_PENDING";
            } else if (waExitResult.serverUnbind != phase2) {
                str = "LOCAL_CLEARED_SERVER_REVOKE_PENDING";
            } else {
                str = waExitResult.thirdPartyLogout == phase2 ? "LOCAL_CLEARED_REMOTE_UNLINK_CONFIRMED" : "LOCAL_CLEARED_REMOTE_UNLINK_UNVERIFIED";
            }
        }
        m66328b(new InterfaceC12124s0() { // from class: bk.m
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onLogoutResult(waExitResult.complete(), str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m66320a() {
        try {
            JsonArray jsonArray = new JsonArray();
            String str = "";
            do {
                WaTypes.Page<WaTypes.Contact> pageJoin = this.f68941c.contacts(new WaTypes.PageRequest(str, 100)).toCompletableFuture().join();
                Iterator it = pageJoin.items.iterator();
                while (it.hasNext()) {
                    jsonArray.add(m66296a((WaTypes.Contact) it.next()));
                }
                if (str.equals(pageJoin.nextCursor) && !str.isEmpty()) {
                    throw new WaException(WaErrorCode.INTERNAL, "contact cursor did not advance");
                }
                str = pageJoin.nextCursor;
                if (str.isEmpty()) {
                    break;
                }
            } while (jsonArray.size() < 2000);
            final String string = jsonArray.toString();
            InterfaceC12124s0 interfaceC12124s0 = new InterfaceC12124s0() { // from class: bk.s
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onContactsResult(true, string, "");
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s0);
        } catch (RuntimeException e10) {
            InterfaceC12124s0 interfaceC12124s1 = new InterfaceC12124s0() { // from class: bk.t
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onContactsResult(false, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, WatchChatSDKClient.m66301a((Throwable) e10));
                }
            };
            if (this.f68947i) {
                return;
            }
            m66323a(interfaceC12124s1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66322a(final WaTypes.LoginSnapshot loginSnapshot) {
        synchronized (this) {
            try {
                if (this.f68947i) {
                    return;
                }
                WaTypes.LoginSnapshot loginSnapshot2 = this.f68945g;
                this.f68945g = loginSnapshot;
                if (loginSnapshot2 != null && loginSnapshot2.state == loginSnapshot.state) {
                    WaTypes.AccountProfile accountProfile = loginSnapshot2.profile;
                    String str = accountProfile == null ? null : accountProfile.accountId;
                    WaTypes.AccountProfile accountProfile2 = loginSnapshot.profile;
                    if (Objects.equals(str, accountProfile2 == null ? null : accountProfile2.accountId)) {
                        WaTypes.AccountProfile accountProfile3 = loginSnapshot2.profile;
                        String str2 = accountProfile3 == null ? null : accountProfile3.displayName;
                        WaTypes.AccountProfile accountProfile4 = loginSnapshot.profile;
                        if (Objects.equals(str2, accountProfile4 != null ? accountProfile4.displayName : null)) {
                            return;
                        }
                    }
                }
                final boolean z10 = loginSnapshot.state == WaTypes.LoginState.LOGGED_IN;
                InterfaceC12124s0 interfaceC12124s0 = new InterfaceC12124s0() { // from class: bk.g
                    @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                    /* JADX INFO: renamed from: a */
                    public final void mo8330a(SDKEventListener sDKEventListener) {
                        this.f7322a.m66325a(z10, loginSnapshot, sDKEventListener);
                    }
                };
                if (this.f68947i) {
                    return;
                }
                m66323a(interfaceC12124s0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
