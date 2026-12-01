package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: retrofit2.p */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18126p<T> {

    /* JADX INFO: renamed from: retrofit2.p$a */
    public class a extends AbstractC18126p<Iterable<T>> {
        public a() {
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC18126p.this.mo88340a(c18129s, it.next());
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$b */
    public class b extends AbstractC18126p<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                AbstractC18126p.this.mo88340a(c18129s, Array.get(obj, i10));
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$c */
    public static final class c<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final Method f93092a;

        /* JADX INFO: renamed from: b */
        public final int f93093b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18116f<T, RequestBody> f93094c;

        public c(Method method, int i10, InterfaceC18116f<T, RequestBody> interfaceC18116f) {
            this.f93092a = method;
            this.f93093b = i10;
            this.f93094c = interfaceC18116f;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) {
            if (t10 == null) {
                throw Utils.m88286o(this.f93092a, this.f93093b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c18129s.m88370l(this.f93094c.convert(t10));
            } catch (IOException e10) {
                throw Utils.m88287p(this.f93092a, e10, this.f93093b, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$d */
    public static final class d<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final String f93095a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18116f<T, String> f93096b;

        /* JADX INFO: renamed from: c */
        public final boolean f93097c;

        public d(String str, InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f93095a = str;
            this.f93096b = interfaceC18116f;
            this.f93097c = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f93096b.convert(t10)) == null) {
                return;
            }
            c18129s.m88361a(this.f93095a, strConvert, this.f93097c);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$e */
    public static final class e<T> extends AbstractC18126p<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f93098a;

        /* JADX INFO: renamed from: b */
        public final int f93099b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18116f<T, String> f93100c;

        /* JADX INFO: renamed from: d */
        public final boolean f93101d;

        public e(Method method, int i10, InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            this.f93098a = method;
            this.f93099b = i10;
            this.f93100c = interfaceC18116f;
            this.f93101d = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.m88286o(this.f93098a, this.f93099b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.m88286o(this.f93098a, this.f93099b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.m88286o(this.f93098a, this.f93099b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f93100c.convert(value);
                if (strConvert == null) {
                    throw Utils.m88286o(this.f93098a, this.f93099b, "Field map value '" + value + "' converted to null by " + this.f93100c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c18129s.m88361a(key, strConvert, this.f93101d);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$f */
    public static final class f<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final String f93102a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18116f<T, String> f93103b;

        public f(String str, InterfaceC18116f<T, String> interfaceC18116f) {
            Objects.requireNonNull(str, "name == null");
            this.f93102a = str;
            this.f93103b = interfaceC18116f;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f93103b.convert(t10)) == null) {
                return;
            }
            c18129s.m88362b(this.f93102a, strConvert);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$g */
    public static final class g<T> extends AbstractC18126p<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f93104a;

        /* JADX INFO: renamed from: b */
        public final int f93105b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18116f<T, String> f93106c;

        public g(Method method, int i10, InterfaceC18116f<T, String> interfaceC18116f) {
            this.f93104a = method;
            this.f93105b = i10;
            this.f93106c = interfaceC18116f;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.m88286o(this.f93104a, this.f93105b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.m88286o(this.f93104a, this.f93105b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.m88286o(this.f93104a, this.f93105b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                c18129s.m88362b(key, this.f93106c.convert(value));
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$h */
    public static final class h extends AbstractC18126p<Headers> {

        /* JADX INFO: renamed from: a */
        public final Method f93107a;

        /* JADX INFO: renamed from: b */
        public final int f93108b;

        public h(Method method, int i10) {
            this.f93107a = method;
            this.f93108b = i10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Headers headers) {
            if (headers == null) {
                throw Utils.m88286o(this.f93107a, this.f93108b, "Headers parameter must not be null.", new Object[0]);
            }
            c18129s.m88363c(headers);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$i */
    public static final class i<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final Method f93109a;

        /* JADX INFO: renamed from: b */
        public final int f93110b;

        /* JADX INFO: renamed from: c */
        public final Headers f93111c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18116f<T, RequestBody> f93112d;

        public i(Method method, int i10, Headers headers, InterfaceC18116f<T, RequestBody> interfaceC18116f) {
            this.f93109a = method;
            this.f93110b = i10;
            this.f93111c = headers;
            this.f93112d = interfaceC18116f;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) {
            if (t10 == null) {
                return;
            }
            try {
                c18129s.m88364d(this.f93111c, this.f93112d.convert(t10));
            } catch (IOException e10) {
                throw Utils.m88286o(this.f93109a, this.f93110b, "Unable to convert " + t10 + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$j */
    public static final class j<T> extends AbstractC18126p<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f93113a;

        /* JADX INFO: renamed from: b */
        public final int f93114b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18116f<T, RequestBody> f93115c;

        /* JADX INFO: renamed from: d */
        public final String f93116d;

        public j(Method method, int i10, InterfaceC18116f<T, RequestBody> interfaceC18116f, String str) {
            this.f93113a = method;
            this.f93114b = i10;
            this.f93115c = interfaceC18116f;
            this.f93116d = str;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.m88286o(this.f93113a, this.f93114b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.m88286o(this.f93113a, this.f93114b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.m88286o(this.f93113a, this.f93114b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                c18129s.m88364d(Headers.m84284of("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f93116d), this.f93115c.convert(value));
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$k */
    public static final class k<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final Method f93117a;

        /* JADX INFO: renamed from: b */
        public final int f93118b;

        /* JADX INFO: renamed from: c */
        public final String f93119c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18116f<T, String> f93120d;

        /* JADX INFO: renamed from: e */
        public final boolean f93121e;

        public k(Method method, int i10, String str, InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            this.f93117a = method;
            this.f93118b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f93119c = str;
            this.f93120d = interfaceC18116f;
            this.f93121e = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) throws IOException {
            if (t10 != null) {
                c18129s.m88366f(this.f93119c, this.f93120d.convert(t10), this.f93121e);
                return;
            }
            throw Utils.m88286o(this.f93117a, this.f93118b, "Path parameter \"" + this.f93119c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$l */
    public static final class l<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final String f93122a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18116f<T, String> f93123b;

        /* JADX INFO: renamed from: c */
        public final boolean f93124c;

        public l(String str, InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f93122a = str;
            this.f93123b = interfaceC18116f;
            this.f93124c = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f93123b.convert(t10)) == null) {
                return;
            }
            c18129s.m88367g(this.f93122a, strConvert, this.f93124c);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$m */
    public static final class m<T> extends AbstractC18126p<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f93125a;

        /* JADX INFO: renamed from: b */
        public final int f93126b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18116f<T, String> f93127c;

        /* JADX INFO: renamed from: d */
        public final boolean f93128d;

        public m(Method method, int i10, InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            this.f93125a = method;
            this.f93126b = i10;
            this.f93127c = interfaceC18116f;
            this.f93128d = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.m88286o(this.f93125a, this.f93126b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.m88286o(this.f93125a, this.f93126b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.m88286o(this.f93125a, this.f93126b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f93127c.convert(value);
                if (strConvert == null) {
                    throw Utils.m88286o(this.f93125a, this.f93126b, "Query map value '" + value + "' converted to null by " + this.f93127c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c18129s.m88367g(key, strConvert, this.f93128d);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$n */
    public static final class n<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18116f<T, String> f93129a;

        /* JADX INFO: renamed from: b */
        public final boolean f93130b;

        public n(InterfaceC18116f<T, String> interfaceC18116f, boolean z10) {
            this.f93129a = interfaceC18116f;
            this.f93130b = z10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            c18129s.m88367g(this.f93129a.convert(t10), null, this.f93130b);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$o */
    public static final class o extends AbstractC18126p<MultipartBody.Part> {

        /* JADX INFO: renamed from: a */
        public static final o f93131a = new o();

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo88340a(C18129s c18129s, MultipartBody.Part part) {
            if (part != null) {
                c18129s.m88365e(part);
            }
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$p */
    public static final class p extends AbstractC18126p<Object> {

        /* JADX INFO: renamed from: a */
        public final Method f93132a;

        /* JADX INFO: renamed from: b */
        public final int f93133b;

        public p(Method method, int i10) {
            this.f93132a = method;
            this.f93133b = i10;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, Object obj) {
            if (obj == null) {
                throw Utils.m88286o(this.f93132a, this.f93133b, "@Url parameter is null.", new Object[0]);
            }
            c18129s.m88371m(obj);
        }
    }

    /* JADX INFO: renamed from: retrofit2.p$q */
    public static final class q<T> extends AbstractC18126p<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f93134a;

        public q(Class<T> cls) {
            this.f93134a = cls;
        }

        @Override // retrofit2.AbstractC18126p
        /* JADX INFO: renamed from: a */
        public void mo88340a(C18129s c18129s, T t10) {
            c18129s.m88368h(this.f93134a, t10);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo88340a(C18129s c18129s, T t10) throws IOException;

    /* JADX INFO: renamed from: b */
    public final AbstractC18126p<Object> m88341b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC18126p<Iterable<T>> m88342c() {
        return new a();
    }
}
