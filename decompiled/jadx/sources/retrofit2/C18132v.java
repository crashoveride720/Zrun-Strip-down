package retrofit2;

import java.util.Objects;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p490n6.C16412h0;

/* JADX INFO: renamed from: retrofit2.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18132v<T> {

    /* JADX INFO: renamed from: a */
    public final Response f93190a;

    /* JADX INFO: renamed from: b */
    public final T f93191b;

    /* JADX INFO: renamed from: c */
    public final ResponseBody f93192c;

    public C18132v(Response response, T t10, ResponseBody responseBody) {
        this.f93190a = response;
        this.f93191b = t10;
        this.f93192c = responseBody;
    }

    /* JADX INFO: renamed from: c */
    public static <T> C18132v<T> m88385c(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new C18132v<>(response, null, responseBody);
        }
        C16412h0.m82600a("rawResponse should not be successful response");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static <T> C18132v<T> m88386f(T t10, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new C18132v<>(response, t10, null);
        }
        C16412h0.m82600a("rawResponse must be successful response");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public T m88387a() {
        return this.f93191b;
    }

    /* JADX INFO: renamed from: b */
    public int m88388b() {
        return this.f93190a.code();
    }

    /* JADX INFO: renamed from: d */
    public boolean m88389d() {
        return this.f93190a.isSuccessful();
    }

    /* JADX INFO: renamed from: e */
    public String m88390e() {
        return this.f93190a.message();
    }

    public String toString() {
        return this.f93190a.toString();
    }
}
