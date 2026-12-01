package p339fq;

import java.io.IOException;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: fq.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C13797b extends IOException {

    /* JADX INFO: renamed from: a */
    public final Protocol f76748a;

    /* JADX INFO: renamed from: b */
    public final int f76749b;

    /* JADX INFO: renamed from: c */
    public final String f76750c;

    /* JADX INFO: renamed from: d */
    public final HttpUrl f76751d;

    /* JADX INFO: renamed from: e */
    public final Headers f76752e;

    /* JADX INFO: renamed from: f */
    public final ResponseBody f76753f;

    public C13797b(Response response) {
        super(response.message());
        this.f76748a = response.protocol();
        this.f76749b = response.code();
        Request request = response.request();
        this.f76750c = request.method();
        this.f76751d = request.url();
        this.f76752e = response.headers();
        this.f76753f = response.body();
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return String.valueOf(this.f76749b);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return C13797b.class.getName() + ": " + this.f76748a + " " + this.f76749b + " " + getMessage();
    }
}
