package p456ld;

import android.text.TextUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.jieli.component.audio.AudioConfig;
import com.p259uc.crashsdk.export.ExitType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.i18n.TextBundle;
import p416jg.C14880c;

/* JADX INFO: renamed from: ld.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C15714w {

    /* JADX INFO: renamed from: a */
    public static final ArrayList<a> f83873a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public static final Pattern f83874b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: ld.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f83875a;

        /* JADX INFO: renamed from: b */
        public final String f83876b;

        /* JADX INFO: renamed from: c */
        public final int f83877c;
    }

    /* JADX INFO: renamed from: ld.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f83878a;

        /* JADX INFO: renamed from: b */
        public final int f83879b;

        public b(int i10, int i11) {
            this.f83878a = i10;
            this.f83879b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m80744a() {
            int i10 = this.f83879b;
            if (i10 == 2) {
                return 10;
            }
            if (i10 == 5) {
                return 11;
            }
            if (i10 == 29) {
                return 12;
            }
            if (i10 == 42) {
                return 16;
            }
            if (i10 != 22) {
                return i10 != 23 ? 0 : 15;
            }
            return MemoryConstants.f12967GB;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80728a(String str, String str2) {
        b bVarM80734g;
        int iM80744a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (bVarM80734g = m80734g(str2)) == null || (iM80744a = bVarM80734g.m80744a()) == 0 || iM80744a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m80729b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C15703m0.m80590H0(str)) {
            String strM80732e = m80732e(str2);
            if (strM80732e != null && m80739l(strM80732e)) {
                return strM80732e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m80730c(String str) {
        int size = f83873a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = f83873a.get(i10);
            if (str.startsWith(aVar.f83876b)) {
                return aVar.f83875a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static int m80731d(String str, String str2) {
        b bVarM80734g;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarM80734g = m80734g(str2)) == null) {
                    return 0;
                }
                return bVarM80734g.m80744a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m80732e(String str) {
        b bVarM80734g;
        String strM80733f = null;
        if (str == null) {
            return null;
        }
        String strM77251e = C14880c.m77251e(str.trim());
        if (strM77251e.startsWith("avc1") || strM77251e.startsWith("avc3")) {
            return "video/avc";
        }
        if (strM77251e.startsWith("hev1") || strM77251e.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strM77251e.startsWith("dvav") || strM77251e.startsWith("dva1") || strM77251e.startsWith("dvhe") || strM77251e.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strM77251e.startsWith("av01")) {
            return "video/av01";
        }
        if (strM77251e.startsWith("vp9") || strM77251e.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strM77251e.startsWith("vp8") || strM77251e.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strM77251e.startsWith("mp4a")) {
            if (strM77251e.startsWith("mp4a.") && (bVarM80734g = m80734g(strM77251e)) != null) {
                strM80733f = m80733f(bVarM80734g.f83878a);
            }
            return strM80733f == null ? "audio/mp4a-latm" : strM80733f;
        }
        if (strM77251e.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strM77251e.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strM77251e.startsWith("ac-3") || strM77251e.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strM77251e.startsWith("ec-3") || strM77251e.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strM77251e.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strM77251e.startsWith("ac-4") || strM77251e.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strM77251e.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strM77251e.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strM77251e.startsWith("dtsh") || strM77251e.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strM77251e.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strM77251e.startsWith("opus")) {
            return "audio/opus";
        }
        if (strM77251e.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strM77251e.startsWith("flac")) {
            return "audio/flac";
        }
        if (strM77251e.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strM77251e.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strM77251e.contains("cea708")) {
            return "application/cea-708";
        }
        return (strM77251e.contains("eia608") || strM77251e.contains("cea608")) ? "application/cea-608" : m80730c(strM77251e);
    }

    /* JADX INFO: renamed from: f */
    public static String m80733f(int i10) {
        if (i10 == 32) {
            return "video/mp4v-es";
        }
        if (i10 == 33) {
            return "video/avc";
        }
        if (i10 == 35) {
            return "video/hevc";
        }
        if (i10 == 64) {
            return "audio/mp4a-latm";
        }
        if (i10 == 163) {
            return "video/wvc1";
        }
        if (i10 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i10 == 165) {
            return "audio/ac3";
        }
        if (i10 == 166) {
            return "audio/eac3";
        }
        switch (i10) {
            case 96:
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
            case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i10) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: g */
    public static b m80734g(String str) {
        Matcher matcher = f83874b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) C15678a.m80393e(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new b(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m80735h(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: i */
    public static int m80736i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m80739l(str)) {
            return 1;
        }
        if (m80742o(str)) {
            return 2;
        }
        if (m80741n(str)) {
            return 3;
        }
        if (m80740m(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m80737j(str);
    }

    /* JADX INFO: renamed from: j */
    public static int m80737j(String str) {
        int size = f83873a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = f83873a.get(i10);
            if (str.equals(aVar.f83875a)) {
                return aVar.f83877c;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static String m80738k(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C15703m0.m80590H0(str)) {
            String strM80732e = m80732e(str2);
            if (strM80732e != null && m80742o(strM80732e)) {
                return strM80732e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m80739l(String str) {
        return AudioConfig.DIR_AUDIO.equals(m80735h(str));
    }

    /* JADX INFO: renamed from: m */
    public static boolean m80740m(String str) {
        return "image".equals(m80735h(str));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m80741n(String str) {
        return TextBundle.TEXT_ENTRY.equals(m80735h(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m80742o(String str) {
        return "video".equals(m80735h(str));
    }

    /* JADX INFO: renamed from: p */
    public static String m80743p(String str) {
        str.getClass();
        switch (str) {
            case "audio/x-flac":
                return "audio/flac";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return str;
        }
    }
}
