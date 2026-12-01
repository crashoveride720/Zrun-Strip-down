package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p687vo.C19604b0;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class LoginCheckResult {
    public static final Companion Companion = new Companion(null);
    private final Integer code;
    private final LoginCheckData data;
    private final String msg;
    private final Integer ret;
    private final String url;

    public /* synthetic */ LoginCheckResult(int i10, Integer num, Integer num2, String str, String str2, LoginCheckData loginCheckData, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.code = null;
        } else {
            this.code = num;
        }
        if ((i10 & 2) == 0) {
            this.ret = null;
        } else {
            this.ret = num2;
        }
        if ((i10 & 4) == 0) {
            this.msg = null;
        } else {
            this.msg = str;
        }
        if ((i10 & 8) == 0) {
            this.url = null;
        } else {
            this.url = str2;
        }
        if ((i10 & 16) == 0) {
            this.data = null;
        } else {
            this.data = loginCheckData;
        }
    }

    public static /* synthetic */ LoginCheckResult copy$default(LoginCheckResult loginCheckResult, Integer num, Integer num2, String str, String str2, LoginCheckData loginCheckData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = loginCheckResult.code;
        }
        if ((i10 & 2) != 0) {
            num2 = loginCheckResult.ret;
        }
        if ((i10 & 4) != 0) {
            str = loginCheckResult.msg;
        }
        if ((i10 & 8) != 0) {
            str2 = loginCheckResult.url;
        }
        if ((i10 & 16) != 0) {
            loginCheckData = loginCheckResult.data;
        }
        LoginCheckData loginCheckData2 = loginCheckData;
        String str3 = str;
        return loginCheckResult.copy(num, num2, str3, str2, loginCheckData2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckResult loginCheckResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || loginCheckResult.code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, loginCheckResult.code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || loginCheckResult.ret != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16354w0.f85579a, loginCheckResult.ret);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || loginCheckResult.msg != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, loginCheckResult.msg);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || loginCheckResult.url != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, loginCheckResult.url);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && loginCheckResult.data == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, LoginCheckData$$serializer.INSTANCE, loginCheckResult.data);
    }

    public final Integer component1() {
        return this.code;
    }

    public final Integer component2() {
        return this.ret;
    }

    public final String component3() {
        return this.msg;
    }

    public final String component4() {
        return this.url;
    }

    public final LoginCheckData component5() {
        return this.data;
    }

    public final LoginCheckResult copy(Integer num, Integer num2, String str, String str2, LoginCheckData loginCheckData) {
        return new LoginCheckResult(num, num2, str, str2, loginCheckData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginCheckResult)) {
            return false;
        }
        LoginCheckResult loginCheckResult = (LoginCheckResult) obj;
        return C15526s.m79938b(this.code, loginCheckResult.code) && C15526s.m79938b(this.ret, loginCheckResult.ret) && C15526s.m79938b(this.msg, loginCheckResult.msg) && C15526s.m79938b(this.url, loginCheckResult.url) && C15526s.m79938b(this.data, loginCheckResult.data);
    }

    public final Long expiredTimeSeconds() {
        String strMo83174e;
        Long lM93804x;
        LoginCheckData loginCheckData = this.data;
        AbstractC16597j expiredTime = loginCheckData != null ? loginCheckData.getExpiredTime() : null;
        AbstractC16596i0 abstractC16596i0 = expiredTime instanceof AbstractC16596i0 ? (AbstractC16596i0) expiredTime : null;
        if (abstractC16596i0 == null || (strMo83174e = abstractC16596i0.mo83174e()) == null || (lM93804x = C19604b0.m93804x(strMo83174e)) == null || lM93804x.longValue() <= 0) {
            return null;
        }
        return lM93804x;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final LoginCheckData getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Integer getRet() {
        return this.ret;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean hasLoginInfo() {
        LoginUserInfo userInfo;
        LoginUserInfo loginInfo;
        if (queryUserName().length() > 0) {
            return true;
        }
        LoginCheckData loginCheckData = this.data;
        String nickName = (loginCheckData == null || (loginInfo = loginCheckData.getLoginInfo()) == null) ? null : loginInfo.getNickName();
        if (nickName != null && nickName.length() != 0) {
            return true;
        }
        LoginCheckData loginCheckData2 = this.data;
        String nickName2 = (loginCheckData2 == null || (userInfo = loginCheckData2.getUserInfo()) == null) ? null : userInfo.getNickName();
        if (nickName2 != null && nickName2.length() != 0) {
            return true;
        }
        LoginCheckData loginCheckData3 = this.data;
        return (loginCheckData3 != null ? loginCheckData3.getAcctSectResp() : null) != null;
    }

    public int hashCode() {
        Integer num = this.code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ret;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.msg;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LoginCheckData loginCheckData = this.data;
        return iHashCode4 + (loginCheckData != null ? loginCheckData.hashCode() : 0);
    }

    public final boolean isApiOk() {
        Integer numResultCode = resultCode();
        return numResultCode != null && numResultCode.intValue() == 200;
    }

    public final boolean isCanceled() {
        Integer numResolvedStatus;
        LoginCheckData loginCheckData = this.data;
        return (loginCheckData == null || (numResolvedStatus = ResultKt.resolvedStatus(loginCheckData)) == null || numResolvedStatus.intValue() != 4) ? false : true;
    }

    public final boolean isScanning() {
        LoginCheckData loginCheckData;
        Integer numResolvedStatus;
        Integer numResolvedStatus2;
        LoginCheckData loginCheckData2 = this.data;
        return ((loginCheckData2 == null || (numResolvedStatus2 = ResultKt.resolvedStatus(loginCheckData2)) == null || numResolvedStatus2.intValue() != 1) && ((loginCheckData = this.data) == null || (numResolvedStatus = ResultKt.resolvedStatus(loginCheckData)) == null || numResolvedStatus.intValue() != 3)) ? false : true;
    }

    public final String queryUserName() {
        AcctSectResp acctSectResp;
        LoginUserInfo userInfo;
        LoginUserInfo loginInfo;
        LoginCheckData loginCheckData = this.data;
        String userName = null;
        String userName2 = (loginCheckData == null || (loginInfo = loginCheckData.getLoginInfo()) == null) ? null : loginInfo.getUserName();
        if (userName2 == null) {
            userName2 = "";
        }
        if (userName2.length() == 0) {
            LoginCheckData loginCheckData2 = this.data;
            userName2 = (loginCheckData2 == null || (userInfo = loginCheckData2.getUserInfo()) == null) ? null : userInfo.getUserName();
            if (userName2 == null) {
                userName2 = "";
            }
        }
        if (userName2.length() != 0) {
            return userName2;
        }
        LoginCheckData loginCheckData3 = this.data;
        if (loginCheckData3 != null && (acctSectResp = loginCheckData3.getAcctSectResp()) != null) {
            userName = acctSectResp.getUserName();
        }
        return userName == null ? "" : userName;
    }

    public final boolean requiresSliderVerification(boolean z10) {
        if (z10) {
            return false;
        }
        if (!C19614g0.m93923o0(sliderUrl())) {
            return true;
        }
        Integer numResultCode = resultCode();
        if (numResultCode != null && numResultCode.intValue() == 1106) {
            return true;
        }
        Integer numResultCode2 = resultCode();
        return numResultCode2 != null && numResultCode2.intValue() == 1108;
    }

    public final Integer resultCode() {
        Integer num = this.ret;
        return num == null ? this.code : num;
    }

    public final boolean shouldAcceptLoginResponse() {
        Integer numResolvedStatus;
        if (isApiOk()) {
            return true;
        }
        LoginCheckData loginCheckData = this.data;
        return loginCheckData != null && (numResolvedStatus = ResultKt.resolvedStatus(loginCheckData)) != null && numResolvedStatus.intValue() == 2 && queryUserName().length() > 0;
    }

    public final String sliderUrl() {
        LoginCheckData loginCheckData = this.data;
        String url = loginCheckData != null ? loginCheckData.getUrl() : null;
        if (url == null) {
            url = "";
        }
        return (url.length() == 0 && (url = this.url) == null) ? "" : url;
    }

    public String toString() {
        return "LoginCheckResult(code=" + this.code + ", ret=" + this.ret + ", msg=" + this.msg + ", url=" + this.url + ", data=" + this.data + ")";
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[PHI: r3
      0x0040: PHI (r3v8 java.lang.String) = (r3v3 java.lang.String), (r3v10 java.lang.String) binds: [B:33:0x0052, B:24:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    public final UserWxInfo toUserWxInfo() {
        String headImgUrl;
        LoginUserInfo userInfo;
        String nickName;
        AcctSectResp acctSectResp;
        LoginUserInfo userInfo2;
        LoginUserInfo loginInfo;
        LoginUserInfo loginInfo2;
        LoginCheckData loginCheckData = this.data;
        String nickName2 = null;
        if (loginCheckData == null || (loginInfo2 = loginCheckData.getLoginInfo()) == null || (headImgUrl = loginInfo2.getHeadImgUrl()) == null) {
            LoginCheckData loginCheckData2 = this.data;
            headImgUrl = (loginCheckData2 == null || (userInfo = loginCheckData2.getUserInfo()) == null) ? null : userInfo.getHeadImgUrl();
            if (headImgUrl == null) {
                LoginCheckData loginCheckData3 = this.data;
                headImgUrl = loginCheckData3 != null ? loginCheckData3.getHeadImgUrl() : null;
            }
        }
        LoginCheckData loginCheckData4 = this.data;
        if (loginCheckData4 == null || (loginInfo = loginCheckData4.getLoginInfo()) == null || (nickName = loginInfo.getNickName()) == null) {
            LoginCheckData loginCheckData5 = this.data;
            nickName = (loginCheckData5 == null || (userInfo2 = loginCheckData5.getUserInfo()) == null) ? null : userInfo2.getNickName();
            if (nickName == null) {
                LoginCheckData loginCheckData6 = this.data;
                if (loginCheckData6 != null && (acctSectResp = loginCheckData6.getAcctSectResp()) != null) {
                    nickName2 = acctSectResp.getNickName();
                }
            } else {
                nickName2 = nickName;
            }
        } else {
            nickName2 = nickName;
        }
        return new UserWxInfo(headImgUrl, nickName2);
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckResult> serializer() {
            return LoginCheckResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LoginCheckResult() {
        this((Integer) null, (Integer) null, (String) null, (String) null, (LoginCheckData) null, 31, (C15509j) null);
    }

    public LoginCheckResult(Integer num, Integer num2, String str, String str2, LoginCheckData loginCheckData) {
        this.code = num;
        this.ret = num2;
        this.msg = str;
        this.url = str2;
        this.data = loginCheckData;
    }

    public /* synthetic */ LoginCheckResult(Integer num, Integer num2, String str, String str2, LoginCheckData loginCheckData, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : loginCheckData);
    }
}
