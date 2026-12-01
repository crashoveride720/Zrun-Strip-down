package p456ld;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.recyclerview.widget.C1167l;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.NodeType;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11759a0;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.math.Primes;
import p416jg.C14880c;
import p416jg.C14882e;
import p614rp.C18246q0;
import p640tb.C18822o1;
import p640tb.InterfaceC18838r2;

/* JADX INFO: renamed from: ld.m0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15703m0 {

    /* JADX INFO: renamed from: a */
    public static final int f83822a;

    /* JADX INFO: renamed from: b */
    public static final String f83823b;

    /* JADX INFO: renamed from: c */
    public static final String f83824c;

    /* JADX INFO: renamed from: d */
    public static final String f83825d;

    /* JADX INFO: renamed from: e */
    public static final String f83826e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f83827f;

    /* JADX INFO: renamed from: g */
    public static final Pattern f83828g;

    /* JADX INFO: renamed from: h */
    public static final Pattern f83829h;

    /* JADX INFO: renamed from: i */
    public static final Pattern f83830i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f83831j;

    /* JADX INFO: renamed from: k */
    public static HashMap<String, String> f83832k;

    /* JADX INFO: renamed from: l */
    public static final String[] f83833l;

    /* JADX INFO: renamed from: m */
    public static final String[] f83834m;

    /* JADX INFO: renamed from: n */
    public static final int[] f83835n;

    /* JADX INFO: renamed from: o */
    public static final int[] f83836o;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f83822a = i10;
        String str = Build.DEVICE;
        f83823b = str;
        String str2 = Build.MANUFACTURER;
        f83824c = str2;
        String str3 = Build.MODEL;
        f83825d = str3;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 17 + String.valueOf(str3).length() + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(i10);
        f83826e = sb2.toString();
        f83827f = new byte[0];
        f83828g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f83829h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f83830i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f83831j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f83833l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", C11807bt.f67047ae, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f83834m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f83835n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f83836o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, WebSocketProtocol.PAYLOAD_SHORT, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 245, Command.CMD_SET_DEVICE_STORAGE, 223, Command.CMD_GET_EXTERNAL_FLASH_MSG, 209, 196, 195, 202, FAUEnum.PR_TRACK_FAILED, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, Command.CMD_SPORTS_INFO_STATUS_SYNC, 161, 180, 179, 186, 189, 199, 192, 201, FAUEnum.PR_TRACK_ERROR, 219, 220, Command.CMD_GET_LOW_LATENCY_SETTINGS, 210, 255, 248, Command.CMD_PHONE_NUMBER_PLAY_MODE, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, Command.CMD_HEALTH_SETTING, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, Command.CMD_NFC_OPERATION, 249, 254, 247, 240, 229, 226, 235, 236, Command.CMD_ADV_GET_INFO, 198, FAUEnum.PR_TRACK_NO_RESULT, 200, 221, 218, Primes.SMALL_FACTOR_LIMIT, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, BDLocation.TypeServerError, 178, 181, 188, 187, BNExpandConstraintLayout.MIN_DISTANCE, 145, 152, 159, 138, 141, 132, 131, 222, Command.CMD_GET_DEVICE_CONFIG_INFO, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    public static String m80575A(byte[] bArr) {
        return new String(bArr, C14882e.f81050c);
    }

    /* JADX INFO: renamed from: A0 */
    public static <T> T[] m80576A0(T[] tArr, int i10, int i11) {
        C15678a.m80389a(i10 >= 0);
        C15678a.m80389a(i11 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i10, i11);
    }

    /* JADX INFO: renamed from: B */
    public static String m80577B(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, C14882e.f81050c);
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m80578B0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: C */
    public static int m80579C(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m80580C0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: D */
    public static int m80581D(int i10) {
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
                int i11 = f83822a;
                return (i11 < 23 && i11 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public static long m80582D0(long j10, long j11, long j12) {
        if (j12 >= j11 && j12 % j11 == 0) {
            return j10 / (j12 / j11);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return j10 * (j11 / j12);
        }
        return (long) (j10 * (j11 / j12));
    }

    /* JADX INFO: renamed from: E */
    public static InterfaceC18838r2.b m80583E(InterfaceC18838r2 interfaceC18838r2, InterfaceC18838r2.b bVar) {
        boolean zMo91539b = interfaceC18838r2.mo91539b();
        boolean zMo91073s = interfaceC18838r2.mo91073s();
        boolean zMo91072p = interfaceC18838r2.mo91072p();
        boolean zMo91070i = interfaceC18838r2.mo91070i();
        boolean zMo91074w = interfaceC18838r2.mo91074w();
        boolean zMo91071k = interfaceC18838r2.mo91071k();
        boolean zM91354u = interfaceC18838r2.mo91547m().m91354u();
        boolean z10 = false;
        InterfaceC18838r2.b.a aVarM91565d = new InterfaceC18838r2.b.a().m91563b(bVar).m91565d(4, !zMo91539b).m91565d(5, zMo91073s && !zMo91539b).m91565d(6, zMo91072p && !zMo91539b).m91565d(7, !zM91354u && (zMo91072p || !zMo91074w || zMo91073s) && !zMo91539b).m91565d(8, zMo91070i && !zMo91539b).m91565d(9, !zM91354u && (zMo91070i || (zMo91074w && zMo91071k)) && !zMo91539b).m91565d(10, !zMo91539b).m91565d(11, zMo91073s && !zMo91539b);
        if (zMo91073s && !zMo91539b) {
            z10 = true;
        }
        return aVarM91565d.m91565d(12, z10).m91566e();
    }

    /* JADX INFO: renamed from: E0 */
    public static void m80584E0(long[] jArr, long j10, long j11) {
        int i10 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long j12 = j11 / j10;
            while (i10 < jArr.length) {
                jArr[i10] = jArr[i10] / j12;
                i10++;
            }
            return;
        }
        if (j11 >= j10 || j10 % j11 != 0) {
            double d10 = j10 / j11;
            while (i10 < jArr.length) {
                jArr[i10] = (long) (jArr[i10] * d10);
                i10++;
            }
            return;
        }
        long j13 = j10 / j11;
        while (i10 < jArr.length) {
            jArr[i10] = jArr[i10] * j13;
            i10++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static int m80585F(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    /* JADX INFO: renamed from: F0 */
    public static String[] m80586F0(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: G */
    public static String m80587G(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < objArr.length; i10++) {
            sb2.append(objArr[i10].getClass().getSimpleName());
            if (i10 < objArr.length - 1) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: G0 */
    public static String[] m80588G0(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: H */
    public static String m80589H(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return C14880c.m77252f(networkCountryIso);
            }
        }
        return C14880c.m77252f(Locale.getDefault().getCountry());
    }

    /* JADX INFO: renamed from: H0 */
    public static String[] m80590H0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m80586F0(str.trim(), "(\\s*,\\s*)");
    }

    /* JADX INFO: renamed from: I */
    public static Point m80591I(Context context) {
        DisplayManager displayManager;
        Display display = (f83822a < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) C15678a.m80393e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m80593J(context, display);
    }

    /* JADX INFO: renamed from: I0 */
    public static long m80592I0(long j10, long j11, long j12) {
        long j13 = j10 - j11;
        return ((j10 ^ j13) & (j11 ^ j10)) < 0 ? j12 : j13;
    }

    /* JADX INFO: renamed from: J */
    public static Point m80593J(Context context, Display display) {
        if (display.getDisplayId() == 0 && m80651r0(context)) {
            String strM80627f0 = f83822a < 28 ? m80627f0("sys.display-size") : m80627f0("vendor.display-size");
            if (!TextUtils.isEmpty(strM80627f0)) {
                try {
                    String[] strArrM80586F0 = m80586F0(strM80627f0.trim(), "x");
                    if (strArrM80586F0.length == 2) {
                        int i10 = Integer.parseInt(strArrM80586F0[0]);
                        int i11 = Integer.parseInt(strArrM80586F0[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String strValueOf = String.valueOf(strM80627f0);
                C15710s.m80711c("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
            }
            if ("Sony".equals(f83824c) && f83825d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i12 = f83822a;
        if (i12 >= 23) {
            m80603O(display, point);
        } else if (i12 >= 17) {
            m80601N(display, point);
        } else {
            m80599M(display, point);
        }
        return point;
    }

    /* JADX INFO: renamed from: J0 */
    public static byte[] m80594J0(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    /* JADX INFO: renamed from: K */
    public static Looper m80595K() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: K0 */
    public static long m80596K0(int i10, int i11) {
        return m80598L0(i11) | (m80598L0(i10) << 32);
    }

    /* JADX INFO: renamed from: L */
    public static Locale m80597L() {
        return f83822a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    /* JADX INFO: renamed from: L0 */
    public static long m80598L0(int i10) {
        return ((long) i10) & 4294967295L;
    }

    /* JADX INFO: renamed from: M */
    public static void m80599M(Display display, Point point) {
        display.getSize(point);
    }

    /* JADX INFO: renamed from: M0 */
    public static CharSequence m80600M0(CharSequence charSequence, int i10) {
        return charSequence.length() <= i10 ? charSequence : charSequence.subSequence(0, i10);
    }

    /* JADX INFO: renamed from: N */
    public static void m80601N(Display display, Point point) {
        display.getRealSize(point);
    }

    /* JADX INFO: renamed from: N0 */
    public static long m80602N0(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    /* JADX INFO: renamed from: O */
    public static void m80603O(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* JADX INFO: renamed from: O0 */
    public static void m80604O0(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: P */
    public static int m80605P(int i10) {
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

    /* JADX INFO: renamed from: Q */
    public static int m80606Q(String str) {
        String[] strArrM80586F0;
        int length;
        int i10 = 0;
        if (str == null || (length = (strArrM80586F0 = m80586F0(str, JNISearchConst.LAYER_ID_DIVIDER)).length) < 2) {
            return 0;
        }
        String str2 = strArrM80586F0[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrM80586F0[length - 2]);
        try {
            i10 = Integer.parseInt((String) C15678a.m80393e(str2));
            if (z10) {
                return -i10;
            }
        } catch (NumberFormatException unused) {
        }
        return i10;
    }

    /* JADX INFO: renamed from: R */
    public static String m80607R(int i10) {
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

    /* JADX INFO: renamed from: S */
    public static String m80608S(Locale locale) {
        return f83822a >= 21 ? m80609T(locale) : locale.toString();
    }

    /* JADX INFO: renamed from: T */
    public static String m80609T(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: U */
    public static long m80610U(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    /* JADX INFO: renamed from: V */
    public static long m80611V(long j10) {
        return j10 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
    }

    /* JADX INFO: renamed from: W */
    public static int m80612W(int i10) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 2;
        }
        if (i10 != 24) {
            return i10 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    /* JADX INFO: renamed from: X */
    public static C18822o1 m80613X(int i10, int i11, int i12) {
        return new C18822o1.b().m91474e0("audio/raw").m91451H(i11).m91475f0(i12).m91468Y(i10).m91448E();
    }

    /* JADX INFO: renamed from: Y */
    public static int m80614Y(int i10, int i11) {
        if (i10 != 2) {
            if (i10 == 3) {
                return i11;
            }
            if (i10 != 4) {
                if (i10 != 268435456) {
                    if (i10 == 536870912) {
                        return i11 * 3;
                    }
                    if (i10 != 805306368) {
                        C18246q0.m88765a();
                        return 0;
                    }
                }
            }
            return i11 * 4;
        }
        return i11 * 2;
    }

    /* JADX INFO: renamed from: Z */
    public static long m80615Z(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m80616a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: a0 */
    public static int m80617a0(int i10) {
        if (i10 == 13) {
            return 1;
        }
        switch (i10) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m80618b(long j10, long j11, long j12) {
        long j13 = j10 + j11;
        return ((j10 ^ j13) & (j11 ^ j13)) < 0 ? j12 : j13;
    }

    /* JADX INFO: renamed from: b0 */
    public static String m80619b0(StringBuilder sb2, Formatter formatter, long j10) {
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        String str = j10 < 0 ? "-" : "";
        long jAbs = (Math.abs(j10) + 500) / 1000;
        long j11 = jAbs % 60;
        long j12 = (jAbs / 60) % 60;
        long j13 = jAbs / 3600;
        sb2.setLength(0);
        return j13 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j13), Long.valueOf(j12), Long.valueOf(j11)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11)).toString();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m80620c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c0 */
    public static String[] m80621c0() {
        String[] strArrM80623d0 = m80623d0();
        for (int i10 = 0; i10 < strArrM80623d0.length; i10++) {
            strArrM80623d0[i10] = m80663x0(strArrM80623d0[i10]);
        }
        return strArrM80623d0;
    }

    /* JADX INFO: renamed from: d */
    public static <T extends Comparable<? super T>> int m80622d(List<? extends Comparable<? super T>> list, T t10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= size || list.get(i10).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(list.size() - 1, i11) : i11;
    }

    /* JADX INFO: renamed from: d0 */
    public static String[] m80623d0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f83822a >= 24 ? m80625e0(configuration) : new String[]{m80608S(configuration.locale)};
    }

    /* JADX INFO: renamed from: e */
    public static int m80624e(long[] jArr, long j10, boolean z10, boolean z11) {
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

    /* JADX INFO: renamed from: e0 */
    public static String[] m80625e0(Configuration configuration) {
        return m80586F0(configuration.getLocales().toLanguageTags(), SystemInfoUtil.COMMA);
    }

    /* JADX INFO: renamed from: f */
    public static <T extends Comparable<? super T>> int m80626f(List<? extends Comparable<? super T>> list, T t10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || list.get(i10).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    /* JADX INFO: renamed from: f0 */
    public static String m80627f0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            String strValueOf = String.valueOf(str);
            C15710s.m80712d("Util", strValueOf.length() != 0 ? "Failed to read system property ".concat(strValueOf) : new String("Failed to read system property "), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m80628g(C15711t c15711t, long j10, boolean z10, boolean z11) {
        int i10;
        int iM80721c = c15711t.m80721c() - 1;
        int i11 = 0;
        while (i11 <= iM80721c) {
            int i12 = (i11 + iM80721c) >>> 1;
            if (c15711t.m80720b(i12) < j10) {
                i11 = i12 + 1;
            } else {
                iM80721c = i12 - 1;
            }
        }
        if (z10 && (i10 = iM80721c + 1) < c15711t.m80721c() && c15711t.m80720b(i10) == j10) {
            return i10;
        }
        if (z11 && iM80721c == -1) {
            return 0;
        }
        return iM80721c;
    }

    /* JADX INFO: renamed from: g0 */
    public static String m80629g0(int i10) {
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
                StringBuilder sb2 = new StringBuilder(20);
                sb2.append("custom (");
                sb2.append(i10);
                sb2.append(")");
                return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m80630h(int[] iArr, int i10, boolean z10, boolean z11) {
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

    /* JADX INFO: renamed from: h0 */
    public static byte[] m80631h0(String str) {
        return str.getBytes(C14882e.f81050c);
    }

    /* JADX INFO: renamed from: i */
    public static int m80632i(long[] jArr, long j10, boolean z10, boolean z11) {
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

    /* JADX INFO: renamed from: i0 */
    public static int m80633i0(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && C14880c.m77247a("rtsp", scheme)) {
            return 3;
        }
        String path = uri.getPath();
        if (path == null) {
            return 4;
        }
        return m80635j0(path);
    }

    /* JADX INFO: renamed from: j */
    public static <T> T m80634j(T t10) {
        return t10;
    }

    /* JADX INFO: renamed from: j0 */
    public static int m80635j0(String str) {
        String strM77251e = C14880c.m77251e(str);
        if (strM77251e.endsWith(".mpd")) {
            return 0;
        }
        if (strM77251e.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = f83831j.matcher(strM77251e);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup == null) {
            return 1;
        }
        if (strGroup.contains("format=mpd-time-csf")) {
            return 0;
        }
        return strGroup.contains("format=m3u8-aapl") ? 2 : 1;
    }

    /* JADX INFO: renamed from: k */
    public static <T> T[] m80636k(T[] tArr) {
        return tArr;
    }

    /* JADX INFO: renamed from: k0 */
    public static int m80637k0(Uri uri, String str) {
        if (str == null) {
            return m80633i0(uri);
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

    /* JADX INFO: renamed from: l */
    public static int m80638l(int i10, int i11) {
        return ((i10 + i11) - 1) / i11;
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m80639l0(C15681b0 c15681b0, C15681b0 c15681b1, Inflater inflater) {
        if (c15681b0.m80436a() <= 0) {
            return false;
        }
        if (c15681b1.m80437b() < c15681b0.m80436a()) {
            c15681b1.m80438c(c15681b0.m80436a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c15681b0.m80439d(), c15681b0.m80440e(), c15681b0.m80436a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c15681b1.m80439d(), iInflate, c15681b1.m80437b() - iInflate);
                if (inflater.finished()) {
                    c15681b1.m80433O(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c15681b1.m80437b()) {
                        c15681b1.m80438c(c15681b1.m80437b() * 2);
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

    /* JADX INFO: renamed from: m */
    public static void m80640m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m80641m0(Context context) {
        return f83822a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: n */
    public static int m80642n(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m80643n0(int i10) {
        return i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    /* JADX INFO: renamed from: o */
    public static float m80644o(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m80645o0(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    /* JADX INFO: renamed from: p */
    public static int m80646p(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m80647p0(int i10) {
        return i10 == 10 || i10 == 13;
    }

    /* JADX INFO: renamed from: q */
    public static long m80648q(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m80649q0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    /* JADX INFO: renamed from: r */
    public static int m80650r(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f83835n[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m80651r0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: s */
    public static int m80652s(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f83836o[i12 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: s0 */
    public static int m80653s0(int[] iArr, int i10) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public static Handler m80654t(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: t0 */
    public static String m80655t0(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f83834m;
            if (i10 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i10])) {
                String strValueOf = String.valueOf(strArr[i10 + 1]);
                String strSubstring = str.substring(strArr[i10].length());
                return strSubstring.length() != 0 ? strValueOf.concat(strSubstring) : new String(strValueOf);
            }
            i10 += 2;
        }
    }

    /* JADX INFO: renamed from: u */
    public static Handler m80656u() {
        return m80658v(null);
    }

    /* JADX INFO: renamed from: u0 */
    public static <T> void m80657u0(List<T> list, int i10, int i11, int i12) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
            arrayDeque.addFirst(list.remove(i10 + i13));
        }
        list.addAll(Math.min(i12, list.size()), arrayDeque);
    }

    /* JADX INFO: renamed from: v */
    public static Handler m80658v(Handler.Callback callback) {
        return m80654t((Looper) C15678a.m80396h(Looper.myLooper()), callback);
    }

    /* JADX INFO: renamed from: v0 */
    public static long m80659v0(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    /* JADX INFO: renamed from: w */
    public static Handler m80660w() {
        return m80662x(null);
    }

    /* JADX INFO: renamed from: w0 */
    public static ExecutorService m80661w0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: ld.l0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C15703m0.m80616a(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static Handler m80662x(Handler.Callback callback) {
        return m80654t(m80595K(), callback);
    }

    /* JADX INFO: renamed from: x0 */
    public static String m80663x0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM77251e = C14880c.m77251e(str);
        String str2 = m80588G0(strM77251e, "-")[0];
        if (f83832k == null) {
            f83832k = m80664y();
        }
        String str3 = f83832k.get(str2);
        if (str3 != null) {
            String strSubstring = strM77251e.substring(str2.length());
            strM77251e = strSubstring.length() != 0 ? str3.concat(strSubstring) : new String(str3);
            str2 = str3;
        }
        return ("no".equals(str2) || C11807bt.f67025aI.equals(str2) || "zh".equals(str2)) ? m80655t0(strM77251e) : strM77251e;
    }

    /* JADX INFO: renamed from: y */
    public static HashMap<String, String> m80664y() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f83833l.length);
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
            String[] strArr = f83833l;
            if (i10 >= strArr.length) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public static <T> T[] m80665y0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* JADX INFO: renamed from: z */
    public static String m80666z(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: z0 */
    public static <T> T[] m80667z0(T[] tArr, int i10) {
        C15678a.m80389a(i10 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i10);
    }
}
