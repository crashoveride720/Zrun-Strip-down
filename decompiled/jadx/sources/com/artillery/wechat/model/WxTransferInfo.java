package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.baidu.navisdk.util.common.ScreenUtil;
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
public final class WxTransferInfo {
    public static final Companion Companion = new Companion(null);
    public final String amountText;
    public final int beginTransferTime;
    public final int effectiveDays;
    public final int invalidTime;
    public final String memo;
    public final int paySubtype;
    public final String payerWxid;
    public final String receiverWxid;
    public final String title;
    public final String transactionId;
    public final String transferId;

    public /* synthetic */ WxTransferInfo(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, int i12, int i13, int i14, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i10 & 2) == 0) {
            this.amountText = "";
        } else {
            this.amountText = str2;
        }
        if ((i10 & 4) == 0) {
            this.transactionId = "";
        } else {
            this.transactionId = str3;
        }
        if ((i10 & 8) == 0) {
            this.transferId = "";
        } else {
            this.transferId = str4;
        }
        if ((i10 & 16) == 0) {
            this.memo = "";
        } else {
            this.memo = str5;
        }
        if ((i10 & 32) == 0) {
            this.receiverWxid = "";
        } else {
            this.receiverWxid = str6;
        }
        if ((i10 & 64) == 0) {
            this.payerWxid = "";
        } else {
            this.payerWxid = str7;
        }
        if ((i10 & 128) == 0) {
            this.paySubtype = 0;
        } else {
            this.paySubtype = i11;
        }
        if ((i10 & 256) == 0) {
            this.invalidTime = 0;
        } else {
            this.invalidTime = i12;
        }
        if ((i10 & 512) == 0) {
            this.beginTransferTime = 0;
        } else {
            this.beginTransferTime = i13;
        }
        if ((i10 & 1024) == 0) {
            this.effectiveDays = 0;
        } else {
            this.effectiveDays = i14;
        }
    }

    public static /* synthetic */ WxTransferInfo copy$default(WxTransferInfo wxTransferInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = wxTransferInfo.title;
        }
        if ((i14 & 2) != 0) {
            str2 = wxTransferInfo.amountText;
        }
        if ((i14 & 4) != 0) {
            str3 = wxTransferInfo.transactionId;
        }
        if ((i14 & 8) != 0) {
            str4 = wxTransferInfo.transferId;
        }
        if ((i14 & 16) != 0) {
            str5 = wxTransferInfo.memo;
        }
        if ((i14 & 32) != 0) {
            str6 = wxTransferInfo.receiverWxid;
        }
        if ((i14 & 64) != 0) {
            str7 = wxTransferInfo.payerWxid;
        }
        if ((i14 & 128) != 0) {
            i10 = wxTransferInfo.paySubtype;
        }
        if ((i14 & 256) != 0) {
            i11 = wxTransferInfo.invalidTime;
        }
        if ((i14 & 512) != 0) {
            i12 = wxTransferInfo.beginTransferTime;
        }
        if ((i14 & 1024) != 0) {
            i13 = wxTransferInfo.effectiveDays;
        }
        int i15 = i12;
        int i16 = i13;
        int i17 = i10;
        int i18 = i11;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return wxTransferInfo.copy(str, str2, str11, str4, str10, str8, str9, i17, i18, i15, i16);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(WxTransferInfo wxTransferInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(wxTransferInfo.title, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, wxTransferInfo.title);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(wxTransferInfo.amountText, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, wxTransferInfo.amountText);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(wxTransferInfo.transactionId, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, wxTransferInfo.transactionId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(wxTransferInfo.transferId, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, wxTransferInfo.transferId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(wxTransferInfo.memo, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, wxTransferInfo.memo);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(wxTransferInfo.receiverWxid, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, wxTransferInfo.receiverWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || !C15526s.m79938b(wxTransferInfo.payerWxid, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 6, wxTransferInfo.payerWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || wxTransferInfo.paySubtype != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 7, wxTransferInfo.paySubtype);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || wxTransferInfo.invalidTime != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 8, wxTransferInfo.invalidTime);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 9) || wxTransferInfo.beginTransferTime != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 9, wxTransferInfo.beginTransferTime);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 10) && wxTransferInfo.effectiveDays == 0) {
            return;
        }
        interfaceC15833d.mo80932o(interfaceC15559f, 10, wxTransferInfo.effectiveDays);
    }

    public final String component1() {
        return this.title;
    }

    public final int component10() {
        return this.beginTransferTime;
    }

    public final int component11() {
        return this.effectiveDays;
    }

    public final String component2() {
        return this.amountText;
    }

    public final String component3() {
        return this.transactionId;
    }

    public final String component4() {
        return this.transferId;
    }

    public final String component5() {
        return this.memo;
    }

    public final String component6() {
        return this.receiverWxid;
    }

    public final String component7() {
        return this.payerWxid;
    }

    public final int component8() {
        return this.paySubtype;
    }

    public final int component9() {
        return this.invalidTime;
    }

    public final WxTransferInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new WxTransferInfo(str, str2, str3, str4, str5, str6, str7, i10, i11, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxTransferInfo)) {
            return false;
        }
        WxTransferInfo wxTransferInfo = (WxTransferInfo) obj;
        return C15526s.m79938b(this.title, wxTransferInfo.title) && C15526s.m79938b(this.amountText, wxTransferInfo.amountText) && C15526s.m79938b(this.transactionId, wxTransferInfo.transactionId) && C15526s.m79938b(this.transferId, wxTransferInfo.transferId) && C15526s.m79938b(this.memo, wxTransferInfo.memo) && C15526s.m79938b(this.receiverWxid, wxTransferInfo.receiverWxid) && C15526s.m79938b(this.payerWxid, wxTransferInfo.payerWxid) && this.paySubtype == wxTransferInfo.paySubtype && this.invalidTime == wxTransferInfo.invalidTime && this.beginTransferTime == wxTransferInfo.beginTransferTime && this.effectiveDays == wxTransferInfo.effectiveDays;
    }

    public int hashCode() {
        return (((((((((((((((((((this.title.hashCode() * 31) + this.amountText.hashCode()) * 31) + this.transactionId.hashCode()) * 31) + this.transferId.hashCode()) * 31) + this.memo.hashCode()) * 31) + this.receiverWxid.hashCode()) * 31) + this.payerWxid.hashCode()) * 31) + Integer.hashCode(this.paySubtype)) * 31) + Integer.hashCode(this.invalidTime)) * 31) + Integer.hashCode(this.beginTransferTime)) * 31) + Integer.hashCode(this.effectiveDays);
    }

    public String toString() {
        return "WxTransferInfo(title=" + this.title + ", amountText=" + this.amountText + ", transactionId=" + this.transactionId + ", transferId=" + this.transferId + ", memo=" + this.memo + ", receiverWxid=" + this.receiverWxid + ", payerWxid=" + this.payerWxid + ", paySubtype=" + this.paySubtype + ", invalidTime=" + this.invalidTime + ", beginTransferTime=" + this.beginTransferTime + ", effectiveDays=" + this.effectiveDays + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WxTransferInfo> serializer() {
            return WxTransferInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 2046, (C15509j) null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 2044, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 2040, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, 0, 0, 0, 0, 2032, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, 0, 0, 0, 0, 2016, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, 0, 0, 0, 0, 1984, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, 0, 0, 0, 0, ScreenUtil.DEFAULT_HEIGHT, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10) {
        this(str, str2, str3, str4, str5, str6, str7, i10, 0, 0, 0, 1792, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11) {
        this(str, str2, str3, str4, str5, str6, str7, i10, i11, 0, 0, 1536, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12) {
        this(str, str2, str3, str4, str5, str6, str7, i10, i11, i12, 0, 1024, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
    }

    public WxTransferInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 2047, (C15509j) null);
    }

    public WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.title = str;
        this.amountText = str2;
        this.transactionId = str3;
        this.transferId = str4;
        this.memo = str5;
        this.receiverWxid = str6;
        this.payerWxid = str7;
        this.paySubtype = i10;
        this.invalidTime = i11;
        this.beginTransferTime = i12;
        this.effectiveDays = i13;
    }

    public /* synthetic */ WxTransferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13, int i14, C15509j c15509j) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? "" : str4, (i14 & 16) != 0 ? "" : str5, (i14 & 32) != 0 ? "" : str6, (i14 & 64) != 0 ? "" : str7, (i14 & 128) != 0 ? 0 : i10, (i14 & 256) != 0 ? 0 : i11, (i14 & 512) != 0 ? 0 : i12, (i14 & 1024) != 0 ? 0 : i13);
    }
}
