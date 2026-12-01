package p714wp;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19796a<T> implements InterfaceC18116f<T, RequestBody> {

    /* JADX INFO: renamed from: a */
    public static final C19796a<Object> f98581a = new C19796a<>();

    /* JADX INFO: renamed from: b */
    public static final MediaType f98582b = MediaType.get("text/plain; charset=UTF-8");

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(T t10) throws IOException {
        return RequestBody.create(f98582b, String.valueOf(t10));
    }
}
