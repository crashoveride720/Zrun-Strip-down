package p444kq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p036bq.InterfaceC2062a;
import p767yp.C20929b;
import p792zp.C21381b;

/* JADX INFO: renamed from: kq.c */
/* JADX INFO: loaded from: classes6.dex */
public class C15569c {
    /* JADX INFO: renamed from: a */
    public static <T> T m80011a(Response response, Type type) throws IOException {
        ResponseBody responseBodyM99600i = C21381b.m99600i(response);
        if (type == ResponseBody.class) {
            try {
                return (T) C21381b.m99592a(responseBodyM99600i);
            } finally {
                responseBodyM99600i.close();
            }
        }
        if (C20929b.m98085b().mo98086c() && type == Bitmap.class) {
            return (T) BitmapFactory.decodeStream(responseBodyM99600i.byteStream());
        }
        return (T) ((InterfaceC2062a) C21381b.m99599h(response).tag(InterfaceC2062a.class)).mo8805a(responseBodyM99600i, type, C21381b.m99596e(response));
    }
}
