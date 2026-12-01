package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class DownloadVoiceBody {
    public static final Companion Companion = new Companion(null);
    public final String Bufid;
    public final String FromUserName;
    public final Long Length;
    public final Long MsgId;
    public final String Wxid;

    public /* synthetic */ DownloadVoiceBody(int i10, String str, String str2, Long l10, Long l11, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Bufid = null;
        } else {
            this.Bufid = str;
        }
        if ((i10 & 2) == 0) {
            this.FromUserName = null;
        } else {
            this.FromUserName = str2;
        }
        if ((i10 & 4) == 0) {
            this.Length = null;
        } else {
            this.Length = l10;
        }
        if ((i10 & 8) == 0) {
            this.MsgId = null;
        } else {
            this.MsgId = l11;
        }
        if ((i10 & 16) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ DownloadVoiceBody copy$default(DownloadVoiceBody downloadVoiceBody, String str, String str2, Long l10, Long l11, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = downloadVoiceBody.Bufid;
        }
        if ((i10 & 2) != 0) {
            str2 = downloadVoiceBody.FromUserName;
        }
        if ((i10 & 4) != 0) {
            l10 = downloadVoiceBody.Length;
        }
        if ((i10 & 8) != 0) {
            l11 = downloadVoiceBody.MsgId;
        }
        if ((i10 & 16) != 0) {
            str3 = downloadVoiceBody.Wxid;
        }
        String str4 = str3;
        Long l12 = l10;
        return downloadVoiceBody.copy(str, str2, l12, l11, str4);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(DownloadVoiceBody downloadVoiceBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || downloadVoiceBody.Bufid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, downloadVoiceBody.Bufid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || downloadVoiceBody.FromUserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, downloadVoiceBody.FromUserName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || downloadVoiceBody.Length != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16284h1.f85469a, downloadVoiceBody.Length);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || downloadVoiceBody.MsgId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16284h1.f85469a, downloadVoiceBody.MsgId);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && downloadVoiceBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, downloadVoiceBody.Wxid);
    }

    public final String component1() {
        return this.Bufid;
    }

    public final String component2() {
        return this.FromUserName;
    }

    public final Long component3() {
        return this.Length;
    }

    public final Long component4() {
        return this.MsgId;
    }

    public final String component5() {
        return this.Wxid;
    }

    public final DownloadVoiceBody copy(String str, String str2, Long l10, Long l11, String str3) {
        return new DownloadVoiceBody(str, str2, l10, l11, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadVoiceBody)) {
            return false;
        }
        DownloadVoiceBody downloadVoiceBody = (DownloadVoiceBody) obj;
        return C15526s.m79938b(this.Bufid, downloadVoiceBody.Bufid) && C15526s.m79938b(this.FromUserName, downloadVoiceBody.FromUserName) && C15526s.m79938b(this.Length, downloadVoiceBody.Length) && C15526s.m79938b(this.MsgId, downloadVoiceBody.MsgId) && C15526s.m79938b(this.Wxid, downloadVoiceBody.Wxid);
    }

    public int hashCode() {
        String str = this.Bufid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.FromUserName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.Length;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.MsgId;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DownloadVoiceBody(Bufid=" + this.Bufid + ", FromUserName=" + this.FromUserName + ", Length=" + this.Length + ", MsgId=" + this.MsgId + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadVoiceBody> serializer() {
            return DownloadVoiceBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadVoiceBody(String str) {
        this(str, (String) null, (Long) null, (Long) null, (String) null, 30, (C15509j) null);
    }

    public DownloadVoiceBody(String str, String str2) {
        this(str, str2, (Long) null, (Long) null, (String) null, 28, (C15509j) null);
    }

    public DownloadVoiceBody(String str, String str2, Long l10) {
        this(str, str2, l10, (Long) null, (String) null, 24, (C15509j) null);
    }

    public DownloadVoiceBody(String str, String str2, Long l10, Long l11) {
        this(str, str2, l10, l11, (String) null, 16, (C15509j) null);
    }

    public DownloadVoiceBody() {
        this((String) null, (String) null, (Long) null, (Long) null, (String) null, 31, (C15509j) null);
    }

    public DownloadVoiceBody(String str, String str2, Long l10, Long l11, String str3) {
        this.Bufid = str;
        this.FromUserName = str2;
        this.Length = l10;
        this.MsgId = l11;
        this.Wxid = str3;
    }

    public /* synthetic */ DownloadVoiceBody(String str, String str2, Long l10, Long l11, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : l11, (i10 & 16) != 0 ? null : str3);
    }
}
