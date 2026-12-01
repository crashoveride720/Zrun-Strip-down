package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class CheckQRData {
    public static final Companion Companion = new Companion(null);
    private final AcctSectResp acctSectResp;
    private final BaseResponse baseResponse;
    private final String headImgUrl;
    private final String nickName;
    private final Integer status;

    public /* synthetic */ CheckQRData(int i10, Integer num, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i10 & 2) == 0) {
            this.acctSectResp = null;
        } else {
            this.acctSectResp = acctSectResp;
        }
        if ((i10 & 4) == 0) {
            this.headImgUrl = null;
        } else {
            this.headImgUrl = str;
        }
        if ((i10 & 8) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str2;
        }
        if ((i10 & 16) == 0) {
            this.baseResponse = null;
        } else {
            this.baseResponse = baseResponse;
        }
    }

    public static /* synthetic */ CheckQRData copy$default(CheckQRData checkQRData, Integer num, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = checkQRData.status;
        }
        if ((i10 & 2) != 0) {
            acctSectResp = checkQRData.acctSectResp;
        }
        if ((i10 & 4) != 0) {
            str = checkQRData.headImgUrl;
        }
        if ((i10 & 8) != 0) {
            str2 = checkQRData.nickName;
        }
        if ((i10 & 16) != 0) {
            baseResponse = checkQRData.baseResponse;
        }
        BaseResponse baseResponse2 = baseResponse;
        String str3 = str;
        return checkQRData.copy(num, acctSectResp, str3, str2, baseResponse2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CheckQRData checkQRData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || checkQRData.status != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, checkQRData.status);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || checkQRData.acctSectResp != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, AcctSectResp$$serializer.INSTANCE, checkQRData.acctSectResp);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || checkQRData.headImgUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, checkQRData.headImgUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || checkQRData.nickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, checkQRData.nickName);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && checkQRData.baseResponse == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, BaseResponse$$serializer.INSTANCE, checkQRData.baseResponse);
    }

    public final Integer component1() {
        return this.status;
    }

    public final AcctSectResp component2() {
        return this.acctSectResp;
    }

    public final String component3() {
        return this.headImgUrl;
    }

    public final String component4() {
        return this.nickName;
    }

    public final BaseResponse component5() {
        return this.baseResponse;
    }

    public final CheckQRData copy(Integer num, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse) {
        return new CheckQRData(num, acctSectResp, str, str2, baseResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckQRData)) {
            return false;
        }
        CheckQRData checkQRData = (CheckQRData) obj;
        return C15526s.m79938b(this.status, checkQRData.status) && C15526s.m79938b(this.acctSectResp, checkQRData.acctSectResp) && C15526s.m79938b(this.headImgUrl, checkQRData.headImgUrl) && C15526s.m79938b(this.nickName, checkQRData.nickName) && C15526s.m79938b(this.baseResponse, checkQRData.baseResponse);
    }

    public final AcctSectResp getAcctSectResp() {
        return this.acctSectResp;
    }

    public final BaseResponse getBaseResponse() {
        return this.baseResponse;
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AcctSectResp acctSectResp = this.acctSectResp;
        int iHashCode2 = (iHashCode + (acctSectResp == null ? 0 : acctSectResp.hashCode())) * 31;
        String str = this.headImgUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nickName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BaseResponse baseResponse = this.baseResponse;
        return iHashCode4 + (baseResponse != null ? baseResponse.hashCode() : 0);
    }

    public String toString() {
        return "CheckQRData(status=" + this.status + ", acctSectResp=" + this.acctSectResp + ", headImgUrl=" + this.headImgUrl + ", nickName=" + this.nickName + ", baseResponse=" + this.baseResponse + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CheckQRData> serializer() {
            return CheckQRData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CheckQRData() {
        this((Integer) null, (AcctSectResp) null, (String) null, (String) null, (BaseResponse) null, 31, (C15509j) null);
    }

    public CheckQRData(Integer num, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse) {
        this.status = num;
        this.acctSectResp = acctSectResp;
        this.headImgUrl = str;
        this.nickName = str2;
        this.baseResponse = baseResponse;
    }

    public /* synthetic */ CheckQRData(Integer num, AcctSectResp acctSectResp, String str, String str2, BaseResponse baseResponse, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : acctSectResp, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : baseResponse);
    }
}
