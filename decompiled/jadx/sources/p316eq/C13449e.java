package p316eq;

import java.util.Objects;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p490n6.C16412h0;

/* JADX INFO: renamed from: eq.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C13449e<T> {

    /* JADX INFO: renamed from: a */
    public final Response f75359a;

    /* JADX INFO: renamed from: b */
    public final T f75360b;

    /* JADX INFO: renamed from: c */
    public final ResponseBody f75361c;

    public C13449e(Response response, T t10, ResponseBody responseBody) {
        this.f75359a = response;
        this.f75360b = t10;
        this.f75361c = responseBody;
    }

    /* JADX INFO: renamed from: a */
    public static <T> C13449e<T> m71987a(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new C13449e<>(response, null, responseBody);
        }
        C16412h0.m82600a("rawResponse should not be successful response");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static <T> C13449e<T> m71988b(T t10, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new C13449e<>(response, t10, null);
        }
        C16412h0.m82600a("rawResponse must be successful response");
        return null;
    }

    public String toString() {
        return this.f75359a.toString();
    }
}
