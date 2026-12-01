package p688vp;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p614rp.C18231j;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: vp.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19639b<T> implements InterfaceC18116f<T, RequestBody> {

    /* JADX INFO: renamed from: c */
    public static final MediaType f98211c = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d */
    public static final Charset f98212d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Gson f98213a;

    /* JADX INFO: renamed from: b */
    public final TypeAdapter<T> f98214b;

    public C19639b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f98213a = gson;
        this.f98214b = typeAdapter;
    }

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(T t10) throws IOException {
        C18231j c18231j = new C18231j();
        JsonWriter jsonWriterNewJsonWriter = this.f98213a.newJsonWriter(new OutputStreamWriter(c18231j.m88636e0(), f98212d));
        this.f98214b.write(jsonWriterNewJsonWriter, t10);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(f98211c, c18231j.mo88633c1());
    }
}
