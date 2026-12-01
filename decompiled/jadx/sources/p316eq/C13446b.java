package p316eq;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: eq.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C13446b extends ResponseBody {

    /* JADX INFO: renamed from: c */
    public final MediaType f75351c;

    /* JADX INFO: renamed from: d */
    public final long f75352d;

    public C13446b(MediaType mediaType, long j10) {
        this.f75351c = mediaType;
        this.f75352d = j10;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.f75352d;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.f75351c;
    }

    @Override // okhttp3.ResponseBody
    public InterfaceC18235l source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
