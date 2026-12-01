package com.watchchat.whatsapp.sdk;

import com.baidu.location.LocationConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaTypes {

    public static final class AccountProfile implements Scoped {
        public final String accountId;
        public final String displayName;
        public final String phone;
        public final AccountSlot slot;

        public AccountProfile(AccountSlot accountSlot, String str, String str2, String str3) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.accountId = WaTypes.m66211a(str, "accountId");
            this.displayName = WaTypes.m66210a(str2);
            this.phone = WaTypes.m66210a(str3);
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public static final class AccountSlot {
        public final String appId;
        public final String deviceMac;
        public final String partnerId;
        public final String serverSn;
        public final String slotId;

        public AccountSlot(String str, String str2, String str3, String str4, String str5) {
            this.partnerId = WaTypes.m66211a(str, "partnerId");
            this.appId = WaTypes.m66211a(str2, "appId");
            String upperCase = WaTypes.m66211a(str3, "deviceMac").replace(SystemInfoUtil.COLON, "").replace("-", "").toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[0-9A-F]{12}")) {
                C16412h0.m82600a("deviceMac must be six hexadecimal bytes");
                throw null;
            }
            this.deviceMac = upperCase;
            this.serverSn = WaTypes.m66211a(str4, "serverSn");
            this.slotId = WaTypes.m66211a(str5, "slotId");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof AccountSlot)) {
                return false;
            }
            AccountSlot accountSlot = (AccountSlot) obj;
            return this.partnerId.equals(accountSlot.partnerId) && this.appId.equals(accountSlot.appId) && this.deviceMac.equals(accountSlot.deviceMac) && this.serverSn.equals(accountSlot.serverSn) && this.slotId.equals(accountSlot.slotId);
        }

        public int hashCode() {
            return Objects.hash(this.partnerId, this.appId, this.deviceMac, this.serverSn, this.slotId);
        }

        public String toString() {
            return "AccountSlot{" + this.partnerId + WatchConstant.FAT_FS_ROOT + this.appId + WatchConstant.FAT_FS_ROOT + this.serverSn + WatchConstant.FAT_FS_ROOT + this.slotId + "}";
        }
    }

    public static final class ChatTarget {
        public final String chatId;
        public final TargetType type;

        public ChatTarget(String str, TargetType targetType) {
            String strM66211a = WaTypes.m66211a(str, "chatId");
            this.chatId = strM66211a;
            Objects.requireNonNull(targetType, "type");
            this.type = targetType;
            if (strM66211a.matches(targetType == TargetType.DIRECT ? "[1-9][0-9]*@(s\\.whatsapp\\.net|lid)" : "[0-9]+(?:-[0-9]+)*@g\\.us")) {
                return;
            }
            C16412h0.m82600a("unsupported WhatsApp chat target");
            throw null;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ChatTarget)) {
                return false;
            }
            ChatTarget chatTarget = (ChatTarget) obj;
            return this.chatId.equals(chatTarget.chatId) && this.type == chatTarget.type;
        }

        public int hashCode() {
            return Objects.hash(this.chatId, this.type);
        }
    }

    public static final class Contact implements Scoped {
        public final List<String> aliases;
        public final String displayName;

        /* JADX INFO: renamed from: id */
        public final String f68875id;
        public final String phone;
        public final AccountSlot slot;

        public Contact(AccountSlot accountSlot, String str, String str2, String str3, List<String> list) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.f68875id = WaTypes.m66211a(str, "id");
            this.displayName = WaTypes.m66210a(str2);
            this.phone = WaTypes.m66210a(str3);
            List<String> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list == null ? Collections.EMPTY_LIST : list));
            this.aliases = listUnmodifiableList;
            if (listUnmodifiableList.contains(null)) {
                C16412h0.m82600a("null contact alias");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public enum DeliveryStatus {
        ACCEPTED,
        SENT,
        DELIVERED,
        READ,
        PLAYED,
        FAILED
    }

    public enum Direction {
        INBOUND,
        OUTBOUND
    }

    public static final class EventPumpSnapshot implements Scoped {
        public final boolean authorizationRefreshing;
        public final String authorizationState;
        public final long lastAuthorizationDurationMillis;
        public final long lastNativeEventAtMillis;
        public final long lastPollAtMillis;
        public final long maxPollGapMillis;
        public final int nativeQueueDepth;
        public final boolean pollingEnabled;
        public final boolean sessionActive;
        public final AccountSlot slot;

        public EventPumpSnapshot(AccountSlot accountSlot, long j10, long j11, long j12, int i10, long j13, boolean z10, boolean z11, boolean z12, String str) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.lastPollAtMillis = j10;
            this.maxPollGapMillis = j11;
            this.lastNativeEventAtMillis = j12;
            this.nativeQueueDepth = i10;
            this.lastAuthorizationDurationMillis = j13;
            this.pollingEnabled = z10;
            this.sessionActive = z11;
            this.authorizationRefreshing = z12;
            this.authorizationState = WaTypes.m66210a(str);
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public static final class LinkedDevice implements Scoped {
        public final boolean current;

        /* JADX INFO: renamed from: id */
        public final String f68879id;
        public final AccountSlot slot;

        public LinkedDevice(AccountSlot accountSlot, String str, boolean z10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.f68879id = WaTypes.m66211a(str, "id");
            this.current = z10;
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public enum LoginState {
        NEEDS_LOGIN,
        QR_READY,
        WAITING_FOR_SCAN,
        LOGGED_IN,
        DISCONNECTED,
        ERROR
    }

    public enum MediaKind {
        IMAGE,
        VOICE,
        AUDIO,
        VIDEO,
        FILE,
        STICKER
    }

    public interface MediaSource {
        long contentLength();

        default int durationSeconds() {
            return 0;
        }

        String fileName();

        String mimeType();

        InputStream openStream() throws IOException;
    }

    public static final class MessageReceipt {
        public final String failureReason;
        public final String participantId;
        public final String receiptType;
        public final DeliveryStatus status;
        public final long timestampMillis;

        public MessageReceipt(DeliveryStatus deliveryStatus, long j10, String str, String str2, String str3) {
            Objects.requireNonNull(deliveryStatus, "status");
            this.status = deliveryStatus;
            if (j10 < 0) {
                C16412h0.m82600a("receipt timestamp is invalid");
                throw null;
            }
            this.timestampMillis = j10;
            this.participantId = WaTypes.m66210a(str);
            this.receiptType = WaTypes.m66210a(str2);
            this.failureReason = WaTypes.m66210a(str3);
        }
    }

    public enum MessageType {
        TEXT,
        EXTENDED_TEXT,
        IMAGE,
        VIDEO,
        GIF,
        VOICE,
        AUDIO,
        FILE,
        STICKER,
        CONTACT,
        LOCATION,
        REACTION,
        POLL,
        UNKNOWN
    }

    public static final class Page<T extends Scoped> {
        public final List<T> items;
        public final String nextCursor;

        public Page(List<T> list, String str) {
            if (list == null || list.contains(null)) {
                C16412h0.m82600a("page items cannot be null");
                throw null;
            }
            this.items = Collections.unmodifiableList(new ArrayList(list));
            this.nextCursor = str == null ? "" : str;
        }

        public boolean hasMore() {
            return !this.nextCursor.isEmpty();
        }
    }

    public static final class PageRequest {
        public final String cursor;
        public final int limit;

        public PageRequest(String str, int i10) {
            if (i10 < 1 || i10 > 200) {
                C16412h0.m82600a("limit must be 1..200");
                throw null;
            }
            this.cursor = str == null ? "" : str;
            this.limit = i10;
        }

        public static PageRequest first(int i10) {
            return new PageRequest("", i10);
        }
    }

    public static final class QrChallenge implements Scoped {
        public final long expiresAtMillis;
        public final String qrPayload;
        public final AccountSlot slot;

        public QrChallenge(AccountSlot accountSlot, String str, long j10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.qrPayload = WaTypes.m66211a(str, "qrPayload");
            if (j10 > 0) {
                this.expiresAtMillis = j10;
            } else {
                C16412h0.m82600a("QR expiration is required");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public static final class QrProgress implements Scoped {
        public final long atMillis;
        public final AccountSlot slot;
        public final QrStatus status;

        public QrProgress(AccountSlot accountSlot, QrStatus qrStatus, long j10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(qrStatus, "status");
            this.status = qrStatus;
            if (j10 > 0) {
                this.atMillis = j10;
            } else {
                C16412h0.m82600a("QR timestamp is required");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public enum QrStatus {
        READY,
        EXPIRED,
        SUCCEEDED,
        FAILED
    }

    public interface Scoped {
        AccountSlot slot();
    }

    public static final class SyncProgress implements Scoped {
        public final int chats;
        public final int contacts;
        public final int messages;
        public final AccountSlot slot;

        public SyncProgress(AccountSlot accountSlot, int i10, int i11, int i12) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            if (i10 < 0 || i11 < 0 || i12 < 0) {
                C16412h0.m82600a("negative sync count");
                throw null;
            }
            this.chats = i10;
            this.contacts = i11;
            this.messages = i12;
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }
    }

    public enum TargetType {
        DIRECT,
        GROUP
    }

    /* JADX INFO: renamed from: a */
    public static String m66211a(String str, String str2) {
        if (str != null && !str.trim().isEmpty()) {
            return str.trim();
        }
        C16412h0.m82600a(str2.concat(" is required"));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66210a(String str) {
        return str == null ? "" : str;
    }

    public static final class MediaPending implements Scoped {
        public final boolean fromMe;
        public final MediaKind kind;
        public final String messageId;
        public final String senderId;
        public final AccountSlot slot;
        public final ChatTarget target;

        public MediaPending(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, MediaKind mediaKind, boolean z10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(chatTarget, "target");
            this.target = chatTarget;
            this.messageId = WaTypes.m66211a(str, "messageId");
            this.senderId = WaTypes.m66210a(str2);
            Objects.requireNonNull(mediaKind, "kind");
            this.kind = mediaKind;
            this.fromMe = z10;
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public MediaPending(AccountSlot accountSlot, ChatTarget chatTarget, String str, MediaKind mediaKind, boolean z10) {
            this(accountSlot, chatTarget, str, "", mediaKind, z10);
        }
    }

    public static final class Chat implements Scoped {
        public final long lastMessageAtMillis;
        public final String preview;
        public final AccountSlot slot;
        public final ChatTarget target;
        public final String title;
        public final int unreadCount;

        public Chat(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, int i10, long j10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(chatTarget, "target");
            this.target = chatTarget;
            this.title = WaTypes.m66210a(str);
            this.preview = WaTypes.m66210a(str2);
            if (i10 < 0 || j10 < 0) {
                C16412h0.m82600a("negative chat count or time");
                throw null;
            }
            this.unreadCount = i10;
            this.lastMessageAtMillis = j10;
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public Chat(AccountSlot accountSlot, ChatTarget chatTarget, String str, int i10, long j10) {
            this(accountSlot, chatTarget, str, "", i10, j10);
        }
    }

    public static final class LoginSnapshot implements Scoped {
        public final int connectFailures;
        public final AccountProfile profile;
        public final AccountSlot slot;
        public final LoginState state;

        public LoginSnapshot(AccountSlot accountSlot, LoginState loginState, AccountProfile accountProfile, int i10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(loginState, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            this.state = loginState;
            if (accountProfile != null && !accountSlot.equals(accountProfile.slot)) {
                C16412h0.m82600a("profile belongs to another account slot");
                throw null;
            }
            this.profile = accountProfile;
            if (i10 >= 0) {
                this.connectFailures = i10;
            } else {
                C16412h0.m82600a("negative connection failures");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public LoginSnapshot(AccountSlot accountSlot, LoginState loginState, AccountProfile accountProfile) {
            this(accountSlot, loginState, accountProfile, 0);
        }
    }

    public static final class Capabilities implements Scoped {
        public final boolean chats;
        public final boolean contacts;
        public final boolean groups;
        public final boolean history;
        public final boolean linkedDevices;
        public final boolean markRead;
        public final boolean mediaDownload;
        public final Set<MediaKind> mediaSend;
        public final boolean qrLogin;
        public final boolean reactions;
        public final boolean receipts;
        public final boolean revoke;
        public final AccountSlot slot;
        public final boolean textSend;

        public Capabilities(AccountSlot accountSlot, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Set<MediaKind> set, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.qrLogin = z10;
            this.contacts = z11;
            this.groups = z12;
            this.chats = z13;
            this.history = z14;
            this.textSend = z15;
            this.mediaSend = Collections.unmodifiableSet((set == null || set.isEmpty()) ? EnumSet.noneOf(MediaKind.class) : EnumSet.copyOf((Collection) set));
            this.mediaDownload = z16;
            this.receipts = z17;
            this.markRead = z18;
            this.reactions = z19;
            this.revoke = z20;
            this.linkedDevices = z21;
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public Capabilities(AccountSlot accountSlot, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Set<MediaKind> set, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20) {
            this(accountSlot, z10, z11, z12, z13, z14, z15, set, z16, z17, z18, z19, z20, false);
        }
    }

    public static final class MediaRef implements Scoped {
        public final long contentLength;
        public final String fileName;
        public final MediaKind kind;
        public final String mediaId;
        public final String messageId;
        public final String mimeType;
        public final AccountSlot slot;
        public final ChatTarget target;

        public MediaRef(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, MediaKind mediaKind, String str3, String str4, long j10) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(chatTarget, "target");
            this.target = chatTarget;
            this.messageId = WaTypes.m66211a(str, "messageId");
            this.mediaId = WaTypes.m66211a(str2, "mediaId");
            Objects.requireNonNull(mediaKind, "kind");
            this.kind = mediaKind;
            this.mimeType = WaTypes.m66211a(str3, "mimeType");
            this.fileName = WaTypes.m66210a(str4);
            if (j10 >= -1) {
                this.contentLength = j10;
            } else {
                C16412h0.m82600a("invalid contentLength");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public MediaRef(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, MediaKind mediaKind, String str3, long j10) {
            this(accountSlot, chatTarget, str, str2, mediaKind, str3, "", j10);
        }
    }

    public static final class Receipt implements Scoped {
        public final String clientMessageId;
        public final String failureReason;
        public final String participantId;
        public final String receiptType;
        public final String remoteMessageId;
        public final AccountSlot slot;
        public final DeliveryStatus status;
        public final ChatTarget target;
        public final long timestampMillis;

        public Receipt(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, DeliveryStatus deliveryStatus, long j10, String str3, String str4, String str5) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            Objects.requireNonNull(chatTarget, "target");
            this.target = chatTarget;
            this.clientMessageId = WaTypes.m66211a(str, "clientMessageId");
            this.remoteMessageId = WaTypes.m66210a(str2);
            Objects.requireNonNull(deliveryStatus, "status");
            this.status = deliveryStatus;
            if (j10 <= 0) {
                C16412h0.m82600a("receipt timestamp is required");
                throw null;
            }
            this.timestampMillis = j10;
            this.participantId = WaTypes.m66210a(str3);
            this.receiptType = WaTypes.m66210a(str4);
            this.failureReason = WaTypes.m66210a(str5);
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public Receipt(AccountSlot accountSlot, ChatTarget chatTarget, String str, String str2, DeliveryStatus deliveryStatus, long j10) {
            this(accountSlot, chatTarget, str, str2, deliveryStatus, j10, "", "", "");
        }
    }

    public static final class Group implements Scoped {
        public final boolean announcement;
        public final long createdAtMillis;
        public final String creatorId;
        public final String description;

        /* JADX INFO: renamed from: id */
        public final String f68878id;
        public final boolean locked;
        public final boolean membershipApproval;
        public final int participantCount;
        public final List<String> participantIds;
        public final AccountSlot slot;
        public final String title;

        public Group(AccountSlot accountSlot, String str, String str2, int i10, String str3, String str4, long j10, boolean z10, boolean z11, boolean z12, List<String> list) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.f68878id = WaTypes.m66211a(str, "id");
            this.title = WaTypes.m66210a(str2);
            if (i10 < 0 || j10 < 0) {
                C16412h0.m82600a("negative group count or time");
                throw null;
            }
            this.participantCount = i10;
            this.description = WaTypes.m66210a(str3);
            this.creatorId = WaTypes.m66210a(str4);
            this.createdAtMillis = j10;
            this.announcement = z10;
            this.locked = z11;
            this.membershipApproval = z12;
            List<String> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list == null ? Collections.EMPTY_LIST : list));
            this.participantIds = listUnmodifiableList;
            if (listUnmodifiableList.contains(null)) {
                C16412h0.m82600a("null group participant");
                throw null;
            }
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public Group(AccountSlot accountSlot, String str, String str2, int i10) {
            this(accountSlot, str, str2, i10, "", "", 0L, false, false, false, Collections.EMPTY_LIST);
        }
    }

    public static final class Message implements Scoped {
        public final Direction direction;
        public final MediaRef media;
        public final String messageId;
        public final long nativeQueuedAtMillis;
        public final List<MessageReceipt> receipts;
        public final String replyToMessageId;
        public final String senderId;
        public final String senderName;
        public final AccountSlot slot;
        public final String structuredContentJson;
        public final ChatTarget target;
        public final String text;
        public final long timestampMillis;
        public final MessageType type;

        public Message(AccountSlot accountSlot, String str, ChatTarget chatTarget, String str2, MessageType messageType, Direction direction, String str3, String str4, MediaRef mediaRef, long j10, String str5, String str6, List<MessageReceipt> list, long j11) {
            Objects.requireNonNull(accountSlot, "slot");
            this.slot = accountSlot;
            this.messageId = WaTypes.m66211a(str, "messageId");
            Objects.requireNonNull(chatTarget, "target");
            this.target = chatTarget;
            this.senderId = WaTypes.m66210a(str2);
            Objects.requireNonNull(messageType, "type");
            this.type = messageType;
            Objects.requireNonNull(direction, "direction");
            this.direction = direction;
            this.text = WaTypes.m66210a(str3);
            this.replyToMessageId = WaTypes.m66210a(str4);
            if (mediaRef != null && (!accountSlot.equals(mediaRef.slot) || !chatTarget.equals(mediaRef.target) || !str.equals(mediaRef.messageId))) {
                C16412h0.m82600a("media reference identity mismatch");
                throw null;
            }
            this.media = mediaRef;
            if (j10 <= 0) {
                C16412h0.m82600a("message timestamp is required");
                throw null;
            }
            this.timestampMillis = j10;
            if (j11 < 0) {
                C16412h0.m82600a("invalid native enqueue time");
                throw null;
            }
            this.nativeQueuedAtMillis = j11;
            this.structuredContentJson = (str5 == null || str5.isEmpty()) ? "{}" : str5;
            this.senderName = WaTypes.m66210a(str6);
            Objects.requireNonNull(list, "receipts");
            this.receipts = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // com.watchchat.whatsapp.sdk.WaTypes.Scoped
        public AccountSlot slot() {
            return this.slot;
        }

        public Message(AccountSlot accountSlot, String str, ChatTarget chatTarget, String str2, MessageType messageType, Direction direction, String str3, String str4, MediaRef mediaRef, long j10, String str5, String str6) {
            this(accountSlot, str, chatTarget, str2, messageType, direction, str3, str4, mediaRef, j10, str5, str6, Collections.EMPTY_LIST);
        }

        public Message(AccountSlot accountSlot, String str, ChatTarget chatTarget, String str2, MessageType messageType, Direction direction, String str3, String str4, MediaRef mediaRef, long j10, String str5, String str6, List<MessageReceipt> list) {
            this(accountSlot, str, chatTarget, str2, messageType, direction, str3, str4, mediaRef, j10, str5, str6, list, 0L);
        }

        public Message(AccountSlot accountSlot, String str, ChatTarget chatTarget, String str2, MessageType messageType, Direction direction, String str3, String str4, MediaRef mediaRef, long j10) {
            this(accountSlot, str, chatTarget, str2, messageType, direction, str3, str4, mediaRef, j10, "{}", "");
        }
    }
}
