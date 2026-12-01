package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p739xn.C20221e0;
import p741xp.InterfaceC20270w;

/* JADX INFO: renamed from: retrofit2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18108a extends InterfaceC18116f.a {

    /* JADX INFO: renamed from: a */
    public boolean f93020a = true;

    /* JADX INFO: renamed from: retrofit2.a$a */
    public static final class a implements InterfaceC18116f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a */
        public static final a f93021a = new a();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return Utils.m88272a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.a$b */
    public static final class b implements InterfaceC18116f<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a */
        public static final b f93022a = new b();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* JADX INFO: renamed from: retrofit2.a$c */
    public static final class c implements InterfaceC18116f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a */
        public static final c f93023a = new c();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    /* JADX INFO: renamed from: retrofit2.a$d */
    public static final class d implements InterfaceC18116f<Object, String> {

        /* JADX INFO: renamed from: a */
        public static final d f93024a = new d();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: retrofit2.a$e */
    public static final class e implements InterfaceC18116f<ResponseBody, C20221e0> {

        /* JADX INFO: renamed from: a */
        public static final e f93025a = new e();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20221e0 convert(ResponseBody responseBody) {
            responseBody.close();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: retrofit2.a$f */
    public static final class f implements InterfaceC18116f<ResponseBody, Void> {

        /* JADX INFO: renamed from: a */
        public static final f f93026a = new f();

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: c */
    public InterfaceC18116f<?, RequestBody> mo88292c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C18133w c18133w) {
        if (RequestBody.class.isAssignableFrom(Utils.m88279h(type))) {
            return b.f93022a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: d */
    public InterfaceC18116f<ResponseBody, ?> mo88293d(Type type, Annotation[] annotationArr, C18133w c18133w) {
        if (type == ResponseBody.class) {
            return Utils.m88283l(annotationArr, InterfaceC20270w.class) ? c.f93023a : a.f93021a;
        }
        if (type == Void.class) {
            return f.f93026a;
        }
        if (!this.f93020a || type != C20221e0.class) {
            return null;
        }
        try {
            return e.f93025a;
        } catch (NoClassDefFoundError unused) {
            this.f93020a = false;
            return null;
        }
    }
}
