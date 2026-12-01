package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.component.utils.SystemUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.InterfaceC16580a0;
import okhttp3.internal.http2.Http2Connection;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class WxMessage {
    public static final Companion Companion = new Companion(null);
    public final DataStr Content;
    public final String Msg;
    public final String MsgContent;
    public final Long MsgSeq;
    public final Integer MsgType;
    public final Long NewMsgId;
    public final String Xml;
    public final String appMsgDescription;
    public final String appMsgTitle;
    public final Integer appMsgType;
    public final String chatroomNickName;
    public final String chatroomRemark;
    public final Long createTime;
    public final String documentName;
    public final String fromUserName;
    public final Integer isReceive;
    public final WxLocationInfo location;
    public final String messageKind;
    public final WxRedPacketInfo redPacket;
    public final Boolean sendFail;
    public final String senderNickName;
    public final String senderRemark;
    public final String senderWxid;
    public final String toNickName;
    public final String toRemark;
    public final String toUserName;
    public final WxTransferInfo transfer;
    public final String voiceUrl;

    public /* synthetic */ WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16, String str17, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? Integer.valueOf(ReceiveType.Receive.INSTANCE.getType()) : num, (i10 & 8) != 0 ? Integer.valueOf(MessageType.Text.INSTANCE.getType()) : num2, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : dataStr, (i10 & 256) != 0 ? null : l11, (i10 & 512) != 0 ? null : str4, (i10 & 1024) != 0 ? null : str5, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : str8, (i10 & 16384) != 0 ? null : str9, (i10 & 32768) != 0 ? null : num3, (i10 & 65536) != 0 ? null : str10, (i10 & 131072) != 0 ? null : str11, (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? null : wxRedPacketInfo, (i10 & 524288) != 0 ? null : wxTransferInfo, (i10 & 1048576) != 0 ? null : wxLocationInfo, (i10 & BmLocated.ALIGN_BOTTOM) != 0 ? null : str12, (i10 & BmLocated.ALIGN_LEFT) != 0 ? null : str13, (i10 & BmLocated.ALIGN_RIGHT) != 0 ? null : l12, (i10 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? null : str14, (i10 & SystemUtil.FLAG_MUTABLE) != 0 ? null : str15, (i10 & 67108864) != 0 ? "" : str16, (i10 & 134217728) != 0 ? "" : str17);
    }

    public static /* synthetic */ WxMessage copy$default(WxMessage wxMessage, String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16, String str17, int i10, Object obj) {
        String str18;
        String str19;
        String str20 = (i10 & 1) != 0 ? wxMessage.Msg : str;
        Long l13 = (i10 & 2) != 0 ? wxMessage.MsgSeq : l10;
        Integer num4 = (i10 & 4) != 0 ? wxMessage.isReceive : num;
        Integer num5 = (i10 & 8) != 0 ? wxMessage.MsgType : num2;
        String str21 = (i10 & 16) != 0 ? wxMessage.fromUserName : str2;
        String str22 = (i10 & 32) != 0 ? wxMessage.toUserName : str3;
        Boolean bool2 = (i10 & 64) != 0 ? wxMessage.sendFail : bool;
        DataStr dataStr2 = (i10 & 128) != 0 ? wxMessage.Content : dataStr;
        Long l14 = (i10 & 256) != 0 ? wxMessage.NewMsgId : l11;
        String str23 = (i10 & 512) != 0 ? wxMessage.senderWxid : str4;
        String str24 = (i10 & 1024) != 0 ? wxMessage.senderNickName : str5;
        String str25 = (i10 & 2048) != 0 ? wxMessage.chatroomNickName : str6;
        String str26 = (i10 & 4096) != 0 ? wxMessage.toNickName : str7;
        String str27 = (i10 & 8192) != 0 ? wxMessage.messageKind : str8;
        String str28 = str20;
        String str29 = (i10 & 16384) != 0 ? wxMessage.documentName : str9;
        Integer num6 = (i10 & 32768) != 0 ? wxMessage.appMsgType : num3;
        String str30 = (i10 & 65536) != 0 ? wxMessage.appMsgTitle : str10;
        String str31 = (i10 & 131072) != 0 ? wxMessage.appMsgDescription : str11;
        WxRedPacketInfo wxRedPacketInfo2 = (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? wxMessage.redPacket : wxRedPacketInfo;
        WxTransferInfo wxTransferInfo2 = (i10 & 524288) != 0 ? wxMessage.transfer : wxTransferInfo;
        WxLocationInfo wxLocationInfo2 = (i10 & 1048576) != 0 ? wxMessage.location : wxLocationInfo;
        String str32 = (i10 & BmLocated.ALIGN_BOTTOM) != 0 ? wxMessage.MsgContent : str12;
        String str33 = (i10 & BmLocated.ALIGN_LEFT) != 0 ? wxMessage.Xml : str13;
        Long l15 = (i10 & BmLocated.ALIGN_RIGHT) != 0 ? wxMessage.createTime : l12;
        String str34 = (i10 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? wxMessage.voiceUrl : str14;
        String str35 = (i10 & SystemUtil.FLAG_MUTABLE) != 0 ? wxMessage.chatroomRemark : str15;
        String str36 = (i10 & 67108864) != 0 ? wxMessage.senderRemark : str16;
        if ((i10 & 134217728) != 0) {
            str19 = str36;
            str18 = wxMessage.toRemark;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return wxMessage.copy(str28, l13, num4, num5, str21, str22, bool2, dataStr2, l14, str23, str24, str25, str26, str27, str29, num6, str30, str31, wxRedPacketInfo2, wxTransferInfo2, wxLocationInfo2, str32, str33, l15, str34, str35, str19, str18);
    }

    @InterfaceC16580a0(names = {"chatroomNickName"})
    public static /* synthetic */ void getChatroomNickName$annotations() {
    }

    @InterfaceC16580a0(names = {"chatroomRemark"})
    public static /* synthetic */ void getChatroomRemark$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    public static final /* synthetic */ void write$Self$WeChat_release(WxMessage wxMessage, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || wxMessage.Msg != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, wxMessage.Msg);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || wxMessage.MsgSeq != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16284h1.f85469a, wxMessage.MsgSeq);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2)) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16354w0.f85579a, wxMessage.isReceive);
        } else {
            Integer num = wxMessage.isReceive;
            int type = ReceiveType.Receive.INSTANCE.getType();
            if (num == null || num.intValue() != type) {
                interfaceC15833d.mo80914B(interfaceC15559f, 2, C16354w0.f85579a, wxMessage.isReceive);
            }
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3)) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16354w0.f85579a, wxMessage.MsgType);
        } else {
            Integer num2 = wxMessage.MsgType;
            int type2 = MessageType.Text.INSTANCE.getType();
            if (num2 == null || num2.intValue() != type2) {
                interfaceC15833d.mo80914B(interfaceC15559f, 3, C16354w0.f85579a, wxMessage.MsgType);
            }
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || wxMessage.fromUserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, wxMessage.fromUserName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || wxMessage.toUserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 5, C16360x2.f85588a, wxMessage.toUserName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || wxMessage.sendFail != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16287i.f85485a, wxMessage.sendFail);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || wxMessage.Content != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 7, DataStr$$serializer.INSTANCE, wxMessage.Content);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || wxMessage.NewMsgId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 8, C16284h1.f85469a, wxMessage.NewMsgId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 9) || wxMessage.senderWxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 9, C16360x2.f85588a, wxMessage.senderWxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 10) || wxMessage.senderNickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 10, C16360x2.f85588a, wxMessage.senderNickName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 11) || wxMessage.chatroomNickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 11, C16360x2.f85588a, wxMessage.chatroomNickName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 12) || wxMessage.toNickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 12, C16360x2.f85588a, wxMessage.toNickName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 13) || !C15526s.m79938b(wxMessage.messageKind, NetworkUtil.NETWORK_CLASS_UNKNOWN)) {
            interfaceC15833d.mo80917F(interfaceC15559f, 13, wxMessage.messageKind);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 14) || wxMessage.documentName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 14, C16360x2.f85588a, wxMessage.documentName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 15) || wxMessage.appMsgType != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 15, C16354w0.f85579a, wxMessage.appMsgType);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 16) || wxMessage.appMsgTitle != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 16, C16360x2.f85588a, wxMessage.appMsgTitle);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 17) || wxMessage.appMsgDescription != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 17, C16360x2.f85588a, wxMessage.appMsgDescription);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 18) || wxMessage.redPacket != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 18, WxRedPacketInfo$$serializer.INSTANCE, wxMessage.redPacket);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 19) || wxMessage.transfer != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 19, WxTransferInfo$$serializer.INSTANCE, wxMessage.transfer);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 20) || wxMessage.location != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 20, WxLocationInfo$$serializer.INSTANCE, wxMessage.location);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 21) || wxMessage.MsgContent != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 21, C16360x2.f85588a, wxMessage.MsgContent);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 22) || wxMessage.Xml != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 22, C16360x2.f85588a, wxMessage.Xml);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 23) || wxMessage.createTime != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 23, C16284h1.f85469a, wxMessage.createTime);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 24) || wxMessage.voiceUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 24, C16360x2.f85588a, wxMessage.voiceUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 25) || wxMessage.chatroomRemark != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 25, C16360x2.f85588a, wxMessage.chatroomRemark);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 26) || !C15526s.m79938b(wxMessage.senderRemark, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 26, wxMessage.senderRemark);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 27) && C15526s.m79938b(wxMessage.toRemark, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 27, wxMessage.toRemark);
    }

    public final String component1() {
        return this.Msg;
    }

    public final String component10() {
        return this.senderWxid;
    }

    public final String component11() {
        return this.senderNickName;
    }

    public final String component12() {
        return this.chatroomNickName;
    }

    public final String component13() {
        return this.toNickName;
    }

    public final String component14() {
        return this.messageKind;
    }

    public final String component15() {
        return this.documentName;
    }

    public final Integer component16() {
        return this.appMsgType;
    }

    public final String component17() {
        return this.appMsgTitle;
    }

    public final String component18() {
        return this.appMsgDescription;
    }

    public final WxRedPacketInfo component19() {
        return this.redPacket;
    }

    public final Long component2() {
        return this.MsgSeq;
    }

    public final WxTransferInfo component20() {
        return this.transfer;
    }

    public final WxLocationInfo component21() {
        return this.location;
    }

    public final String component22() {
        return this.MsgContent;
    }

    public final String component23() {
        return this.Xml;
    }

    public final Long component24() {
        return this.createTime;
    }

    public final String component25() {
        return this.voiceUrl;
    }

    public final String component26() {
        return this.chatroomRemark;
    }

    public final String component27() {
        return this.senderRemark;
    }

    public final String component28() {
        return this.toRemark;
    }

    public final Integer component3() {
        return this.isReceive;
    }

    public final Integer component4() {
        return this.MsgType;
    }

    public final String component5() {
        return this.fromUserName;
    }

    public final String component6() {
        return this.toUserName;
    }

    public final Boolean component7() {
        return this.sendFail;
    }

    public final DataStr component8() {
        return this.Content;
    }

    public final Long component9() {
        return this.NewMsgId;
    }

    public final WxMessage copy(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16, String str17) {
        str8.getClass();
        str16.getClass();
        str17.getClass();
        return new WxMessage(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, l12, str14, str15, str16, str17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxMessage)) {
            return false;
        }
        WxMessage wxMessage = (WxMessage) obj;
        return C15526s.m79938b(this.Msg, wxMessage.Msg) && C15526s.m79938b(this.MsgSeq, wxMessage.MsgSeq) && C15526s.m79938b(this.isReceive, wxMessage.isReceive) && C15526s.m79938b(this.MsgType, wxMessage.MsgType) && C15526s.m79938b(this.fromUserName, wxMessage.fromUserName) && C15526s.m79938b(this.toUserName, wxMessage.toUserName) && C15526s.m79938b(this.sendFail, wxMessage.sendFail) && C15526s.m79938b(this.Content, wxMessage.Content) && C15526s.m79938b(this.NewMsgId, wxMessage.NewMsgId) && C15526s.m79938b(this.senderWxid, wxMessage.senderWxid) && C15526s.m79938b(this.senderNickName, wxMessage.senderNickName) && C15526s.m79938b(this.chatroomNickName, wxMessage.chatroomNickName) && C15526s.m79938b(this.toNickName, wxMessage.toNickName) && C15526s.m79938b(this.messageKind, wxMessage.messageKind) && C15526s.m79938b(this.documentName, wxMessage.documentName) && C15526s.m79938b(this.appMsgType, wxMessage.appMsgType) && C15526s.m79938b(this.appMsgTitle, wxMessage.appMsgTitle) && C15526s.m79938b(this.appMsgDescription, wxMessage.appMsgDescription) && C15526s.m79938b(this.redPacket, wxMessage.redPacket) && C15526s.m79938b(this.transfer, wxMessage.transfer) && C15526s.m79938b(this.location, wxMessage.location) && C15526s.m79938b(this.MsgContent, wxMessage.MsgContent) && C15526s.m79938b(this.Xml, wxMessage.Xml) && C15526s.m79938b(this.createTime, wxMessage.createTime) && C15526s.m79938b(this.voiceUrl, wxMessage.voiceUrl) && C15526s.m79938b(this.chatroomRemark, wxMessage.chatroomRemark) && C15526s.m79938b(this.senderRemark, wxMessage.senderRemark) && C15526s.m79938b(this.toRemark, wxMessage.toRemark);
    }

    public int hashCode() {
        String str = this.Msg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.MsgSeq;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num = this.isReceive;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.MsgType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.fromUserName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.toUserName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.sendFail;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        DataStr dataStr = this.Content;
        int iHashCode8 = (iHashCode7 + (dataStr == null ? 0 : dataStr.hashCode())) * 31;
        Long l11 = this.NewMsgId;
        int iHashCode9 = (iHashCode8 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str4 = this.senderWxid;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderNickName;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.chatroomNickName;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.toNickName;
        int iHashCode13 = (((iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.messageKind.hashCode()) * 31;
        String str8 = this.documentName;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num3 = this.appMsgType;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str9 = this.appMsgTitle;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appMsgDescription;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        WxRedPacketInfo wxRedPacketInfo = this.redPacket;
        int iHashCode18 = (iHashCode17 + (wxRedPacketInfo == null ? 0 : wxRedPacketInfo.hashCode())) * 31;
        WxTransferInfo wxTransferInfo = this.transfer;
        int iHashCode19 = (iHashCode18 + (wxTransferInfo == null ? 0 : wxTransferInfo.hashCode())) * 31;
        WxLocationInfo wxLocationInfo = this.location;
        int iHashCode20 = (iHashCode19 + (wxLocationInfo == null ? 0 : wxLocationInfo.hashCode())) * 31;
        String str11 = this.MsgContent;
        int iHashCode21 = (iHashCode20 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.Xml;
        int iHashCode22 = (iHashCode21 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l12 = this.createTime;
        int iHashCode23 = (iHashCode22 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str13 = this.voiceUrl;
        int iHashCode24 = (iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.chatroomRemark;
        return ((((iHashCode24 + (str14 != null ? str14.hashCode() : 0)) * 31) + this.senderRemark.hashCode()) * 31) + this.toRemark.hashCode();
    }

    public String toString() {
        return "WxMessage(Msg=" + this.Msg + ", MsgSeq=" + this.MsgSeq + ", isReceive=" + this.isReceive + ", MsgType=" + this.MsgType + ", fromUserName=" + this.fromUserName + ", toUserName=" + this.toUserName + ", sendFail=" + this.sendFail + ", Content=" + this.Content + ", NewMsgId=" + this.NewMsgId + ", senderWxid=" + this.senderWxid + ", senderNickName=" + this.senderNickName + ", chatroomNickName=" + this.chatroomNickName + ", toNickName=" + this.toNickName + ", messageKind=" + this.messageKind + ", documentName=" + this.documentName + ", appMsgType=" + this.appMsgType + ", appMsgTitle=" + this.appMsgTitle + ", appMsgDescription=" + this.appMsgDescription + ", redPacket=" + this.redPacket + ", transfer=" + this.transfer + ", location=" + this.location + ", MsgContent=" + this.MsgContent + ", Xml=" + this.Xml + ", createTime=" + this.createTime + ", voiceUrl=" + this.voiceUrl + ", chatroomRemark=" + this.chatroomRemark + ", senderRemark=" + this.senderRemark + ", toRemark=" + this.toRemark + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WxMessage> serializer() {
            return WxMessage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public WxMessage(String str) {
        this(str, (Long) null, (Integer) null, (Integer) null, (String) null, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435454, (C15509j) null);
    }

    public WxMessage(String str, Long l10) {
        this(str, l10, (Integer) null, (Integer) null, (String) null, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435452, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num) {
        this(str, l10, num, (Integer) null, (String) null, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435448, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2) {
        this(str, l10, num, num2, (String) null, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435440, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2) {
        this(str, l10, num, num2, str2, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435424, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3) {
        this(str, l10, num, num2, str2, str3, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435392, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool) {
        this(str, l10, num, num2, str2, str3, bool, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435328, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435200, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268434944, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268434432, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268433408, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268431360, (C15509j) null);
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268427264, (C15509j) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268419072, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268402688, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268369920, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268304384, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268173312, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 267911168, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 267386880, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 266338304, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 264241152, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, (Long) null, (String) null, (String) null, (String) null, (String) null, 260046848, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, l12, (String) null, (String) null, (String) null, (String) null, 251658240, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, l12, str14, (String) null, (String) null, (String) null, 234881024, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, l12, str14, str15, (String) null, (String) null, 201326592, (C15509j) null);
        str8.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16) {
        this(str, l10, num, num2, str2, str3, bool, dataStr, l11, str4, str5, str6, str7, str8, str9, num3, str10, str11, wxRedPacketInfo, wxTransferInfo, wxLocationInfo, str12, str13, l12, str14, str15, str16, (String) null, 134217728, (C15509j) null);
        str8.getClass();
        str16.getClass();
    }

    public /* synthetic */ WxMessage(int i10, String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16, String str17, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Msg = null;
        } else {
            this.Msg = str;
        }
        if ((i10 & 2) == 0) {
            this.MsgSeq = null;
        } else {
            this.MsgSeq = l10;
        }
        if ((i10 & 4) == 0) {
            this.isReceive = Integer.valueOf(ReceiveType.Receive.INSTANCE.getType());
        } else {
            this.isReceive = num;
        }
        if ((i10 & 8) == 0) {
            this.MsgType = Integer.valueOf(MessageType.Text.INSTANCE.getType());
        } else {
            this.MsgType = num2;
        }
        if ((i10 & 16) == 0) {
            this.fromUserName = null;
        } else {
            this.fromUserName = str2;
        }
        if ((i10 & 32) == 0) {
            this.toUserName = null;
        } else {
            this.toUserName = str3;
        }
        if ((i10 & 64) == 0) {
            this.sendFail = null;
        } else {
            this.sendFail = bool;
        }
        if ((i10 & 128) == 0) {
            this.Content = null;
        } else {
            this.Content = dataStr;
        }
        if ((i10 & 256) == 0) {
            this.NewMsgId = null;
        } else {
            this.NewMsgId = l11;
        }
        if ((i10 & 512) == 0) {
            this.senderWxid = null;
        } else {
            this.senderWxid = str4;
        }
        if ((i10 & 1024) == 0) {
            this.senderNickName = null;
        } else {
            this.senderNickName = str5;
        }
        if ((i10 & 2048) == 0) {
            this.chatroomNickName = null;
        } else {
            this.chatroomNickName = str6;
        }
        if ((i10 & 4096) == 0) {
            this.toNickName = null;
        } else {
            this.toNickName = str7;
        }
        this.messageKind = (i10 & 8192) == 0 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : str8;
        if ((i10 & 16384) == 0) {
            this.documentName = null;
        } else {
            this.documentName = str9;
        }
        if ((32768 & i10) == 0) {
            this.appMsgType = null;
        } else {
            this.appMsgType = num3;
        }
        if ((65536 & i10) == 0) {
            this.appMsgTitle = null;
        } else {
            this.appMsgTitle = str10;
        }
        if ((131072 & i10) == 0) {
            this.appMsgDescription = null;
        } else {
            this.appMsgDescription = str11;
        }
        if ((262144 & i10) == 0) {
            this.redPacket = null;
        } else {
            this.redPacket = wxRedPacketInfo;
        }
        if ((524288 & i10) == 0) {
            this.transfer = null;
        } else {
            this.transfer = wxTransferInfo;
        }
        if ((1048576 & i10) == 0) {
            this.location = null;
        } else {
            this.location = wxLocationInfo;
        }
        if ((2097152 & i10) == 0) {
            this.MsgContent = null;
        } else {
            this.MsgContent = str12;
        }
        if ((4194304 & i10) == 0) {
            this.Xml = null;
        } else {
            this.Xml = str13;
        }
        if ((8388608 & i10) == 0) {
            this.createTime = null;
        } else {
            this.createTime = l12;
        }
        if ((16777216 & i10) == 0) {
            this.voiceUrl = null;
        } else {
            this.voiceUrl = str14;
        }
        if ((33554432 & i10) == 0) {
            this.chatroomRemark = null;
        } else {
            this.chatroomRemark = str15;
        }
        if ((67108864 & i10) == 0) {
            this.senderRemark = "";
        } else {
            this.senderRemark = str16;
        }
        if ((i10 & 134217728) == 0) {
            this.toRemark = "";
        } else {
            this.toRemark = str17;
        }
    }

    public WxMessage(String str, Long l10, Integer num, Integer num2, String str2, String str3, Boolean bool, DataStr dataStr, Long l11, String str4, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, String str11, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, String str12, String str13, Long l12, String str14, String str15, String str16, String str17) {
        str8.getClass();
        str16.getClass();
        str17.getClass();
        this.Msg = str;
        this.MsgSeq = l10;
        this.isReceive = num;
        this.MsgType = num2;
        this.fromUserName = str2;
        this.toUserName = str3;
        this.sendFail = bool;
        this.Content = dataStr;
        this.NewMsgId = l11;
        this.senderWxid = str4;
        this.senderNickName = str5;
        this.chatroomNickName = str6;
        this.toNickName = str7;
        this.messageKind = str8;
        this.documentName = str9;
        this.appMsgType = num3;
        this.appMsgTitle = str10;
        this.appMsgDescription = str11;
        this.redPacket = wxRedPacketInfo;
        this.transfer = wxTransferInfo;
        this.location = wxLocationInfo;
        this.MsgContent = str12;
        this.Xml = str13;
        this.createTime = l12;
        this.voiceUrl = str14;
        this.chatroomRemark = str15;
        this.senderRemark = str16;
        this.toRemark = str17;
    }

    public WxMessage() {
        this((String) null, (Long) null, (Integer) null, (Integer) null, (String) null, (String) null, (Boolean) null, (DataStr) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268435455, (C15509j) null);
    }
}
