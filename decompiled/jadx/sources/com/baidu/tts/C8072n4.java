package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.database.FsFileInfoTable;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: renamed from: com.baidu.tts.n4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8072n4 implements InterfaceC8066m4 {

    /* JADX INFO: renamed from: d */
    public static volatile OkHttpClient f39041d;

    /* JADX INFO: renamed from: b */
    public C8060l4 f39043b;

    /* JADX INFO: renamed from: a */
    public WebSocket f39042a = null;

    /* JADX INFO: renamed from: c */
    public String f39044c = null;

    public C8072n4(C8060l4 c8060l4) {
        this.f39043b = c8060l4;
        if (f39041d == null) {
            synchronized (C8072n4.class) {
                ConnectionPool connectionPool = new ConnectionPool(3, 70L, TimeUnit.SECONDS);
                Dispatcher dispatcher = new Dispatcher();
                this.f39043b.getClass();
                this.f39043b.getClass();
                this.f39043b.getClass();
                LoggerProxy.m42870d("OkWsClient", "netconfig: keepalive 70s, connect timeout 6000ms,read time2000ms, write time 2000ping interval 10000");
                OkHttpClient.Builder builderDispatcher = new OkHttpClient.Builder().connectionPool(connectionPool).dispatcher(dispatcher);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                OkHttpClient.Builder builderConnectTimeout = builderDispatcher.connectTimeout(6000L, timeUnit);
                this.f39043b.getClass();
                long j10 = 2000;
                OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(j10, timeUnit);
                this.f39043b.getClass();
                OkHttpClient.Builder builderHostnameVerifier = timeout.writeTimeout(j10, timeUnit).retryOnConnectionFailure(false).hostnameVerifier(FsFileInfoTable.m42889a());
                this.f39043b.getClass();
                f39041d = builderHostnameVerifier.pingInterval(10000, timeUnit).build();
                LoggerProxy.m42870d("OkWsClient", "build OkHttpClient.");
            }
        }
    }
}
