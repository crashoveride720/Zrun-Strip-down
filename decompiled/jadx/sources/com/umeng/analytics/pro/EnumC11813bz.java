package com.umeng.analytics.pro;

import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bz */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC11813bz {
    UnKnownCode(5000),
    Timeout(5001),
    NetworkUnavailable(5002),
    SSLException(5003),
    IOException(5004),
    UnKnownHostException(5005),
    HttpError(5006),
    EmptyResponse(5007),
    ErrorResponse(5008),
    ErrorMakeRequestBody(5009);


    /* JADX INFO: renamed from: k */
    private final int f67204k;

    EnumC11813bz(int i10) {
        this.f67204k = i10;
    }

    /* JADX INFO: renamed from: b */
    private String m64812b() {
        return "错误码：" + this.f67204k + " 错误信息：";
    }

    /* JADX INFO: renamed from: a */
    public String m64813a() {
        if (this == UnKnownCode) {
            return m64812b() + "--未知错误--";
        }
        if (this == Timeout) {
            return m64812b() + "--连接超时--";
        }
        if (this == NetworkUnavailable) {
            return m64812b() + "--网络不可用--";
        }
        if (this == SSLException) {
            return m64812b() + "--SSL证书认证失败--";
        }
        if (this == IOException) {
            return m64812b() + "--IO异常--";
        }
        if (this == HttpError) {
            return m64812b() + "--服务端返回HTTP错误--";
        }
        if (this == EmptyResponse) {
            return m64812b() + "--服务端返回数据为空--";
        }
        if (this == ErrorResponse) {
            return m64812b() + "--服务端返回错误数据--";
        }
        if (this != ErrorMakeRequestBody) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        return m64812b() + "--请求报文构建错误--";
    }
}
