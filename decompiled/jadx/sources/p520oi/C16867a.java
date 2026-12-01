package p520oi;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.yalantis.ucrop.R$string;
import java.io.File;

/* JADX INFO: renamed from: oi.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C16867a {
    /* JADX INFO: renamed from: a */
    public static String m84257a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "image/jpeg";
            }
            String name = new File(str).getName();
            int iLastIndexOf = name.lastIndexOf(".");
            return "image/".concat(iLastIndexOf == -1 ? "jpeg" : name.substring(iLastIndexOf + 1));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "image/jpeg";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m84258b(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1;
            return iLastIndexOf > 0 ? ".".concat(str.substring(iLastIndexOf)) : ".png";
        } catch (Exception e10) {
            e10.printStackTrace();
            return ".png";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m84259c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.startsWith("video")) {
            return 2;
        }
        return str.startsWith(AudioConfig.DIR_AUDIO) ? 3 : 1;
    }

    /* JADX INFO: renamed from: d */
    public static String m84260d(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? "image/jpeg" : "audio/mpeg";
        }
        return "video/mp4";
    }

    /* JADX INFO: renamed from: e */
    public static boolean m84261e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m84262f(String str) {
        if (str != null) {
            return str.equals("image/gif") || str.equals("image/GIF");
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m84263g(String str) {
        return str != null && str.startsWith(AudioConfig.DIR_AUDIO);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m84264h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) || str.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS) || str.startsWith("/http") || str.startsWith("/https");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m84265i(String str) {
        return str != null && str.startsWith("image");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m84266j(String str) {
        return str != null && str.startsWith("video");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m84267k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("image/jpg");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m84268l(String str, String str2) {
        return m84259c(str) == m84259c(str2);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m84269m(String str) {
        return (!TextUtils.isEmpty(str) && str.endsWith(".PNG")) || str.endsWith(".png") || str.endsWith(".jpeg") || str.endsWith(".gif") || str.endsWith(".GIF") || str.endsWith(".jpg") || str.endsWith(".webp") || str.endsWith(".WEBP") || str.endsWith(".JPEG") || str.endsWith(".bmp");
    }

    /* JADX INFO: renamed from: n */
    public static int m84270n() {
        return 0;
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public static int m84271o() {
        return 3;
    }

    /* JADX INFO: renamed from: p */
    public static String m84272p() {
        return "image/bmp";
    }

    /* JADX INFO: renamed from: q */
    public static int m84273q() {
        return 1;
    }

    /* JADX INFO: renamed from: r */
    public static String m84274r() {
        return "image/jpeg";
    }

    /* JADX INFO: renamed from: s */
    public static int m84275s() {
        return 2;
    }

    /* JADX INFO: renamed from: t */
    public static String m84276t() {
        return "image/webp";
    }

    /* JADX INFO: renamed from: u */
    public static String m84277u(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        if (m84266j(str)) {
            return applicationContext.getString(R$string.picture_video_error);
        }
        return m84263g(str) ? applicationContext.getString(R$string.picture_audio_error) : applicationContext.getString(R$string.picture_error);
    }
}
