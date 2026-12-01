package retrofit2;

import com.baidu.p057b.C3582i;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p614rp.AbstractC18255v;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;

/* JADX INFO: renamed from: retrofit2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18124n<T> implements InterfaceC18110b<T> {

    /* JADX INFO: renamed from: a */
    public final C18131u f93072a;

    /* JADX INFO: renamed from: b */
    public final Object[] f93073b;

    /* JADX INFO: renamed from: c */
    public final Call.Factory f93074c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18116f<ResponseBody, T> f93075d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f93076e;

    /* JADX INFO: renamed from: f */
    public Call f93077f;

    /* JADX INFO: renamed from: g */
    public Throwable f93078g;

    /* JADX INFO: renamed from: h */
    public boolean f93079h;

    /* JADX INFO: renamed from: retrofit2.n$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC18114d f93080a;

        public a(InterfaceC18114d interfaceC18114d) {
            this.f93080a = interfaceC18114d;
        }

        /* JADX INFO: renamed from: a */
        public final void m88337a(Throwable th2) {
            try {
                this.f93080a.mo88309a(C18124n.this, th2);
            } catch (Throwable th3) {
                Utils.m88290s(th3);
                th3.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            m88337a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f93080a.mo88310b(C18124n.this, C18124n.this.m88336d(response));
                } catch (Throwable th2) {
                    Utils.m88290s(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                Utils.m88290s(th3);
                m88337a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.n$b */
    public static final class b extends ResponseBody {

        /* JADX INFO: renamed from: c */
        public final ResponseBody f93082c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18235l f93083d;

        /* JADX INFO: renamed from: e */
        public IOException f93084e;

        /* JADX INFO: renamed from: retrofit2.n$b$a */
        public class a extends AbstractC18255v {
            public a(InterfaceC18262y0 interfaceC18262y0) {
                super(interfaceC18262y0);
            }

            @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0
            public long read(C18231j c18231j, long j10) throws IOException {
                try {
                    return super.read(c18231j, j10);
                } catch (IOException e10) {
                    b.this.f93084e = e10;
                    throw e10;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.f93082c = responseBody;
            this.f93083d = C18219e0.m88561d(new a(responseBody.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f93082c.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f93082c.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f93082c.contentType();
        }

        /* JADX INFO: renamed from: g */
        public void m88338g() throws IOException {
            IOException iOException = this.f93084e;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody
        public InterfaceC18235l source() {
            return this.f93083d;
        }
    }

    /* JADX INFO: renamed from: retrofit2.n$c */
    public static final class c extends ResponseBody {

        /* JADX INFO: renamed from: c */
        public final MediaType f93086c;

        /* JADX INFO: renamed from: d */
        public final long f93087d;

        public c(MediaType mediaType, long j10) {
            this.f93086c = mediaType;
            this.f93087d = j10;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f93087d;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f93086c;
        }

        @Override // okhttp3.ResponseBody
        public InterfaceC18235l source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public C18124n(C18131u c18131u, Object[] objArr, Call.Factory factory, InterfaceC18116f<ResponseBody, T> interfaceC18116f) {
        this.f93072a = c18131u;
        this.f93073b = objArr;
        this.f93074c = factory;
        this.f93075d = interfaceC18116f;
    }

    @Override // retrofit2.InterfaceC18110b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18124n<T> clone() {
        return new C18124n<>(this.f93072a, this.f93073b, this.f93074c, this.f93075d);
    }

    /* JADX INFO: renamed from: b */
    public final Call m88334b() throws IOException {
        Call callNewCall = this.f93074c.newCall(this.f93072a.m88374a(this.f93073b));
        if (callNewCall != null) {
            return callNewCall;
        }
        C3582i.m15514a("Call.Factory returned null.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Call m88335c() throws IOException {
        Call call = this.f93077f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f93078g;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callM88334b = m88334b();
            this.f93077f = callM88334b;
            return callM88334b;
        } catch (IOException | Error | RuntimeException e10) {
            Utils.m88290s(e10);
            this.f93078g = e10;
            throw e10;
        }
    }

    @Override // retrofit2.InterfaceC18110b
    public void cancel() {
        Call call;
        this.f93076e = true;
        synchronized (this) {
            call = this.f93077f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public C18132v<T> m88336d(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return C18132v.m88385c(Utils.m88272a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return C18132v.m88386f(null, responseBuild);
        }
        b bVar = new b(responseBodyBody);
        try {
            return C18132v.m88386f(this.f93075d.convert(bVar), responseBuild);
        } catch (RuntimeException e10) {
            bVar.m88338g();
            throw e10;
        }
    }

    @Override // retrofit2.InterfaceC18110b
    /* JADX INFO: renamed from: e */
    public void mo88301e(InterfaceC18114d<T> interfaceC18114d) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(interfaceC18114d, "callback == null");
        synchronized (this) {
            try {
                if (this.f93079h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f93079h = true;
                call = this.f93077f;
                th2 = this.f93078g;
                if (call == null && th2 == null) {
                    try {
                        Call callM88334b = m88334b();
                        this.f93077f = callM88334b;
                        call = callM88334b;
                    } catch (Throwable th3) {
                        th2 = th3;
                        Utils.m88290s(th2);
                        this.f93078g = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC18114d.mo88309a(this, th2);
            return;
        }
        if (this.f93076e) {
            call.cancel();
        }
        call.enqueue(new a(interfaceC18114d));
    }

    @Override // retrofit2.InterfaceC18110b
    public boolean isCanceled() {
        boolean z10 = true;
        if (this.f93076e) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.f93077f;
                if (call == null || !call.isCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // retrofit2.InterfaceC18110b
    public synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return m88335c().request();
    }
}
