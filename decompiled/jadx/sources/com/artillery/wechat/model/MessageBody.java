package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class MessageBody {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: At */
    public final String f13546At;
    public final String Content;
    public final String ToWxid;
    public final Integer Type;
    public final String Wxid;

    public /* synthetic */ MessageBody(int i10, String str, String str2, String str3, Integer num, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Content = null;
        } else {
            this.Content = str;
        }
        if ((i10 & 2) == 0) {
            this.ToWxid = null;
        } else {
            this.ToWxid = str2;
        }
        if ((i10 & 4) == 0) {
            this.f13546At = "string";
        } else {
            this.f13546At = str3;
        }
        if ((i10 & 8) == 0) {
            this.Type = 1;
        } else {
            this.Type = num;
        }
        if ((i10 & 16) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str4;
        }
    }

    public static /* synthetic */ MessageBody copy$default(MessageBody messageBody, String str, String str2, String str3, Integer num, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageBody.Content;
        }
        if ((i10 & 2) != 0) {
            str2 = messageBody.ToWxid;
        }
        if ((i10 & 4) != 0) {
            str3 = messageBody.f13546At;
        }
        if ((i10 & 8) != 0) {
            num = messageBody.Type;
        }
        if ((i10 & 16) != 0) {
            str4 = messageBody.Wxid;
        }
        String str5 = str4;
        String str6 = str3;
        return messageBody.copy(str, str2, str6, num, str5);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageBody messageBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        Integer num;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || messageBody.Content != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, messageBody.Content);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || messageBody.ToWxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, messageBody.ToWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(messageBody.f13546At, "string")) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, messageBody.f13546At);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || (num = messageBody.Type) == null || num.intValue() != 1) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16354w0.f85579a, messageBody.Type);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && messageBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, messageBody.Wxid);
    }

    public final String component1() {
        return this.Content;
    }

    public final String component2() {
        return this.ToWxid;
    }

    public final String component3() {
        return this.f13546At;
    }

    public final Integer component4() {
        return this.Type;
    }

    public final String component5() {
        return this.Wxid;
    }

    public final MessageBody copy(String str, String str2, String str3, Integer num, String str4) {
        return new MessageBody(str, str2, str3, num, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageBody)) {
            return false;
        }
        MessageBody messageBody = (MessageBody) obj;
        return C15526s.m79938b(this.Content, messageBody.Content) && C15526s.m79938b(this.ToWxid, messageBody.ToWxid) && C15526s.m79938b(this.f13546At, messageBody.f13546At) && C15526s.m79938b(this.Type, messageBody.Type) && C15526s.m79938b(this.Wxid, messageBody.Wxid);
    }

    public int hashCode() {
        String str = this.Content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ToWxid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f13546At;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.Type;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.Wxid;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "MessageBody(Content=" + this.Content + ", ToWxid=" + this.ToWxid + ", At=" + this.f13546At + ", Type=" + this.Type + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageBody> serializer() {
            return MessageBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MessageBody(String str) {
        this(str, (String) null, (String) null, (Integer) null, (String) null, 30, (C15509j) null);
    }

    public MessageBody(String str, String str2) {
        this(str, str2, (String) null, (Integer) null, (String) null, 28, (C15509j) null);
    }

    public MessageBody(String str, String str2, String str3) {
        this(str, str2, str3, (Integer) null, (String) null, 24, (C15509j) null);
    }

    public MessageBody(String str, String str2, String str3, Integer num) {
        this(str, str2, str3, num, (String) null, 16, (C15509j) null);
    }

    public MessageBody() {
        this((String) null, (String) null, (String) null, (Integer) null, (String) null, 31, (C15509j) null);
    }

    public MessageBody(String str, String str2, String str3, Integer num, String str4) {
        this.Content = str;
        this.ToWxid = str2;
        this.f13546At = str3;
        this.Type = num;
        this.Wxid = str4;
    }

    public /* synthetic */ MessageBody(String str, String str2, String str3, Integer num, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "string" : str3, (i10 & 8) != 0 ? 1 : num, (i10 & 16) != 0 ? null : str4);
    }
}
