package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C19803h implements InterfaceC18116f<ResponseBody, Long> {

    /* JADX INFO: renamed from: a */
    public static final C19803h f98589a = new C19803h();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long convert(ResponseBody responseBody) throws IOException {
        return Long.valueOf(responseBody.string());
    }
}
