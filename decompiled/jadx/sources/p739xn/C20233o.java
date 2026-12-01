package p739xn;

import java.io.Serializable;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xn.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C20233o<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final a f100018b = new a(null);

    /* JADX INFO: renamed from: a */
    public final Object f100019a;

    /* JADX INFO: renamed from: xn.o$b */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a */
        public final Throwable f100020a;

        public b(Throwable th2) {
            th2.getClass();
            this.f100020a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && C15526s.m79938b(this.f100020a, ((b) obj).f100020a);
        }

        public int hashCode() {
            return this.f100020a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f100020a + ')';
        }
    }

    public /* synthetic */ C20233o(Object obj) {
        this.f100019a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C20233o m95610a(Object obj) {
        return new C20233o(obj);
    }

    /* JADX INFO: renamed from: b */
    public static <T> Object m95611b(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m95612c(Object obj, Object obj2) {
        return (obj2 instanceof C20233o) && C15526s.m79938b(obj, ((C20233o) obj2).m95619j());
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m95613d(Object obj, Object obj2) {
        return C15526s.m79938b(obj, obj2);
    }

    /* JADX INFO: renamed from: e */
    public static final Throwable m95614e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f100020a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m95615f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m95616g(Object obj) {
        return obj instanceof b;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m95617h(Object obj) {
        return !(obj instanceof b);
    }

    /* JADX INFO: renamed from: i */
    public static String m95618i(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m95612c(this.f100019a, obj);
    }

    public int hashCode() {
        return m95615f(this.f100019a);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object m95619j() {
        return this.f100019a;
    }

    public String toString() {
        return m95618i(this.f100019a);
    }

    /* JADX INFO: renamed from: xn.o$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
