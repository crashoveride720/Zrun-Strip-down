package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.AbstractC16597j;
import np.C16608s;
import np.InterfaceC16580a0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class MsgData {
    public static final Companion Companion = new Companion(null);
    private final DataStr Content;
    private final Long CreateTime;
    private final AbstractC16597j EventType;
    private final DataStr FromUserName;
    private final Long MsgId;
    private final Long MsgSeq;
    private final Integer MsgType;
    private final Long NewMsgId;
    private final AbstractC16597j NickName;
    private final String PushContent;
    private final DataStr ToUserName;
    private final AbstractC16597j UserName;

    public /* synthetic */ MsgData(int i10, Long l10, DataStr dataStr, DataStr dataStr2, Integer num, DataStr dataStr3, Long l11, String str, Long l12, Long l13, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2, AbstractC16597j abstractC16597j3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.MsgId = null;
        } else {
            this.MsgId = l10;
        }
        if ((i10 & 2) == 0) {
            this.FromUserName = null;
        } else {
            this.FromUserName = dataStr;
        }
        if ((i10 & 4) == 0) {
            this.ToUserName = null;
        } else {
            this.ToUserName = dataStr2;
        }
        if ((i10 & 8) == 0) {
            this.MsgType = null;
        } else {
            this.MsgType = num;
        }
        if ((i10 & 16) == 0) {
            this.Content = null;
        } else {
            this.Content = dataStr3;
        }
        if ((i10 & 32) == 0) {
            this.MsgSeq = null;
        } else {
            this.MsgSeq = l11;
        }
        if ((i10 & 64) == 0) {
            this.PushContent = null;
        } else {
            this.PushContent = str;
        }
        if ((i10 & 128) == 0) {
            this.NewMsgId = null;
        } else {
            this.NewMsgId = l12;
        }
        if ((i10 & 256) == 0) {
            this.CreateTime = null;
        } else {
            this.CreateTime = l13;
        }
        if ((i10 & 512) == 0) {
            this.EventType = null;
        } else {
            this.EventType = abstractC16597j;
        }
        if ((i10 & 1024) == 0) {
            this.UserName = null;
        } else {
            this.UserName = abstractC16597j2;
        }
        if ((i10 & 2048) == 0) {
            this.NickName = null;
        } else {
            this.NickName = abstractC16597j3;
        }
    }

    public static /* synthetic */ MsgData copy$default(MsgData msgData, Long l10, DataStr dataStr, DataStr dataStr2, Integer num, DataStr dataStr3, Long l11, String str, Long l12, Long l13, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2, AbstractC16597j abstractC16597j3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = msgData.MsgId;
        }
        if ((i10 & 2) != 0) {
            dataStr = msgData.FromUserName;
        }
        if ((i10 & 4) != 0) {
            dataStr2 = msgData.ToUserName;
        }
        if ((i10 & 8) != 0) {
            num = msgData.MsgType;
        }
        if ((i10 & 16) != 0) {
            dataStr3 = msgData.Content;
        }
        if ((i10 & 32) != 0) {
            l11 = msgData.MsgSeq;
        }
        if ((i10 & 64) != 0) {
            str = msgData.PushContent;
        }
        if ((i10 & 128) != 0) {
            l12 = msgData.NewMsgId;
        }
        if ((i10 & 256) != 0) {
            l13 = msgData.CreateTime;
        }
        if ((i10 & 512) != 0) {
            abstractC16597j = msgData.EventType;
        }
        if ((i10 & 1024) != 0) {
            abstractC16597j2 = msgData.UserName;
        }
        if ((i10 & 2048) != 0) {
            abstractC16597j3 = msgData.NickName;
        }
        AbstractC16597j abstractC16597j4 = abstractC16597j2;
        AbstractC16597j abstractC16597j5 = abstractC16597j3;
        Long l14 = l13;
        AbstractC16597j abstractC16597j6 = abstractC16597j;
        String str2 = str;
        Long l15 = l12;
        DataStr dataStr4 = dataStr3;
        Long l16 = l11;
        return msgData.copy(l10, dataStr, dataStr2, num, dataStr4, l16, str2, l15, l14, abstractC16597j6, abstractC16597j4, abstractC16597j5);
    }

    @InterfaceC16580a0(names = {"eventType"})
    public static /* synthetic */ void getEventType$annotations() {
    }

    @InterfaceC16580a0(names = {"nickName"})
    public static /* synthetic */ void getNickName$annotations() {
    }

    @InterfaceC16580a0(names = {"userName"})
    public static /* synthetic */ void getUserName$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MsgData msgData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || msgData.MsgId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16284h1.f85469a, msgData.MsgId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || msgData.FromUserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, DataStr$$serializer.INSTANCE, msgData.FromUserName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || msgData.ToUserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, DataStr$$serializer.INSTANCE, msgData.ToUserName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || msgData.MsgType != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16354w0.f85579a, msgData.MsgType);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || msgData.Content != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 4, DataStr$$serializer.INSTANCE, msgData.Content);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || msgData.MsgSeq != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 5, C16284h1.f85469a, msgData.MsgSeq);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || msgData.PushContent != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16360x2.f85588a, msgData.PushContent);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || msgData.NewMsgId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 7, C16284h1.f85469a, msgData.NewMsgId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || msgData.CreateTime != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 8, C16284h1.f85469a, msgData.CreateTime);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 9) || msgData.EventType != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 9, C16608s.f86354a, msgData.EventType);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 10) || msgData.UserName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 10, C16608s.f86354a, msgData.UserName);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 11) && msgData.NickName == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 11, C16608s.f86354a, msgData.NickName);
    }

    public final Long component1() {
        return this.MsgId;
    }

    public final AbstractC16597j component10() {
        return this.EventType;
    }

    public final AbstractC16597j component11() {
        return this.UserName;
    }

    public final AbstractC16597j component12() {
        return this.NickName;
    }

    public final DataStr component2() {
        return this.FromUserName;
    }

    public final DataStr component3() {
        return this.ToUserName;
    }

    public final Integer component4() {
        return this.MsgType;
    }

    public final DataStr component5() {
        return this.Content;
    }

    public final Long component6() {
        return this.MsgSeq;
    }

    public final String component7() {
        return this.PushContent;
    }

    public final Long component8() {
        return this.NewMsgId;
    }

    public final Long component9() {
        return this.CreateTime;
    }

    public final MsgData copy(Long l10, DataStr dataStr, DataStr dataStr2, Integer num, DataStr dataStr3, Long l11, String str, Long l12, Long l13, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2, AbstractC16597j abstractC16597j3) {
        return new MsgData(l10, dataStr, dataStr2, num, dataStr3, l11, str, l12, l13, abstractC16597j, abstractC16597j2, abstractC16597j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgData)) {
            return false;
        }
        MsgData msgData = (MsgData) obj;
        return C15526s.m79938b(this.MsgId, msgData.MsgId) && C15526s.m79938b(this.FromUserName, msgData.FromUserName) && C15526s.m79938b(this.ToUserName, msgData.ToUserName) && C15526s.m79938b(this.MsgType, msgData.MsgType) && C15526s.m79938b(this.Content, msgData.Content) && C15526s.m79938b(this.MsgSeq, msgData.MsgSeq) && C15526s.m79938b(this.PushContent, msgData.PushContent) && C15526s.m79938b(this.NewMsgId, msgData.NewMsgId) && C15526s.m79938b(this.CreateTime, msgData.CreateTime) && C15526s.m79938b(this.EventType, msgData.EventType) && C15526s.m79938b(this.UserName, msgData.UserName) && C15526s.m79938b(this.NickName, msgData.NickName);
    }

    public final DataStr getContent() {
        return this.Content;
    }

    public final Long getCreateTime() {
        return this.CreateTime;
    }

    public final AbstractC16597j getEventType() {
        return this.EventType;
    }

    public final DataStr getFromUserName() {
        return this.FromUserName;
    }

    public final Long getMsgId() {
        return this.MsgId;
    }

    public final Long getMsgSeq() {
        return this.MsgSeq;
    }

    public final Integer getMsgType() {
        return this.MsgType;
    }

    public final Long getNewMsgId() {
        return this.NewMsgId;
    }

    public final AbstractC16597j getNickName() {
        return this.NickName;
    }

    public final String getPushContent() {
        return this.PushContent;
    }

    public final DataStr getToUserName() {
        return this.ToUserName;
    }

    public final AbstractC16597j getUserName() {
        return this.UserName;
    }

    public int hashCode() {
        Long l10 = this.MsgId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        DataStr dataStr = this.FromUserName;
        int iHashCode2 = (iHashCode + (dataStr == null ? 0 : dataStr.hashCode())) * 31;
        DataStr dataStr2 = this.ToUserName;
        int iHashCode3 = (iHashCode2 + (dataStr2 == null ? 0 : dataStr2.hashCode())) * 31;
        Integer num = this.MsgType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        DataStr dataStr3 = this.Content;
        int iHashCode5 = (iHashCode4 + (dataStr3 == null ? 0 : dataStr3.hashCode())) * 31;
        Long l11 = this.MsgSeq;
        int iHashCode6 = (iHashCode5 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.PushContent;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Long l12 = this.NewMsgId;
        int iHashCode8 = (iHashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.CreateTime;
        int iHashCode9 = (iHashCode8 + (l13 == null ? 0 : l13.hashCode())) * 31;
        AbstractC16597j abstractC16597j = this.EventType;
        int iHashCode10 = (iHashCode9 + (abstractC16597j == null ? 0 : abstractC16597j.hashCode())) * 31;
        AbstractC16597j abstractC16597j2 = this.UserName;
        int iHashCode11 = (iHashCode10 + (abstractC16597j2 == null ? 0 : abstractC16597j2.hashCode())) * 31;
        AbstractC16597j abstractC16597j3 = this.NickName;
        return iHashCode11 + (abstractC16597j3 != null ? abstractC16597j3.hashCode() : 0);
    }

    public String toString() {
        return "MsgData(MsgId=" + this.MsgId + ", FromUserName=" + this.FromUserName + ", ToUserName=" + this.ToUserName + ", MsgType=" + this.MsgType + ", Content=" + this.Content + ", MsgSeq=" + this.MsgSeq + ", PushContent=" + this.PushContent + ", NewMsgId=" + this.NewMsgId + ", CreateTime=" + this.CreateTime + ", EventType=" + this.EventType + ", UserName=" + this.UserName + ", NickName=" + this.NickName + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MsgData> serializer() {
            return MsgData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MsgData() {
        this((Long) null, (DataStr) null, (DataStr) null, (Integer) null, (DataStr) null, (Long) null, (String) null, (Long) null, (Long) null, (AbstractC16597j) null, (AbstractC16597j) null, (AbstractC16597j) null, 4095, (C15509j) null);
    }

    public MsgData(Long l10, DataStr dataStr, DataStr dataStr2, Integer num, DataStr dataStr3, Long l11, String str, Long l12, Long l13, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2, AbstractC16597j abstractC16597j3) {
        this.MsgId = l10;
        this.FromUserName = dataStr;
        this.ToUserName = dataStr2;
        this.MsgType = num;
        this.Content = dataStr3;
        this.MsgSeq = l11;
        this.PushContent = str;
        this.NewMsgId = l12;
        this.CreateTime = l13;
        this.EventType = abstractC16597j;
        this.UserName = abstractC16597j2;
        this.NickName = abstractC16597j3;
    }

    public /* synthetic */ MsgData(Long l10, DataStr dataStr, DataStr dataStr2, Integer num, DataStr dataStr3, Long l11, String str, Long l12, Long l13, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2, AbstractC16597j abstractC16597j3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : dataStr, (i10 & 4) != 0 ? null : dataStr2, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : dataStr3, (i10 & 32) != 0 ? null : l11, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? null : l12, (i10 & 256) != 0 ? null : l13, (i10 & 512) != 0 ? null : abstractC16597j, (i10 & 1024) != 0 ? null : abstractC16597j2, (i10 & 2048) != 0 ? null : abstractC16597j3);
    }
}
