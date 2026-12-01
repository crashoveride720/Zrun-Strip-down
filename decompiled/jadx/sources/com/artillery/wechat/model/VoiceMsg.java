package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class VoiceMsg {
    public static final Companion Companion = new Companion(null);
    private final String aesKey;
    private final String bufId;
    private final String cancelFlag;
    private final String clientMsgId;
    private final String endFlag;
    private final String forwardFlag;
    private final String fromUserName;
    private final String length;
    private final String voiceFormat;
    private final String voiceLength;
    private final String voiceMd5;
    private final String voiceUrl;

    public VoiceMsg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        this.endFlag = str;
        this.cancelFlag = str2;
        this.forwardFlag = str3;
        this.voiceFormat = str4;
        this.voiceLength = str5;
        this.length = str6;
        this.bufId = str7;
        this.aesKey = str8;
        this.voiceUrl = str9;
        this.voiceMd5 = str10;
        this.clientMsgId = str11;
        this.fromUserName = str12;
    }

    public static /* synthetic */ VoiceMsg copy$default(VoiceMsg voiceMsg, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = voiceMsg.endFlag;
        }
        if ((i10 & 2) != 0) {
            str2 = voiceMsg.cancelFlag;
        }
        if ((i10 & 4) != 0) {
            str3 = voiceMsg.forwardFlag;
        }
        if ((i10 & 8) != 0) {
            str4 = voiceMsg.voiceFormat;
        }
        if ((i10 & 16) != 0) {
            str5 = voiceMsg.voiceLength;
        }
        if ((i10 & 32) != 0) {
            str6 = voiceMsg.length;
        }
        if ((i10 & 64) != 0) {
            str7 = voiceMsg.bufId;
        }
        if ((i10 & 128) != 0) {
            str8 = voiceMsg.aesKey;
        }
        if ((i10 & 256) != 0) {
            str9 = voiceMsg.voiceUrl;
        }
        if ((i10 & 512) != 0) {
            str10 = voiceMsg.voiceMd5;
        }
        if ((i10 & 1024) != 0) {
            str11 = voiceMsg.clientMsgId;
        }
        if ((i10 & 2048) != 0) {
            str12 = voiceMsg.fromUserName;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return voiceMsg.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(VoiceMsg voiceMsg, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80917F(interfaceC15559f, 0, voiceMsg.endFlag);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, voiceMsg.cancelFlag);
        interfaceC15833d.mo80917F(interfaceC15559f, 2, voiceMsg.forwardFlag);
        interfaceC15833d.mo80917F(interfaceC15559f, 3, voiceMsg.voiceFormat);
        interfaceC15833d.mo80917F(interfaceC15559f, 4, voiceMsg.voiceLength);
        interfaceC15833d.mo80917F(interfaceC15559f, 5, voiceMsg.length);
        interfaceC15833d.mo80917F(interfaceC15559f, 6, voiceMsg.bufId);
        interfaceC15833d.mo80917F(interfaceC15559f, 7, voiceMsg.aesKey);
        interfaceC15833d.mo80917F(interfaceC15559f, 8, voiceMsg.voiceUrl);
        interfaceC15833d.mo80917F(interfaceC15559f, 9, voiceMsg.voiceMd5);
        interfaceC15833d.mo80917F(interfaceC15559f, 10, voiceMsg.clientMsgId);
        interfaceC15833d.mo80917F(interfaceC15559f, 11, voiceMsg.fromUserName);
    }

    public final String component1() {
        return this.endFlag;
    }

    public final String component10() {
        return this.voiceMd5;
    }

    public final String component11() {
        return this.clientMsgId;
    }

    public final String component12() {
        return this.fromUserName;
    }

    public final String component2() {
        return this.cancelFlag;
    }

    public final String component3() {
        return this.forwardFlag;
    }

    public final String component4() {
        return this.voiceFormat;
    }

    public final String component5() {
        return this.voiceLength;
    }

    public final String component6() {
        return this.length;
    }

    public final String component7() {
        return this.bufId;
    }

    public final String component8() {
        return this.aesKey;
    }

    public final String component9() {
        return this.voiceUrl;
    }

    public final VoiceMsg copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        return new VoiceMsg(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceMsg)) {
            return false;
        }
        VoiceMsg voiceMsg = (VoiceMsg) obj;
        return C15526s.m79938b(this.endFlag, voiceMsg.endFlag) && C15526s.m79938b(this.cancelFlag, voiceMsg.cancelFlag) && C15526s.m79938b(this.forwardFlag, voiceMsg.forwardFlag) && C15526s.m79938b(this.voiceFormat, voiceMsg.voiceFormat) && C15526s.m79938b(this.voiceLength, voiceMsg.voiceLength) && C15526s.m79938b(this.length, voiceMsg.length) && C15526s.m79938b(this.bufId, voiceMsg.bufId) && C15526s.m79938b(this.aesKey, voiceMsg.aesKey) && C15526s.m79938b(this.voiceUrl, voiceMsg.voiceUrl) && C15526s.m79938b(this.voiceMd5, voiceMsg.voiceMd5) && C15526s.m79938b(this.clientMsgId, voiceMsg.clientMsgId) && C15526s.m79938b(this.fromUserName, voiceMsg.fromUserName);
    }

    public final String getAesKey() {
        return this.aesKey;
    }

    public final String getBufId() {
        return this.bufId;
    }

    public final String getCancelFlag() {
        return this.cancelFlag;
    }

    public final String getClientMsgId() {
        return this.clientMsgId;
    }

    public final String getEndFlag() {
        return this.endFlag;
    }

    public final String getForwardFlag() {
        return this.forwardFlag;
    }

    public final String getFromUserName() {
        return this.fromUserName;
    }

    public final String getLength() {
        return this.length;
    }

    public final String getVoiceFormat() {
        return this.voiceFormat;
    }

    public final String getVoiceLength() {
        return this.voiceLength;
    }

    public final String getVoiceMd5() {
        return this.voiceMd5;
    }

    public final String getVoiceUrl() {
        return this.voiceUrl;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.endFlag.hashCode() * 31) + this.cancelFlag.hashCode()) * 31) + this.forwardFlag.hashCode()) * 31) + this.voiceFormat.hashCode()) * 31) + this.voiceLength.hashCode()) * 31) + this.length.hashCode()) * 31) + this.bufId.hashCode()) * 31) + this.aesKey.hashCode()) * 31) + this.voiceUrl.hashCode()) * 31) + this.voiceMd5.hashCode()) * 31) + this.clientMsgId.hashCode()) * 31) + this.fromUserName.hashCode();
    }

    public String toString() {
        return "VoiceMsg(endFlag=" + this.endFlag + ", cancelFlag=" + this.cancelFlag + ", forwardFlag=" + this.forwardFlag + ", voiceFormat=" + this.voiceFormat + ", voiceLength=" + this.voiceLength + ", length=" + this.length + ", bufId=" + this.bufId + ", aesKey=" + this.aesKey + ", voiceUrl=" + this.voiceUrl + ", voiceMd5=" + this.voiceMd5 + ", clientMsgId=" + this.clientMsgId + ", fromUserName=" + this.fromUserName + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<VoiceMsg> serializer() {
            return VoiceMsg$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ VoiceMsg(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, C16340s2 c16340s2) {
        if (4095 != (i10 & 4095)) {
            C16265d2.m82246a(i10, 4095, VoiceMsg$$serializer.INSTANCE.getDescriptor());
        }
        this.endFlag = str;
        this.cancelFlag = str2;
        this.forwardFlag = str3;
        this.voiceFormat = str4;
        this.voiceLength = str5;
        this.length = str6;
        this.bufId = str7;
        this.aesKey = str8;
        this.voiceUrl = str9;
        this.voiceMd5 = str10;
        this.clientMsgId = str11;
        this.fromUserName = str12;
    }
}
