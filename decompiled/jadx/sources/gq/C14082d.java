package gq;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import p036bq.AbstractC2064c;
import p316eq.C13445a;

/* JADX INFO: renamed from: gq.d */
/* JADX INFO: loaded from: classes6.dex */
public class C14082d implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        AbstractC2064c abstractC2064c = (AbstractC2064c) request.tag(AbstractC2064c.class);
        if (abstractC2064c != null) {
            long jM8806a = abstractC2064c.m8806a();
            if (jM8806a >= 0) {
                request = request.newBuilder().addHeader(JNISearchConst.JNI_RANGE, "bytes=" + jM8806a + "-").tag(C13445a.class, new C13445a(jM8806a)).build();
            }
        }
        return chain.proceed(request);
    }
}
