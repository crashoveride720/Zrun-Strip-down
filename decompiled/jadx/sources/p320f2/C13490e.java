package p320f2;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: f2.e */
/* JADX INFO: loaded from: classes.dex */
public class C13490e {

    /* JADX INFO: renamed from: f2.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Set<int[]> m72186a() {
            return b.m72187a();
        }
    }

    /* JADX INFO: renamed from: f2.e$b */
    public static class b {
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: a */
        public static Set<int[]> m72187a() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.EMPTY_SET;
                }
                Set<int[]> set = (Set) objInvoke;
                Iterator<int[]> it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.EMPTY_SET;
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.EMPTY_SET;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Set<int[]> m72185a() {
        return Build.VERSION.SDK_INT >= 34 ? a.m72186a() : b.m72187a();
    }
}
