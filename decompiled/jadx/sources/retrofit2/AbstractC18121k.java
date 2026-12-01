package retrofit2;

import bo.InterfaceC2014e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: retrofit2.k */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18121k<ResponseT, ReturnT> extends AbstractC18134x<ReturnT> {

    /* JADX INFO: renamed from: a */
    public final C18131u f93052a;

    /* JADX INFO: renamed from: b */
    public final Call.Factory f93053b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18116f<ResponseBody, ResponseT> f93054c;

    /* JADX INFO: renamed from: retrofit2.k$a */
    public static final class a<ResponseT, ReturnT> extends AbstractC18121k<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC18112c<ResponseT, ReturnT> f93055d;

        public a(C18131u c18131u, Call.Factory factory, InterfaceC18116f<ResponseBody, ResponseT> interfaceC18116f, InterfaceC18112c<ResponseT, ReturnT> interfaceC18112c) {
            super(c18131u, factory, interfaceC18116f);
            this.f93055d = interfaceC18112c;
        }

        @Override // retrofit2.AbstractC18121k
        /* JADX INFO: renamed from: c */
        public ReturnT mo88324c(InterfaceC18110b<ResponseT> interfaceC18110b, Object[] objArr) {
            return this.f93055d.mo88304b(interfaceC18110b);
        }
    }

    /* JADX INFO: renamed from: retrofit2.k$b */
    public static final class b<ResponseT> extends AbstractC18121k<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC18112c<ResponseT, InterfaceC18110b<ResponseT>> f93056d;

        /* JADX INFO: renamed from: e */
        public final boolean f93057e;

        public b(C18131u c18131u, Call.Factory factory, InterfaceC18116f<ResponseBody, ResponseT> interfaceC18116f, InterfaceC18112c<ResponseT, InterfaceC18110b<ResponseT>> interfaceC18112c, boolean z10) {
            super(c18131u, factory, interfaceC18116f);
            this.f93056d = interfaceC18112c;
            this.f93057e = z10;
        }

        @Override // retrofit2.AbstractC18121k
        /* JADX INFO: renamed from: c */
        public Object mo88324c(InterfaceC18110b<ResponseT> interfaceC18110b, Object[] objArr) {
            InterfaceC18110b<ResponseT> interfaceC18110bMo88304b = this.f93056d.mo88304b(interfaceC18110b);
            InterfaceC2014e interfaceC2014e = (InterfaceC2014e) objArr[objArr.length - 1];
            try {
                return this.f93057e ? C18123m.m88327b(interfaceC18110bMo88304b, interfaceC2014e) : C18123m.m88326a(interfaceC18110bMo88304b, interfaceC2014e);
            } catch (Exception e10) {
                return C18123m.m88329d(e10, interfaceC2014e);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.k$c */
    public static final class c<ResponseT> extends AbstractC18121k<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC18112c<ResponseT, InterfaceC18110b<ResponseT>> f93058d;

        public c(C18131u c18131u, Call.Factory factory, InterfaceC18116f<ResponseBody, ResponseT> interfaceC18116f, InterfaceC18112c<ResponseT, InterfaceC18110b<ResponseT>> interfaceC18112c) {
            super(c18131u, factory, interfaceC18116f);
            this.f93058d = interfaceC18112c;
        }

        @Override // retrofit2.AbstractC18121k
        /* JADX INFO: renamed from: c */
        public Object mo88324c(InterfaceC18110b<ResponseT> interfaceC18110b, Object[] objArr) {
            InterfaceC18110b<ResponseT> interfaceC18110bMo88304b = this.f93058d.mo88304b(interfaceC18110b);
            InterfaceC2014e interfaceC2014e = (InterfaceC2014e) objArr[objArr.length - 1];
            try {
                return C18123m.m88328c(interfaceC18110bMo88304b, interfaceC2014e);
            } catch (Exception e10) {
                return C18123m.m88329d(e10, interfaceC2014e);
            }
        }
    }

    public AbstractC18121k(C18131u c18131u, Call.Factory factory, InterfaceC18116f<ResponseBody, ResponseT> interfaceC18116f) {
        this.f93052a = c18131u;
        this.f93053b = factory;
        this.f93054c = interfaceC18116f;
    }

    /* JADX INFO: renamed from: d */
    public static <ResponseT, ReturnT> InterfaceC18112c<ResponseT, ReturnT> m88320d(C18133w c18133w, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (InterfaceC18112c<ResponseT, ReturnT>) c18133w.m88391a(type, annotationArr);
        } catch (RuntimeException e10) {
            throw Utils.m88285n(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    /* JADX INFO: renamed from: e */
    public static <ResponseT> InterfaceC18116f<ResponseBody, ResponseT> m88321e(C18133w c18133w, Method method, Type type) {
        try {
            return c18133w.m88398h(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw Utils.m88285n(method, e10, "Unable to create converter for %s", type);
        }
    }

    /* JADX INFO: renamed from: f */
    public static <ResponseT, ReturnT> AbstractC18121k<ResponseT, ReturnT> m88322f(C18133w c18133w, Method method, C18131u c18131u) {
        Type genericReturnType;
        boolean z10;
        boolean z11 = c18131u.f93164k;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM88277f = Utils.m88277f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.m88279h(typeM88277f) == C18132v.class && (typeM88277f instanceof ParameterizedType)) {
                typeM88277f = Utils.m88278g(0, (ParameterizedType) typeM88277f);
                z10 = true;
            } else {
                z10 = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, InterfaceC18110b.class, typeM88277f);
            annotations = C18136z.m88408a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
        }
        InterfaceC18112c interfaceC18112cM88320d = m88320d(c18133w, method, genericReturnType, annotations);
        Type typeMo88303a = interfaceC18112cM88320d.mo88303a();
        if (typeMo88303a == Response.class) {
            throw Utils.m88284m(method, "'" + Utils.m88279h(typeMo88303a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo88303a == C18132v.class) {
            throw Utils.m88284m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (c18131u.f93156c.equals("HEAD") && !Void.class.equals(typeMo88303a)) {
            throw Utils.m88284m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        InterfaceC18116f interfaceC18116fM88321e = m88321e(c18133w, method, typeMo88303a);
        Call.Factory factory = c18133w.f93194b;
        if (z11) {
            return z10 ? new c(c18131u, factory, interfaceC18116fM88321e, interfaceC18112cM88320d) : new b(c18131u, factory, interfaceC18116fM88321e, interfaceC18112cM88320d, false);
        }
        return new a(c18131u, factory, interfaceC18116fM88321e, interfaceC18112cM88320d);
    }

    @Override // retrofit2.AbstractC18134x
    /* JADX INFO: renamed from: a */
    public final ReturnT mo88323a(Object[] objArr) {
        return mo88324c(new C18124n(this.f93052a, objArr, this.f93053b, this.f93054c), objArr);
    }

    /* JADX INFO: renamed from: c */
    public abstract ReturnT mo88324c(InterfaceC18110b<ResponseT> interfaceC18110b, Object[] objArr);
}
