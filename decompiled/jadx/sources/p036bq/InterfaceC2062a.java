package p036bq;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: bq.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC2062a {
    /* JADX INFO: renamed from: a */
    <T> T mo8805a(ResponseBody responseBody, Type type, boolean z10) throws IOException;

    default <T> RequestBody convert(T t10) throws IOException {
        return RequestBody.create((MediaType) null, new byte[0]);
    }
}
