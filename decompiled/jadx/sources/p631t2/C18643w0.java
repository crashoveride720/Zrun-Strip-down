package p631t2;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.common.C1072a;
import androidx.recyclerview.widget.C1167l;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.NodeType;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import mg.C15985a;
import mg.C15988d;
import ng.C16475f;
import ng.C16478i;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.math.Primes;
import p416jg.C14880c;
import p459lg.C15726a;
import p567q2.InterfaceC17561g0;
import p593r2.C17976d;
import p614rp.C18246q0;
import p614rp.C18248r0;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: t2.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18643w0 {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public static final int f94547a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final String f94548b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final String f94549c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public static final String f94550d;

    /* JADX INFO: renamed from: e */
    public static final String f94551e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f94552f;

    /* JADX INFO: renamed from: g */
    public static final long[] f94553g;

    /* JADX INFO: renamed from: h */
    public static final Pattern f94554h;

    /* JADX INFO: renamed from: i */
    public static final Pattern f94555i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f94556j;

    /* JADX INFO: renamed from: k */
    public static final Pattern f94557k;

    /* JADX INFO: renamed from: l */
    public static HashMap<String, String> f94558l;

    /* JADX INFO: renamed from: m */
    public static final String[] f94559m;

    /* JADX INFO: renamed from: n */
    public static final String[] f94560n;

    /* JADX INFO: renamed from: o */
    public static final int[] f94561o;

    /* JADX INFO: renamed from: p */
    public static final int[] f94562p;

    /* JADX INFO: renamed from: q */
    public static final int[] f94563q;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f94547a = i10;
        String str = Build.DEVICE;
        f94548b = str;
        String str2 = Build.MANUFACTURER;
        f94549c = str2;
        String str3 = Build.MODEL;
        f94550d = str3;
        f94551e = str + ", " + str3 + ", " + str2 + ", " + i10;
        f94552f = new byte[0];
        f94553g = new long[0];
        f94554h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f94555i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f94556j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f94557k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f94559m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", C11807bt.f67047ae, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f94560n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f94561o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f94562p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f94563q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, WebSocketProtocol.PAYLOAD_SHORT, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 245, Command.CMD_SET_DEVICE_STORAGE, 223, Command.CMD_GET_EXTERNAL_FLASH_MSG, 209, 196, 195, 202, FAUEnum.PR_TRACK_FAILED, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, Command.CMD_SPORTS_INFO_STATUS_SYNC, 161, 180, 179, 186, 189, 199, 192, 201, FAUEnum.PR_TRACK_ERROR, 219, 220, Command.CMD_GET_LOW_LATENCY_SETTINGS, 210, 255, 248, Command.CMD_PHONE_NUMBER_PLAY_MODE, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, Command.CMD_HEALTH_SETTING, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, Command.CMD_NFC_OPERATION, 249, 254, 247, 240, 229, 226, 235, 236, Command.CMD_ADV_GET_INFO, 198, FAUEnum.PR_TRACK_NO_RESULT, 200, 221, 218, Primes.SMALL_FACTOR_LIMIT, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, BDLocation.TypeServerError, 178, 181, 188, 187, BNExpandConstraintLayout.MIN_DISTANCE, 145, 152, 159, 138, 141, 132, 131, 222, Command.CMD_GET_DEVICE_CONFIG_INFO, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    public static Handler m90350A() {
        return m90352B(null);
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m90351A0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    /* JADX INFO: renamed from: B */
    public static Handler m90352B(Handler.Callback callback) {
        return m90456x(m90386S(), callback);
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m90353B0() {
        String strM77251e = C14880c.m77251e(Build.DEVICE);
        return strM77251e.contains("emulator") || strM77251e.contains("emu64a") || strM77251e.contains("emu64x") || strM77251e.contains("generic");
    }

    /* JADX INFO: renamed from: C */
    public static HashMap<String, String> m90354C() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f94559m.length);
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
            String[] strArr = f94559m;
            if (i10 >= strArr.length) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m90355C0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: D */
    public static long m90356D(long j10, int i10) {
        return m90397X0(j10, i10, 1000000L, RoundingMode.UP);
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m90357D0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    /* JADX INFO: renamed from: E */
    public static String m90358E(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: E0 */
    public static int m90359E0(int[] iArr, int i10) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: F */
    public static String m90360F(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: F0 */
    public static String m90361F0(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return m90360F(C15726a.m80781d(inputStreamOpen));
        } finally {
            m90432l(inputStreamOpen);
        }
    }

    /* JADX INFO: renamed from: G */
    public static String m90362G(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: G0 */
    public static boolean m90363G0(C18615i0 c18615i0, C18615i0 c18615i1, Inflater inflater) {
        return c18615i0.m90111a() > 0 && c18615i0.m90125n() == 120 && m90447s0(c18615i0, c18615i1, inflater);
    }

    /* JADX INFO: renamed from: H */
    public static int m90364H(Context context) {
        return C17976d.m87642c(context).generateAudioSessionId();
    }

    /* JADX INFO: renamed from: H0 */
    public static String m90365H0(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f94560n;
            if (i10 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i10])) {
                return strArr[i10 + 1] + str.substring(strArr[i10].length());
            }
            i10 += 2;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m90366I(int i10) {
        if (i10 == 30) {
            return 34;
        }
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
                return 28;
            default:
                switch (i10) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i10) {
                            case 20:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return Integer.MAX_VALUE;
                        }
                }
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static long m90367I0(SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            C18109a0.m88300a();
            return 0L;
        }
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < sparseLongArray.size(); i10++) {
            jMin = Math.min(jMin, sparseLongArray.valueAt(i10));
        }
        return jMin;
    }

    /* JADX INFO: renamed from: J */
    public static AudioFormat m90368J(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    /* JADX INFO: renamed from: J0 */
    public static <T> void m90369J0(List<T> list, int i10, int i11, int i12) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
            arrayDeque.addFirst(list.remove(i10 + i13));
        }
        list.addAll(Math.min(i12, list.size()), arrayDeque);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: K */
    public static int m90370K(int i10) {
        if (i10 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i10 == 12) {
            return 743676;
        }
        if (i10 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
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
                return 0;
        }
    }

    /* JADX INFO: renamed from: K0 */
    public static long m90371K0(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    /* JADX INFO: renamed from: L */
    public static String m90372L(int i10) {
        if (i10 == 0) {
            return "undefined";
        }
        if (i10 == 1) {
            return "original";
        }
        if (i10 == 2) {
            return "depth-linear";
        }
        if (i10 == 3) {
            return "depth-inverse";
        }
        if (i10 == 4) {
            return "depth metadata";
        }
        C18248r0.m88772a("Unsupported auxiliary track type");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public static ExecutorService m90373L0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: t2.v0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C18643w0.m90405b(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public static InterfaceC17561g0.b m90374M(InterfaceC17561g0 interfaceC17561g0, InterfaceC17561g0.b bVar) {
        boolean zMo85669b = interfaceC17561g0.mo85669b();
        boolean zMo85660s = interfaceC17561g0.mo85660s();
        boolean zMo85659p = interfaceC17561g0.mo85659p();
        boolean zMo85657i = interfaceC17561g0.mo85657i();
        boolean zMo85661w = interfaceC17561g0.mo85661w();
        boolean zMo85658k = interfaceC17561g0.mo85658k();
        boolean zM85736q = interfaceC17561g0.mo85676m().m85736q();
        boolean z10 = false;
        InterfaceC17561g0.b.a aVarM85689d = new InterfaceC17561g0.b.a().m85687b(bVar).m85689d(4, !zMo85669b).m85689d(5, zMo85660s && !zMo85669b).m85689d(6, zMo85659p && !zMo85669b).m85689d(7, !zM85736q && (zMo85659p || !zMo85661w || zMo85660s) && !zMo85669b).m85689d(8, zMo85657i && !zMo85669b).m85689d(9, !zM85736q && (zMo85657i || (zMo85661w && zMo85658k)) && !zMo85669b).m85689d(10, !zMo85669b).m85689d(11, zMo85660s && !zMo85669b);
        if (zMo85660s && !zMo85669b) {
            z10 = true;
        }
        return aVarM85689d.m85689d(12, z10).m85690e();
    }

    /* JADX INFO: renamed from: M0 */
    public static ScheduledExecutorService m90375M0(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: t2.u0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C18643w0.m90402a(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: N */
    public static int m90376N(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    /* JADX INFO: renamed from: N0 */
    public static String m90377N0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM77251e = C14880c.m77251e(str);
        String str2 = m90407b1(strM77251e, "-")[0];
        if (f94558l == null) {
            f94558l = m90354C();
        }
        String str3 = f94558l.get(str2);
        if (str3 != null) {
            strM77251e = str3.concat(strM77251e.substring(str2.length()));
            str2 = str3;
        }
        return ("no".equals(str2) || C11807bt.f67025aI.equals(str2) || "zh".equals(str2)) ? m90365H0(strM77251e) : strM77251e;
    }

    /* JADX INFO: renamed from: O */
    public static int m90378O(int i10) {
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
                                    C18246q0.m88765a();
                                    return 0;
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

    /* JADX INFO: renamed from: O0 */
    public static <T> T[] m90379O0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* JADX INFO: renamed from: P */
    public static String m90380P(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return C14880c.m77252f(networkCountryIso);
            }
        }
        return C14880c.m77252f(Locale.getDefault().getCountry());
    }

    /* JADX INFO: renamed from: P0 */
    public static <T> T[] m90381P0(T[] tArr, int i10) {
        C18598a.m90012a(i10 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    /* JADX INFO: renamed from: Q */
    public static Point m90382Q(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) C18598a.m90016e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m90384R(context, display);
    }

    /* JADX INFO: renamed from: Q0 */
    public static <T> T[] m90383Q0(T[] tArr, int i10, int i11) {
        C18598a.m90012a(i10 >= 0);
        C18598a.m90012a(i11 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i10, i11);
    }

    /* JADX INFO: renamed from: R */
    public static Point m90384R(Context context, Display display) {
        if (display.getDisplayId() == 0 && m90355C0(context)) {
            String strM90435m0 = Build.VERSION.SDK_INT < 28 ? m90435m0("sys.display-size") : m90435m0("vendor.display-size");
            if (!TextUtils.isEmpty(strM90435m0)) {
                try {
                    String[] strArrM90404a1 = m90404a1(strM90435m0.trim(), "x");
                    if (strArrM90404a1.length == 2) {
                        int i10 = Integer.parseInt(strArrM90404a1[0]);
                        int i11 = Integer.parseInt(strArrM90404a1[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                C18642w.m90339d("Util", "Invalid display size: " + strM90435m0);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        m90388T(display, point);
        return point;
    }

    /* JADX INFO: renamed from: R0 */
    public static int m90385R0(long j10, long j11) {
        long jM81621d = C15988d.m81621d(j10, 100L);
        return C16475f.m82782e((jM81621d == Long.MAX_VALUE || jM81621d == Long.MIN_VALUE) ? j10 / (j11 / 100) : jM81621d / j11);
    }

    /* JADX INFO: renamed from: S */
    public static Looper m90386S() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: S0 */
    public static boolean m90387S0(Handler handler, Runnable runnable) {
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

    /* JADX INFO: renamed from: T */
    public static void m90388T(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* JADX INFO: renamed from: T0 */
    public static void m90389T0(ByteBuffer byteBuffer, int i10) {
        C18598a.m90013b(((-16777216) & i10) == 0 || (i10 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: " + Integer.toHexString(i10));
        C18598a.m90012a(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i10 & 16711680) >> 16 : i10 & 255)).put((byte) ((65280 & i10) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i10 & 255 : (i10 & 16711680) >> 16));
    }

    /* JADX INFO: renamed from: U */
    public static int m90390U(int i10) {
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

    /* JADX INFO: renamed from: U0 */
    public static long m90391U0(long j10, int i10) {
        return m90397X0(j10, 1000000L, i10, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: V */
    public static int m90392V(String str) {
        String[] strArrM90404a1;
        int length;
        int i10 = 0;
        if (str == null || (length = (strArrM90404a1 = m90404a1(str, JNISearchConst.LAYER_ID_DIVIDER)).length) < 2) {
            return 0;
        }
        String str2 = strArrM90404a1[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrM90404a1[length - 2]);
        try {
            i10 = Integer.parseInt((String) C18598a.m90016e(str2));
            if (z10) {
                return -i10;
            }
        } catch (NumberFormatException unused) {
        }
        return i10;
    }

    /* JADX INFO: renamed from: V0 */
    public static long m90393V0(long j10, long j11, long j12) {
        return m90397X0(j10, j11, j12, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: W */
    public static String m90394W(int i10) {
        if (i10 == 0) {
            return "NO";
        }
        if (i10 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i10 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i10 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i10 == 4) {
            return "YES";
        }
        C11759a0.m64510a();
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public static void m90395W0(long[] jArr, long j10, long j11) {
        m90401Z0(jArr, j10, j11, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: X */
    public static int m90396X(ByteBuffer byteBuffer, int i10) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b10 = byteBuffer.get(byteOrderOrder == byteOrder ? i10 : i10 + 2);
        byte b11 = byteBuffer.get(i10 + 1);
        if (byteBuffer.order() == byteOrder) {
            i10 += 2;
        }
        return (((byteBuffer.get(i10) << 8) & 65280) | (((b10 << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | ((b11 << 16) & 16711680))) >> 8;
    }

    /* JADX INFO: renamed from: X0 */
    public static long m90397X0(long j10, long j11, long j12, RoundingMode roundingMode) {
        if (j10 == 0 || j11 == 0) {
            return 0L;
        }
        if (j12 >= j11 && j12 % j11 == 0) {
            return C15988d.m81619b(j10, C15988d.m81619b(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return C15988d.m81621d(j10, C15988d.m81619b(j11, j12, RoundingMode.UNNECESSARY));
        }
        if (j12 < j10 || j12 % j10 != 0) {
            return (j12 >= j10 || j10 % j12 != 0) ? m90399Y0(j10, j11, j12, roundingMode) : C15988d.m81621d(j11, C15988d.m81619b(j10, j12, RoundingMode.UNNECESSARY));
        }
        return C15988d.m81619b(j11, C15988d.m81619b(j12, j10, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX INFO: renamed from: Y */
    public static String m90398Y(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: Y0 */
    public static long m90399Y0(long j10, long j11, long j12, RoundingMode roundingMode) {
        long jM81621d = C15988d.m81621d(j10, j11);
        if (jM81621d != Long.MAX_VALUE && jM81621d != Long.MIN_VALUE) {
            return C15988d.m81619b(jM81621d, j12, roundingMode);
        }
        long jM81620c = C15988d.m81620c(Math.abs(j11), Math.abs(j12));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jM81619b = C15988d.m81619b(j11, jM81620c, roundingMode2);
        long jM81619b2 = C15988d.m81619b(j12, jM81620c, roundingMode2);
        long jM81620c2 = C15988d.m81620c(Math.abs(j10), Math.abs(jM81619b2));
        long jM81619b3 = C15988d.m81619b(j10, jM81620c2, roundingMode2);
        long jM81619b4 = C15988d.m81619b(jM81619b2, jM81620c2, roundingMode2);
        long jM81621d2 = C15988d.m81621d(jM81619b3, jM81619b);
        if (jM81621d2 != Long.MAX_VALUE && jM81621d2 != Long.MIN_VALUE) {
            return C15988d.m81619b(jM81621d2, jM81619b4, roundingMode);
        }
        double d10 = jM81619b3 * (jM81619b / jM81619b4);
        if (d10 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d10 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return C15985a.m81610f(d10, roundingMode);
    }

    /* JADX INFO: renamed from: Z */
    public static int m90400Z(Context context) {
        return m90459y0(context) ? 1 : 5;
    }

    /* JADX INFO: renamed from: Z0 */
    public static void m90401Z0(long[] jArr, long j10, long j11, RoundingMode roundingMode) {
        if (j10 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i10 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long jM81619b = C15988d.m81619b(j11, j10, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = C15988d.m81619b(jArr[i10], jM81619b, roundingMode);
                i10++;
            }
            return;
        }
        if (j11 < j10 && j10 % j11 == 0) {
            long jM81619b2 = C15988d.m81619b(j10, j11, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = C15988d.m81621d(jArr[i10], jM81619b2);
                i10++;
            }
            return;
        }
        for (int i11 = 0; i11 < jArr.length; i11++) {
            long j12 = jArr[i11];
            if (j12 != 0) {
                if (j11 >= j12 && j11 % j12 == 0) {
                    jArr[i11] = C15988d.m81619b(j10, C15988d.m81619b(j11, j12, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j11 >= j12 || j12 % j11 != 0) {
                    jArr[i11] = m90399Y0(j12, j10, j11, roundingMode);
                } else {
                    jArr[i11] = C15988d.m81621d(j10, C15988d.m81619b(j12, j11, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m90402a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: a0 */
    public static long m90403a0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    /* JADX INFO: renamed from: a1 */
    public static String[] m90404a1(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Thread m90405b(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: b0 */
    public static long m90406b0(long j10) {
        return j10 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
    }

    /* JADX INFO: renamed from: b1 */
    public static String[] m90407b1(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: c */
    public static long m90408c(long j10, long j11, long j12) {
        long j13 = j10 + j11;
        return ((j10 ^ j13) & (j11 ^ j13)) < 0 ? j12 : j13;
    }

    /* JADX INFO: renamed from: c0 */
    public static int m90409c0(int i10) {
        return m90412d0(i10, ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: c1 */
    public static String[] m90410c1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m90404a1(str.trim(), "(\\s*,\\s*)");
    }

    /* JADX INFO: renamed from: d */
    public static int m90411d(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= jArr.length || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(jArr.length - 1, i11) : i11;
    }

    /* JADX INFO: renamed from: d0 */
    public static int m90412d0(int i10, ByteOrder byteOrder) {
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

    /* JADX INFO: renamed from: d1 */
    public static long m90413d1(long j10, long j11, long j12) {
        long j13 = j10 - j11;
        return ((j10 ^ j13) & (j11 ^ j10)) < 0 ? j12 : j13;
    }

    /* JADX INFO: renamed from: e */
    public static int m90414e(C18644x c18644x, long j10, boolean z10, boolean z11) {
        int i10;
        int iM90465d = c18644x.m90465d() - 1;
        int i11 = 0;
        while (i11 <= iM90465d) {
            int i12 = (i11 + iM90465d) >>> 1;
            if (c18644x.m90464c(i12) < j10) {
                i11 = i12 + 1;
            } else {
                iM90465d = i12 - 1;
            }
        }
        if (z10 && (i10 = iM90465d + 1) < c18644x.m90465d() && c18644x.m90464c(i10) == j10) {
            return i10;
        }
        if (z11 && iM90465d == -1) {
            return 0;
        }
        return iM90465d;
    }

    /* JADX INFO: renamed from: e0 */
    public static C1072a m90415e0(int i10, int i11, int i12) {
        return new C1072a.b().m5489y0("audio/raw").m5458T(i11).m5490z0(i12).m5483s0(i10).m5454P();
    }

    /* JADX INFO: renamed from: e1 */
    public static String m90416e1(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            sb2.append(Character.forDigit((bArr[i10] >> 4) & 15, 16));
            sb2.append(Character.forDigit(bArr[i10] & 15, 16));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static int m90417f(int[] iArr, int i10, boolean z10, boolean z11) {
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

    /* JADX INFO: renamed from: f0 */
    public static int m90418f0(int i10, int i11) {
        return m90378O(i10) * i11;
    }

    /* JADX INFO: renamed from: f1 */
    public static long m90419f1(int i10, int i11) {
        return m90422g1(i11) | (m90422g1(i10) << 32);
    }

    /* JADX INFO: renamed from: g */
    public static int m90420g(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    /* JADX INFO: renamed from: g0 */
    public static long m90421g0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    /* JADX INFO: renamed from: g1 */
    public static long m90422g1(int i10) {
        return ((long) i10) & 4294967295L;
    }

    /* JADX INFO: renamed from: h */
    public static <T> T m90423h(T t10) {
        return t10;
    }

    /* JADX INFO: renamed from: h0 */
    public static List<String> m90424h0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i10 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i10 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i10 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i10 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i10 & 256) != 0) {
            arrayList.add(HttpConstants.SIGN);
        }
        if ((i10 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i10 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i10 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i10 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i10 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h1 */
    public static long m90425h1(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    /* JADX INFO: renamed from: i */
    public static <T> T[] m90426i(T[] tArr) {
        return tArr;
    }

    /* JADX INFO: renamed from: i0 */
    public static List<String> m90427i0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static int m90428j(int i10, int i11) {
        return ((i10 + i11) - 1) / i11;
    }

    /* JADX INFO: renamed from: j0 */
    public static String[] m90429j0() {
        String[] strArrM90431k0 = m90431k0();
        for (int i10 = 0; i10 < strArrM90431k0.length; i10++) {
            strArrM90431k0[i10] = m90377N0(strArrM90431k0[i10]);
        }
        return strArrM90431k0;
    }

    /* JADX INFO: renamed from: k */
    public static long m90430k(long j10, long j11) {
        return ((j10 + j11) - 1) / j11;
    }

    /* JADX INFO: renamed from: k0 */
    public static String[] m90431k0() {
        return m90433l0(Resources.getSystem().getConfiguration());
    }

    /* JADX INFO: renamed from: l */
    public static void m90432l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static String[] m90433l0(Configuration configuration) {
        return m90404a1(configuration.getLocales().toLanguageTags(), SystemInfoUtil.COMMA);
    }

    /* JADX INFO: renamed from: m */
    public static float m90434m(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    /* JADX INFO: renamed from: m0 */
    public static String m90435m0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            C18642w.m90340e("Util", "Failed to read system property " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m90436n(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    /* JADX INFO: renamed from: n0 */
    public static String m90437n0(int i10) {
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
            case 6:
                return "camera motion";
            default:
                if (i10 < 10000) {
                    return "?";
                }
                return "custom (" + i10 + ")";
        }
    }

    /* JADX INFO: renamed from: o */
    public static long m90438o(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    /* JADX INFO: renamed from: o0 */
    public static byte[] m90439o0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: p */
    public static <T> boolean m90440p(SparseArray<T> sparseArray, int i10) {
        return sparseArray.indexOfKey(i10) >= 0;
    }

    /* JADX INFO: renamed from: p0 */
    public static int m90441p0(Uri uri) {
        int iM90443q0;
        String scheme = uri.getScheme();
        if (scheme != null && (C14880c.m77247a("rtsp", scheme) || C14880c.m77247a("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM90443q0 = m90443q0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM90443q0;
        }
        Matcher matcher = f94557k.matcher((CharSequence) C18598a.m90016e(uri.getPath()));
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

    /* JADX INFO: renamed from: q */
    public static boolean m90442q(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public static int m90443q0(String str) {
        String strM77251e = C14880c.m77251e(str);
        strM77251e.getClass();
        switch (strM77251e) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: r */
    public static <T> boolean m90444r(SparseArray<T> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!Objects.equals(sparseArray.valueAt(i10), sparseArray2.get(sparseArray.keyAt(i10)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    public static int m90445r0(Uri uri, String str) {
        if (str == null) {
            return m90441p0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: s */
    public static <T> int m90446s(SparseArray<T> sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i10)) * 31) + Objects.hashCode(sparseArray.valueAt(i10));
        }
        return iKeyAt;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m90447s0(C18615i0 c18615i0, C18615i0 c18615i1, Inflater inflater) {
        if (c18615i0.m90111a() == 0) {
            return false;
        }
        if (c18615i1.m90113b() < c18615i0.m90111a()) {
            c18615i1.m90116d(c18615i0.m90111a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c18615i0.m90119f(), c18615i0.m90120g(), c18615i0.m90111a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c18615i1.m90119f(), iInflate, c18615i1.m90113b() - iInflate);
                if (inflater.finished()) {
                    c18615i1.m90110Z(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c18615i1.m90113b()) {
                        c18615i1.m90116d(c18615i1.m90113b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th2) {
                inflater.reset();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m90448t(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            int iM82804b = C16478i.m82804b(bArr[i10]);
            i12 = m90450u(iM82804b & 15, m90450u(iM82804b >> 4, i12));
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: t0 */
    public static String m90449t0(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: u */
    public static int m90450u(int i10, int i11) {
        return (f94562p[(i10 ^ ((i11 >> 12) & 255)) & 255] ^ ((i11 << 4) & 65535)) & 65535;
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m90451u0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: v */
    public static int m90452v(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f94561o[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m90453v0(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m90454w(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f94563q[i12 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m90455w0(int i10) {
        return i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4;
    }

    /* JADX INFO: renamed from: x */
    public static Handler m90456x(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m90457x0(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4;
    }

    /* JADX INFO: renamed from: y */
    public static Handler m90458y() {
        return m90460z(null);
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m90459y0(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i10 == 30) {
            String str = Build.MODEL;
            if (C14880c.m77247a(str, "moto g(20)") || C14880c.m77247a(str, "rmx3231")) {
                return true;
            }
        }
        return i10 == 34 && C14880c.m77247a(Build.MODEL, "sm-x200");
    }

    /* JADX INFO: renamed from: z */
    public static Handler m90460z(Handler.Callback callback) {
        return m90456x((Looper) C18598a.m90020i(Looper.myLooper()), callback);
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m90461z0(int i10) {
        return i10 == 10 || i10 == 13;
    }
}
