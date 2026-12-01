package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class MessageVoiceBody {
    public static final Companion Companion = new Companion(null);
    public final String Base64;
    public final String ToWxid;
    public final Integer Type;
    public final Long VoiceTime;
    public final String Wxid;

    public /* synthetic */ MessageVoiceBody(int i10, String str, String str2, Integer num, Long l10, String str3, C16340s2 c16340s2) {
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
            this.Type = null;
        } else {
            this.Type = num;
        }
        if ((i10 & 8) == 0) {
            this.VoiceTime = null;
        } else {
            this.VoiceTime = l10;
        }
        if ((i10 & 16) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ MessageVoiceBody copy$default(MessageVoiceBody messageVoiceBody, String str, String str2, Integer num, Long l10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageVoiceBody.ToWxid;
        }
        if ((i10 & 2) != 0) {
            str2 = messageVoiceBody.Base64;
        }
        if ((i10 & 4) != 0) {
            num = messageVoiceBody.Type;
        }
        if ((i10 & 8) != 0) {
            l10 = messageVoiceBody.VoiceTime;
        }
        if ((i10 & 16) != 0) {
            str3 = messageVoiceBody.Wxid;
        }
        String str4 = str3;
        Integer num2 = num;
        return messageVoiceBody.copy(str, str2, num2, l10, str4);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageVoiceBody messageVoiceBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || messageVoiceBody.ToWxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, messageVoiceBody.ToWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || messageVoiceBody.Base64 != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, messageVoiceBody.Base64);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || messageVoiceBody.Type != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16354w0.f85579a, messageVoiceBody.Type);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || messageVoiceBody.VoiceTime != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16284h1.f85469a, messageVoiceBody.VoiceTime);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && messageVoiceBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, messageVoiceBody.Wxid);
    }

    public final String component1() {
        return this.ToWxid;
    }

    public final String component2() {
        return this.Base64;
    }

    public final Integer component3() {
        return this.Type;
    }

    public final Long component4() {
        return this.VoiceTime;
    }

    public final String component5() {
        return this.Wxid;
    }

    public final MessageVoiceBody copy(String str, String str2, Integer num, Long l10, String str3) {
        return new MessageVoiceBody(str, str2, num, l10, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageVoiceBody)) {
            return false;
        }
        MessageVoiceBody messageVoiceBody = (MessageVoiceBody) obj;
        return C15526s.m79938b(this.ToWxid, messageVoiceBody.ToWxid) && C15526s.m79938b(this.Base64, messageVoiceBody.Base64) && C15526s.m79938b(this.Type, messageVoiceBody.Type) && C15526s.m79938b(this.VoiceTime, messageVoiceBody.VoiceTime) && C15526s.m79938b(this.Wxid, messageVoiceBody.Wxid);
    }

    public int hashCode() {
        String str = this.ToWxid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Base64;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.Type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.VoiceTime;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MessageVoiceBody(ToWxid=" + this.ToWxid + ", Base64=" + this.Base64 + ", Type=" + this.Type + ", VoiceTime=" + this.VoiceTime + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageVoiceBody> serializer() {
            return MessageVoiceBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MessageVoiceBody(String str) {
        this(str, (String) null, (Integer) null, (Long) null, (String) null, 30, (C15509j) null);
    }

    public MessageVoiceBody(String str, String str2) {
        this(str, str2, (Integer) null, (Long) null, (String) null, 28, (C15509j) null);
    }

    public MessageVoiceBody(String str, String str2, Integer num) {
        this(str, str2, num, (Long) null, (String) null, 24, (C15509j) null);
    }

    public MessageVoiceBody(String str, String str2, Integer num, Long l10) {
        this(str, str2, num, l10, (String) null, 16, (C15509j) null);
    }

    public MessageVoiceBody() {
        this((String) null, (String) null, (Integer) null, (Long) null, (String) null, 31, (C15509j) null);
    }

    public MessageVoiceBody(String str, String str2, Integer num, Long l10, String str3) {
        this.ToWxid = str;
        this.Base64 = str2;
        this.Type = num;
        this.VoiceTime = l10;
        this.Wxid = str3;
    }

    public /* synthetic */ MessageVoiceBody(String str, String str2, Integer num, Long l10, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : str3);
    }
}
