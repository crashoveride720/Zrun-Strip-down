package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p614rp.InterfaceC18235l;

/* JADX INFO: loaded from: classes5.dex */
public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    private final String contentTypeString;
    private final InterfaceC18235l source;

    public RealResponseBody(String str, long j10, InterfaceC18235l interfaceC18235l) {
        interfaceC18235l.getClass();
        this.contentTypeString = str;
        this.contentLength = j10;
        this.source = interfaceC18235l;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.contentLength;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            return MediaType.Companion.parse(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    public InterfaceC18235l source() {
        return this.source;
    }
}
