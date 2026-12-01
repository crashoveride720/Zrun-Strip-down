package pa;

import java.io.File;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: pa.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C17435d {

    /* JADX INFO: renamed from: a */
    public final String f88993a;

    public /* synthetic */ C17435d(String str) {
        this.f88993a = str;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17435d m85264a(String str) {
        return new C17435d(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m85265b(File file) {
        file.getClass();
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        return m85266c(absolutePath);
    }

    /* JADX INFO: renamed from: c */
    public static String m85266c(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m85267d(String str, Object obj) {
        return (obj instanceof C17435d) && C15526s.m79938b(str, ((C17435d) obj).m85270g());
    }

    /* JADX INFO: renamed from: e */
    public static int m85268e(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static String m85269f(String str) {
        return "DownloadFileDir(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m85267d(this.f88993a, obj);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String m85270g() {
        return this.f88993a;
    }

    public int hashCode() {
        return m85268e(this.f88993a);
    }

    public String toString() {
        return m85269f(this.f88993a);
    }
}
