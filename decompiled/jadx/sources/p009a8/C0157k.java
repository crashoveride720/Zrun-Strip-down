package p009a8;

import android.os.Build;
import android.util.Log;
import com.arthenica.ffmpegkit.AbiDetect;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p046c8.C2150a;

/* JADX INFO: renamed from: a8.k */
/* JADX INFO: loaded from: classes.dex */
public class C0157k {

    /* JADX INFO: renamed from: a */
    public static final String[] f646a = {"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};

    /* JADX INFO: renamed from: b */
    public static final String[] f647b = {"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg", "libilbc"};

    /* JADX INFO: renamed from: a */
    public static String m766a() {
        return "brand: " + Build.BRAND + ", model: " + Build.MODEL + ", device: " + Build.DEVICE + ", api level: " + Build.VERSION.SDK_INT + ", abis: " + FFmpegKitConfig.m10933c(Build.SUPPORTED_ABIS) + ", 32bit abis: " + FFmpegKitConfig.m10933c(Build.SUPPORTED_32_BIT_ABIS) + ", 64bit abis: " + FFmpegKitConfig.m10933c(Build.SUPPORTED_64_BIT_ABIS);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m767b() {
        return System.getProperty("enable.ffmpeg.kit.test.mode") == null;
    }

    /* JADX INFO: renamed from: c */
    public static String m768c() {
        return m767b() ? AbiDetect.m10929a() : EnumC0147a.ABI_X86_64.m736b();
    }

    /* JADX INFO: renamed from: d */
    public static String m769d() {
        return m767b() ? FFmpegKitConfig.m10937g() : new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m770e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static void m771f(boolean z10) {
        boolean z11 = false;
        if (!z10 && "arm-v7a".equals(m776k())) {
            try {
                m774i("ffmpegkit_armv7a_neon");
                z11 = true;
                AbiDetect.m10930b();
            } catch (Error e10) {
                Log.i("ffmpeg-kit", String.format("NEON supported armeabi-v7a ffmpegkit library not found. Loading default armeabi-v7a library.%s", C2150a.m9145a(e10)));
            }
        }
        if (z11) {
            return;
        }
        m774i("ffmpegkit");
    }

    /* JADX INFO: renamed from: g */
    public static void m772g() {
        m774i("ffmpegkit_abidetect");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m773h() {
        if (m767b()) {
            return AbiDetect.isNativeLTSBuild();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static void m774i(String str) {
        if (m767b()) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e10) {
                throw new Error(String.format("FFmpegKit failed to start on %s.", m766a()), e10);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m775j() {
        return m767b() ? FFmpegKitConfig.getNativeLogLevel() : EnumC0153g.AV_LOG_DEBUG.m762c();
    }

    /* JADX INFO: renamed from: k */
    public static String m776k() {
        return m767b() ? AbiDetect.getNativeAbi() : EnumC0147a.ABI_X86_64.m736b();
    }

    /* JADX INFO: renamed from: l */
    public static String m777l() {
        return m767b() ? C0158l.m780b() : "test";
    }

    /* JADX INFO: renamed from: m */
    public static String m778m() {
        if (m767b()) {
            return FFmpegKitConfig.m10941k();
        }
        return m773h() ? String.format("%s-lts", "6.0") : "6.0";
    }
}
