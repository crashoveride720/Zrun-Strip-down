package com.baidu.mapauto.auth.base;

import android.text.TextUtils;
import com.baidu.datahub.HttpClient;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.AbstractC3933b;
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.mapauto.auth.net.C3940b;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLicenseAuthDataStandardProcess<T extends AbstractC3933b, Z> {

    /* JADX INFO: renamed from: a */
    public final int f19933a;

    public static class ProcessException extends Exception {
        private final int mCode;

        public ProcessException(int i10, String str) {
            super(str);
            this.mCode = i10;
        }

        public int getCode() {
            return this.mCode;
        }
    }

    public BaseLicenseAuthDataStandardProcess(int i10) {
        this.f19933a = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo17287a(String str);

    /* JADX INFO: renamed from: a */
    public abstract ArrayList mo17288a(int i10, AuthCore.AuthParam authParam, AbstractC3933b abstractC3933b);

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> m17289a(AuthCore.AuthParam authParam) throws ProcessException {
        C3940b c3940bMo17294c;
        int i10;
        Integer num;
        LogUtil logUtil;
        String str;
        boolean z10 = true;
        if ((this.f19933a & 1) == 1) {
            LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "开始请求 license  服务 ==>");
            KeyPair keyPairGenerateKeyPair = RSAUtil.generateKeyPair();
            if (keyPairGenerateKeyPair == null) {
                logUtil = LogUtil.getInstance();
                str = "生成公私钥错误";
            } else {
                String publicKeyCS1Pem = RSAUtil.getPublicKeyCS1Pem(keyPairGenerateKeyPair.getPublic());
                if (publicKeyCS1Pem == null) {
                    logUtil = LogUtil.getInstance();
                    str = "生成公钥为空";
                } else {
                    authParam.put("public_key", publicKeyCS1Pem);
                    try {
                        authParam.put("private_key", RSAUtil.getPrivateKeyStr(keyPairGenerateKeyPair.getPrivate()));
                        int i11 = 1;
                        while (true) {
                            try {
                                c3940bMo17294c = mo17294c(authParam);
                            } catch (Exception e10) {
                                LogUtil.getInstance().mo17296e("BaseLicenseAuthDataStandardProcess", e10.toString());
                                C3940b c3940b = new C3940b();
                                c3940b.f19948d = e10;
                                c3940bMo17294c = c3940b;
                            }
                            if (i11 >= 3) {
                                break;
                            }
                            if (!((c3940bMo17294c != null && c3940bMo17294c.f19948d == null && (num = c3940bMo17294c.f19945a) != null && num.intValue() == 200) ? TextUtils.isEmpty(c3940bMo17294c.f19947c) : true)) {
                                break;
                            }
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e11) {
                                LogUtil.getInstance().mo17296e("BaseLicenseAuthDataStandardProcess", e11.toString());
                            }
                            i11++;
                        }
                    } catch (Exception e12) {
                        LogUtil.getInstance().mo17296e("BaseLicenseAuthDataStandardProcess", e12.toString());
                        c3940bMo17294c = null;
                    }
                }
                LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "<== license 服务返回结果:" + c3940bMo17294c);
                i10 = 0;
            }
            logUtil.mo17297i("BaseLicenseAuthDataStandardProcess", str);
            c3940bMo17294c = null;
            LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "<== license 服务返回结果:" + c3940bMo17294c);
            i10 = 0;
        } else {
            c3940bMo17294c = null;
            i10 = -1;
        }
        String strMo17292b = c3940bMo17294c == null ? "" : c3940bMo17294c.f19947c;
        if (TextUtils.isEmpty(strMo17292b) && (this.f19933a & 2) == 2) {
            LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "尝试从本地缓存获取 ==>");
            strMo17292b = mo17292b(authParam);
            LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "<== 本地缓存服务返回结果:" + strMo17292b);
            i10 = 1;
        }
        if (i10 == -1) {
            return new HashMap(0);
        }
        if (TextUtils.isEmpty(strMo17292b)) {
            if (c3940bMo17294c == null) {
                throw new ProcessException(-1001, "获取数据异常");
            }
            Exception exc = c3940bMo17294c.f19948d;
            if (exc instanceof SocketTimeoutException) {
                throw new ProcessException(-1004, "网络超时");
            }
            if ((exc instanceof HttpRetryException) || (exc instanceof MalformedURLException) || (exc instanceof ProtocolException) || (exc instanceof URISyntaxException) || (exc instanceof SocketException)) {
                throw new ProcessException(-1003, "网络链接异常");
            }
            if ((exc instanceof UnknownHostException) || (exc instanceof UnknownServiceException)) {
                throw new ProcessException(ErrorCode.CODE_SERVER_ERROR, HttpClient.HTTP_SERVER_ERROE);
            }
            throw new ProcessException(-1000, "网络未知异常");
        }
        AbstractC3933b abstractC3933bMo17287a = mo17287a(strMo17292b);
        JSONObject jSONObject = abstractC3933bMo17287a.f19938b;
        if (jSONObject == null) {
            throw new ProcessException(-1001, m17286a(c3940bMo17294c, "license 数据解析错误"));
        }
        if (!(jSONObject != null && jSONObject.optInt("status", -1) == 0)) {
            JSONObject jSONObject2 = abstractC3933bMo17287a.f19938b;
            int iOptInt = jSONObject2 != null ? jSONObject2.optInt("status", -1) : -1;
            JSONObject jSONObject3 = abstractC3933bMo17287a.f19938b;
            String strOptString = jSONObject3 != null ? jSONObject3.optString("message") : null;
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = "license 数据服务错误";
            }
            throw new ProcessException(iOptInt, m17286a(c3940bMo17294c, strOptString));
        }
        LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "开始校验 license 数据");
        ArrayList<AbstractC3932a> arrayListMo17288a = mo17288a(i10, authParam, abstractC3933bMo17287a);
        if (arrayListMo17288a != null && !arrayListMo17288a.isEmpty()) {
            for (AbstractC3932a abstractC3932a : arrayListMo17288a) {
                int i12 = abstractC3932a.f19934a;
                AuthCore.AuthParam authParam2 = abstractC3932a.f19935b;
                T t10 = abstractC3932a.f19936c;
                if (!(((i12 != 0 && i12 != 1) || authParam2 == null || t10 == 0) ? false : abstractC3932a.mo17295a(i12, authParam2, t10))) {
                    z10 = false;
                    break;
                }
            }
        }
        if (!z10) {
            throw new ProcessException(ErrorCode.CODE_CHECK_SIGN_ERROR, m17286a(c3940bMo17294c, "license 校验失败"));
        }
        LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "校验 license 数据完成");
        if (i10 == 0) {
            LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "更新本地 license 缓存");
            mo17291a(authParam, abstractC3933bMo17287a);
        }
        LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "数据通过接入点开始");
        mo17290a(abstractC3933bMo17287a);
        LogUtil.getInstance().mo17297i("BaseLicenseAuthDataStandardProcess", "数据通过接入点结束");
        return mo17293b(abstractC3933bMo17287a);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo17291a(AuthCore.AuthParam authParam, T t10);

    /* JADX INFO: renamed from: b */
    public abstract String mo17292b(AuthCore.AuthParam authParam);

    /* JADX INFO: renamed from: b */
    public abstract HashMap mo17293b(AbstractC3933b abstractC3933b);

    /* JADX INFO: renamed from: c */
    public abstract C3940b mo17294c(AuthCore.AuthParam authParam) throws Exception;

    /* JADX INFO: renamed from: a */
    public void mo17290a(AbstractC3933b abstractC3933b) throws ProcessException {
    }

    /* JADX INFO: renamed from: a */
    public static String m17286a(C3940b c3940b, String str) {
        Integer num;
        if (c3940b == null || (num = c3940b.f19945a) == null || num.intValue() == 200) {
            return str;
        }
        return "(" + num + ")" + str;
    }
}
