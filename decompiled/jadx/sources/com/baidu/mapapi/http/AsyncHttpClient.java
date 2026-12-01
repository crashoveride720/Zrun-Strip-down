package com.baidu.mapapi.http;

import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncHttpClient {

    /* JADX INFO: renamed from: a */
    private int f18047a = 10000;

    /* JADX INFO: renamed from: b */
    private int f18048b = 10000;

    /* JADX INFO: renamed from: c */
    private ExecutorService f18049c = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: com.baidu.mapapi.http.AsyncHttpClient$a */
    public class C3769a extends AbstractRunnableC3770b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ HttpClient.ProtoResultCallback f18050a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f18051b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3769a(HttpClient.ProtoResultCallback protoResultCallback, String str) {
            super(null);
            this.f18050a = protoResultCallback;
            this.f18051b = str;
        }

        @Override // com.baidu.mapapi.http.AsyncHttpClient.AbstractRunnableC3770b
        /* JADX INFO: renamed from: a */
        public void mo16589a() throws Throwable {
            HttpClient httpClient = new HttpClient("GET", this.f18050a);
            httpClient.setMaxTimeOut(AsyncHttpClient.this.f18047a);
            httpClient.setReadTimeOut(AsyncHttpClient.this.f18048b);
            httpClient.request(this.f18051b);
        }
    }

    public void get(String str, HttpClient.ProtoResultCallback protoResultCallback) {
        if (str != null) {
            this.f18049c.submit(new C3769a(protoResultCallback, str));
        } else {
            C16412h0.m82600a("URI cannot be null");
        }
    }

    public boolean isAuthorized() {
        int iPermissionCheck = PermissionCheck.permissionCheck();
        return iPermissionCheck == 0 || iPermissionCheck == 602 || iPermissionCheck == 601;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.http.AsyncHttpClient$b */
    public static abstract class AbstractRunnableC3770b implements Runnable {
        private AbstractRunnableC3770b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo16589a();

        @Override // java.lang.Runnable
        public void run() {
            mo16589a();
        }

        public /* synthetic */ AbstractRunnableC3770b(C3769a c3769a) {
            this();
        }
    }
}
