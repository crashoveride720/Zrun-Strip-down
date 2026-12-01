package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class ChatRoomInfoDetailBody {
    public static final Companion Companion = new Companion(null);
    public final String ChatroomId;
    public final String QID;
    public final String Wxid;

    public /* synthetic */ ChatRoomInfoDetailBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.QID = null;
        } else {
            this.QID = str;
        }
        if ((i10 & 2) == 0) {
            this.ChatroomId = null;
        } else {
            this.ChatroomId = str2;
        }
        if ((i10 & 4) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ ChatRoomInfoDetailBody copy$default(ChatRoomInfoDetailBody chatRoomInfoDetailBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatRoomInfoDetailBody.QID;
        }
        if ((i10 & 2) != 0) {
            str2 = chatRoomInfoDetailBody.ChatroomId;
        }
        if ((i10 & 4) != 0) {
            str3 = chatRoomInfoDetailBody.Wxid;
        }
        return chatRoomInfoDetailBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || chatRoomInfoDetailBody.QID != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, chatRoomInfoDetailBody.QID);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || chatRoomInfoDetailBody.ChatroomId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, chatRoomInfoDetailBody.ChatroomId);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && chatRoomInfoDetailBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, chatRoomInfoDetailBody.Wxid);
    }

    public final String component1() {
        return this.QID;
    }

    public final String component2() {
        return this.ChatroomId;
    }

    public final String component3() {
        return this.Wxid;
    }

    public final ChatRoomInfoDetailBody copy(String str, String str2, String str3) {
        return new ChatRoomInfoDetailBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatRoomInfoDetailBody)) {
            return false;
        }
        ChatRoomInfoDetailBody chatRoomInfoDetailBody = (ChatRoomInfoDetailBody) obj;
        return C15526s.m79938b(this.QID, chatRoomInfoDetailBody.QID) && C15526s.m79938b(this.ChatroomId, chatRoomInfoDetailBody.ChatroomId) && C15526s.m79938b(this.Wxid, chatRoomInfoDetailBody.Wxid);
    }

    public int hashCode() {
        String str = this.QID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ChatroomId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ChatRoomInfoDetailBody(QID=" + this.QID + ", ChatroomId=" + this.ChatroomId + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<ChatRoomInfoDetailBody> serializer() {
            return ChatRoomInfoDetailBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public ChatRoomInfoDetailBody(String str) {
        this(str, (String) null, (String) null, 6, (C15509j) null);
    }

    public ChatRoomInfoDetailBody(String str, String str2) {
        this(str, str2, (String) null, 4, (C15509j) null);
    }

    public ChatRoomInfoDetailBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public ChatRoomInfoDetailBody(String str, String str2, String str3) {
        this.QID = str;
        this.ChatroomId = str2;
        this.Wxid = str3;
    }

    public /* synthetic */ ChatRoomInfoDetailBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
