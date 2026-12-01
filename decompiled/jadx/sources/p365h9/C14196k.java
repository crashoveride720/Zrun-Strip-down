package p365h9;

import android.text.TextUtils;
import com.baidu.p057b.C3582i;
import java.util.Collection;
import p490n6.C16412h0;

/* JADX INFO: renamed from: h9.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C14196k {
    /* JADX INFO: renamed from: a */
    public static void m74653a(boolean z10, String str) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m74654b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C16412h0.m82600a("Must not be null or empty");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static <T extends Collection<Y>, Y> T m74655c(T t10) {
        if (!t10.isEmpty()) {
            return t10;
        }
        C16412h0.m82600a("Must not be empty.");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m74656d(T t10) {
        return (T) m74657e(t10, "Argument must not be null");
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m74657e(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        C3582i.m15514a(str);
        return null;
    }
}
