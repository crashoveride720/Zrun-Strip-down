package com.efs.sdk.net;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.p246a.C8471a;
import com.efs.sdk.net.p246a.p247a.C8472a;
import com.efs.sdk.net.p246a.p247a.C8474c;
import com.efs.sdk.net.p246a.p247a.C8476e;
import com.efs.sdk.net.p246a.p247a.C8478g;
import com.efs.sdk.net.p246a.p247a.C8479h;
import com.efs.sdk.net.p246a.p247a.InterfaceC8477f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.InflaterOutputStream;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p614rp.C18219e0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;

/* JADX INFO: loaded from: classes3.dex */
public class OkHttpInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8477f f41244a = C8478g.m44778c();

    /* JADX INFO: renamed from: com.efs.sdk.net.OkHttpInterceptor$a */
    public static class C8466a extends ResponseBody {

        /* JADX INFO: renamed from: a */
        private final ResponseBody f41245a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC18235l f41246b;

        public C8466a(ResponseBody responseBody, InputStream inputStream) {
            this.f41245a = responseBody;
            this.f41246b = C18219e0.m88561d(C18219e0.m88570m(inputStream));
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f41245a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f41245a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final InterfaceC18235l source() {
            return this.f41246b;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        String str;
        boolean z10;
        C8479h c8479h;
        C8479h c8479h2;
        boolean zEnableTracer;
        String strMo44777b;
        MediaType mediaTypeContentType;
        InputStream inputStreamByteStream;
        Request request = chain.request();
        try {
            Log.m44021d("NetTrace-Interceptor", "begin intercept");
            zEnableTracer = NetManager.getNetConfigManager() != null ? NetManager.getNetConfigManager().enableTracer() : false;
            if (zEnableTracer || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                if (request != null) {
                    Log.m44021d("NetTrace-Interceptor", "intercept request is " + request.toString());
                } else {
                    Log.m44021d("NetTrace-Interceptor", "intercept request is null~");
                }
                strMo44777b = this.f41244a.mo44777b();
                try {
                    Log.m44021d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(strMo44777b)));
                    C8471a.m44760a().m44762a(strMo44777b).f41288c = request.url().toString();
                    c8479h2 = new C8479h(this.f41244a, strMo44777b);
                    try {
                        this.f41244a.mo44775a(new C8467b(strMo44777b, request, c8479h2));
                    } catch (Throwable th2) {
                        boolean z11 = zEnableTracer;
                        c8479h = c8479h2;
                        th = th2;
                        str = strMo44777b;
                        z10 = z11;
                        th.printStackTrace();
                        c8479h2 = c8479h;
                        zEnableTracer = z10;
                        strMo44777b = str;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = strMo44777b;
                    z10 = zEnableTracer;
                    c8479h = null;
                }
            } else {
                Log.m44021d("NetTrace-Interceptor", "net enable is false~");
                c8479h2 = null;
                strMo44777b = null;
            }
        } catch (Throwable th4) {
            th = th4;
            str = null;
            z10 = false;
            c8479h = null;
        }
        Response responseProceed = chain.proceed(request);
        if (!zEnableTracer) {
            try {
                if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                    return responseProceed;
                }
            } catch (Throwable th5) {
                th5.printStackTrace();
                return responseProceed;
            }
        }
        if (c8479h2 != null && c8479h2.m44779a()) {
            c8479h2.m44780b();
            InterfaceC8477f interfaceC8477f = c8479h2.f41278a;
            c8479h2.f41279b.size();
            interfaceC8477f.mo44774a();
        }
        Connection connection = chain.connection();
        if (connection == null) {
            throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
        }
        this.f41244a.mo44776a(new C8468c(strMo44777b, request, responseProceed, connection));
        ResponseBody responseBodyBody = responseProceed.body();
        if (responseBodyBody != null) {
            mediaTypeContentType = responseBodyBody.contentType();
            inputStreamByteStream = responseBodyBody.byteStream();
        } else {
            mediaTypeContentType = null;
            inputStreamByteStream = null;
        }
        InterfaceC8477f interfaceC8477f2 = this.f41244a;
        String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : null;
        String strHeader = responseProceed.header("Content-Encoding");
        new C8474c(this.f41244a, strMo44777b);
        InputStream inputStreamMo44773a = interfaceC8477f2.mo44773a(strMo44777b, string, strHeader, inputStreamByteStream);
        return inputStreamMo44773a != null ? responseProceed.newBuilder().body(new C8466a(responseBodyBody, inputStreamMo44773a)).build() : responseProceed;
    }

    /* JADX INFO: renamed from: com.efs.sdk.net.OkHttpInterceptor$b */
    public static class C8467b implements InterfaceC8477f.b {

        /* JADX INFO: renamed from: a */
        private final String f41247a;

        /* JADX INFO: renamed from: b */
        private final Request f41248b;

        /* JADX INFO: renamed from: c */
        private C8479h f41249c;

        public C8467b(String str, Request request, C8479h c8479h) {
            this.f41247a = str;
            this.f41248b = request;
            this.f41249c = c8479h;
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: a */
        public final String mo44746a(int i10) {
            return this.f41248b.headers().name(i10);
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.b
        /* JADX INFO: renamed from: b */
        public final String mo44747b() {
            return this.f41248b.url().toString();
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.b
        /* JADX INFO: renamed from: c */
        public final String mo44749c() {
            return this.f41248b.method();
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.b
        /* JADX INFO: renamed from: d */
        public final byte[] mo44750d() throws IOException {
            OutputStream inflaterOutputStream;
            RequestBody requestBodyBody = this.f41248b.body();
            if (requestBodyBody == null) {
                return null;
            }
            C8479h c8479h = this.f41249c;
            String strHeader = this.f41248b.header("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (Constants.CP_GZIP.equals(strHeader)) {
                inflaterOutputStream = C8476e.m44770a(byteArrayOutputStream);
            } else {
                inflaterOutputStream = "deflate".equals(strHeader) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream;
            }
            C8472a c8472a = new C8472a(inflaterOutputStream);
            c8479h.f41280c = c8472a;
            c8479h.f41279b = byteArrayOutputStream;
            InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(C18219e0.m88566i(c8472a));
            try {
                requestBodyBody.writeTo(interfaceC18233kM88560c);
                interfaceC18233kM88560c.close();
                C8479h c8479h2 = this.f41249c;
                c8479h2.m44780b();
                return c8479h2.f41279b.toByteArray();
            } catch (Throwable th2) {
                interfaceC18233kM88560c.close();
                throw th2;
            }
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: e */
        public final int mo44751e() {
            return this.f41248b.headers().size();
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.c
        /* JADX INFO: renamed from: a */
        public final String mo44745a() {
            return this.f41247a;
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: b */
        public final String mo44748b(int i10) {
            return this.f41248b.headers().value(i10);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.net.OkHttpInterceptor$c */
    public static class C8468c implements InterfaceC8477f.d {

        /* JADX INFO: renamed from: a */
        private final String f41250a;

        /* JADX INFO: renamed from: b */
        private final Request f41251b;

        /* JADX INFO: renamed from: c */
        private final Response f41252c;

        /* JADX INFO: renamed from: d */
        private final Connection f41253d;

        public C8468c(String str, Request request, Response response, Connection connection) {
            this.f41250a = str;
            this.f41251b = request;
            this.f41252c = response;
            this.f41253d = connection;
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: a */
        public final String mo44746a(int i10) {
            return this.f41252c.headers().name(i10);
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: b */
        public final String mo44748b(int i10) {
            return this.f41252c.headers().value(i10);
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.a
        /* JADX INFO: renamed from: e */
        public final int mo44751e() {
            return this.f41252c.headers().size();
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.e
        /* JADX INFO: renamed from: a */
        public final String mo44752a() {
            return this.f41250a;
        }

        @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f.e
        /* JADX INFO: renamed from: b */
        public final int mo44753b() {
            return this.f41252c.code();
        }
    }
}
