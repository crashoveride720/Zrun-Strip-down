package p345g4;

import androidx.media3.common.C1072a;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p567q2.C17549a0;

/* JADX INFO: renamed from: g4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13837k {
    /* JADX INFO: renamed from: a */
    public static String m73481a(C1072a c1072a) {
        String str = c1072a.f4704o;
        if (C17549a0.m85626o(str)) {
            return "video/mp4";
        }
        if (C17549a0.m85623l(str)) {
            return "audio/mp4";
        }
        if (!C17549a0.m85624m(str)) {
            return "application/mp4";
        }
        if (Objects.equals(str, "image/heic")) {
            return "image/heif";
        }
        return Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4";
    }

    /* JADX INFO: renamed from: b */
    public static String m73482b(List<C13849w> list) {
        Iterator<C13849w> it = list.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().f77020a.f76991g.f4704o;
            if (C17549a0.m85626o(str2)) {
                return "video/mp4";
            }
            if (C17549a0.m85623l(str2)) {
                z10 = true;
            } else if (C17549a0.m85624m(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z10) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }
}
