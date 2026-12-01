package pa;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: pa.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C17432a {

    /* JADX INFO: renamed from: a */
    public final String f88990a;

    /* JADX INFO: renamed from: a */
    public static boolean m85250a(String str, Object obj) {
        return (obj instanceof C17432a) && C15526s.m79938b(str, ((C17432a) obj).m85253d());
    }

    /* JADX INFO: renamed from: b */
    public static int m85251b(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public static String m85252c(String str) {
        return "CacheKey(value=" + str + ')';
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String m85253d() {
        return this.f88990a;
    }

    public boolean equals(Object obj) {
        return m85250a(this.f88990a, obj);
    }

    public int hashCode() {
        return m85251b(this.f88990a);
    }

    public String toString() {
        return m85252c(this.f88990a);
    }
}
