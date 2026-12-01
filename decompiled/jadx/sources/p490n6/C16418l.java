package p490n6;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p348g7.C13875c;
import p765yn.C20795m0;

/* JADX INFO: renamed from: n6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C16418l {

    /* JADX INFO: renamed from: b */
    public static final b f85774b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final C16418l f85775c = new a().m82634a();

    /* JADX INFO: renamed from: a */
    public final Map<c<?>, Object> f85776a;

    public C16418l(Map<c<?>, ? extends Object> map) {
        this.f85776a = map;
    }

    /* JADX INFO: renamed from: b */
    public final Map<c<?>, Object> m82631b() {
        return this.f85776a;
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m82632c(c<T> cVar) {
        return (T) this.f85776a.get(cVar);
    }

    /* JADX INFO: renamed from: d */
    public final a m82633d() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C16418l) && C15526s.m79938b(this.f85776a, ((C16418l) obj).f85776a);
    }

    public int hashCode() {
        return this.f85776a.hashCode();
    }

    public String toString() {
        return "Extras(data=" + this.f85776a + ')';
    }

    /* JADX INFO: renamed from: n6.l$c */
    public static final class c<T> {

        /* JADX INFO: renamed from: b */
        public static final a f85778b = new a(null);

        /* JADX INFO: renamed from: a */
        public final T f85779a;

        public c(T t10) {
            this.f85779a = t10;
        }

        /* JADX INFO: renamed from: a */
        public final T m82636a() {
            return this.f85779a;
        }

        /* JADX INFO: renamed from: n6.l$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }
    }

    /* JADX INFO: renamed from: n6.l$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    public /* synthetic */ C16418l(Map map, C15509j c15509j) {
        this(map);
    }

    /* JADX INFO: renamed from: n6.l$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Map<c<?>, Object> f85777a;

        public a(C16418l c16418l) {
            this.f85777a = C20795m0.m97658x(c16418l.f85776a);
        }

        /* JADX INFO: renamed from: a */
        public final C16418l m82634a() {
            return new C16418l(C13875c.m73621d(this.f85777a), null);
        }

        /* JADX INFO: renamed from: b */
        public final <T> a m82635b(c<T> cVar, T t10) {
            Map<c<?>, Object> map = this.f85777a;
            if (t10 != null) {
                map.put(cVar, t10);
                return this;
            }
            map.remove(cVar);
            return this;
        }

        public a(Map<c<?>, ? extends Object> map) {
            this.f85777a = C20795m0.m97658x(map);
        }

        public a() {
            this.f85777a = new LinkedHashMap();
        }
    }
}
