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
public final class MessageImageBody {
    public static final Companion Companion = new Companion(null);
    public final String Base64;
    public final String ToWxid;
    public final String Wxid;

    public /* synthetic */ MessageImageBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.ToWxid = null;
        } else {
            this.ToWxid = str;
        }
        if ((i10 & 2) == 0) {
            this.Base64 = null;
        } else {
            this.Base64 = str2;
        }
        if ((i10 & 4) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ MessageImageBody copy$default(MessageImageBody messageImageBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageImageBody.ToWxid;
        }
        if ((i10 & 2) != 0) {
            str2 = messageImageBody.Base64;
        }
        if ((i10 & 4) != 0) {
            str3 = messageImageBody.Wxid;
        }
        return messageImageBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageImageBody messageImageBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || messageImageBody.ToWxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, messageImageBody.ToWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || messageImageBody.Base64 != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, messageImageBody.Base64);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && messageImageBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, messageImageBody.Wxid);
    }

    public final String component1() {
        return this.ToWxid;
    }

    public final String component2() {
        return this.Base64;
    }

    public final String component3() {
        return this.Wxid;
    }

    public final MessageImageBody copy(String str, String str2, String str3) {
        return new MessageImageBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageImageBody)) {
            return false;
        }
        MessageImageBody messageImageBody = (MessageImageBody) obj;
        return C15526s.m79938b(this.ToWxid, messageImageBody.ToWxid) && C15526s.m79938b(this.Base64, messageImageBody.Base64) && C15526s.m79938b(this.Wxid, messageImageBody.Wxid);
    }

    public int hashCode() {
        String str = this.ToWxid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Base64;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MessageImageBody(ToWxid=" + this.ToWxid + ", Base64=" + this.Base64 + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageImageBody> serializer() {
            return MessageImageBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MessageImageBody(String str) {
        this(str, (String) null, (String) null, 6, (C15509j) null);
    }

    public MessageImageBody(String str, String str2) {
        this(str, str2, (String) null, 4, (C15509j) null);
    }

    public MessageImageBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public MessageImageBody(String str, String str2, String str3) {
        this.ToWxid = str;
        this.Base64 = str2;
        this.Wxid = str3;
    }

    public /* synthetic */ MessageImageBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
