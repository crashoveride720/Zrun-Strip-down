package pa;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: pa.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C17437f {

    /* JADX INFO: renamed from: a */
    public final String f88995a;

    public /* synthetic */ C17437f(String str) {
        this.f88995a = str;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17437f m85275a(String str) {
        return new C17437f(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m85276b(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85277c(String str, Object obj) {
        return (obj instanceof C17437f) && C15526s.m79938b(str, ((C17437f) obj).m85280f());
    }

    /* JADX INFO: renamed from: d */
    public static int m85278d(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static String m85279e(String str) {
        return "DownloadFileName(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m85277c(this.f88995a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String m85280f() {
        return this.f88995a;
    }

    public int hashCode() {
        return m85278d(this.f88995a);
    }

    public String toString() {
        return m85279e(this.f88995a);
    }
}
