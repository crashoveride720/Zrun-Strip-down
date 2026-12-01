package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.jieli.jl_filebrowse.FileBrowseManager;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class WxRedPacketInfo {
    public static final Companion Companion = new Companion(null);
    public final String greeting;
    public final int innerType;
    public final int invalidTime;
    public final String nativeUrl;
    public final String payMsgId;
    public final String receiverDescription;
    public final String receiverTitle;
    public final int sceneId;
    public final String sceneText;
    public final String senderDescription;
    public final String senderTitle;
    public final String title;

    public /* synthetic */ WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8, String str9, int i12, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? "" : str2, (i13 & 4) != 0 ? "" : str3, (i13 & 8) != 0 ? "" : str4, (i13 & 16) != 0 ? "" : str5, (i13 & 32) != 0 ? "" : str6, (i13 & 64) != 0 ? "" : str7, (i13 & 128) != 0 ? 0 : i10, (i13 & 256) != 0 ? 0 : i11, (i13 & 512) != 0 ? "" : str8, (i13 & 1024) == 0 ? str9 : "", (i13 & 2048) != 0 ? 0 : i12);
    }

    public static /* synthetic */ WxRedPacketInfo copy$default(WxRedPacketInfo wxRedPacketInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8, String str9, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = wxRedPacketInfo.title;
        }
        if ((i13 & 2) != 0) {
            str2 = wxRedPacketInfo.greeting;
        }
        if ((i13 & 4) != 0) {
            str3 = wxRedPacketInfo.receiverTitle;
        }
        if ((i13 & 8) != 0) {
            str4 = wxRedPacketInfo.senderTitle;
        }
        if ((i13 & 16) != 0) {
            str5 = wxRedPacketInfo.receiverDescription;
        }
        if ((i13 & 32) != 0) {
            str6 = wxRedPacketInfo.senderDescription;
        }
        if ((i13 & 64) != 0) {
            str7 = wxRedPacketInfo.sceneText;
        }
        if ((i13 & 128) != 0) {
            i10 = wxRedPacketInfo.sceneId;
        }
        if ((i13 & 256) != 0) {
            i11 = wxRedPacketInfo.innerType;
        }
        if ((i13 & 512) != 0) {
            str8 = wxRedPacketInfo.payMsgId;
        }
        if ((i13 & 1024) != 0) {
            str9 = wxRedPacketInfo.nativeUrl;
        }
        if ((i13 & 2048) != 0) {
            i12 = wxRedPacketInfo.invalidTime;
        }
        String str10 = str9;
        int i14 = i12;
        int i15 = i11;
        String str11 = str8;
        String str12 = str7;
        int i16 = i10;
        String str13 = str5;
        String str14 = str6;
        return wxRedPacketInfo.copy(str, str2, str3, str4, str13, str14, str12, i16, i15, str11, str10, i14);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(WxRedPacketInfo wxRedPacketInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(wxRedPacketInfo.title, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, wxRedPacketInfo.title);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(wxRedPacketInfo.greeting, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, wxRedPacketInfo.greeting);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(wxRedPacketInfo.receiverTitle, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, wxRedPacketInfo.receiverTitle);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(wxRedPacketInfo.senderTitle, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, wxRedPacketInfo.senderTitle);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(wxRedPacketInfo.receiverDescription, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, wxRedPacketInfo.receiverDescription);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(wxRedPacketInfo.senderDescription, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, wxRedPacketInfo.senderDescription);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || !C15526s.m79938b(wxRedPacketInfo.sceneText, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 6, wxRedPacketInfo.sceneText);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || wxRedPacketInfo.sceneId != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 7, wxRedPacketInfo.sceneId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || wxRedPacketInfo.innerType != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 8, wxRedPacketInfo.innerType);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 9) || !C15526s.m79938b(wxRedPacketInfo.payMsgId, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 9, wxRedPacketInfo.payMsgId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 10) || !C15526s.m79938b(wxRedPacketInfo.nativeUrl, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 10, wxRedPacketInfo.nativeUrl);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 11) && wxRedPacketInfo.invalidTime == 0) {
            return;
        }
        interfaceC15833d.mo80932o(interfaceC15559f, 11, wxRedPacketInfo.invalidTime);
    }

    public final String component1() {
        return this.title;
    }

    public final String component10() {
        return this.payMsgId;
    }

    public final String component11() {
        return this.nativeUrl;
    }

    public final int component12() {
        return this.invalidTime;
    }

    public final String component2() {
        return this.greeting;
    }

    public final String component3() {
        return this.receiverTitle;
    }

    public final String component4() {
        return this.senderTitle;
    }

    public final String component5() {
        return this.receiverDescription;
    }

    public final String component6() {
        return this.senderDescription;
    }

    public final String component7() {
        return this.sceneText;
    }

    public final int component8() {
        return this.sceneId;
    }

    public final int component9() {
        return this.innerType;
    }

    public final WxRedPacketInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8, String str9, int i12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new WxRedPacketInfo(str, str2, str3, str4, str5, str6, str7, i10, i11, str8, str9, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxRedPacketInfo)) {
            return false;
        }
        WxRedPacketInfo wxRedPacketInfo = (WxRedPacketInfo) obj;
        return C15526s.m79938b(this.title, wxRedPacketInfo.title) && C15526s.m79938b(this.greeting, wxRedPacketInfo.greeting) && C15526s.m79938b(this.receiverTitle, wxRedPacketInfo.receiverTitle) && C15526s.m79938b(this.senderTitle, wxRedPacketInfo.senderTitle) && C15526s.m79938b(this.receiverDescription, wxRedPacketInfo.receiverDescription) && C15526s.m79938b(this.senderDescription, wxRedPacketInfo.senderDescription) && C15526s.m79938b(this.sceneText, wxRedPacketInfo.sceneText) && this.sceneId == wxRedPacketInfo.sceneId && this.innerType == wxRedPacketInfo.innerType && C15526s.m79938b(this.payMsgId, wxRedPacketInfo.payMsgId) && C15526s.m79938b(this.nativeUrl, wxRedPacketInfo.nativeUrl) && this.invalidTime == wxRedPacketInfo.invalidTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.title.hashCode() * 31) + this.greeting.hashCode()) * 31) + this.receiverTitle.hashCode()) * 31) + this.senderTitle.hashCode()) * 31) + this.receiverDescription.hashCode()) * 31) + this.senderDescription.hashCode()) * 31) + this.sceneText.hashCode()) * 31) + Integer.hashCode(this.sceneId)) * 31) + Integer.hashCode(this.innerType)) * 31) + this.payMsgId.hashCode()) * 31) + this.nativeUrl.hashCode()) * 31) + Integer.hashCode(this.invalidTime);
    }

    public String toString() {
        return "WxRedPacketInfo(title=" + this.title + ", greeting=" + this.greeting + ", receiverTitle=" + this.receiverTitle + ", senderTitle=" + this.senderTitle + ", receiverDescription=" + this.receiverDescription + ", senderDescription=" + this.senderDescription + ", sceneText=" + this.sceneText + ", sceneId=" + this.sceneId + ", innerType=" + this.innerType + ", payMsgId=" + this.payMsgId + ", nativeUrl=" + this.nativeUrl + ", invalidTime=" + this.invalidTime + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WxRedPacketInfo> serializer() {
            return WxRedPacketInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4094, (C15509j) null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4092, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4088, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4080, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4064, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, 0, 0, (String) null, (String) null, 0, 4032, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, 0, 0, (String) null, (String) null, 0, 3968, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10) {
        this(str, str2, str3, str4, str5, str6, str7, i10, 0, (String) null, (String) null, 0, 3840, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11) {
        this(str, str2, str3, str4, str5, str6, str7, i10, i11, (String) null, (String) null, 0, 3584, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8) {
        this(str, str2, str3, str4, str5, str6, str7, i10, i11, str8, (String) null, 0, FileBrowseManager.f64829y, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8, String str9) {
        this(str, str2, str3, str4, str5, str6, str7, i10, i11, str8, str9, 0, 2048, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
    }

    public /* synthetic */ WxRedPacketInfo(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, int i12, String str8, String str9, int i13, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i10 & 2) == 0) {
            this.greeting = "";
        } else {
            this.greeting = str2;
        }
        if ((i10 & 4) == 0) {
            this.receiverTitle = "";
        } else {
            this.receiverTitle = str3;
        }
        if ((i10 & 8) == 0) {
            this.senderTitle = "";
        } else {
            this.senderTitle = str4;
        }
        if ((i10 & 16) == 0) {
            this.receiverDescription = "";
        } else {
            this.receiverDescription = str5;
        }
        if ((i10 & 32) == 0) {
            this.senderDescription = "";
        } else {
            this.senderDescription = str6;
        }
        if ((i10 & 64) == 0) {
            this.sceneText = "";
        } else {
            this.sceneText = str7;
        }
        if ((i10 & 128) == 0) {
            this.sceneId = 0;
        } else {
            this.sceneId = i11;
        }
        if ((i10 & 256) == 0) {
            this.innerType = 0;
        } else {
            this.innerType = i12;
        }
        if ((i10 & 512) == 0) {
            this.payMsgId = "";
        } else {
            this.payMsgId = str8;
        }
        if ((i10 & 1024) == 0) {
            this.nativeUrl = "";
        } else {
            this.nativeUrl = str9;
        }
        if ((i10 & 2048) == 0) {
            this.invalidTime = 0;
        } else {
            this.invalidTime = i13;
        }
    }

    public WxRedPacketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, String str8, String str9, int i12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        this.title = str;
        this.greeting = str2;
        this.receiverTitle = str3;
        this.senderTitle = str4;
        this.receiverDescription = str5;
        this.senderDescription = str6;
        this.sceneText = str7;
        this.sceneId = i10;
        this.innerType = i11;
        this.payMsgId = str8;
        this.nativeUrl = str9;
        this.invalidTime = i12;
    }

    public WxRedPacketInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 0, 4095, (C15509j) null);
    }
}
