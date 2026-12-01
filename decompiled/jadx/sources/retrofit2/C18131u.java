package retrofit2;

import bo.InterfaceC2014e;
import com.baidu.mapapi.http.wrapper.HttpManager;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import p741xp.InterfaceC20248a;
import p741xp.InterfaceC20249b;
import p741xp.InterfaceC20250c;
import p741xp.InterfaceC20251d;
import p741xp.InterfaceC20252e;
import p741xp.InterfaceC20253f;
import p741xp.InterfaceC20254g;
import p741xp.InterfaceC20255h;
import p741xp.InterfaceC20256i;
import p741xp.InterfaceC20257j;
import p741xp.InterfaceC20258k;
import p741xp.InterfaceC20259l;
import p741xp.InterfaceC20260m;
import p741xp.InterfaceC20261n;
import p741xp.InterfaceC20262o;
import p741xp.InterfaceC20263p;
import p741xp.InterfaceC20264q;
import p741xp.InterfaceC20265r;
import p741xp.InterfaceC20266s;
import p741xp.InterfaceC20267t;
import p741xp.InterfaceC20268u;
import p741xp.InterfaceC20269v;
import p741xp.InterfaceC20271x;
import p741xp.InterfaceC20272y;

/* JADX INFO: renamed from: retrofit2.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18131u {

    /* JADX INFO: renamed from: a */
    public final Method f93154a;

    /* JADX INFO: renamed from: b */
    public final HttpUrl f93155b;

    /* JADX INFO: renamed from: c */
    public final String f93156c;

    /* JADX INFO: renamed from: d */
    public final String f93157d;

    /* JADX INFO: renamed from: e */
    public final Headers f93158e;

    /* JADX INFO: renamed from: f */
    public final MediaType f93159f;

    /* JADX INFO: renamed from: g */
    public final boolean f93160g;

    /* JADX INFO: renamed from: h */
    public final boolean f93161h;

    /* JADX INFO: renamed from: i */
    public final boolean f93162i;

    /* JADX INFO: renamed from: j */
    public final AbstractC18126p<?>[] f93163j;

    /* JADX INFO: renamed from: k */
    public final boolean f93164k;

    /* JADX INFO: renamed from: retrofit2.u$a */
    public static final class a {

        /* JADX INFO: renamed from: x */
        public static final Pattern f93165x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y */
        public static final Pattern f93166y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a */
        public final C18133w f93167a;

        /* JADX INFO: renamed from: b */
        public final Method f93168b;

        /* JADX INFO: renamed from: c */
        public final Annotation[] f93169c;

        /* JADX INFO: renamed from: d */
        public final Annotation[][] f93170d;

        /* JADX INFO: renamed from: e */
        public final Type[] f93171e;

        /* JADX INFO: renamed from: f */
        public boolean f93172f;

        /* JADX INFO: renamed from: g */
        public boolean f93173g;

        /* JADX INFO: renamed from: h */
        public boolean f93174h;

        /* JADX INFO: renamed from: i */
        public boolean f93175i;

        /* JADX INFO: renamed from: j */
        public boolean f93176j;

        /* JADX INFO: renamed from: k */
        public boolean f93177k;

        /* JADX INFO: renamed from: l */
        public boolean f93178l;

        /* JADX INFO: renamed from: m */
        public boolean f93179m;

        /* JADX INFO: renamed from: n */
        public String f93180n;

        /* JADX INFO: renamed from: o */
        public boolean f93181o;

        /* JADX INFO: renamed from: p */
        public boolean f93182p;

        /* JADX INFO: renamed from: q */
        public boolean f93183q;

        /* JADX INFO: renamed from: r */
        public String f93184r;

        /* JADX INFO: renamed from: s */
        public Headers f93185s;

        /* JADX INFO: renamed from: t */
        public MediaType f93186t;

        /* JADX INFO: renamed from: u */
        public Set<String> f93187u;

        /* JADX INFO: renamed from: v */
        public AbstractC18126p<?>[] f93188v;

        /* JADX INFO: renamed from: w */
        public boolean f93189w;

        public a(C18133w c18133w, Method method) {
            this.f93167a = c18133w;
            this.f93168b = method;
            this.f93169c = method.getAnnotations();
            this.f93171e = method.getGenericParameterTypes();
            this.f93170d = method.getParameterAnnotations();
        }

        /* JADX INFO: renamed from: a */
        public static Class<?> m88375a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        /* JADX INFO: renamed from: h */
        public static Set<String> m88376h(String str) {
            Matcher matcher = f93165x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* JADX INFO: renamed from: b */
        public C18131u m88377b() {
            for (Annotation annotation : this.f93169c) {
                m88380e(annotation);
            }
            if (this.f93180n == null) {
                throw Utils.m88284m(this.f93168b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f93181o) {
                if (this.f93183q) {
                    throw Utils.m88284m(this.f93168b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f93182p) {
                    throw Utils.m88284m(this.f93168b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f93170d.length;
            this.f93188v = new AbstractC18126p[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.f93188v[i11] = m88381f(i11, this.f93171e[i11], this.f93170d[i11], i11 == i10);
                i11++;
            }
            if (this.f93184r == null && !this.f93179m) {
                throw Utils.m88284m(this.f93168b, "Missing either @%s URL or @Url parameter.", this.f93180n);
            }
            boolean z10 = this.f93182p;
            if (!z10 && !this.f93183q && !this.f93181o && this.f93174h) {
                throw Utils.m88284m(this.f93168b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f93172f) {
                throw Utils.m88284m(this.f93168b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f93183q || this.f93173g) {
                return new C18131u(this);
            }
            throw Utils.m88284m(this.f93168b, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        /* JADX INFO: renamed from: c */
        public final Headers m88378c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw Utils.m88284m(this.f93168b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f93186t = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw Utils.m88285n(this.f93168b, e10, "Malformed content type: %s", strTrim);
                    }
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        /* JADX INFO: renamed from: d */
        public final void m88379d(String str, String str2, boolean z10) {
            String str3 = this.f93180n;
            if (str3 != null) {
                throw Utils.m88284m(this.f93168b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f93180n = str;
            this.f93181o = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f93165x.matcher(strSubstring).find()) {
                    throw Utils.m88284m(this.f93168b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f93184r = str2;
            this.f93187u = m88376h(str2);
        }

        /* JADX INFO: renamed from: e */
        public final void m88380e(Annotation annotation) {
            if (annotation instanceof InterfaceC20249b) {
                m88379d(HttpManager.HTTP_DELETE, ((InterfaceC20249b) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC20253f) {
                m88379d("GET", ((InterfaceC20253f) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC20254g) {
                m88379d("HEAD", ((InterfaceC20254g) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC20261n) {
                m88379d("PATCH", ((InterfaceC20261n) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC20262o) {
                m88379d("POST", ((InterfaceC20262o) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC20263p) {
                m88379d(HttpManager.HTTP_PUT, ((InterfaceC20263p) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC20260m) {
                m88379d("OPTIONS", ((InterfaceC20260m) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC20255h) {
                InterfaceC20255h interfaceC20255h = (InterfaceC20255h) annotation;
                m88379d(interfaceC20255h.method(), interfaceC20255h.path(), interfaceC20255h.hasBody());
                return;
            }
            if (annotation instanceof InterfaceC20258k) {
                String[] strArrValue = ((InterfaceC20258k) annotation).value();
                if (strArrValue.length == 0) {
                    throw Utils.m88284m(this.f93168b, "@Headers annotation is empty.", new Object[0]);
                }
                this.f93185s = m88378c(strArrValue);
                return;
            }
            if (annotation instanceof InterfaceC20259l) {
                if (this.f93182p) {
                    throw Utils.m88284m(this.f93168b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f93183q = true;
            } else if (annotation instanceof InterfaceC20252e) {
                if (this.f93183q) {
                    throw Utils.m88284m(this.f93168b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f93182p = true;
            }
        }

        /* JADX INFO: renamed from: f */
        public final AbstractC18126p<?> m88381f(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            AbstractC18126p<?> abstractC18126p;
            if (annotationArr != null) {
                abstractC18126p = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC18126p<?> abstractC18126pM88382g = m88382g(i10, type, annotationArr, annotation);
                    if (abstractC18126pM88382g != null) {
                        if (abstractC18126p != null) {
                            throw Utils.m88286o(this.f93168b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC18126p = abstractC18126pM88382g;
                    }
                }
            } else {
                abstractC18126p = null;
            }
            if (abstractC18126p != null) {
                return abstractC18126p;
            }
            if (z10) {
                try {
                    if (Utils.m88279h(type) == InterfaceC2014e.class) {
                        this.f93189w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.m88286o(this.f93168b, i10, "No Retrofit annotation found.", new Object[0]);
        }

        /* JADX INFO: renamed from: g */
        public final AbstractC18126p<?> m88382g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof InterfaceC20272y) {
                m88384j(i10, type);
                if (this.f93179m) {
                    throw Utils.m88286o(this.f93168b, i10, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f93175i) {
                    throw Utils.m88286o(this.f93168b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f93176j) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f93177k) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f93178l) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f93184r != null) {
                    throw Utils.m88286o(this.f93168b, i10, "@Url cannot be used with @%s URL", this.f93180n);
                }
                this.f93179m = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new AbstractC18126p.p(this.f93168b, i10);
                }
                throw Utils.m88286o(this.f93168b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof InterfaceC20266s) {
                m88384j(i10, type);
                if (this.f93176j) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f93177k) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f93178l) {
                    throw Utils.m88286o(this.f93168b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f93179m) {
                    throw Utils.m88286o(this.f93168b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f93184r == null) {
                    throw Utils.m88286o(this.f93168b, i10, "@Path can only be used with relative url on @%s", this.f93180n);
                }
                this.f93175i = true;
                InterfaceC20266s interfaceC20266s = (InterfaceC20266s) annotation;
                String strValue = interfaceC20266s.value();
                m88383i(i10, strValue);
                return new AbstractC18126p.k(this.f93168b, i10, strValue, this.f93167a.m88399i(type, annotationArr), interfaceC20266s.encoded());
            }
            if (annotation instanceof InterfaceC20267t) {
                m88384j(i10, type);
                InterfaceC20267t interfaceC20267t = (InterfaceC20267t) annotation;
                String strValue2 = interfaceC20267t.value();
                boolean zEncoded = interfaceC20267t.encoded();
                Class<?> clsM88279h = Utils.m88279h(type);
                this.f93176j = true;
                if (!Iterable.class.isAssignableFrom(clsM88279h)) {
                    if (!clsM88279h.isArray()) {
                        return new AbstractC18126p.l(strValue2, this.f93167a.m88399i(type, annotationArr), zEncoded);
                    }
                    return new AbstractC18126p.l(strValue2, this.f93167a.m88399i(m88375a(clsM88279h.getComponentType()), annotationArr), zEncoded).m88341b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC18126p.l(strValue2, this.f93167a.m88399i(Utils.m88278g(0, (ParameterizedType) type), annotationArr), zEncoded).m88342c();
                }
                throw Utils.m88286o(this.f93168b, i10, clsM88279h.getSimpleName() + " must include generic type (e.g., " + clsM88279h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC20269v) {
                m88384j(i10, type);
                boolean zEncoded2 = ((InterfaceC20269v) annotation).encoded();
                Class<?> clsM88279h2 = Utils.m88279h(type);
                this.f93177k = true;
                if (!Iterable.class.isAssignableFrom(clsM88279h2)) {
                    if (!clsM88279h2.isArray()) {
                        return new AbstractC18126p.n(this.f93167a.m88399i(type, annotationArr), zEncoded2);
                    }
                    return new AbstractC18126p.n(this.f93167a.m88399i(m88375a(clsM88279h2.getComponentType()), annotationArr), zEncoded2).m88341b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC18126p.n(this.f93167a.m88399i(Utils.m88278g(0, (ParameterizedType) type), annotationArr), zEncoded2).m88342c();
                }
                throw Utils.m88286o(this.f93168b, i10, clsM88279h2.getSimpleName() + " must include generic type (e.g., " + clsM88279h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC20268u) {
                m88384j(i10, type);
                Class<?> clsM88279h3 = Utils.m88279h(type);
                this.f93178l = true;
                if (!Map.class.isAssignableFrom(clsM88279h3)) {
                    throw Utils.m88286o(this.f93168b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM88280i = Utils.m88280i(type, clsM88279h3, Map.class);
                if (!(typeM88280i instanceof ParameterizedType)) {
                    throw Utils.m88286o(this.f93168b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM88280i;
                Type typeM88278g = Utils.m88278g(0, parameterizedType);
                if (String.class == typeM88278g) {
                    return new AbstractC18126p.m(this.f93168b, i10, this.f93167a.m88399i(Utils.m88278g(1, parameterizedType), annotationArr), ((InterfaceC20268u) annotation).encoded());
                }
                throw Utils.m88286o(this.f93168b, i10, "@QueryMap keys must be of type String: " + typeM88278g, new Object[0]);
            }
            if (annotation instanceof InterfaceC20256i) {
                m88384j(i10, type);
                String strValue3 = ((InterfaceC20256i) annotation).value();
                Class<?> clsM88279h4 = Utils.m88279h(type);
                if (!Iterable.class.isAssignableFrom(clsM88279h4)) {
                    if (!clsM88279h4.isArray()) {
                        return new AbstractC18126p.f(strValue3, this.f93167a.m88399i(type, annotationArr));
                    }
                    return new AbstractC18126p.f(strValue3, this.f93167a.m88399i(m88375a(clsM88279h4.getComponentType()), annotationArr)).m88341b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC18126p.f(strValue3, this.f93167a.m88399i(Utils.m88278g(0, (ParameterizedType) type), annotationArr)).m88342c();
                }
                throw Utils.m88286o(this.f93168b, i10, clsM88279h4.getSimpleName() + " must include generic type (e.g., " + clsM88279h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC20257j) {
                if (type == Headers.class) {
                    return new AbstractC18126p.h(this.f93168b, i10);
                }
                m88384j(i10, type);
                Class<?> clsM88279h5 = Utils.m88279h(type);
                if (!Map.class.isAssignableFrom(clsM88279h5)) {
                    throw Utils.m88286o(this.f93168b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeM88280i2 = Utils.m88280i(type, clsM88279h5, Map.class);
                if (!(typeM88280i2 instanceof ParameterizedType)) {
                    throw Utils.m88286o(this.f93168b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM88280i2;
                Type typeM88278g2 = Utils.m88278g(0, parameterizedType2);
                if (String.class == typeM88278g2) {
                    return new AbstractC18126p.g(this.f93168b, i10, this.f93167a.m88399i(Utils.m88278g(1, parameterizedType2), annotationArr));
                }
                throw Utils.m88286o(this.f93168b, i10, "@HeaderMap keys must be of type String: " + typeM88278g2, new Object[0]);
            }
            if (annotation instanceof InterfaceC20250c) {
                m88384j(i10, type);
                if (!this.f93182p) {
                    throw Utils.m88286o(this.f93168b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                InterfaceC20250c interfaceC20250c = (InterfaceC20250c) annotation;
                String strValue4 = interfaceC20250c.value();
                boolean zEncoded3 = interfaceC20250c.encoded();
                this.f93172f = true;
                Class<?> clsM88279h6 = Utils.m88279h(type);
                if (!Iterable.class.isAssignableFrom(clsM88279h6)) {
                    if (!clsM88279h6.isArray()) {
                        return new AbstractC18126p.d(strValue4, this.f93167a.m88399i(type, annotationArr), zEncoded3);
                    }
                    return new AbstractC18126p.d(strValue4, this.f93167a.m88399i(m88375a(clsM88279h6.getComponentType()), annotationArr), zEncoded3).m88341b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC18126p.d(strValue4, this.f93167a.m88399i(Utils.m88278g(0, (ParameterizedType) type), annotationArr), zEncoded3).m88342c();
                }
                throw Utils.m88286o(this.f93168b, i10, clsM88279h6.getSimpleName() + " must include generic type (e.g., " + clsM88279h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC20251d) {
                m88384j(i10, type);
                if (!this.f93182p) {
                    throw Utils.m88286o(this.f93168b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsM88279h7 = Utils.m88279h(type);
                if (!Map.class.isAssignableFrom(clsM88279h7)) {
                    throw Utils.m88286o(this.f93168b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM88280i3 = Utils.m88280i(type, clsM88279h7, Map.class);
                if (!(typeM88280i3 instanceof ParameterizedType)) {
                    throw Utils.m88286o(this.f93168b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM88280i3;
                Type typeM88278g3 = Utils.m88278g(0, parameterizedType3);
                if (String.class == typeM88278g3) {
                    InterfaceC18116f interfaceC18116fM88399i = this.f93167a.m88399i(Utils.m88278g(1, parameterizedType3), annotationArr);
                    this.f93172f = true;
                    return new AbstractC18126p.e(this.f93168b, i10, interfaceC18116fM88399i, ((InterfaceC20251d) annotation).encoded());
                }
                throw Utils.m88286o(this.f93168b, i10, "@FieldMap keys must be of type String: " + typeM88278g3, new Object[0]);
            }
            if (!(annotation instanceof InterfaceC20264q)) {
                if (annotation instanceof InterfaceC20265r) {
                    m88384j(i10, type);
                    if (!this.f93183q) {
                        throw Utils.m88286o(this.f93168b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.f93173g = true;
                    Class<?> clsM88279h8 = Utils.m88279h(type);
                    if (!Map.class.isAssignableFrom(clsM88279h8)) {
                        throw Utils.m88286o(this.f93168b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeM88280i4 = Utils.m88280i(type, clsM88279h8, Map.class);
                    if (!(typeM88280i4 instanceof ParameterizedType)) {
                        throw Utils.m88286o(this.f93168b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeM88280i4;
                    Type typeM88278g4 = Utils.m88278g(0, parameterizedType4);
                    if (String.class != typeM88278g4) {
                        throw Utils.m88286o(this.f93168b, i10, "@PartMap keys must be of type String: " + typeM88278g4, new Object[0]);
                    }
                    Type typeM88278g5 = Utils.m88278g(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.m88279h(typeM88278g5))) {
                        throw Utils.m88286o(this.f93168b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC18126p.j(this.f93168b, i10, this.f93167a.m88397g(typeM88278g5, annotationArr, this.f93169c), ((InterfaceC20265r) annotation).encoding());
                }
                if (annotation instanceof InterfaceC20248a) {
                    m88384j(i10, type);
                    if (this.f93182p || this.f93183q) {
                        throw Utils.m88286o(this.f93168b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.f93174h) {
                        throw Utils.m88286o(this.f93168b, i10, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        InterfaceC18116f interfaceC18116fM88397g = this.f93167a.m88397g(type, annotationArr, this.f93169c);
                        this.f93174h = true;
                        return new AbstractC18126p.c(this.f93168b, i10, interfaceC18116fM88397g);
                    } catch (RuntimeException e10) {
                        throw Utils.m88287p(this.f93168b, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof InterfaceC20271x)) {
                    return null;
                }
                m88384j(i10, type);
                Class<?> clsM88279h9 = Utils.m88279h(type);
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    AbstractC18126p<?> abstractC18126p = this.f93188v[i11];
                    if ((abstractC18126p instanceof AbstractC18126p.q) && ((AbstractC18126p.q) abstractC18126p).f93134a.equals(clsM88279h9)) {
                        throw Utils.m88286o(this.f93168b, i10, "@Tag type " + clsM88279h9.getName() + " is duplicate of parameter #" + (i11 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new AbstractC18126p.q(clsM88279h9);
            }
            m88384j(i10, type);
            if (!this.f93183q) {
                throw Utils.m88286o(this.f93168b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            InterfaceC20264q interfaceC20264q = (InterfaceC20264q) annotation;
            this.f93173g = true;
            String strValue5 = interfaceC20264q.value();
            Class<?> clsM88279h10 = Utils.m88279h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsM88279h10)) {
                    if (clsM88279h10.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsM88279h10.getComponentType())) {
                            return AbstractC18126p.o.f93131a.m88341b();
                        }
                        throw Utils.m88286o(this.f93168b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (MultipartBody.Part.class.isAssignableFrom(clsM88279h10)) {
                        return AbstractC18126p.o.f93131a;
                    }
                    throw Utils.m88286o(this.f93168b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.m88279h(Utils.m88278g(0, (ParameterizedType) type)))) {
                        return AbstractC18126p.o.f93131a.m88342c();
                    }
                    throw Utils.m88286o(this.f93168b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw Utils.m88286o(this.f93168b, i10, clsM88279h10.getSimpleName() + " must include generic type (e.g., " + clsM88279h10.getSimpleName() + "<String>)", new Object[0]);
            }
            Headers headersM84284of = Headers.m84284of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", interfaceC20264q.encoding());
            if (!Iterable.class.isAssignableFrom(clsM88279h10)) {
                if (!clsM88279h10.isArray()) {
                    if (MultipartBody.Part.class.isAssignableFrom(clsM88279h10)) {
                        throw Utils.m88286o(this.f93168b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC18126p.i(this.f93168b, i10, headersM84284of, this.f93167a.m88397g(type, annotationArr, this.f93169c));
                }
                Class<?> clsM88375a = m88375a(clsM88279h10.getComponentType());
                if (MultipartBody.Part.class.isAssignableFrom(clsM88375a)) {
                    throw Utils.m88286o(this.f93168b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC18126p.i(this.f93168b, i10, headersM84284of, this.f93167a.m88397g(clsM88375a, annotationArr, this.f93169c)).m88341b();
            }
            if (type instanceof ParameterizedType) {
                Type typeM88278g6 = Utils.m88278g(0, (ParameterizedType) type);
                if (MultipartBody.Part.class.isAssignableFrom(Utils.m88279h(typeM88278g6))) {
                    throw Utils.m88286o(this.f93168b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC18126p.i(this.f93168b, i10, headersM84284of, this.f93167a.m88397g(typeM88278g6, annotationArr, this.f93169c)).m88342c();
            }
            throw Utils.m88286o(this.f93168b, i10, clsM88279h10.getSimpleName() + " must include generic type (e.g., " + clsM88279h10.getSimpleName() + "<String>)", new Object[0]);
        }

        /* JADX INFO: renamed from: i */
        public final void m88383i(int i10, String str) {
            if (!f93166y.matcher(str).matches()) {
                throw Utils.m88286o(this.f93168b, i10, "@Path parameter name must match %s. Found: %s", f93165x.pattern(), str);
            }
            if (!this.f93187u.contains(str)) {
                throw Utils.m88286o(this.f93168b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f93184r, str);
            }
        }

        /* JADX INFO: renamed from: j */
        public final void m88384j(int i10, Type type) {
            if (Utils.m88281j(type)) {
                throw Utils.m88286o(this.f93168b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public C18131u(a aVar) {
        this.f93154a = aVar.f93168b;
        this.f93155b = aVar.f93167a.f93195c;
        this.f93156c = aVar.f93180n;
        this.f93157d = aVar.f93184r;
        this.f93158e = aVar.f93185s;
        this.f93159f = aVar.f93186t;
        this.f93160g = aVar.f93181o;
        this.f93161h = aVar.f93182p;
        this.f93162i = aVar.f93183q;
        this.f93163j = aVar.f93188v;
        this.f93164k = aVar.f93189w;
    }

    /* JADX INFO: renamed from: b */
    public static C18131u m88373b(C18133w c18133w, Method method) {
        return new a(c18133w, method).m88377b();
    }

    /* JADX INFO: renamed from: a */
    public Request m88374a(Object[] objArr) throws IOException {
        AbstractC18126p<?>[] abstractC18126pArr = this.f93163j;
        int length = objArr.length;
        if (length != abstractC18126pArr.length) {
            C18130t.m88372a("Argument count (", length, ") doesn't match expected count (", abstractC18126pArr.length, ")");
            return null;
        }
        C18129s c18129s = new C18129s(this.f93156c, this.f93155b, this.f93157d, this.f93158e, this.f93159f, this.f93160g, this.f93161h, this.f93162i);
        if (this.f93164k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            abstractC18126pArr[i10].mo88340a(c18129s, objArr[i10]);
        }
        return c18129s.m88369k().tag(C18122l.class, new C18122l(this.f93154a, arrayList)).build();
    }
}
