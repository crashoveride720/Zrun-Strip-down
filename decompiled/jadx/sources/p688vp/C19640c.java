package p688vp;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: vp.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19640c<T> implements InterfaceC18116f<ResponseBody, T> {

    /* JADX INFO: renamed from: a */
    public final Gson f98215a;

    /* JADX INFO: renamed from: b */
    public final TypeAdapter<T> f98216b;

    public C19640c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f98215a = gson;
        this.f98216b = typeAdapter;
    }

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader jsonReaderNewJsonReader = this.f98215a.newJsonReader(responseBody.charStream());
        try {
            T t10 = this.f98216b.read2(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            responseBody.close();
            return t10;
        } catch (Throwable th2) {
            responseBody.close();
            throw th2;
        }
    }
}
