package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19801f implements InterfaceC18116f<ResponseBody, Float> {

    /* JADX INFO: renamed from: a */
    public static final C19801f f98587a = new C19801f();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float convert(ResponseBody responseBody) throws IOException {
        return Float.valueOf(responseBody.string());
    }
}
