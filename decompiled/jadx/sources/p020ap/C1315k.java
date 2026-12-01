package p020ap;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ap.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C1315k<T> {

    /* JADX INFO: renamed from: b */
    public static final b f6202b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final c f6203c = new c();

    /* JADX INFO: renamed from: a */
    public final Object f6204a;

    /* JADX INFO: renamed from: ap.k$a */
    public static final class a extends c {

        /* JADX INFO: renamed from: a */
        public final Throwable f6205a;

        public a(Throwable th2) {
            this.f6205a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && C15526s.m79938b(this.f6205a, ((a) obj).f6205a);
        }

        public int hashCode() {
            Throwable th2 = this.f6205a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // p020ap.C1315k.c
        public String toString() {
            return "Closed(" + this.f6205a + ')';
        }
    }

    /* JADX INFO: renamed from: ap.k$c */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    public /* synthetic */ C1315k(Object obj) {
        this.f6204a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C1315k m7106b(Object obj) {
        return new C1315k(obj);
    }

    /* JADX INFO: renamed from: c */
    public static <T> Object m7107c(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7108d(Object obj, Object obj2) {
        return (obj2 instanceof C1315k) && C15526s.m79938b(obj, ((C1315k) obj2).m7116l());
    }

    /* JADX INFO: renamed from: e */
    public static final Throwable m7109e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f6205a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final T m7110f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static int m7111g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m7112h(Object obj) {
        return obj instanceof a;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m7113i(Object obj) {
        return obj instanceof c;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m7114j(Object obj) {
        return !(obj instanceof c);
    }

    /* JADX INFO: renamed from: k */
    public static String m7115k(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m7108d(this.f6204a, obj);
    }

    public int hashCode() {
        return m7111g(this.f6204a);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object m7116l() {
        return this.f6204a;
    }

    public String toString() {
        return m7115k(this.f6204a);
    }

    /* JADX INFO: renamed from: ap.k$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final <E> Object m7117a(Throwable th2) {
            return C1315k.m7107c(new a(th2));
        }

        /* JADX INFO: renamed from: b */
        public final <E> Object m7118b() {
            return C1315k.m7107c(C1315k.f6203c);
        }

        /* JADX INFO: renamed from: c */
        public final <E> Object m7119c(E e10) {
            return C1315k.m7107c(e10);
        }

        public b() {
        }
    }
}
