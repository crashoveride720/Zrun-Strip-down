package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class CheckOnlineLoginInfo {
    public static final Companion Companion = new Companion(null);
    private final String appId;
    private final String headUrl;
    private final String nickName;
    private final String wxid;

    public /* synthetic */ CheckOnlineLoginInfo(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.appId = null;
        } else {
            this.appId = str;
        }
        if ((i10 & 2) == 0) {
            this.wxid = null;
        } else {
            this.wxid = str2;
        }
        if ((i10 & 4) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str3;
        }
        if ((i10 & 8) == 0) {
            this.headUrl = null;
        } else {
            this.headUrl = str4;
        }
    }

    public static /* synthetic */ CheckOnlineLoginInfo copy$default(CheckOnlineLoginInfo checkOnlineLoginInfo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = checkOnlineLoginInfo.appId;
        }
        if ((i10 & 2) != 0) {
            str2 = checkOnlineLoginInfo.wxid;
        }
        if ((i10 & 4) != 0) {
            str3 = checkOnlineLoginInfo.nickName;
        }
        if ((i10 & 8) != 0) {
            str4 = checkOnlineLoginInfo.headUrl;
        }
        return checkOnlineLoginInfo.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CheckOnlineLoginInfo checkOnlineLoginInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || checkOnlineLoginInfo.appId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, checkOnlineLoginInfo.appId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || checkOnlineLoginInfo.wxid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, checkOnlineLoginInfo.wxid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || checkOnlineLoginInfo.nickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, checkOnlineLoginInfo.nickName);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && checkOnlineLoginInfo.headUrl == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, checkOnlineLoginInfo.headUrl);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.wxid;
    }

    public final String component3() {
        return this.nickName;
    }

    public final String component4() {
        return this.headUrl;
    }

    public final CheckOnlineLoginInfo copy(String str, String str2, String str3, String str4) {
        return new CheckOnlineLoginInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckOnlineLoginInfo)) {
            return false;
        }
        CheckOnlineLoginInfo checkOnlineLoginInfo = (CheckOnlineLoginInfo) obj;
        return C15526s.m79938b(this.appId, checkOnlineLoginInfo.appId) && C15526s.m79938b(this.wxid, checkOnlineLoginInfo.wxid) && C15526s.m79938b(this.nickName, checkOnlineLoginInfo.nickName) && C15526s.m79938b(this.headUrl, checkOnlineLoginInfo.headUrl);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getWxid() {
        return this.wxid;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wxid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CheckOnlineLoginInfo(appId=" + this.appId + ", wxid=" + this.wxid + ", nickName=" + this.nickName + ", headUrl=" + this.headUrl + ")";
    }

    public final UserWxInfo toUserWxInfo$WeChat_release() {
        return new UserWxInfo(this.headUrl, this.nickName);
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CheckOnlineLoginInfo> serializer() {
            return CheckOnlineLoginInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CheckOnlineLoginInfo() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public CheckOnlineLoginInfo(String str, String str2, String str3, String str4) {
        this.appId = str;
        this.wxid = str2;
        this.nickName = str3;
        this.headUrl = str4;
    }

    public /* synthetic */ CheckOnlineLoginInfo(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
