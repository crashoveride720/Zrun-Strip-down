package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import np.InterfaceC16580a0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class LoginUserInfo {
    public static final Companion Companion = new Companion(null);
    private final String alias;
    private final String headImgUrl;
    private final String nickName;
    private final String userName;

    public /* synthetic */ LoginUserInfo(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.userName = null;
        } else {
            this.userName = str;
        }
        if ((i10 & 2) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str2;
        }
        if ((i10 & 4) == 0) {
            this.headImgUrl = null;
        } else {
            this.headImgUrl = str3;
        }
        if ((i10 & 8) == 0) {
            this.alias = null;
        } else {
            this.alias = str4;
        }
    }

    public static /* synthetic */ LoginUserInfo copy$default(LoginUserInfo loginUserInfo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginUserInfo.userName;
        }
        if ((i10 & 2) != 0) {
            str2 = loginUserInfo.nickName;
        }
        if ((i10 & 4) != 0) {
            str3 = loginUserInfo.headImgUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = loginUserInfo.alias;
        }
        return loginUserInfo.copy(str, str2, str3, str4);
    }

    @InterfaceC16580a0(names = {"headImgUrl", "headUrl", "HeadUrl", "bigHeadImgUrl", "smallHeadImgUrl", "avatarUrl", "AvatarUrl"})
    public static /* synthetic */ void getHeadImgUrl$annotations() {
    }

    @InterfaceC16580a0(names = {"nickName", "nickname", "NickName", "remark", "Remark"})
    public static /* synthetic */ void getNickName$annotations() {
    }

    @InterfaceC16580a0(names = {"wxid", "Wxid", "wxId", "userName", "UserName"})
    public static /* synthetic */ void getUserName$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginUserInfo loginUserInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || loginUserInfo.userName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, loginUserInfo.userName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || loginUserInfo.nickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, loginUserInfo.nickName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || loginUserInfo.headImgUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, loginUserInfo.headImgUrl);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && loginUserInfo.alias == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, loginUserInfo.alias);
    }

    public final String component1() {
        return this.userName;
    }

    public final String component2() {
        return this.nickName;
    }

    public final String component3() {
        return this.headImgUrl;
    }

    public final String component4() {
        return this.alias;
    }

    public final LoginUserInfo copy(String str, String str2, String str3, String str4) {
        return new LoginUserInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginUserInfo)) {
            return false;
        }
        LoginUserInfo loginUserInfo = (LoginUserInfo) obj;
        return C15526s.m79938b(this.userName, loginUserInfo.userName) && C15526s.m79938b(this.nickName, loginUserInfo.nickName) && C15526s.m79938b(this.headImgUrl, loginUserInfo.headImgUrl) && C15526s.m79938b(this.alias, loginUserInfo.alias);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headImgUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.alias;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "LoginUserInfo(userName=" + this.userName + ", nickName=" + this.nickName + ", headImgUrl=" + this.headImgUrl + ", alias=" + this.alias + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginUserInfo> serializer() {
            return LoginUserInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LoginUserInfo() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public LoginUserInfo(String str, String str2, String str3, String str4) {
        this.userName = str;
        this.nickName = str2;
        this.headImgUrl = str3;
        this.alias = str4;
    }

    public /* synthetic */ LoginUserInfo(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
