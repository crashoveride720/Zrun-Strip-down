package p631t2;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: t2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C18642w {

    /* JADX INFO: renamed from: b */
    public static int f94543b = 0;

    /* JADX INFO: renamed from: c */
    public static boolean f94544c = true;

    /* JADX INFO: renamed from: a */
    public static final Object f94542a = new Object();

    /* JADX INFO: renamed from: d */
    public static a f94545d = a.f94546a;

    /* JADX INFO: renamed from: t2.w$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f94546a = new C21777a();

        /* JADX INFO: renamed from: t2.w$a$a, reason: collision with other inner class name */
        public class C21777a implements a {
            @Override // p631t2.C18642w.a
            /* JADX INFO: renamed from: a */
            public void mo90346a(String str, String str2, Throwable th2) {
                Log.d(str, C18642w.m90336a(str2, th2));
            }

            @Override // p631t2.C18642w.a
            /* JADX INFO: renamed from: b */
            public void mo90347b(String str, String str2, Throwable th2) {
                Log.w(str, C18642w.m90336a(str2, th2));
            }

            @Override // p631t2.C18642w.a
            /* JADX INFO: renamed from: c */
            public void mo90348c(String str, String str2, Throwable th2) {
                Log.e(str, C18642w.m90336a(str2, th2));
            }

            @Override // p631t2.C18642w.a
            /* JADX INFO: renamed from: d */
            public void mo90349d(String str, String str2, Throwable th2) {
                Log.i(str, C18642w.m90336a(str2, th2));
            }
        }

        /* JADX INFO: renamed from: a */
        void mo90346a(String str, String str2, Throwable th2);

        /* JADX INFO: renamed from: b */
        void mo90347b(String str, String str2, Throwable th2);

        /* JADX INFO: renamed from: c */
        void mo90348c(String str, String str2, Throwable th2);

        /* JADX INFO: renamed from: d */
        void mo90349d(String str, String str2, Throwable th2);
    }

    /* JADX INFO: renamed from: a */
    public static String m90336a(String str, Throwable th2) {
        String strM90341f = m90341f(th2);
        if (TextUtils.isEmpty(strM90341f)) {
            return str;
        }
        return str + "\n  " + strM90341f.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: b */
    public static void m90337b(String str, String str2) {
        synchronized (f94542a) {
            try {
                if (f94543b == 0) {
                    f94545d.mo90346a(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m90338c(String str, String str2, Throwable th2) {
        synchronized (f94542a) {
            try {
                if (f94543b == 0) {
                    f94545d.mo90346a(str, str2, th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m90339d(String str, String str2) {
        synchronized (f94542a) {
            try {
                if (f94543b <= 3) {
                    f94545d.mo90348c(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m90340e(String str, String str2, Throwable th2) {
        synchronized (f94542a) {
            try {
                if (f94543b <= 3) {
                    f94545d.mo90348c(str, str2, th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m90341f(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        synchronized (f94542a) {
            try {
                if (m90343h(th2)) {
                    return "UnknownHostException (no network)";
                }
                if (f94544c) {
                    return Log.getStackTraceString(th2).trim().replace("\t", "    ");
                }
                return th2.getMessage();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m90342g(String str, String str2) {
        synchronized (f94542a) {
            try {
                if (f94543b <= 1) {
                    f94545d.mo90349d(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m90343h(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof UnknownHostException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m90344i(String str, String str2) {
        synchronized (f94542a) {
            try {
                if (f94543b <= 2) {
                    f94545d.mo90347b(str, str2, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m90345j(String str, String str2, Throwable th2) {
        synchronized (f94542a) {
            try {
                if (f94543b <= 2) {
                    f94545d.mo90347b(str, str2, th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
