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
public final class UserWxInfo {
    public static final Companion Companion = new Companion(null);
    private final String headImgUrl;
    private final String nickName;

    public /* synthetic */ UserWxInfo(int i10, String str, String str2, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.headImgUrl = null;
        } else {
            this.headImgUrl = str;
        }
        if ((i10 & 2) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str2;
        }
    }

    public static /* synthetic */ UserWxInfo copy$default(UserWxInfo userWxInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userWxInfo.headImgUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = userWxInfo.nickName;
        }
        return userWxInfo.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(UserWxInfo userWxInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || userWxInfo.headImgUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, userWxInfo.headImgUrl);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && userWxInfo.nickName == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, userWxInfo.nickName);
    }

    public final String component1() {
        return this.headImgUrl;
    }

    public final String component2() {
        return this.nickName;
    }

    public final UserWxInfo copy(String str, String str2) {
        return new UserWxInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserWxInfo)) {
            return false;
        }
        UserWxInfo userWxInfo = (UserWxInfo) obj;
        return C15526s.m79938b(this.headImgUrl, userWxInfo.headImgUrl) && C15526s.m79938b(this.nickName, userWxInfo.nickName);
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public int hashCode() {
        String str = this.headImgUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isEmpty() {
        String str = this.headImgUrl;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = this.nickName;
        return str2 == null || str2.length() == 0;
    }

    public String toString() {
        return "UserWxInfo(headImgUrl=" + this.headImgUrl + ", nickName=" + this.nickName + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<UserWxInfo> serializer() {
            return UserWxInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserWxInfo() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (C15509j) (0 == true ? 1 : 0));
    }

    public UserWxInfo(String str, String str2) {
        this.headImgUrl = str;
        this.nickName = str2;
    }

    public /* synthetic */ UserWxInfo(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
