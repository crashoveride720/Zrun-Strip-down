package com.artillery.wechat.verification;

import android.util.Base64;
import com.artillery.wechat.model.SliderChallenge;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.AbstractC16597j;
import np.C16589f;
import np.C16590f0;
import np.C16601l;
import np.C16613x;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p490n6.C16412h0;
import p687vo.C19604b0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20792l;
import p765yn.C20796n;

/* JADX INFO: renamed from: com.artillery.wechat.verification.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2869a {

    /* JADX INFO: renamed from: b */
    public static final a f13551b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final AbstractC16581b f13552c = C16613x.m83265b(null, new InterfaceC16567l() { // from class: com.artillery.wechat.verification.k
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C2869a.m12570a((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f13553a;

    public /* synthetic */ C2869a(OkHttpClient okHttpClient, int i10, C15509j c15509j) {
        if ((i10 & 1) != 0) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            okHttpClient = builder.connectTimeout(15L, timeUnit).readTimeout(15L, timeUnit).build();
        }
        this(okHttpClient);
    }

    /* JADX INFO: renamed from: a */
    public final SliderChallenge m12571a(String str, String str2) throws InvalidKeySpecException {
        C16590f0 c16590f0M83239l = C16601l.m83239l(f13552c.m83168f(str));
        C16590f0 c16590f0M12573a = m12573a(c16590f0M83239l, "data");
        if (c16590f0M12573a != null) {
            c16590f0M83239l = c16590f0M12573a;
        }
        String strM12574b = m12574b(c16590f0M83239l, "url");
        if (C19614g0.m93923o0(strM12574b)) {
            C16412h0.m82600a("滑块参数中缺少 url");
            return null;
        }
        if (!C19606c0.m93828U(strM12574b, BNWebViewClient.URL_HTTP_PREFIX, false, 2, null) && !C19606c0.m93828U(strM12574b, BNWebViewClient.URL_HTTPS_PREFIX, false, 2, null)) {
            strM12574b = m12572a(strM12574b);
        }
        String str3 = strM12574b;
        if (!C19606c0.m93828U(str3, BNWebViewClient.URL_HTTP_PREFIX, false, 2, null) && !C19606c0.m93828U(str3, BNWebViewClient.URL_HTTPS_PREFIX, false, 2, null)) {
            C16412h0.m82600a("滑块地址格式无效");
            return null;
        }
        String strM12574b2 = m12574b(c16590f0M83239l, "_created_at");
        String strM12574b3 = m12574b(c16590f0M83239l, "callback_url");
        if (strM12574b3.length() == 0) {
            strM12574b3 = m12574b(c16590f0M83239l, "callbackUrl");
        }
        String str4 = strM12574b3;
        String strM12574b4 = m12574b(c16590f0M83239l, "ccd");
        String strM12574b5 = m12574b(c16590f0M83239l, C11791bd.f66931d);
        String strM12574b6 = m12574b(c16590f0M83239l, "uuid");
        Integer numM93802v = C19604b0.m93802v(m12574b(c16590f0M83239l, "version"));
        return new SliderChallenge(strM12574b2, str4, strM12574b4, strM12574b5, str3, strM12574b6, numM93802v != null ? numM93802v.intValue() : 1, str2);
    }

    /* JADX INFO: renamed from: b */
    public final HttpUrl m12575b(String str) {
        str.getClass();
        HttpUrl.Companion companion = HttpUrl.Companion;
        HttpUrl httpUrl = companion.get(str);
        if (!C19606c0.m93815H(httpUrl.host(), "api.asilu.com", true) || !C15526s.m79938b(C19614g0.m93922n1(httpUrl.encodedPath(), '/'), "/qrcode")) {
            return httpUrl;
        }
        String strQueryParameter = httpUrl.queryParameter(C11807bt.f67031aO);
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        String string = C19614g0.m93920m1(strQueryParameter).toString();
        if (string.length() > 0) {
            return companion.get(string);
        }
        C16412h0.m82600a("二维码地址中缺少滑块参数地址");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final SliderChallenge m12576c(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        String strString;
        str.getClass();
        String string = C19614g0.m93920m1(str).toString();
        if (string.length() <= 0) {
            C16412h0.m82600a("滑块校验地址为空");
            return null;
        }
        if (C19606c0.m93828U(string, "{", false, 2, null)) {
            strString = string;
        } else {
            Response responseExecute = this.f13553a.newCall(new Request.Builder().url(m12575b(string)).get().build()).execute();
            try {
                if (!responseExecute.isSuccessful()) {
                    throw new IllegalStateException(("滑块参数解析失败: HTTP " + responseExecute.code()).toString());
                }
                ResponseBody responseBodyBody = responseExecute.body();
                strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                if (C19614g0.m93923o0(strString)) {
                    throw new IllegalArgumentException("滑块参数接口返回空内容");
                }
                C15099c.m78093a(responseExecute, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(responseExecute, th2);
                    throw th3;
                }
            }
        }
        return m12571a(strString, string);
    }

    /* JADX INFO: renamed from: com.artillery.wechat.verification.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C2869a(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        this.f13553a = okHttpClient;
    }

    /* JADX INFO: renamed from: b */
    public final String m12574b(C16590f0 c16590f0, String str) {
        Object objM95611b;
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(str);
        String str2 = null;
        if (abstractC16597j != null) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C16601l.m83240m(abstractC16597j).mo83174e());
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            str2 = (String) (C20233o.m95616g(objM95611b) ? null : objM95611b);
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m12572a(String str) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIICIjANBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEAwl6mrqPX7hDhwngeWRPRf/W+rzEyTYeNynd55vD6sV2vYAHzeJYqT08uYsfRXZ4f1oPLxPqCmmP3OCupzDkl4HiTWMrL8HoRDNMaLQZOkQhX1sXrCohFZZYgPAzgMsCPGywg8qD+27T3v5rrDYVtPpUPI1AFr5JAEmqFkQ+fsGp+aWPNwer5O2MzckPcndFWlkLmNcsHH3HXJPRfCMF4/cS8iR/uFJZNTQzSUV09b/hDk2lJiQ7ayusELuW9m+syVY/66CbwceBH3hote3ar7JrB55m2D90hl1xEwOzVgfMaLtzj1C2koXE1JgNZHrfnB/9aVw1sZl+J74xJjqknCgkql3XNwqyVLu02KdGDczoQmGmNzt97xHbgqdWICoFr5AnI3dfPtsBX3vNmI1UoyMTCG7A3wUxTB4X38+tMPAwXL4tYAIvYJ8ofXZ726jTNdM5DJ52m30MjKonG5cxJ/NmlAf6GfUzr3Rjp9bnijK/c2MAKRNBxQjReh30jXowFw0yQ4bqFUdWx50u6JlvY2RVgn+KCaVcIMXXOVqs8WMtS2ikXfuGgSl73BVqC8ZzG+QnljNx8/c89fo1YZhCUheABAc7GG+zxLoQFTH2iUbbflJSxvJsxjKe9qFcaE7dOueqK3zlfaLFxj1+SnSeWv6aZyDFVbm6VKdnnR9s8pgkCAwEAAQ==", 0)));
        publicKeyGeneratePublic.getClass();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKeyGeneratePublic;
        byte[] bArrDecode = Base64.decode(str, 0);
        int iBitLength = (rSAPublicKey.getModulus().bitLength() + 7) / 8;
        ArrayList arrayList = new ArrayList(bArrDecode.length);
        int i10 = 0;
        while (i10 < bArrDecode.length) {
            int iMin = Math.min(i10 + iBitLength, bArrDecode.length);
            byte[] byteArray = new BigInteger(1, C20792l.m97624k(bArrDecode, i10, iMin)).modPow(rSAPublicKey.getPublicExponent(), rSAPublicKey.getModulus()).toByteArray();
            if (byteArray.length > 1 && C20796n.m97665G(byteArray) == 0) {
                byteArray = C20792l.m97624k(byteArray, 1, byteArray.length);
            }
            byteArray.getClass();
            for (byte b10 : byteArray) {
                arrayList.add(Byte.valueOf(b10));
            }
            i10 = iMin;
        }
        byte[] bArrM97560z0 = C20771a0.m97560z0(arrayList);
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArrM97560z0, charset);
    }

    /* JADX INFO: renamed from: a */
    public final C16590f0 m12573a(C16590f0 c16590f0, String str) {
        Object objM95611b;
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(str);
        if (abstractC16597j == null) {
            return null;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C16601l.m83239l(abstractC16597j));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        return (C16590f0) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12570a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }
}
