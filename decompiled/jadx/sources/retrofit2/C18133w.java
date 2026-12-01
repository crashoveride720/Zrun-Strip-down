package retrofit2;

import com.baidu.p055ar.C2968b0;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: retrofit2.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18133w {

    /* JADX INFO: renamed from: a */
    public final Map<Method, AbstractC18134x<?>> f93193a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final Call.Factory f93194b;

    /* JADX INFO: renamed from: c */
    public final HttpUrl f93195c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC18116f.a> f93196d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC18112c.a> f93197e;

    /* JADX INFO: renamed from: f */
    public final Executor f93198f;

    /* JADX INFO: renamed from: g */
    public final boolean f93199g;

    /* JADX INFO: renamed from: retrofit2.w$a */
    public class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public final C18127q f93200a = C18127q.m88351f();

        /* JADX INFO: renamed from: b */
        public final Object[] f93201b = new Object[0];

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Class f93202c;

        public a(Class cls) {
            this.f93202c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f93201b;
            }
            return this.f93200a.m88357h(method) ? this.f93200a.mo88356g(method, this.f93202c, obj, objArr) : C18133w.this.m88393c(method).mo88323a(objArr);
        }
    }

    public C18133w(Call.Factory factory, HttpUrl httpUrl, List<InterfaceC18116f.a> list, List<InterfaceC18112c.a> list2, Executor executor, boolean z10) {
        this.f93194b = factory;
        this.f93195c = httpUrl;
        this.f93196d = list;
        this.f93197e = list2;
        this.f93198f = executor;
        this.f93199g = z10;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC18112c<?, ?> m88391a(Type type, Annotation[] annotationArr) {
        return m88394d(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: b */
    public <T> T m88392b(Class<T> cls) {
        m88400j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* JADX INFO: renamed from: c */
    public AbstractC18134x<?> m88393c(Method method) {
        AbstractC18134x<?> abstractC18134xM88407b;
        AbstractC18134x<?> abstractC18134x = this.f93193a.get(method);
        if (abstractC18134x != null) {
            return abstractC18134x;
        }
        synchronized (this.f93193a) {
            try {
                abstractC18134xM88407b = this.f93193a.get(method);
                if (abstractC18134xM88407b == null) {
                    abstractC18134xM88407b = AbstractC18134x.m88407b(this, method);
                    this.f93193a.put(method, abstractC18134xM88407b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC18134xM88407b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC18112c<?, ?> m88394d(InterfaceC18112c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f93197e.indexOf(aVar) + 1;
        int size = this.f93197e.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC18112c<?, ?> interfaceC18112cMo88307a = this.f93197e.get(i10).mo88307a(type, annotationArr, this);
            if (interfaceC18112cMo88307a != null) {
                return interfaceC18112cMo88307a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f93197e.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f93197e.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f93197e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public <T> InterfaceC18116f<T, RequestBody> m88395e(InterfaceC18116f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f93196d.indexOf(aVar) + 1;
        int size = this.f93196d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC18116f<T, RequestBody> interfaceC18116f = (InterfaceC18116f<T, RequestBody>) this.f93196d.get(i10).mo88292c(type, annotationArr, annotationArr2, this);
            if (interfaceC18116f != null) {
                return interfaceC18116f;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f93196d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f93196d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f93196d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: f */
    public <T> InterfaceC18116f<ResponseBody, T> m88396f(InterfaceC18116f.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f93196d.indexOf(aVar) + 1;
        int size = this.f93196d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC18116f<ResponseBody, T> interfaceC18116f = (InterfaceC18116f<ResponseBody, T>) this.f93196d.get(i10).mo88293d(type, annotationArr, this);
            if (interfaceC18116f != null) {
                return interfaceC18116f;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f93196d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f93196d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f93196d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: g */
    public <T> InterfaceC18116f<T, RequestBody> m88397g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m88395e(null, type, annotationArr, annotationArr2);
    }

    /* JADX INFO: renamed from: h */
    public <T> InterfaceC18116f<ResponseBody, T> m88398h(Type type, Annotation[] annotationArr) {
        return m88396f(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: i */
    public <T> InterfaceC18116f<T, String> m88399i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f93196d.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC18116f<T, String> interfaceC18116f = (InterfaceC18116f<T, String>) this.f93196d.get(i10).m88315e(type, annotationArr, this);
            if (interfaceC18116f != null) {
                return interfaceC18116f;
            }
        }
        return C18108a.d.f93024a;
    }

    /* JADX INFO: renamed from: j */
    public final void m88400j(Class<?> cls) {
        if (!cls.isInterface()) {
            C16412h0.m82600a("API declarations must be interfaces.");
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f93199g) {
            C18127q c18127qM88351f = C18127q.m88351f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!c18127qM88351f.m88357h(method) && !Modifier.isStatic(method.getModifiers())) {
                    m88393c(method);
                }
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C18127q f93204a;

        /* JADX INFO: renamed from: b */
        public Call.Factory f93205b;

        /* JADX INFO: renamed from: c */
        public HttpUrl f93206c;

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC18116f.a> f93207d;

        /* JADX INFO: renamed from: e */
        public final List<InterfaceC18112c.a> f93208e;

        /* JADX INFO: renamed from: f */
        public Executor f93209f;

        /* JADX INFO: renamed from: g */
        public boolean f93210g;

        public b(C18127q c18127q) {
            this.f93207d = new ArrayList();
            this.f93208e = new ArrayList();
            this.f93204a = c18127q;
        }

        /* JADX INFO: renamed from: a */
        public b m88401a(InterfaceC18116f.a aVar) {
            List<InterfaceC18116f.a> list = this.f93207d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m88402b(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m88403c(HttpUrl.get(str));
        }

        /* JADX INFO: renamed from: c */
        public b m88403c(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> listPathSegments = httpUrl.pathSegments();
            if ("".equals(listPathSegments.get(listPathSegments.size() - 1))) {
                this.f93206c = httpUrl;
                return this;
            }
            C2968b0.m13077a("baseUrl must end in /: ", httpUrl);
            return null;
        }

        /* JADX INFO: renamed from: d */
        public C18133w m88404d() {
            if (this.f93206c == null) {
                C18248r0.m88772a("Base URL required.");
                return null;
            }
            Call.Factory okHttpClient = this.f93205b;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Call.Factory factory = okHttpClient;
            Executor executorMo88353b = this.f93209f;
            if (executorMo88353b == null) {
                executorMo88353b = this.f93204a.mo88353b();
            }
            Executor executor = executorMo88353b;
            ArrayList arrayList = new ArrayList(this.f93208e);
            arrayList.addAll(this.f93204a.m88352a(executor));
            ArrayList arrayList2 = new ArrayList(this.f93207d.size() + 1 + this.f93204a.m88355d());
            arrayList2.add(new C18108a());
            arrayList2.addAll(this.f93207d);
            arrayList2.addAll(this.f93204a.m88354c());
            return new C18133w(factory, this.f93206c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f93210g);
        }

        /* JADX INFO: renamed from: e */
        public b m88405e(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f93205b = factory;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m88406f(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return m88405e(okHttpClient);
        }

        public b() {
            this(C18127q.m88351f());
        }
    }
}
