package com.baidu.location.p070b;

import android.text.TextUtils;
import com.baidu.location.p075e.C3746h;
import com.baidu.platform.comapi.UIMsg;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Authenticator;
import okhttp3.Credentials;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: renamed from: com.baidu.location.b.r */
/* JADX INFO: loaded from: classes2.dex */
public class C3665r {

    /* JADX INFO: renamed from: c */
    private static final Lock f17300c = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    private OkHttpClient f17301a;

    /* JADX INFO: renamed from: b */
    private String f17302b = null;

    /* JADX INFO: renamed from: com.baidu.location.b.r$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo16030a(int i10, String str);

        /* JADX INFO: renamed from: a */
        void mo16031a(int i10, String str, byte[] bArr);
    }

    /* JADX INFO: renamed from: com.baidu.location.b.r$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C3665r f17306a = new C3665r();
    }

    public C3665r() {
        m16026b();
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m16026b() {
        try {
            if (this.f17301a == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                try {
                    String str = C3746h.f17846aZ;
                    int i10 = C3746h.f17874ba;
                    if (!TextUtils.isEmpty(str) && i10 != -1) {
                        builder.proxy(new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str, i10)));
                        final String str2 = C3746h.f17875bb;
                        final String str3 = C3746h.f17876bc;
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            builder.authenticator(new Authenticator() { // from class: com.baidu.location.b.r.1
                                @Override // okhttp3.Authenticator
                                public Request authenticate(Route route, Response response) {
                                    return response.request().newBuilder().header("Proxy-Authorization", Credentials.basic(str2, str3)).build();
                                }
                            });
                        }
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    this.f17301a = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit).dns(C3659l.m15931a().m15938c()).build();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    private Request.Builder m16027c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = C3746h.f17869aw;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    /* JADX INFO: renamed from: a */
    public void m16029a(Map<String, Object> map, String str, a aVar) {
        StringBuilder sb2;
        try {
            RequestBody requestBodyM16025a = m16025a(map);
            Request.Builder builderM16027c = m16027c();
            String str2 = this.f17302b;
            if (str2 != null) {
                builderM16027c.addHeader("alwd", str2);
            }
            Response responseExecute = this.f17301a.newCall(builderM16027c.url(str).post(requestBodyM16025a).build()).execute();
            if (!responseExecute.isSuccessful()) {
                aVar.mo16030a(responseExecute.code(), responseExecute.message());
            } else if (responseExecute.body() != null) {
                aVar.mo16031a(200, responseExecute.body().string(), new byte[1]);
            } else {
                aVar.mo16030a(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, responseExecute.message());
            }
        } catch (IOException e10) {
            e = e10;
            e.printStackTrace();
            if (aVar != null) {
                sb2 = new StringBuilder("e=");
                sb2.append(e.getMessage());
                aVar.mo16030a(-100, sb2.toString());
            }
        } catch (Exception e11) {
            e = e11;
            if (aVar != null) {
                sb2 = new StringBuilder("e=");
                sb2.append(e.getMessage());
                aVar.mo16030a(-100, sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private RequestBody m16025a(Map<String, Object> map) {
        f17300c.lock();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
            sb2.append("&");
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        String string = sb2.toString();
        f17300c.unlock();
        return RequestBody.create(mediaType, string);
    }

    /* JADX INFO: renamed from: a */
    public void m16028a(String str) {
        this.f17302b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C3665r m16024a() {
        return b.f17306a;
    }
}
