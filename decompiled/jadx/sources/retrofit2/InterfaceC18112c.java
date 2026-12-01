package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: retrofit2.c */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18112c<R, T> {

    /* JADX INFO: renamed from: retrofit2.c$a */
    public static abstract class a {
        /* JADX INFO: renamed from: b */
        public static Type m88305b(int i10, ParameterizedType parameterizedType) {
            return Utils.m88278g(i10, parameterizedType);
        }

        /* JADX INFO: renamed from: c */
        public static Class<?> m88306c(Type type) {
            return Utils.m88279h(type);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC18112c<?, ?> mo88307a(Type type, Annotation[] annotationArr, C18133w c18133w);
    }

    /* JADX INFO: renamed from: a */
    Type mo88303a();

    /* JADX INFO: renamed from: b */
    T mo88304b(InterfaceC18110b<R> interfaceC18110b);
}
