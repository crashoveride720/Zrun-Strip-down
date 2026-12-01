package p714wp;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.C16891a;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19799d implements InterfaceC18116f<ResponseBody, Character> {

    /* JADX INFO: renamed from: a */
    public static final C19799d f98585a = new C19799d();

    @Override // retrofit2.InterfaceC18116f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Character convert(ResponseBody responseBody) throws IllegalAccessException, IOException, InvocationTargetException {
        String strString = responseBody.string();
        if (strString.length() == 1) {
            return Character.valueOf(strString.charAt(0));
        }
        C16891a.m84293a("Expected body of length 1 for Character conversion but was ", strString.length());
        return null;
    }
}
