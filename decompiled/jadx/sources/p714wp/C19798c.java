package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19798c implements InterfaceC18116f<ResponseBody, Byte> {

    /* JADX INFO: renamed from: a */
    public static final C19798c f98584a = new C19798c();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte convert(ResponseBody responseBody) throws IOException {
        return Byte.valueOf(responseBody.string());
    }
}
