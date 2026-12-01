package okhttp3.internal.http;

import com.baidu.mapapi.http.wrapper.HttpManager;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String str) {
        str.getClass();
        return (C15526s.m79938b(str, "GET") || C15526s.m79938b(str, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(String str) {
        str.getClass();
        return C15526s.m79938b(str, "POST") || C15526s.m79938b(str, HttpManager.HTTP_PUT) || C15526s.m79938b(str, "PATCH") || C15526s.m79938b(str, "PROPPATCH") || C15526s.m79938b(str, "REPORT");
    }

    public final boolean invalidatesCache(String str) {
        str.getClass();
        return C15526s.m79938b(str, "POST") || C15526s.m79938b(str, "PATCH") || C15526s.m79938b(str, HttpManager.HTTP_PUT) || C15526s.m79938b(str, HttpManager.HTTP_DELETE) || C15526s.m79938b(str, "MOVE");
    }

    public final boolean redirectsToGet(String str) {
        str.getClass();
        return !C15526s.m79938b(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(String str) {
        str.getClass();
        return C15526s.m79938b(str, "PROPFIND");
    }
}
