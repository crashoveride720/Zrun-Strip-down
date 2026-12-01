package com.artillery.wechat.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
public final class WxMessageMetadata {
    private final String appMsgDescription;
    private final String appMsgTitle;
    private final Integer appMsgType;
    private final String documentName;
    private final WxLocationInfo location;
    private final String messageKind;
    private final WxRedPacketInfo redPacket;
    private final WxTransferInfo transfer;

    public /* synthetic */ WxMessageMetadata(String str, String str2, Integer num, String str3, String str4, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, int i10, C15509j c15509j) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : wxRedPacketInfo, (i10 & 64) != 0 ? null : wxTransferInfo, (i10 & 128) != 0 ? null : wxLocationInfo);
    }

    public static /* synthetic */ WxMessageMetadata copy$default(WxMessageMetadata wxMessageMetadata, String str, String str2, Integer num, String str3, String str4, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wxMessageMetadata.messageKind;
        }
        if ((i10 & 2) != 0) {
            str2 = wxMessageMetadata.documentName;
        }
        if ((i10 & 4) != 0) {
            num = wxMessageMetadata.appMsgType;
        }
        if ((i10 & 8) != 0) {
            str3 = wxMessageMetadata.appMsgTitle;
        }
        if ((i10 & 16) != 0) {
            str4 = wxMessageMetadata.appMsgDescription;
        }
        if ((i10 & 32) != 0) {
            wxRedPacketInfo = wxMessageMetadata.redPacket;
        }
        if ((i10 & 64) != 0) {
            wxTransferInfo = wxMessageMetadata.transfer;
        }
        if ((i10 & 128) != 0) {
            wxLocationInfo = wxMessageMetadata.location;
        }
        WxTransferInfo wxTransferInfo2 = wxTransferInfo;
        WxLocationInfo wxLocationInfo2 = wxLocationInfo;
        String str5 = str4;
        WxRedPacketInfo wxRedPacketInfo2 = wxRedPacketInfo;
        return wxMessageMetadata.copy(str, str2, num, str3, str5, wxRedPacketInfo2, wxTransferInfo2, wxLocationInfo2);
    }

    public final String component1() {
        return this.messageKind;
    }

    public final String component2() {
        return this.documentName;
    }

    public final Integer component3() {
        return this.appMsgType;
    }

    public final String component4() {
        return this.appMsgTitle;
    }

    public final String component5() {
        return this.appMsgDescription;
    }

    public final WxRedPacketInfo component6() {
        return this.redPacket;
    }

    public final WxTransferInfo component7() {
        return this.transfer;
    }

    public final WxLocationInfo component8() {
        return this.location;
    }

    public final WxMessageMetadata copy(String str, String str2, Integer num, String str3, String str4, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo) {
        str.getClass();
        return new WxMessageMetadata(str, str2, num, str3, str4, wxRedPacketInfo, wxTransferInfo, wxLocationInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxMessageMetadata)) {
            return false;
        }
        WxMessageMetadata wxMessageMetadata = (WxMessageMetadata) obj;
        return C15526s.m79938b(this.messageKind, wxMessageMetadata.messageKind) && C15526s.m79938b(this.documentName, wxMessageMetadata.documentName) && C15526s.m79938b(this.appMsgType, wxMessageMetadata.appMsgType) && C15526s.m79938b(this.appMsgTitle, wxMessageMetadata.appMsgTitle) && C15526s.m79938b(this.appMsgDescription, wxMessageMetadata.appMsgDescription) && C15526s.m79938b(this.redPacket, wxMessageMetadata.redPacket) && C15526s.m79938b(this.transfer, wxMessageMetadata.transfer) && C15526s.m79938b(this.location, wxMessageMetadata.location);
    }

    public final String getAppMsgDescription() {
        return this.appMsgDescription;
    }

    public final String getAppMsgTitle() {
        return this.appMsgTitle;
    }

    public final Integer getAppMsgType() {
        return this.appMsgType;
    }

    public final String getDocumentName() {
        return this.documentName;
    }

    public final WxLocationInfo getLocation() {
        return this.location;
    }

    public final String getMessageKind() {
        return this.messageKind;
    }

    public final WxRedPacketInfo getRedPacket() {
        return this.redPacket;
    }

    public final WxTransferInfo getTransfer() {
        return this.transfer;
    }

    public int hashCode() {
        int iHashCode = this.messageKind.hashCode() * 31;
        String str = this.documentName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.appMsgType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.appMsgTitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appMsgDescription;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        WxRedPacketInfo wxRedPacketInfo = this.redPacket;
        int iHashCode6 = (iHashCode5 + (wxRedPacketInfo == null ? 0 : wxRedPacketInfo.hashCode())) * 31;
        WxTransferInfo wxTransferInfo = this.transfer;
        int iHashCode7 = (iHashCode6 + (wxTransferInfo == null ? 0 : wxTransferInfo.hashCode())) * 31;
        WxLocationInfo wxLocationInfo = this.location;
        return iHashCode7 + (wxLocationInfo != null ? wxLocationInfo.hashCode() : 0);
    }

    public String toString() {
        return "WxMessageMetadata(messageKind=" + this.messageKind + ", documentName=" + this.documentName + ", appMsgType=" + this.appMsgType + ", appMsgTitle=" + this.appMsgTitle + ", appMsgDescription=" + this.appMsgDescription + ", redPacket=" + this.redPacket + ", transfer=" + this.transfer + ", location=" + this.location + ")";
    }

    public WxMessageMetadata(String str, String str2, Integer num, String str3, String str4, WxRedPacketInfo wxRedPacketInfo, WxTransferInfo wxTransferInfo, WxLocationInfo wxLocationInfo) {
        str.getClass();
        this.messageKind = str;
        this.documentName = str2;
        this.appMsgType = num;
        this.appMsgTitle = str3;
        this.appMsgDescription = str4;
        this.redPacket = wxRedPacketInfo;
        this.transfer = wxTransferInfo;
        this.location = wxLocationInfo;
    }
}
