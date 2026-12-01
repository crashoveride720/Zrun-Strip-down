package p744y1;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import p490n6.C16412h0;

/* JADX INFO: renamed from: y1.b */
/* JADX INFO: loaded from: classes.dex */
public class C20378b {

    /* JADX INFO: renamed from: y1.b$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo96090a(T t10, Rect rect);
    }

    /* JADX INFO: renamed from: y1.b$b */
    public interface b<T, V> {
        /* JADX INFO: renamed from: a */
        V mo96092a(T t10, int i10);

        /* JADX INFO: renamed from: b */
        int mo96093b(T t10);
    }

    /* JADX INFO: renamed from: y1.b$c */
    public static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a */
        public final Rect f100422a = new Rect();

        /* JADX INFO: renamed from: b */
        public final Rect f100423b = new Rect();

        /* JADX INFO: renamed from: c */
        public final boolean f100424c;

        /* JADX INFO: renamed from: d */
        public final a<T> f100425d;

        public c(boolean z10, a<T> aVar) {
            this.f100424c = z10;
            this.f100425d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            Rect rect = this.f100422a;
            Rect rect2 = this.f100423b;
            this.f100425d.mo96090a(t10, rect);
            this.f100425d.mo96090a(t11, rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            if (i12 < i13) {
                return this.f100424c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f100424c ? -1 : 1;
            }
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.right;
            int i17 = rect2.right;
            if (i16 < i17) {
                return this.f100424c ? 1 : -1;
            }
            if (i16 > i17) {
                return this.f100424c ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m96096a(int i10, Rect rect, Rect rect2, Rect rect3) {
        boolean zM96097b = m96097b(i10, rect, rect2);
        if (m96097b(i10, rect, rect3) || !zM96097b) {
            return false;
        }
        return !m96105j(i10, rect, rect3) || i10 == 17 || i10 == 66 || m96106k(i10, rect, rect2) < m96108m(i10, rect, rect3);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m96097b(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: c */
    public static <L, T> T m96098c(L l10, b<L, T> bVar, a<T> aVar, T t10, Rect rect, int i10) {
        Rect rect2 = new Rect(rect);
        if (i10 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i10 != 130) {
                C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return null;
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo96093b = bVar.mo96093b(l10);
        Rect rect3 = new Rect();
        T t11 = null;
        for (int i11 = 0; i11 < iMo96093b; i11++) {
            T tMo96092a = bVar.mo96092a(l10, i11);
            if (tMo96092a != t10) {
                aVar.mo96090a(tMo96092a, rect3);
                if (m96103h(i10, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t11 = tMo96092a;
                }
            }
        }
        return t11;
    }

    /* JADX INFO: renamed from: d */
    public static <L, T> T m96099d(L l10, b<L, T> bVar, a<T> aVar, T t10, int i10, boolean z10, boolean z11) {
        int iMo96093b = bVar.mo96093b(l10);
        ArrayList arrayList = new ArrayList(iMo96093b);
        for (int i11 = 0; i11 < iMo96093b; i11++) {
            arrayList.add(bVar.mo96092a(l10, i11));
        }
        Collections.sort(arrayList, new c(z10, aVar));
        if (i10 == 1) {
            return (T) m96101f(t10, arrayList, z11);
        }
        if (i10 == 2) {
            return (T) m96100e(t10, arrayList, z11);
        }
        C16412h0.m82600a("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m96100e(T t10, ArrayList<T> arrayList, boolean z10) {
        int size = arrayList.size();
        int iLastIndexOf = (t10 == null ? -1 : arrayList.lastIndexOf(t10)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m96101f(T t10, ArrayList<T> arrayList, boolean z10) {
        int size = arrayList.size();
        int iIndexOf = (t10 == null ? size : arrayList.indexOf(t10)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* JADX INFO: renamed from: g */
    public static int m96102g(int i10, int i11) {
        return (i10 * 13 * i10) + (i11 * i11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m96103h(int i10, Rect rect, Rect rect2, Rect rect3) {
        if (!m96104i(rect, rect2, i10)) {
            return false;
        }
        if (m96104i(rect, rect3, i10) && !m96096a(i10, rect, rect2, rect3)) {
            return !m96096a(i10, rect, rect3, rect2) && m96102g(m96106k(i10, rect, rect2), m96110o(i10, rect, rect2)) < m96102g(m96106k(i10, rect, rect3), m96110o(i10, rect, rect3));
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m96104i(Rect rect, Rect rect2, int i10) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        }
        if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        }
        if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        }
        if (i10 != 130) {
            C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            return false;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m96105j(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left >= rect2.right;
        }
        if (i10 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i10 == 66) {
            return rect.right <= rect2.left;
        }
        if (i10 == 130) {
            return rect.bottom <= rect2.top;
        }
        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static int m96106k(int i10, Rect rect, Rect rect2) {
        return Math.max(0, m96107l(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: l */
    public static int m96107l(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left - rect2.right;
        }
        if (i10 == 33) {
            return rect.top - rect2.bottom;
        }
        if (i10 == 66) {
            return rect2.left - rect.right;
        }
        if (i10 == 130) {
            return rect2.top - rect.bottom;
        }
        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public static int m96108m(int i10, Rect rect, Rect rect2) {
        return Math.max(1, m96109n(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: n */
    public static int m96109n(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left - rect2.left;
        }
        if (i10 == 33) {
            return rect.top - rect2.top;
        }
        if (i10 == 66) {
            return rect2.right - rect.right;
        }
        if (i10 == 130) {
            return rect2.bottom - rect.bottom;
        }
        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public static int m96110o(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
