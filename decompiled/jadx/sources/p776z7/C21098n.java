package p776z7;

import com.artillery.wechat.base.Urls;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import p688vp.C19638a;
import p714wp.C19806k;
import retrofit2.C18133w;

/* JADX INFO: renamed from: z7.n */
/* JADX INFO: loaded from: classes.dex */
public class C21098n {

    /* JADX INFO: renamed from: b */
    public static volatile C21098n f102549b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21085a f102550a;

    /* JADX INFO: renamed from: z7.n$a */
    public class a implements Interceptor {
        public a() {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            return chain.proceed(chain.request().newBuilder().header("appsign", "0773d4a362a84a6183f0764ff20b26ac").header("authsign", "204b2b54098a8e9126e61b3eb085ae6d").build());
        }
    }

    public C21098n() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new a());
        this.f102550a = (InterfaceC21085a) new C18133w.b().m88402b(Urls.MLC_RELEASE_HTTPS_URL).m88406f(builder.build()).m88401a(C19806k.m94438f()).m88401a(C19638a.m94009f()).m88404d().m88392b(InterfaceC21085a.class);
    }

    /* JADX INFO: renamed from: b */
    public static C21098n m98560b() {
        if (f102549b == null) {
            synchronized (C21098n.class) {
                try {
                    if (f102549b == null) {
                        f102549b = new C21098n();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f102549b;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC21085a m98561a() {
        return this.f102550a;
    }
}
