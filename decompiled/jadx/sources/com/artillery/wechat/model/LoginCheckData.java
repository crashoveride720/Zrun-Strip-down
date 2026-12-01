package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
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
public final class LoginCheckData {
    public static final Companion Companion = new Companion(null);
    private final AcctSectResp acctSectResp;
    private final BaseResponse baseResponse;
    private final String detail;
    private final AbstractC16597j expiredTime;
    private final String headImgUrl;
    private final LoginUserInfo loginInfo;
    private final Integer status;
    private final String url;
    private final LoginUserInfo userInfo;

    public /* synthetic */ LoginCheckData(int i10, Integer num, AbstractC16597j abstractC16597j, LoginUserInfo loginUserInfo, LoginUserInfo loginUserInfo2, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i10 & 2) == 0) {
            this.expiredTime = null;
        } else {
            this.expiredTime = abstractC16597j;
        }
        if ((i10 & 4) == 0) {
            this.loginInfo = null;
        } else {
            this.loginInfo = loginUserInfo;
        }
        if ((i10 & 8) == 0) {
            this.userInfo = null;
        } else {
            this.userInfo = loginUserInfo2;
        }
        if ((i10 & 16) == 0) {
            this.acctSectResp = null;
        } else {
            this.acctSectResp = acctSectResp;
        }
        if ((i10 & 32) == 0) {
            this.headImgUrl = null;
        } else {
            this.headImgUrl = str;
        }
        if ((i10 & 64) == 0) {
            this.url = null;
        } else {
            this.url = str2;
        }
        if ((i10 & 128) == 0) {
            this.baseResponse = null;
        } else {
            this.baseResponse = baseResponse;
        }
        if ((i10 & 256) == 0) {
            this.detail = null;
        } else {
            this.detail = str3;
        }
    }

    public static /* synthetic */ LoginCheckData copy$default(LoginCheckData loginCheckData, Integer num, AbstractC16597j abstractC16597j, LoginUserInfo loginUserInfo, LoginUserInfo loginUserInfo2, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = loginCheckData.status;
        }
        if ((i10 & 2) != 0) {
            abstractC16597j = loginCheckData.expiredTime;
        }
        if ((i10 & 4) != 0) {
            loginUserInfo = loginCheckData.loginInfo;
        }
        if ((i10 & 8) != 0) {
            loginUserInfo2 = loginCheckData.userInfo;
        }
        if ((i10 & 16) != 0) {
            acctSectResp = loginCheckData.acctSectResp;
        }
        if ((i10 & 32) != 0) {
            str = loginCheckData.headImgUrl;
        }
        if ((i10 & 64) != 0) {
            str2 = loginCheckData.url;
        }
        if ((i10 & 128) != 0) {
            baseResponse = loginCheckData.baseResponse;
        }
        if ((i10 & 256) != 0) {
            str3 = loginCheckData.detail;
        }
        BaseResponse baseResponse2 = baseResponse;
        String str4 = str3;
        String str5 = str;
        String str6 = str2;
        AcctSectResp acctSectResp2 = acctSectResp;
        LoginUserInfo loginUserInfo3 = loginUserInfo;
        return loginCheckData.copy(num, abstractC16597j, loginUserInfo3, loginUserInfo2, acctSectResp2, str5, str6, baseResponse2, str4);
    }

    @InterfaceC16580a0(names = {"expiredTime", "ExpiredTime"})
    public static /* synthetic */ void getExpiredTime$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckData loginCheckData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || loginCheckData.status != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, loginCheckData.status);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || loginCheckData.expiredTime != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16608s.f86354a, loginCheckData.expiredTime);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || loginCheckData.loginInfo != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, LoginUserInfo$$serializer.INSTANCE, loginCheckData.loginInfo);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || loginCheckData.userInfo != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, LoginUserInfo$$serializer.INSTANCE, loginCheckData.userInfo);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || loginCheckData.acctSectResp != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 4, AcctSectResp$$serializer.INSTANCE, loginCheckData.acctSectResp);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || loginCheckData.headImgUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 5, C16360x2.f85588a, loginCheckData.headImgUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || loginCheckData.url != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16360x2.f85588a, loginCheckData.url);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || loginCheckData.baseResponse != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 7, BaseResponse$$serializer.INSTANCE, loginCheckData.baseResponse);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 8) && loginCheckData.detail == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 8, C16360x2.f85588a, loginCheckData.detail);
    }

    public final Integer component1() {
        return this.status;
    }

    public final AbstractC16597j component2() {
        return this.expiredTime;
    }

    public final LoginUserInfo component3() {
        return this.loginInfo;
    }

    public final LoginUserInfo component4() {
        return this.userInfo;
    }

    public final AcctSectResp component5() {
        return this.acctSectResp;
    }

    public final String component6() {
        return this.headImgUrl;
    }

    public final String component7() {
        return this.url;
    }

    public final BaseResponse component8() {
        return this.baseResponse;
    }

    public final String component9() {
        return this.detail;
    }

    public final LoginCheckData copy(Integer num, AbstractC16597j abstractC16597j, LoginUserInfo loginUserInfo, LoginUserInfo loginUserInfo2, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, String str3) {
        return new LoginCheckData(num, abstractC16597j, loginUserInfo, loginUserInfo2, acctSectResp, str, str2, baseResponse, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginCheckData)) {
            return false;
        }
        LoginCheckData loginCheckData = (LoginCheckData) obj;
        return C15526s.m79938b(this.status, loginCheckData.status) && C15526s.m79938b(this.expiredTime, loginCheckData.expiredTime) && C15526s.m79938b(this.loginInfo, loginCheckData.loginInfo) && C15526s.m79938b(this.userInfo, loginCheckData.userInfo) && C15526s.m79938b(this.acctSectResp, loginCheckData.acctSectResp) && C15526s.m79938b(this.headImgUrl, loginCheckData.headImgUrl) && C15526s.m79938b(this.url, loginCheckData.url) && C15526s.m79938b(this.baseResponse, loginCheckData.baseResponse) && C15526s.m79938b(this.detail, loginCheckData.detail);
    }

    public final AcctSectResp getAcctSectResp() {
        return this.acctSectResp;
    }

    public final BaseResponse getBaseResponse() {
        return this.baseResponse;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final AbstractC16597j getExpiredTime() {
        return this.expiredTime;
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final LoginUserInfo getLoginInfo() {
        return this.loginInfo;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getUrl() {
        return this.url;
    }

    public final LoginUserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AbstractC16597j abstractC16597j = this.expiredTime;
        int iHashCode2 = (iHashCode + (abstractC16597j == null ? 0 : abstractC16597j.hashCode())) * 31;
        LoginUserInfo loginUserInfo = this.loginInfo;
        int iHashCode3 = (iHashCode2 + (loginUserInfo == null ? 0 : loginUserInfo.hashCode())) * 31;
        LoginUserInfo loginUserInfo2 = this.userInfo;
        int iHashCode4 = (iHashCode3 + (loginUserInfo2 == null ? 0 : loginUserInfo2.hashCode())) * 31;
        AcctSectResp acctSectResp = this.acctSectResp;
        int iHashCode5 = (iHashCode4 + (acctSectResp == null ? 0 : acctSectResp.hashCode())) * 31;
        String str = this.headImgUrl;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BaseResponse baseResponse = this.baseResponse;
        int iHashCode8 = (iHashCode7 + (baseResponse == null ? 0 : baseResponse.hashCode())) * 31;
        String str3 = this.detail;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LoginCheckData(status=" + this.status + ", expiredTime=" + this.expiredTime + ", loginInfo=" + this.loginInfo + ", userInfo=" + this.userInfo + ", acctSectResp=" + this.acctSectResp + ", headImgUrl=" + this.headImgUrl + ", url=" + this.url + ", baseResponse=" + this.baseResponse + ", detail=" + this.detail + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckData> serializer() {
            return LoginCheckData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LoginCheckData() {
        this((Integer) null, (AbstractC16597j) null, (LoginUserInfo) null, (LoginUserInfo) null, (AcctSectResp) null, (String) null, (String) null, (BaseResponse) null, (String) null, 511, (C15509j) null);
    }

    public LoginCheckData(Integer num, AbstractC16597j abstractC16597j, LoginUserInfo loginUserInfo, LoginUserInfo loginUserInfo2, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, String str3) {
        this.status = num;
        this.expiredTime = abstractC16597j;
        this.loginInfo = loginUserInfo;
        this.userInfo = loginUserInfo2;
        this.acctSectResp = acctSectResp;
        this.headImgUrl = str;
        this.url = str2;
        this.baseResponse = baseResponse;
        this.detail = str3;
    }

    public /* synthetic */ LoginCheckData(Integer num, AbstractC16597j abstractC16597j, LoginUserInfo loginUserInfo, LoginUserInfo loginUserInfo2, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : abstractC16597j, (i10 & 4) != 0 ? null : loginUserInfo, (i10 & 8) != 0 ? null : loginUserInfo2, (i10 & 16) != 0 ? null : acctSectResp, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : baseResponse, (i10 & 256) != 0 ? null : str3);
    }
}
