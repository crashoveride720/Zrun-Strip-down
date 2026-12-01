package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19797b implements InterfaceC18116f<ResponseBody, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C19797b f98583a = new C19797b();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean convert(ResponseBody responseBody) throws IOException {
        return Boolean.valueOf(responseBody.string());
    }
}
