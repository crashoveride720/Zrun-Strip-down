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
public final class DownloadVideoBody {
    public static final Companion Companion = new Companion(null);
    public final String CompressType;
    public final Long DataLen;
    public final Long MsgId;
    public final SectionBody Section;
    public final String ToWxid;
    public final String Wxid;

    public /* synthetic */ DownloadVideoBody(int i10, String str, Long l10, Long l11, String str2, String str3, SectionBody sectionBody, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.CompressType = null;
        } else {
            this.CompressType = str;
        }
        if ((i10 & 2) == 0) {
            this.DataLen = null;
        } else {
            this.DataLen = l10;
        }
        if ((i10 & 4) == 0) {
            this.MsgId = null;
        } else {
            this.MsgId = l11;
        }
        if ((i10 & 8) == 0) {
            this.ToWxid = null;
        } else {
            this.ToWxid = str2;
        }
        if ((i10 & 16) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
        if ((i10 & 32) == 0) {
            this.Section = null;
        } else {
            this.Section = sectionBody;
        }
    }

    public static /* synthetic */ DownloadVideoBody copy$default(DownloadVideoBody downloadVideoBody, String str, Long l10, Long l11, String str2, String str3, SectionBody sectionBody, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = downloadVideoBody.CompressType;
        }
        if ((i10 & 2) != 0) {
            l10 = downloadVideoBody.DataLen;
        }
        if ((i10 & 4) != 0) {
            l11 = downloadVideoBody.MsgId;
        }
        if ((i10 & 8) != 0) {
            str2 = downloadVideoBody.ToWxid;
        }
        if ((i10 & 16) != 0) {
            str3 = downloadVideoBody.Wxid;
        }
        if ((i10 & 32) != 0) {
            sectionBody = downloadVideoBody.Section;
        }
        String str4 = str3;
        SectionBody sectionBody2 = sectionBody;
        return downloadVideoBody.copy(str, l10, l11, str2, str4, sectionBody2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(DownloadVideoBody downloadVideoBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || downloadVideoBody.CompressType != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, downloadVideoBody.CompressType);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || downloadVideoBody.DataLen != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16284h1.f85469a, downloadVideoBody.DataLen);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || downloadVideoBody.MsgId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16284h1.f85469a, downloadVideoBody.MsgId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || downloadVideoBody.ToWxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, downloadVideoBody.ToWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || downloadVideoBody.Wxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, downloadVideoBody.Wxid);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 5) && downloadVideoBody.Section == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 5, SectionBody$$serializer.INSTANCE, downloadVideoBody.Section);
    }

    public final String component1() {
        return this.CompressType;
    }

    public final Long component2() {
        return this.DataLen;
    }

    public final Long component3() {
        return this.MsgId;
    }

    public final String component4() {
        return this.ToWxid;
    }

    public final String component5() {
        return this.Wxid;
    }

    public final SectionBody component6() {
        return this.Section;
    }

    public final DownloadVideoBody copy(String str, Long l10, Long l11, String str2, String str3, SectionBody sectionBody) {
        return new DownloadVideoBody(str, l10, l11, str2, str3, sectionBody);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadVideoBody)) {
            return false;
        }
        DownloadVideoBody downloadVideoBody = (DownloadVideoBody) obj;
        return C15526s.m79938b(this.CompressType, downloadVideoBody.CompressType) && C15526s.m79938b(this.DataLen, downloadVideoBody.DataLen) && C15526s.m79938b(this.MsgId, downloadVideoBody.MsgId) && C15526s.m79938b(this.ToWxid, downloadVideoBody.ToWxid) && C15526s.m79938b(this.Wxid, downloadVideoBody.Wxid) && C15526s.m79938b(this.Section, downloadVideoBody.Section);
    }

    public int hashCode() {
        String str = this.CompressType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.DataLen;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.MsgId;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.ToWxid;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Wxid;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SectionBody sectionBody = this.Section;
        return iHashCode5 + (sectionBody != null ? sectionBody.hashCode() : 0);
    }

    public String toString() {
        return "DownloadVideoBody(CompressType=" + this.CompressType + ", DataLen=" + this.DataLen + ", MsgId=" + this.MsgId + ", ToWxid=" + this.ToWxid + ", Wxid=" + this.Wxid + ", Section=" + this.Section + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadVideoBody> serializer() {
            return DownloadVideoBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadVideoBody(String str) {
        this(str, (Long) null, (Long) null, (String) null, (String) null, (SectionBody) null, 62, (C15509j) null);
    }

    public DownloadVideoBody(String str, Long l10) {
        this(str, l10, (Long) null, (String) null, (String) null, (SectionBody) null, 60, (C15509j) null);
    }

    public DownloadVideoBody(String str, Long l10, Long l11) {
        this(str, l10, l11, (String) null, (String) null, (SectionBody) null, 56, (C15509j) null);
    }

    public DownloadVideoBody(String str, Long l10, Long l11, String str2) {
        this(str, l10, l11, str2, (String) null, (SectionBody) null, 48, (C15509j) null);
    }

    public DownloadVideoBody(String str, Long l10, Long l11, String str2, String str3) {
        this(str, l10, l11, str2, str3, (SectionBody) null, 32, (C15509j) null);
    }

    public DownloadVideoBody() {
        this((String) null, (Long) null, (Long) null, (String) null, (String) null, (SectionBody) null, 63, (C15509j) null);
    }

    public DownloadVideoBody(String str, Long l10, Long l11, String str2, String str3, SectionBody sectionBody) {
        this.CompressType = str;
        this.DataLen = l10;
        this.MsgId = l11;
        this.ToWxid = str2;
        this.Wxid = str3;
        this.Section = sectionBody;
    }

    public /* synthetic */ DownloadVideoBody(String str, Long l10, Long l11, String str2, String str3, SectionBody sectionBody, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : l11, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : sectionBody);
    }
}
