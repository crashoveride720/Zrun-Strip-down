package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19800e implements InterfaceC18116f<ResponseBody, Double> {

    /* JADX INFO: renamed from: a */
    public static final C19800e f98586a = new C19800e();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double convert(ResponseBody responseBody) throws IOException {
        return Double.valueOf(responseBody.string());
    }
}
