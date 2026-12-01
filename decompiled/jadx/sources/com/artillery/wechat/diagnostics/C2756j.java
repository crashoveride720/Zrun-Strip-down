package com.artillery.wechat.diagnostics;

import com.artillery.wechat.base.Urls;
import com.artillery.wechat.diagnostics.C2756j;
import com.baidu.platform.comapi.UIMsg;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p687vo.C19605c;
import to.C18910f;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2756j {

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f13099a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l f13100b;

    public /* synthetic */ C2756j(OkHttpClient okHttpClient, InterfaceC16567l interfaceC16567l, int i10, C15509j c15509j) {
        if ((i10 & 1) != 0) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            okHttpClient = builder.connectTimeout(3L, timeUnit).readTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).callTimeout(8L, timeUnit).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).build();
        }
        this(okHttpClient, (i10 & 2) != 0 ? new InterfaceC16567l() { // from class: g8.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2756j.m11921a(((Boolean) obj).booleanValue());
            }
        } : interfaceC16567l);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0139 A[Catch: all -> 0x008d, TryCatch #2 {all -> 0x008d, blocks: (B:7:0x0056, B:9:0x005f, B:12:0x0069, B:14:0x0071, B:16:0x0079, B:19:0x0083, B:21:0x0089, B:24:0x0090, B:26:0x0096, B:30:0x00a2, B:33:0x00a9, B:35:0x00c2, B:37:0x00c8, B:39:0x00ce, B:41:0x00d9, B:43:0x00df, B:48:0x00f0, B:50:0x00f6, B:60:0x010c, B:62:0x0117, B:74:0x0136, B:72:0x0130, B:68:0x0127, B:75:0x0139, B:57:0x0105, B:76:0x013c, B:53:0x00fc, B:81:0x0142, B:82:0x0145, B:83:0x0146, B:84:0x0149, B:85:0x014c, B:79:0x0140, B:29:0x009e), top: B:96:0x0056, inners: #0, #3 }] */
    /* JADX INFO: renamed from: a */
    public final EnumC2747a m11922a(C2757k c2757k) throws IllegalAccessException, IOException, InvocationTargetException {
        EnumC2747a enumC2747a;
        InputStream inputStreamByteStream;
        AbstractC16596i0 abstractC16596i0M83240m;
        AbstractC16596i0 abstractC16596i0M83240m2;
        c2757k.getClass();
        String strM11930f = c2757k.m11930f();
        Charset charset = C19605c.f98122b;
        byte[] bytes = strM11930f.getBytes(charset);
        bytes.getClass();
        if (bytes.length > 32768) {
            return EnumC2747a.REJECTED;
        }
        Response responseExecute = this.f13099a.newCall(new Request.Builder().url((String) this.f13100b.invoke(Boolean.valueOf(c2757k.m11927c()))).post(RequestBody.Companion.create(c2757k.m11930f(), MediaType.Companion.get("application/json; charset=utf-8"))).build()).execute();
        try {
            if (responseExecute.code() == 401 || responseExecute.code() == 403) {
                enumC2747a = EnumC2747a.AUTH_REQUIRED;
            } else if (responseExecute.code() == 408 || responseExecute.code() == 429 || responseExecute.code() >= 500) {
                enumC2747a = EnumC2747a.RETRY;
            } else if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody == null || (inputStreamByteStream = responseBodyBody.byteStream()) == null) {
                    enumC2747a = EnumC2747a.RETRY;
                } else {
                    try {
                        byte[] bArrM11897a = AbstractC2751e.m11897a(inputStreamByteStream, 8192);
                        C15099c.m78093a(inputStreamByteStream, null);
                        if (bArrM11897a == null) {
                            enumC2747a = EnumC2747a.RETRY;
                        } else {
                            C16590f0 c16590f0M83239l = C16601l.m83239l(AbstractC16581b.f86297d.m83168f(new String(bArrM11897a, charset)));
                            AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0M83239l.get("code");
                            Integer numM83238k = (abstractC16597j == null || (abstractC16596i0M83240m2 = C16601l.m83240m(abstractC16597j)) == null) ? null : C16601l.m83238k(abstractC16596i0M83240m2);
                            AbstractC16597j abstractC16597j2 = (AbstractC16597j) c16590f0M83239l.get("success");
                            boolean z10 = false;
                            if (((abstractC16597j2 == null || (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j2)) == null) ? false : C15526s.m79938b(C16601l.m83233f(abstractC16596i0M83240m), Boolean.TRUE)) && numM83238k != null && numM83238k.intValue() == 0) {
                                enumC2747a = EnumC2747a.SUCCESS;
                            } else if (numM83238k != null && numM83238k.intValue() == 401) {
                                enumC2747a = EnumC2747a.AUTH_REQUIRED;
                            } else if (numM83238k != null && numM83238k.intValue() == 403) {
                                enumC2747a = EnumC2747a.AUTH_REQUIRED;
                            } else {
                                C18910f c18910f = new C18910f(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 499);
                                if (numM83238k != null && c18910f.m91885o(numM83238k.intValue())) {
                                    z10 = true;
                                }
                                if (!z10 || (numM83238k != null && numM83238k.intValue() == 408)) {
                                    enumC2747a = EnumC2747a.RETRY;
                                } else if (numM83238k != null && numM83238k.intValue() == 429) {
                                    enumC2747a = EnumC2747a.RETRY;
                                } else {
                                    enumC2747a = EnumC2747a.REJECTED;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(inputStreamByteStream, th2);
                            throw th3;
                        }
                    }
                }
            } else {
                enumC2747a = EnumC2747a.REJECTED;
            }
            C15099c.m78093a(responseExecute, null);
            return enumC2747a;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C15099c.m78093a(responseExecute, th4);
                throw th5;
            }
        }
    }

    public C2756j(OkHttpClient okHttpClient, InterfaceC16567l interfaceC16567l) {
        okHttpClient.getClass();
        interfaceC16567l.getClass();
        this.f13099a = okHttpClient;
        this.f13100b = interfaceC16567l;
    }

    /* JADX INFO: renamed from: a */
    public static final String m11921a(boolean z10) {
        return (z10 ? Urls.MLC_DEBUG_HTTPS_URL : Urls.MLC_RELEASE_HTTPS_URL).concat("/service/botwatch/api/logReport");
    }
}
