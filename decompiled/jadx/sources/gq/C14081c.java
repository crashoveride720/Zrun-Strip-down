package gq;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import p444kq.C15578l;
import p444kq.C15579m;
import p792zp.C21381b;

/* JADX INFO: renamed from: gq.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C14081c implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f77689a;

    public C14081c(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        this.f77689a = okHttpClient;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request request = chain.request();
        C15579m.m80056j(request, C21381b.m99594c(this.f77689a));
        C15578l c15578l = new C15578l();
        Response responseProceed = chain.proceed(request);
        C15579m.m80057k(responseProceed, c15578l);
        return responseProceed;
    }
}
