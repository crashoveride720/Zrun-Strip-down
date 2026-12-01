package pa;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: pa.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C17441j {

    /* JADX INFO: renamed from: a */
    public final Object f88998a;

    public /* synthetic */ C17441j(Object obj) {
        this.f88998a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17441j m85294a(Object obj) {
        return new C17441j(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Object m85295b(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85296c(Object obj, Object obj2) {
        return (obj2 instanceof C17441j) && C15526s.m79938b(obj, ((C17441j) obj2).m85299f());
    }

    /* JADX INFO: renamed from: d */
    public static int m85297d(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static String m85298e(Object obj) {
        return "RequestGroup(value=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m85296c(this.f88998a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object m85299f() {
        return this.f88998a;
    }

    public int hashCode() {
        return m85297d(this.f88998a);
    }

    public String toString() {
        return m85298e(this.f88998a);
    }
}
