package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.jieli.component.audio.AudioConfig;
import com.p259uc.crashsdk.export.ExitType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9676yh {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f60253a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static final Pattern f60254b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: a */
    public static boolean m58223a(String str) {
        return AudioConfig.DIR_AUDIO.equals(m58232j(str));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58224b(String str) {
        return "video".equals(m58232j(str));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m58225c(String str) {
        return "image".equals(m58232j(str)) || "application/x-image-uri".equals(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec A[RETURN] */
    /* JADX INFO: renamed from: d */
    public static boolean m58226d(String str, String str2) {
        C9638xg c9638xgM58231i;
        int iM57825a;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    return true;
                }
                return false;
            case -1354451219:
                if (str.equals("application/vnd.dvb.ait")) {
                    return true;
                }
                return false;
            case -1348231605:
                if (str.equals("application/x-icy")) {
                    return true;
                }
                return false;
            case -1265048566:
                if (str.equals("application/x-camera-motion")) {
                    return true;
                }
                return false;
            case -1248341703:
                if (str.equals("application/id3")) {
                    return true;
                }
                return false;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    return true;
                }
                return false;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    return true;
                }
                return false;
            case -53558318:
                return (!str.equals("audio/mp4a-latm") || str2 == null || (c9638xgM58231i = m58231i(str2)) == null || (iM57825a = c9638xgM58231i.m57825a()) == 0 || iM57825a == 16) ? false : true;
            case -43764892:
                if (str.equals("application/meta")) {
                    return true;
                }
                return false;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    return true;
                }
                return false;
            case 187094639:
                if (str.equals("audio/raw")) {
                    return true;
                }
                return false;
            case 469933706:
                if (str.equals("application/x-media3-cues")) {
                    return true;
                }
                return false;
            case 1054472807:
                if (str.equals("application/x-itut-t35")) {
                    return true;
                }
                return false;
            case 1154383568:
                if (str.equals("application/x-emsg")) {
                    return true;
                }
                return false;
            case 1331836563:
                if (str.equals("video/apv")) {
                    return true;
                }
                return false;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    return true;
                }
                return false;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    return true;
                }
                return false;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    return true;
                }
                return false;
            case 1652648887:
                if (str.equals("application/x-scte35")) {
                    return true;
                }
                return false;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    return true;
                }
                return false;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m58227e(int i10) {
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
        if (i10 == 221) {
            return "audio/vorbis";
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
            case 108:
                return "image/jpeg";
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

    /* JADX INFO: renamed from: f */
    public static int m58228f(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m58223a(str)) {
            return 1;
        }
        if (m58224b(str)) {
            return 2;
        }
        if (TextBundle.TEXT_ENTRY.equals(m58232j(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if (m58225c(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f60253a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = ((C9600wf) arrayList.get(i10)).f59066a;
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0 A[RETURN] */
    /* JADX INFO: renamed from: g */
    public static int m58229g(String str, String str2) {
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (!str.equals("audio/mp4a-latm") || str2 == null || (r3 = m58231i(str2)) == null) {
                    return 0;
                }
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/dsd":
                return 31;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m58230h(String str) {
        if (str == null) {
            return null;
        }
        String strM53735a = o54.m53735a(str);
        switch (strM53735a.hashCode()) {
            case -1833600100:
                return strM53735a.equals("video/x-mvhevc") ? "video/mv-hevc" : strM53735a;
            case -1007807498:
                return strM53735a.equals("audio/x-flac") ? "audio/flac" : strM53735a;
            case -979095690:
                return strM53735a.equals("application/x-mpegurl") ? "application/x-mpegURL" : strM53735a;
            case -586683234:
                return strM53735a.equals("audio/x-wav") ? "audio/wav" : strM53735a;
            case -432836268:
                return strM53735a.equals("audio/mpeg-l1") ? "audio/mpeg-L1" : strM53735a;
            case -432836267:
                return strM53735a.equals("audio/mpeg-l2") ? "audio/mpeg-L2" : strM53735a;
            case 187090231:
                return strM53735a.equals("audio/mp3") ? "audio/mpeg" : strM53735a;
            default:
                return strM53735a;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C9638xg m58231i(String str) {
        Matcher matcher = f60254b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new C9638xg(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m58232j(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }
}
