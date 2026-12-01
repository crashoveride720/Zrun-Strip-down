package p714wp;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C19804i implements InterfaceC18116f<ResponseBody, Short> {

    /* JADX INFO: renamed from: a */
    public static final C19804i f98590a = new C19804i();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Short convert(ResponseBody responseBody) throws IOException {
        return Short.valueOf(responseBody.string());
    }
}
