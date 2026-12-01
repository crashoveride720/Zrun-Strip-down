package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19805j implements InterfaceC18116f<ResponseBody, String> {

    /* JADX INFO: renamed from: a */
    public static final C19805j f98591a = new C19805j();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String convert(ResponseBody responseBody) throws IOException {
        return responseBody.string();
    }
}
