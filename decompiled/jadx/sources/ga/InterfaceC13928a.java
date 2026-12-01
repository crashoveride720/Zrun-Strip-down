package ga;

import com.drake.net.exception.ConvertException;
import java.io.File;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import na.C16444a;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p278d8.C13028e;
import p614rp.C18241o;

/* JADX INFO: renamed from: ga.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC13928a {

    /* JADX INFO: renamed from: a */
    public static final a f77238a = a.f77239b;

    /* JADX INFO: renamed from: ga.a$a */
    public static final class a implements InterfaceC13928a {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ a f77239b = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ga.InterfaceC13928a
        /* JADX INFO: renamed from: a */
        public <R> R mo73705a(Type type, Response response) throws ConvertException {
            type.getClass();
            response.getClass();
            if (type == String.class && response.isSuccessful()) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    return (R) responseBodyBody.string();
                }
                return null;
            }
            if (type == C18241o.class && response.isSuccessful()) {
                ResponseBody responseBodyBody2 = response.body();
                if (responseBodyBody2 != null) {
                    return (R) responseBodyBody2.byteString();
                }
                return null;
            }
            if ((type instanceof GenericArrayType) && ((GenericArrayType) type).getGenericComponentType() == Byte.TYPE && response.isSuccessful()) {
                ResponseBody responseBodyBody3 = response.body();
                if (responseBodyBody3 != null) {
                    return (R) responseBodyBody3.bytes();
                }
                return null;
            }
            if (type == File.class && response.isSuccessful()) {
                return (R) C16444a.m82707a(response);
            }
            if (type == Response.class) {
                return response;
            }
            C13028e.m70183a(response, "An exception occurred while converting the NetConverter.DEFAULT", null, 12);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    <R> R mo73705a(Type type, Response response) throws Throwable;
}
