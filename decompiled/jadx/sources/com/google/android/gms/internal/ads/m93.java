package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.recyclerview.widget.C1167l;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.platform.comapi.map.NodeType;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.math.Primes;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class m93 {

    /* JADX INFO: renamed from: a */
    public static final String f52494a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f52495b;

    /* JADX INFO: renamed from: c */
    public static final Pattern f52496c;

    /* JADX INFO: renamed from: d */
    public static HashMap f52497d;

    /* JADX INFO: renamed from: e */
    public static final String[] f52498e;

    /* JADX INFO: renamed from: f */
    public static final String[] f52499f;

    /* JADX INFO: renamed from: g */
    public static final int[] f52500g;

    /* JADX INFO: renamed from: h */
    public static final int[] f52501h;

    /* JADX INFO: renamed from: i */
    public static final int[] f52502i;

    static {
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        String str3 = Build.MANUFACTURER;
        int i10 = Build.VERSION.SDK_INT;
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 2 + String.valueOf(str2).length() + 2 + String.valueOf(str3).length() + 2 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(i10);
        f52494a = sb2.toString();
        f52495b = new byte[0];
        f52496c = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f52498e = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", C11807bt.f67047ae, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f52499f = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f52500g = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f52501h = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f52502i = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, WebSocketProtocol.PAYLOAD_SHORT, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 245, Command.CMD_SET_DEVICE_STORAGE, 223, Command.CMD_GET_EXTERNAL_FLASH_MSG, 209, 196, 195, 202, FAUEnum.PR_TRACK_FAILED, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, Command.CMD_SPORTS_INFO_STATUS_SYNC, 161, 180, 179, 186, 189, 199, 192, 201, FAUEnum.PR_TRACK_ERROR, 219, 220, Command.CMD_GET_LOW_LATENCY_SETTINGS, 210, 255, 248, Command.CMD_PHONE_NUMBER_PLAY_MODE, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, Command.CMD_HEALTH_SETTING, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, Command.CMD_NFC_OPERATION, 249, 254, 247, 240, 229, 226, 235, 236, Command.CMD_ADV_GET_INFO, 198, FAUEnum.PR_TRACK_NO_RESULT, 200, 221, 218, Primes.SMALL_FACTOR_LIMIT, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, BDLocation.TypeServerError, 178, 181, 188, 187, BNExpandConstraintLayout.MIN_DISTANCE, 145, 152, 159, 138, 141, 132, 131, 222, Command.CMD_GET_DEVICE_CONFIG_INFO, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    public static boolean m52680A(SparseArray sparseArray, int i10) {
        return sparseArray.indexOfKey(i10) >= 0;
    }

    /* JADX INFO: renamed from: B */
    public static Object[] m52681B(Object[] objArr, int i10) {
        g64.m49630a(i10 <= objArr.length);
        return Arrays.copyOf(objArr, i10);
    }

    /* JADX INFO: renamed from: C */
    public static void m52682C(List list, Object[] objArr) {
        g64.m49637h(list.size() == objArr.length);
        list.toArray(objArr);
    }

    /* JADX INFO: renamed from: D */
    public static Handler m52683D(Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        return new Handler(looperMyLooper, null);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m52684E(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: F */
    public static Looper m52685F() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: G */
    public static ExecutorService m52686G(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.google.android.gms.internal.ads.l83
            @Override // java.util.concurrent.ThreadFactory
            public final /* synthetic */ Thread newThread(Runnable runnable) {
                String str2 = m93.f52494a;
                return new Thread(runnable, str);
            }
        });
    }

    /* JADX INFO: renamed from: H */
    public static ScheduledExecutorService m52687H(String str) {
        final String str2 = "ExoPlayer:AudioTrackReleaseThread";
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory(str2) { // from class: com.google.android.gms.internal.ads.l73
            @Override // java.util.concurrent.ThreadFactory
            public final /* synthetic */ Thread newThread(Runnable runnable) {
                String str3 = m93.f52494a;
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public static String m52688I(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM53735a = o54.m53735a(str);
        int i10 = 0;
        String str2 = strM53735a.split("-", 2)[0];
        if (f52497d == null) {
            f52497d = m52731z();
        }
        String str3 = (String) f52497d.get(str2);
        if (str3 != null) {
            strM53735a = str3.concat(strM53735a.substring(str2.length()));
            str2 = str3;
        }
        if ("no".equals(str2) || C11807bt.f67025aI.equals(str2) || "zh".equals(str2)) {
            while (true) {
                String[] strArr = f52499f;
                int length = strArr.length;
                if (i10 >= 18) {
                    break;
                }
                if (strM53735a.startsWith(strArr[i10])) {
                    String str4 = strArr[i10 + 1];
                    return String.valueOf(str4).concat(strM53735a.substring(strArr[i10].length()));
                }
                i10 += 2;
            }
        }
        return strM53735a;
    }

    /* JADX INFO: renamed from: J */
    public static String m52689J(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: K */
    public static String m52690K(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: L */
    public static boolean m52691L(int i10) {
        return i10 == 10 || i10 == 13;
    }

    /* JADX INFO: renamed from: M */
    public static double m52692M(double d10, double d11, double d12) {
        return Math.max(-1.0d, Math.min(d10, 1.0d));
    }

    /* JADX INFO: renamed from: N */
    public static int m52693N(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i12 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i11 = iBinarySearch - 1;
                if (i11 < 0 || iArr[i11] != i10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i12 = z10 ? iBinarySearch : i11;
        }
        return z11 ? Math.max(0, i12) : i12;
    }

    /* JADX INFO: renamed from: O */
    public static int m52694O(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i10 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i11 = iBinarySearch - 1;
                if (i11 < 0 || jArr[i11] != j10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i10 = iBinarySearch;
        }
        return z11 ? Math.max(0, i10) : i10;
    }

    /* JADX INFO: renamed from: P */
    public static int m52695P(v92 v92Var, long j10, boolean z10, boolean z11) {
        int iM56889d = v92Var.m56889d() - 1;
        int i10 = 0;
        while (i10 <= iM56889d) {
            int i11 = (i10 + iM56889d) >>> 1;
            if (v92Var.m56888c(i11) < j10) {
                i10 = i11 + 1;
            } else {
                iM56889d = i11 - 1;
            }
        }
        int i12 = iM56889d + 1;
        if (i12 < v92Var.m56889d() && v92Var.m56888c(i12) == j10) {
            return i12;
        }
        if (iM56889d == -1) {
            return 0;
        }
        return iM56889d;
    }

    /* JADX INFO: renamed from: Q */
    public static int m52696Q(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        while (true) {
            i10 = iBinarySearch + 1;
            if (i10 >= jArr.length || jArr[i10] != j10) {
                break;
            }
            iBinarySearch = i10;
        }
        return !z10 ? i10 : iBinarySearch;
    }

    /* JADX INFO: renamed from: R */
    public static long m52697R(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000000;
    }

    /* JADX INFO: renamed from: S */
    public static long m52698S(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    /* JADX INFO: renamed from: T */
    public static long m52699T(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    /* JADX INFO: renamed from: U */
    public static long m52700U(long j10, int i10) {
        return m52702W(j10, 1000000L, i10, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: V */
    public static long m52701V(long j10, int i10) {
        return m52702W(j10, i10, 1000000L, RoundingMode.UP);
    }

    /* JADX INFO: renamed from: W */
    public static long m52702W(long j10, long j11, long j12, RoundingMode roundingMode) {
        if (j10 == 0 || j11 == 0) {
            return 0L;
        }
        if (j12 >= j11 && j12 % j11 == 0) {
            return zc4.m58617a(j10, zc4.m58617a(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return zc4.m58619c(j10, zc4.m58617a(j11, j12, RoundingMode.UNNECESSARY));
        }
        if (j12 < j10 || j12 % j10 != 0) {
            return (j12 >= j10 || j10 % j12 != 0) ? m52729x(j10, j11, j12, roundingMode) : zc4.m58619c(j11, zc4.m58617a(j10, j12, RoundingMode.UNNECESSARY));
        }
        return zc4.m58617a(j11, zc4.m58617a(j12, j10, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX INFO: renamed from: X */
    public static void m52703X(long[] jArr, long j10, long j11) {
        long j12;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i10 = 0;
        if (j11 >= 1000000 && j11 % 1000000 == 0) {
            long jM58617a = zc4.m58617a(j11, 1000000L, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = zc4.m58617a(jArr[i10], jM58617a, roundingMode);
                i10++;
            }
            return;
        }
        if (j11 < 1000000 && 1000000 % j11 == 0) {
            long jM58617a2 = zc4.m58617a(1000000L, j11, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = zc4.m58619c(jArr[i10], jM58617a2);
                i10++;
            }
            return;
        }
        int i11 = 0;
        while (i11 < jArr.length) {
            long j13 = jArr[i11];
            if (j13 != 0) {
                if (j11 >= j13 && j11 % j13 == 0) {
                    jArr[i11] = zc4.m58617a(1000000L, zc4.m58617a(j11, j13, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j11 >= j13 || j13 % j11 != 0) {
                    j12 = j11;
                    jArr[i11] = m52729x(j13, 1000000L, j12, roundingMode);
                } else {
                    jArr[i11] = zc4.m58619c(1000000L, zc4.m58617a(j13, j11, RoundingMode.UNNECESSARY));
                }
                j12 = j11;
            } else {
                j12 = j11;
            }
            i11++;
            j11 = j12;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static long m52704Y(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    /* JADX INFO: renamed from: Z */
    public static long m52705Z(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    /* JADX INFO: renamed from: a */
    public static String m52706a(int i10) {
        return new String(new byte[]{(byte) (i10 >> 24), (byte) (i10 >> 16), (byte) (i10 >> 8), (byte) i10}, StandardCharsets.US_ASCII);
    }

    /* JADX INFO: renamed from: b */
    public static lv5 m52707b(int i10, int i11, int i12) {
        gt5 gt5Var = new gt5();
        gt5Var.m50022u0("audio/raw");
        gt5Var.m49995h(i11);
        gt5Var.m49999j(i12);
        gt5Var.m50001k(i10);
        return gt5Var.m50013q();
    }

    /* JADX INFO: renamed from: c */
    public static int m52708c(int i10, ByteOrder byteOrder) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i10 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i10 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    /* JADX INFO: renamed from: d */
    public static int m52709d(int i10, ByteOrder byteOrder) {
        if (i10 == 32) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 4 : 1895825408;
        }
        if (i10 != 64) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 1879048192 : 1912602624;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m52710e(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1895825408 || i10 == 1879048192 || i10 == 1912602624;
    }

    /* JADX INFO: renamed from: f */
    public static int m52711f(lv5 lv5Var) {
        int i10 = lv5Var.f52257J;
        return i10 != -1 ? i10 : m52712g(lv5Var.f52256I);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: g */
    public static int m52712g(int i10) {
        int i11;
        int i12 = 6396;
        if (i10 != 10) {
            if (i10 == 16) {
                i11 = 205215996;
            } else if (i10 != 24) {
                switch (i10) {
                    case 1:
                        return 4;
                    case 2:
                        return 12;
                    case 3:
                        return 28;
                    case 4:
                        return 204;
                    case 5:
                        return 220;
                    case 6:
                        return 252;
                    case 7:
                        return 1276;
                    case 8:
                        return 6396;
                    default:
                        switch (i10) {
                            case 12:
                                return 743676;
                            case 13:
                                i11 = 30136348;
                                break;
                            case 14:
                                i11 = 202070268;
                                break;
                            default:
                                return 0;
                        }
                        break;
                }
            } else {
                i11 = 67108860;
            }
            i12 = 0;
        } else {
            i11 = 737532;
        }
        return Build.VERSION.SDK_INT >= 32 ? i11 : i12;
    }

    /* JADX INFO: renamed from: h */
    public static int m52713h(int i10) {
        switch (i10) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
                return 28;
            case 13:
            case 19:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                return Integer.MAX_VALUE;
            case 14:
                return 25;
            case 20:
                return 30;
            case 21:
            case 22:
                return 31;
            case 30:
            case 31:
                return 34;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m52714i(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                return 1;
            }
            if (i10 != 4) {
                if (i10 != 21) {
                    if (i10 != 22) {
                        if (i10 != 268435456) {
                            if (i10 != 1342177280) {
                                if (i10 != 1610612736) {
                                    if (i10 == 1879048192) {
                                        return 8;
                                    }
                                    if (i10 != 1895825408) {
                                        if (i10 == 1912602624) {
                                            return 8;
                                        }
                                        C18246q0.m88765a();
                                        return 0;
                                    }
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    /* JADX INFO: renamed from: j */
    public static int m52715j(int i10) {
        if (i10 == 2 || i10 == 4) {
            return 6005;
        }
        if (i10 == 10) {
            return 6004;
        }
        if (i10 == 7) {
            return 6005;
        }
        if (i10 == 8) {
            return 6003;
        }
        switch (i10) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i10) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return NodeType.E_TRAFFIC_UGC;
                    default:
                        return 6006;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX INFO: renamed from: k */
    public static int m52716k(Uri uri) {
        int i10;
        String scheme = uri.getScheme();
        if (scheme != null && (o54.m53739e("rtsp", scheme) || o54.m53739e("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            switch (o54.m53735a(lastPathSegment.substring(iLastIndexOf + 1))) {
                case "ism":
                    i10 = 1;
                    break;
                case "mpd":
                    i10 = 0;
                    break;
                case "isml":
                    i10 = 1;
                    break;
                case "m3u8":
                    i10 = 2;
                    break;
                default:
                    i10 = 4;
                    break;
            }
            if (i10 != 4) {
                return i10;
            }
        }
        Pattern pattern = f52496c;
        String path = uri.getPath();
        path.getClass();
        Matcher matcher = pattern.matcher(path);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: l */
    public static int m52717l(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f52500g[(i12 >>> 24) ^ (bArr[i10] & 255)] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: m */
    public static int m52718m(byte[] bArr, int i10, int i11, int i12) {
        int iM52730y = 65535;
        for (int i13 = 0; i13 < i11; i13++) {
            int unsignedInt = Byte.toUnsignedInt(bArr[i13]);
            iM52730y = m52730y(unsignedInt & 15, m52730y(unsignedInt >> 4, iM52730y));
        }
        return iM52730y;
    }

    /* JADX INFO: renamed from: n */
    public static int m52719n(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 < i11) {
            i13 = f52502i[i13 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i13;
    }

    /* JADX INFO: renamed from: o */
    public static int m52720o(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m52721p(rq2 rq2Var, rq2 rq2Var2, Inflater inflater) {
        boolean z10 = false;
        if (rq2Var.m55234C() == 0) {
            return false;
        }
        if (rq2Var2.m55240I() < rq2Var.m55234C()) {
            int iM55234C = rq2Var.m55234C();
            rq2Var2.m55233B(iM55234C + iM55234C);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(rq2Var.m55239H(), rq2Var.m55237F(), rq2Var.m55234C());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(rq2Var2.m55239H(), iInflate, rq2Var2.m55240I() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                        break;
                    }
                    if (iInflate == rq2Var2.m55240I()) {
                        int iM55240I = rq2Var2.m55240I();
                        rq2Var2.m55233B(iM55240I + iM55240I);
                    }
                } else {
                    rq2Var2.m55236E(iInflate);
                    z10 = true;
                    break;
                }
            } catch (DataFormatException unused) {
            } catch (Throwable th2) {
                inflater.reset();
                throw th2;
            }
        }
        inflater.reset();
        return z10;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m52722q(rq2 rq2Var, rq2 rq2Var2, Inflater inflater) {
        return rq2Var.m55234C() > 0 && rq2Var.m55244M() == 120 && m52721p(rq2Var, rq2Var2, inflater);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m52723r(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m52724s(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: t */
    public static String m52725t(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case -1:
                return NetworkUtil.NETWORK_CLASS_UNKNOWN;
            case 0:
                return "default";
            case 1:
                return AudioConfig.DIR_AUDIO;
            case 2:
                return "video";
            case 3:
                return TextBundle.TEXT_ENTRY;
            case 4:
                return "image";
            case 5:
                return "metadata";
            default:
                return "camera motion";
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m52726u(String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split(JNISearchConst.LAYER_ID_DIVIDER, -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrSplit[length + (-2)]);
        try {
            if (str2 == null) {
                throw null;
            }
            int i10 = Integer.parseInt(str2);
            return z10 ? -i10 : i10;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: v */
    public static boolean m52727v(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i10 == 30) {
                String str = Build.MODEL;
                if (o54.m53739e(str, "moto g(20)") || o54.m53739e(str, "moto e20") || o54.m53739e(str, "rmx3231")) {
                    return true;
                }
            }
            String str2 = Build.MODEL;
            if (!o54.m53739e(str2, "sm-a032f")) {
                return i10 == 34 && o54.m53739e(str2, "sm-x200");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public static String m52728w(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            t82.m56038f("Util", "Failed to read system property ".concat(str), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public static long m52729x(long j10, long j11, long j12, RoundingMode roundingMode) {
        long jM58619c = zc4.m58619c(j10, j11);
        if (jM58619c != Long.MAX_VALUE && jM58619c != Long.MIN_VALUE) {
            return zc4.m58617a(jM58619c, j12, roundingMode);
        }
        long jM58618b = zc4.m58618b(Math.abs(j11), Math.abs(j12));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jM58617a = zc4.m58617a(j11, jM58618b, roundingMode2);
        long jM58617a2 = zc4.m58617a(j12, jM58618b, roundingMode2);
        long jM58618b2 = zc4.m58618b(Math.abs(j10), Math.abs(jM58617a2));
        long jM58617a3 = zc4.m58617a(j10, jM58618b2, roundingMode2);
        long jM58617a4 = zc4.m58617a(jM58617a2, jM58618b2, roundingMode2);
        long jM58619c2 = zc4.m58619c(jM58617a3, jM58617a);
        if (jM58619c2 != Long.MAX_VALUE && jM58619c2 != Long.MIN_VALUE) {
            return zc4.m58617a(jM58619c2, jM58617a4, roundingMode);
        }
        double d10 = jM58617a3 * (jM58617a / jM58617a4);
        if (d10 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d10 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return uc4.m56520a(d10, roundingMode);
    }

    /* JADX INFO: renamed from: y */
    public static int m52730y(int i10, int i11) {
        return (char) (f52501h[(i10 ^ (i11 >> 12)) & 255] ^ ((char) (i11 << 4)));
    }

    /* JADX INFO: renamed from: z */
    public static HashMap m52731z() {
        String[] iSOLanguages = Locale.getISOLanguages();
        int length = iSOLanguages.length;
        int length2 = f52498e.length;
        HashMap map = new HashMap(length + 88);
        int i10 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f52498e;
            int length3 = strArr.length;
            if (i10 >= 88) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }
}
