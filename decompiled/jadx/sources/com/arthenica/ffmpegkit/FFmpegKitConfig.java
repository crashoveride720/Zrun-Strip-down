package com.arthenica.ffmpegkit;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.SparseArray;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import p009a8.C0151e;
import p009a8.C0154h;
import p009a8.C0157k;
import p009a8.C0159m;
import p009a8.C0162p;
import p009a8.EnumC0153g;
import p009a8.EnumC0156j;
import p009a8.InterfaceC0152f;
import p009a8.InterfaceC0155i;
import p009a8.InterfaceC0160n;
import p009a8.InterfaceC0163q;
import p009a8.RunnableC0149c;
import p046c8.C2150a;

/* JADX INFO: loaded from: classes.dex */
public class FFmpegKitConfig {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f12135a;

    /* JADX INFO: renamed from: b */
    public static EnumC0153g f12136b;

    /* JADX INFO: renamed from: c */
    public static int f12137c;

    /* JADX INFO: renamed from: d */
    public static final Map<Long, InterfaceC0160n> f12138d;

    /* JADX INFO: renamed from: e */
    public static final List<InterfaceC0160n> f12139e;

    /* JADX INFO: renamed from: f */
    public static final Object f12140f;

    /* JADX INFO: renamed from: g */
    public static int f12141g;

    /* JADX INFO: renamed from: h */
    public static ExecutorService f12142h;

    /* JADX INFO: renamed from: i */
    public static InterfaceC0155i f12143i;

    /* JADX INFO: renamed from: j */
    public static InterfaceC0163q f12144j;

    /* JADX INFO: renamed from: k */
    public static InterfaceC0152f f12145k;

    /* JADX INFO: renamed from: l */
    public static final SparseArray<C2581c> f12146l;

    /* JADX INFO: renamed from: m */
    public static final SparseArray<C2581c> f12147m;

    /* JADX INFO: renamed from: n */
    public static EnumC0156j f12148n;

    /* JADX INFO: renamed from: com.arthenica.ffmpegkit.FFmpegKitConfig$a */
    public class C2579a extends LinkedHashMap<Long, InterfaceC0160n> {
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Long, InterfaceC0160n> entry) {
            return size() > FFmpegKitConfig.f12137c;
        }
    }

    /* JADX INFO: renamed from: com.arthenica.ffmpegkit.FFmpegKitConfig$b */
    public static /* synthetic */ class C2580b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12149a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12150b;

        static {
            int[] iArr = new int[EnumC0153g.values().length];
            f12150b = iArr;
            try {
                iArr[EnumC0153g.AV_LOG_QUIET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_FATAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_PANIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_STDERR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12150b[EnumC0153g.AV_LOG_VERBOSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[EnumC0156j.values().length];
            f12149a = iArr2;
            try {
                iArr2[EnumC0156j.NEVER_PRINT_LOGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12149a[EnumC0156j.PRINT_LOGS_WHEN_GLOBAL_CALLBACK_NOT_DEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12149a[EnumC0156j.PRINT_LOGS_WHEN_SESSION_CALLBACK_NOT_DEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12149a[EnumC0156j.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12149a[EnumC0156j.ALWAYS_PRINT_LOGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: renamed from: com.arthenica.ffmpegkit.FFmpegKitConfig$c */
    public static class C2581c {

        /* JADX INFO: renamed from: a */
        public final Integer f12151a;

        /* JADX INFO: renamed from: b */
        public final Uri f12152b;

        /* JADX INFO: renamed from: c */
        public final String f12153c;

        /* JADX INFO: renamed from: d */
        public final ContentResolver f12154d;

        /* JADX INFO: renamed from: e */
        public ParcelFileDescriptor f12155e;

        /* JADX INFO: renamed from: a */
        public ContentResolver m10943a() {
            return this.f12154d;
        }

        /* JADX INFO: renamed from: b */
        public String m10944b() {
            return this.f12153c;
        }

        /* JADX INFO: renamed from: c */
        public ParcelFileDescriptor m10945c() {
            return this.f12155e;
        }

        /* JADX INFO: renamed from: d */
        public Integer m10946d() {
            return this.f12151a;
        }

        /* JADX INFO: renamed from: e */
        public Uri m10947e() {
            return this.f12152b;
        }

        /* JADX INFO: renamed from: f */
        public void m10948f(ParcelFileDescriptor parcelFileDescriptor) {
            this.f12155e = parcelFileDescriptor;
        }
    }

    static {
        C2150a.m9146b("com.arthenica");
        Log.i("ffmpeg-kit", "Loading ffmpeg-kit.");
        C0157k.m771f(C0157k.m770e());
        f12135a = new AtomicInteger(1);
        f12136b = EnumC0153g.m761b(C0157k.m775j());
        f12141g = 10;
        f12142h = Executors.newFixedThreadPool(10);
        f12137c = 10;
        f12138d = new C2579a();
        f12139e = new LinkedList();
        f12140f = new Object();
        f12143i = null;
        f12144j = null;
        f12145k = null;
        f12146l = new SparseArray<>();
        f12147m = new SparseArray<>();
        f12148n = EnumC0156j.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED;
        Log.i("ffmpeg-kit", String.format("Loaded ffmpeg-kit-%s-%s-%s-%s.", C0157k.m777l(), C0157k.m768c(), C0157k.m778m(), C0157k.m769d()));
    }

    /* JADX INFO: renamed from: b */
    public static void m10932b(InterfaceC0160n interfaceC0160n) {
        synchronized (f12140f) {
            try {
                Map<Long, InterfaceC0160n> map = f12138d;
                if (!map.containsKey(Long.valueOf(interfaceC0160n.getSessionId()))) {
                    map.put(Long.valueOf(interfaceC0160n.getSessionId()), interfaceC0160n);
                    f12139e.add(interfaceC0160n);
                    m10935e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m10933c(String[] strArr) {
        if (strArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(" ");
            }
            sb2.append(strArr[i10]);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m10934d(C0151e c0151e) {
        c0151e.m748m(f12142h.submit(new RunnableC0149c(c0151e)));
    }

    private static native void disableNativeRedirection();

    /* JADX INFO: renamed from: e */
    public static void m10935e() {
        while (true) {
            List<InterfaceC0160n> list = f12139e;
            if (list.size() <= f12137c) {
                return;
            }
            try {
                InterfaceC0160n interfaceC0160nRemove = list.remove(0);
                if (interfaceC0160nRemove != null) {
                    f12138d.remove(Long.valueOf(interfaceC0160nRemove.getSessionId()));
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
    }

    private static native void enableNativeRedirection();

    /* JADX INFO: renamed from: f */
    public static void m10936f(C0151e c0151e) {
        c0151e.m749n();
        try {
            c0151e.m740e(new C0159m(nativeFFmpegExecute(c0151e.getSessionId(), c0151e.m744i())));
        } catch (Exception e10) {
            c0151e.m741f(e10);
            Log.w("ffmpeg-kit", String.format("FFmpeg execute failed: %s.%s", m10933c(c0151e.m744i()), C2150a.m9145a(e10)));
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m10937g() {
        return getNativeBuildDate();
    }

    private static native String getNativeBuildDate();

    private static native String getNativeFFmpegVersion();

    public static native int getNativeLogLevel();

    private static native String getNativeVersion();

    /* JADX INFO: renamed from: h */
    public static InterfaceC0152f m10938h() {
        return f12145k;
    }

    /* JADX INFO: renamed from: i */
    public static EnumC0156j m10939i() {
        return f12148n;
    }

    private static native void ignoreNativeSignal(int i10);

    /* JADX INFO: renamed from: j */
    public static InterfaceC0160n m10940j(long j10) {
        InterfaceC0160n interfaceC0160n;
        synchronized (f12140f) {
            interfaceC0160n = f12138d.get(Long.valueOf(j10));
        }
        return interfaceC0160n;
    }

    /* JADX INFO: renamed from: k */
    public static String m10941k() {
        return m10942l() ? String.format("%s-lts", getNativeVersion()) : getNativeVersion();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m10942l() {
        return AbiDetect.isNativeLTSBuild();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[PHI: r2
      0x005b: PHI (r2v1 a8.j) = (r2v0 a8.j), (r2v4 a8.j) binds: [B:10:0x0030, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    private static void log(long j10, int i10, byte[] bArr) {
        boolean z10;
        EnumC0153g enumC0153gM761b = EnumC0153g.m761b(i10);
        String str = new String(bArr);
        C0154h c0154h = new C0154h(j10, enumC0153gM761b, str);
        EnumC0156j enumC0156jMo738b = f12148n;
        if ((f12136b != EnumC0153g.AV_LOG_QUIET || i10 == EnumC0153g.AV_LOG_STDERR.m762c()) && i10 <= f12136b.m762c()) {
            InterfaceC0160n interfaceC0160nM10940j = m10940j(j10);
            boolean z11 = false;
            if (interfaceC0160nM10940j != null) {
                enumC0156jMo738b = interfaceC0160nM10940j.mo738b();
                interfaceC0160nM10940j.mo737a(c0154h);
                if (interfaceC0160nM10940j.mo739c() != null) {
                    try {
                        interfaceC0160nM10940j.mo739c().mo764a(c0154h);
                    } catch (Exception e10) {
                        Log.e("ffmpeg-kit", String.format("Exception thrown inside session log callback.%s", C2150a.m9145a(e10)));
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            InterfaceC0155i interfaceC0155i = f12143i;
            if (interfaceC0155i != null) {
                try {
                    interfaceC0155i.mo764a(c0154h);
                } catch (Exception e11) {
                    Log.e("ffmpeg-kit", String.format("Exception thrown inside global log callback.%s", C2150a.m9145a(e11)));
                }
                z11 = true;
            }
            int i11 = C2580b.f12149a[enumC0156jMo738b.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4 && (z11 || z10)) {
                            return;
                        }
                    } else if (z10) {
                        return;
                    }
                } else if (z11) {
                    return;
                }
                switch (C2580b.f12150b[enumC0153gM761b.ordinal()]) {
                    case 1:
                        break;
                    case 2:
                    case 3:
                        Log.d("ffmpeg-kit", str);
                        break;
                    case 4:
                        Log.i("ffmpeg-kit", str);
                        break;
                    case 5:
                        Log.w("ffmpeg-kit", str);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        Log.e("ffmpeg-kit", str);
                        break;
                    default:
                        Log.v("ffmpeg-kit", str);
                        break;
                }
            }
        }
    }

    public static native int messagesInTransmit(long j10);

    public static native void nativeFFmpegCancel(long j10);

    private static native int nativeFFmpegExecute(long j10, String[] strArr);

    public static native int nativeFFprobeExecute(long j10, String[] strArr);

    private static native int registerNewNativeFFmpegPipe(String str);

    private static int safClose(int i10) {
        try {
            SparseArray<C2581c> sparseArray = f12147m;
            C2581c c2581c = sparseArray.get(i10);
            if (c2581c == null) {
                Log.e("ffmpeg-kit", String.format("SAF fd %d not found.", Integer.valueOf(i10)));
                return 0;
            }
            ParcelFileDescriptor parcelFileDescriptorM10945c = c2581c.m10945c();
            if (parcelFileDescriptorM10945c == null) {
                Log.e("ffmpeg-kit", String.format("ParcelFileDescriptor for SAF fd %d not found.", Integer.valueOf(i10)));
                return 0;
            }
            sparseArray.delete(i10);
            f12146l.delete(c2581c.m10946d().intValue());
            parcelFileDescriptorM10945c.close();
            return 1;
        } catch (Throwable th2) {
            Log.e("ffmpeg-kit", String.format("Failed to close SAF fd: %d.%s", Integer.valueOf(i10), C2150a.m9145a(th2)));
            return 0;
        }
    }

    private static int safOpen(int i10) {
        try {
            C2581c c2581c = f12146l.get(i10);
            if (c2581c == null) {
                Log.e("ffmpeg-kit", String.format("SAF id %d not found.", Integer.valueOf(i10)));
                return 0;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c2581c.m10943a().openFileDescriptor(c2581c.m10947e(), c2581c.m10944b());
            c2581c.m10948f(parcelFileDescriptorOpenFileDescriptor);
            int fd2 = parcelFileDescriptorOpenFileDescriptor.getFd();
            f12147m.put(fd2, c2581c);
            return fd2;
        } catch (Throwable th2) {
            Log.e("ffmpeg-kit", String.format("Failed to open SAF id: %d.%s", Integer.valueOf(i10), C2150a.m9145a(th2)));
            return 0;
        }
    }

    private static native int setNativeEnvironmentVariable(String str, String str2);

    private static native void setNativeLogLevel(int i10);

    private static void statistics(long j10, int i10, float f10, float f11, long j11, double d10, double d11, double d12) {
        C0162p c0162p = new C0162p(j10, i10, f10, f11, j11, d10, d11, d12);
        InterfaceC0160n interfaceC0160nM10940j = m10940j(j10);
        if (interfaceC0160nM10940j != null && interfaceC0160nM10940j.mo755d()) {
            C0151e c0151e = (C0151e) interfaceC0160nM10940j;
            c0151e.m756q(c0162p);
            if (c0151e.m758t() != null) {
                try {
                    c0151e.m758t().mo786a(c0162p);
                } catch (Exception e10) {
                    Log.e("ffmpeg-kit", String.format("Exception thrown inside session statistics callback.%s", C2150a.m9145a(e10)));
                }
            }
        }
        InterfaceC0163q interfaceC0163q = f12144j;
        if (interfaceC0163q != null) {
            try {
                interfaceC0163q.mo786a(c0162p);
            } catch (Exception e11) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside global statistics callback.%s", C2150a.m9145a(e11)));
            }
        }
    }
}
