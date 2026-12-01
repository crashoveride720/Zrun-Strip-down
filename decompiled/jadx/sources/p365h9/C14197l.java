package p365h9;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import p302e9.AbstractC13310a;
import p490n6.C16412h0;
import p624s8.InterfaceC18429m;

/* JADX INFO: renamed from: h9.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C14197l {

    /* JADX INFO: renamed from: a */
    public static final char[] f78320a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: b */
    public static final char[] f78321b = new char[64];

    /* JADX INFO: renamed from: c */
    public static volatile Handler f78322c;

    /* JADX INFO: renamed from: h9.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78323a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f78323a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78323a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78323a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f78323a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f78323a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m74658a() {
        if (m74676s()) {
            return;
        }
        C16412h0.m82600a("You must call this method on a background thread");
    }

    /* JADX INFO: renamed from: b */
    public static void m74659b() {
        if (m74677t()) {
            return;
        }
        C16412h0.m82600a("You must call this method on the main thread");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74660c(AbstractC13310a<?> abstractC13310a, AbstractC13310a<?> abstractC13310a2) {
        if (abstractC13310a == null) {
            return abstractC13310a2 == null;
        }
        return abstractC13310a.m71587H(abstractC13310a2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m74661d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj instanceof InterfaceC18429m ? ((InterfaceC18429m) obj).m89423a(obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m74662e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: f */
    public static String m74663f(byte[] bArr, char[] cArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            char[] cArr2 = f78320a;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: g */
    public static <T> Queue<T> m74664g(int i10) {
        return new ArrayDeque(i10);
    }

    /* JADX INFO: renamed from: h */
    public static int m74665h(int i10, int i11, Bitmap.Config config) {
        return i10 * i11 * m74667j(config);
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: i */
    public static int m74666i(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        StringBuilder sb2 = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb2.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb2.append("[");
        sb2.append(width);
        sb2.append("x");
        sb2.append(height);
        sb2.append("] ");
        sb2.append(config);
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public static int m74667j(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i10 = a.f78323a[config.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                return i10 != 4 ? 4 : 8;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: k */
    public static <T> List<T> m74668k(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t10 : collection) {
            if (t10 != null) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static Handler m74669l() {
        if (f78322c == null) {
            synchronized (C14197l.class) {
                try {
                    if (f78322c == null) {
                        f78322c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f78322c;
    }

    /* JADX INFO: renamed from: m */
    public static int m74670m(float f10) {
        return m74671n(f10, 17);
    }

    /* JADX INFO: renamed from: n */
    public static int m74671n(float f10, int i10) {
        return m74673p(Float.floatToIntBits(f10), i10);
    }

    /* JADX INFO: renamed from: o */
    public static int m74672o(int i10) {
        return m74673p(i10, 17);
    }

    /* JADX INFO: renamed from: p */
    public static int m74673p(int i10, int i11) {
        return (i11 * 31) + i10;
    }

    /* JADX INFO: renamed from: q */
    public static int m74674q(Object obj, int i10) {
        return m74673p(obj == null ? 0 : obj.hashCode(), i10);
    }

    /* JADX INFO: renamed from: r */
    public static int m74675r(boolean z10, int i10) {
        return m74673p(z10 ? 1 : 0, i10);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m74676s() {
        return !m74677t();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m74677t() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: u */
    public static boolean m74678u(int i10) {
        return i10 > 0 || i10 == Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m74679v(int i10, int i11) {
        return m74678u(i10) && m74678u(i11);
    }

    /* JADX INFO: renamed from: w */
    public static void m74680w(Runnable runnable) {
        m74669l().post(runnable);
    }

    /* JADX INFO: renamed from: x */
    public static void m74681x(Runnable runnable) {
        m74669l().removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: y */
    public static String m74682y(byte[] bArr) {
        String strM74663f;
        char[] cArr = f78321b;
        synchronized (cArr) {
            strM74663f = m74663f(bArr, cArr);
        }
        return strM74663f;
    }
}
