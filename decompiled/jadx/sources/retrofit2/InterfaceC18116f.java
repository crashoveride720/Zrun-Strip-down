package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: retrofit2.f */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18116f<F, T> {

    /* JADX INFO: renamed from: retrofit2.f$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static Type m88313a(int i10, ParameterizedType parameterizedType) {
            return Utils.m88278g(i10, parameterizedType);
        }

        /* JADX INFO: renamed from: b */
        public static Class<?> m88314b(Type type) {
            return Utils.m88279h(type);
        }

        /* JADX INFO: renamed from: c */
        public InterfaceC18116f<?, RequestBody> mo88292c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C18133w c18133w) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC18116f<ResponseBody, ?> mo88293d(Type type, Annotation[] annotationArr, C18133w c18133w) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC18116f<?, String> m88315e(Type type, Annotation[] annotationArr, C18133w c18133w) {
            return null;
        }
    }

    T convert(F f10) throws IOException;
}
