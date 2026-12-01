package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C19802g implements InterfaceC18116f<ResponseBody, Integer> {

    /* JADX INFO: renamed from: a */
    public static final C19802g f98588a = new C19802g();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer convert(ResponseBody responseBody) throws IOException {
        return Integer.valueOf(responseBody.string());
    }
}
