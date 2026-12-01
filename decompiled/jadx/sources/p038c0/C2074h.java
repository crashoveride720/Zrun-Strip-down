package p038c0;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.InterfaceC0667d;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p022b0.EnumC1427v;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: c0.h */
/* JADX INFO: loaded from: classes.dex */
public class C2074h {

    /* JADX INFO: renamed from: c */
    public static final String[] f9516c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d */
    public static final C2076j[] f9517d;

    /* JADX INFO: renamed from: e */
    public static final C2076j[] f9518e;

    /* JADX INFO: renamed from: f */
    public static final C2076j[] f9519f;

    /* JADX INFO: renamed from: g */
    public static final C2076j[] f9520g;

    /* JADX INFO: renamed from: h */
    public static final C2076j[] f9521h;

    /* JADX INFO: renamed from: i */
    public static final C2076j[][] f9522i;

    /* JADX INFO: renamed from: j */
    public static final HashSet<String> f9523j;

    /* JADX INFO: renamed from: a */
    public final List<Map<String, C2073g>> f9524a;

    /* JADX INFO: renamed from: b */
    public final ByteOrder f9525b;

    /* JADX INFO: renamed from: c0.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9526a;

        static {
            int[] iArr = new int[EnumC1427v.values().length];
            f9526a = iArr;
            try {
                iArr[EnumC1427v.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9526a[EnumC1427v.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9526a[EnumC1427v.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: c0.h$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final Pattern f9527c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d */
        public static final Pattern f9528d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e */
        public static final Pattern f9529e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f */
        public static final List<HashMap<String, C2076j>> f9530f = Collections.list(new a());

        /* JADX INFO: renamed from: a */
        public final List<Map<String, C2073g>> f9531a = Collections.list(new C21452b());

        /* JADX INFO: renamed from: b */
        public final ByteOrder f9532b;

        /* JADX INFO: renamed from: c0.h$b$a */
        public class a implements Enumeration<HashMap<String, C2076j>> {

            /* JADX INFO: renamed from: a */
            public int f9533a = 0;

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, C2076j> nextElement() {
                HashMap<String, C2076j> map = new HashMap<>();
                for (C2076j c2076j : C2074h.f9522i[this.f9533a]) {
                    map.put(c2076j.f9549b, c2076j);
                }
                this.f9533a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f9533a < C2074h.f9522i.length;
            }
        }

        /* JADX INFO: renamed from: c0.h$b$b, reason: collision with other inner class name */
        public class C21452b implements Enumeration<Map<String, C2073g>> {

            /* JADX INFO: renamed from: a */
            public int f9534a = 0;

            public C21452b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, C2073g> nextElement() {
                this.f9534a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f9534a < C2074h.f9522i.length;
            }
        }

        /* JADX INFO: renamed from: c0.h$b$c */
        public class c implements Enumeration<Map<String, C2073g>> {

            /* JADX INFO: renamed from: a */
            public final Enumeration<Map<String, C2073g>> f9536a;

            public c() {
                this.f9536a = Collections.enumeration(b.this.f9531a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, C2073g> nextElement() {
                return new HashMap(this.f9536a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f9536a.hasMoreElements();
            }
        }

        public b(ByteOrder byteOrder) {
            this.f9532b = byteOrder;
        }

        /* JADX INFO: renamed from: b */
        public static Pair<Integer, Integer> m8903b(String str) {
            if (str.contains(SystemInfoUtil.COMMA)) {
                String[] strArrSplit = str.split(SystemInfoUtil.COMMA, -1);
                Pair<Integer, Integer> pairM8903b = m8903b(strArrSplit[0]);
                if (((Integer) pairM8903b.first).intValue() == 2) {
                    return pairM8903b;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairM8903b2 = m8903b(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairM8903b2.first).equals(pairM8903b.first) || ((Integer) pairM8903b2.second).equals(pairM8903b.first)) ? ((Integer) pairM8903b.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairM8903b.second).intValue() == -1 || !(((Integer) pairM8903b2.first).equals(pairM8903b.second) || ((Integer) pairM8903b2.second).equals(pairM8903b.second))) ? -1 : ((Integer) pairM8903b.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairM8903b = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairM8903b = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairM8903b;
            }
            if (!str.contains(WatchConstant.FAT_FS_ROOT)) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                            return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split(WatchConstant.FAT_FS_ROOT, -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        /* JADX INFO: renamed from: a */
        public C2074h m8904a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                m8906d("ExposureProgram", String.valueOf(0), list);
                m8906d("ExifVersion", "0230", list);
                m8906d("ComponentsConfiguration", "1,2,3,0", list);
                m8906d("MeteringMode", String.valueOf(0), list);
                m8906d("LightSource", String.valueOf(0), list);
                m8906d("FlashpixVersion", "0100", list);
                m8906d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                m8906d("FileSource", String.valueOf(3), list);
                m8906d("SceneType", String.valueOf(1), list);
                m8906d("CustomRendered", String.valueOf(0), list);
                m8906d("SceneCaptureType", String.valueOf(0), list);
                m8906d("Contrast", String.valueOf(0), list);
                m8906d("Saturation", String.valueOf(0), list);
                m8906d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                m8906d("GPSVersionID", "2300", list);
                m8906d("GPSSpeedRef", "K", list);
                m8906d("GPSTrackRef", "T", list);
                m8906d("GPSImgDirectionRef", "T", list);
                m8906d("GPSDestBearingRef", "T", list);
                m8906d("GPSDestDistanceRef", "K", list);
            }
            return new C2074h(this.f9532b, list);
        }

        /* JADX INFO: renamed from: c */
        public b m8905c(String str, String str2) {
            m8907e(str, str2, this.f9531a);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final void m8906d(String str, String str2, List<Map<String, C2073g>> list) {
            Iterator<Map<String, C2073g>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            m8907e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Switch 'out' block B:44:0x013d for B:65:0x018c already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: e */
        public final void m8907e(String str, String str2, List<Map<String, C2073g>> list) {
            int i10;
            int i11;
            b bVar = this;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = f9528d.matcher(strReplaceAll).find();
                boolean zFind2 = f9529e.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    C20303h1.m95795l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", SystemInfoUtil.COLON);
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str4 = str3;
            int i12 = 2;
            int i13 = 1;
            if (strReplaceAll != null && C2074h.f9523j.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = f9527c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        C20303h1.m95795l("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) C18595i.m90007g(matcher.group(1))) + "/1," + Integer.parseInt((String) C18595i.m90007g(matcher.group(2))) + "/1," + Integer.parseInt((String) C18595i.m90007g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new C2077k(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        C20303h1.m95796m("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll, e10);
                        return;
                    }
                }
            }
            int i14 = 0;
            while (i14 < C2074h.f9522i.length) {
                C2076j c2076j = f9530f.get(i14).get(str4);
                if (c2076j == null) {
                    i10 = i13;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairM8903b = m8903b(strReplaceAll);
                        int i15 = -1;
                        if (c2076j.f9550c == ((Integer) pairM8903b.first).intValue() || c2076j.f9550c == ((Integer) pairM8903b.second).intValue()) {
                            i11 = c2076j.f9550c;
                        } else {
                            int i16 = c2076j.f9551d;
                            if (i16 == -1 || !(i16 == ((Integer) pairM8903b.first).intValue() || c2076j.f9551d == ((Integer) pairM8903b.second).intValue())) {
                                i11 = c2076j.f9550c;
                                if (i11 == i13 || i11 == 7 || i11 == i12) {
                                }
                            } else {
                                i11 = c2076j.f9551d;
                            }
                        }
                        String str5 = WatchConstant.FAT_FS_ROOT;
                        switch (i11) {
                            case 1:
                                i10 = i13;
                                list.get(i14).put(str4, C2073g.m8889a(strReplaceAll));
                                continue;
                            case 2:
                            case 7:
                                i10 = i13;
                                list.get(i14).put(str4, C2073g.m8893e(strReplaceAll));
                                continue;
                            case 3:
                                i10 = i13;
                                String[] strArrSplit = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                    iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                                }
                                list.get(i14).put(str4, C2073g.m8897i(iArr, bVar.f9532b));
                                continue;
                            case 4:
                                i10 = i13;
                                String[] strArrSplit2 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                                    jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                                }
                                list.get(i14).put(str4, C2073g.m8895g(jArr, bVar.f9532b));
                                continue;
                            case 5:
                                i10 = i13;
                                int i19 = -1;
                                String[] strArrSplit3 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                C2077k[] c2077kArr = new C2077k[strArrSplit3.length];
                                int i20 = 0;
                                while (i20 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i20].split(WatchConstant.FAT_FS_ROOT, i19);
                                    c2077kArr[i20] = new C2077k((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i10]));
                                    i20++;
                                    i19 = -1;
                                }
                                bVar = this;
                                list.get(i14).put(str4, C2073g.m8896h(c2077kArr, bVar.f9532b));
                                continue;
                            case 9:
                                i10 = i13;
                                String[] strArrSplit5 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i21 = 0; i21 < strArrSplit5.length; i21++) {
                                    iArr2[i21] = Integer.parseInt(strArrSplit5[i21]);
                                }
                                list.get(i14).put(str4, C2073g.m8891c(iArr2, bVar.f9532b));
                                continue;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                C2077k[] c2077kArr2 = new C2077k[strArrSplit6.length];
                                int i22 = 0;
                                while (i22 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i22].split(str5, i15);
                                    int i23 = i13;
                                    c2077kArr2[i22] = new C2077k((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i23]));
                                    i22++;
                                    i13 = i23;
                                    str5 = str5;
                                    i15 = -1;
                                }
                                i10 = i13;
                                list.get(i14).put(str4, C2073g.m8892d(c2077kArr2, bVar.f9532b));
                                continue;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i24 = 0; i24 < strArrSplit8.length; i24++) {
                                    dArr[i24] = Double.parseDouble(strArrSplit8[i24]);
                                }
                                list.get(i14).put(str4, C2073g.m8890b(dArr, bVar.f9532b));
                                break;
                        }
                    } else {
                        list.get(i14).remove(str4);
                    }
                    i10 = i13;
                }
                i14++;
                i13 = i10;
                i12 = 2;
            }
        }

        /* JADX INFO: renamed from: f */
        public b m8908f(long j10) {
            return m8905c("ExposureTime", String.valueOf(j10 / 1000000000));
        }

        /* JADX INFO: renamed from: g */
        public b m8909g(EnumC1427v enumC1427v) {
            int i10;
            if (enumC1427v == EnumC1427v.UNKNOWN) {
                return this;
            }
            int i11 = a.f9526a[enumC1427v.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    C20303h1.m95795l("ExifData", "Unknown flash state: " + enumC1427v);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                m8905c("LightSource", String.valueOf(4));
            }
            return m8905c("Flash", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: h */
        public b m8910h(float f10) {
            return m8905c("FocalLength", new C2077k((long) (f10 * 1000.0f), 1000L).toString());
        }

        /* JADX INFO: renamed from: i */
        public b m8911i(int i10) {
            return m8905c("ImageLength", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: j */
        public b m8912j(int i10) {
            return m8905c("ImageWidth", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: k */
        public b m8913k(int i10) {
            return m8905c("SensitivityType", String.valueOf(3)).m8905c("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        /* JADX INFO: renamed from: l */
        public b m8914l(float f10) {
            return m8905c("FNumber", String.valueOf(f10));
        }

        /* JADX INFO: renamed from: m */
        public b m8915m(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                C20303h1.m95795l("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return m8905c("Orientation", String.valueOf(i11));
        }

        /* JADX INFO: renamed from: n */
        public b m8916n(c cVar) {
            String strValueOf;
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            return m8905c("WhiteBalance", strValueOf);
        }
    }

    /* JADX INFO: renamed from: c0.h$c */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        C2076j[] c2076jArr = {new C2076j("ImageWidth", 256, 3, 4), new C2076j("ImageLength", BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, 3, 4), new C2076j("Make", 271, 2), new C2076j("Model", BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 2), new C2076j("Orientation", BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 3), new C2076j("XResolution", 282, 5), new C2076j("YResolution", 283, 5), new C2076j("ResolutionUnit", 296, 3), new C2076j("Software", 305, 2), new C2076j("DateTime", ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA, 2), new C2076j("YCbCrPositioning", BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM, 3), new C2076j("SubIFDPointer", 330, 4), new C2076j("ExifIFDPointer", 34665, 4), new C2076j("GPSInfoIFDPointer", 34853, 4)};
        f9517d = c2076jArr;
        C2076j[] c2076jArr2 = {new C2076j("ExposureTime", 33434, 5), new C2076j("FNumber", 33437, 5), new C2076j("ExposureProgram", 34850, 3), new C2076j("PhotographicSensitivity", 34855, 3), new C2076j("SensitivityType", 34864, 3), new C2076j("ExifVersion", 36864, 2), new C2076j("DateTimeOriginal", 36867, 2), new C2076j("DateTimeDigitized", 36868, 2), new C2076j("ComponentsConfiguration", 37121, 7), new C2076j("ShutterSpeedValue", 37377, 10), new C2076j("ApertureValue", 37378, 5), new C2076j("BrightnessValue", 37379, 10), new C2076j("ExposureBiasValue", 37380, 10), new C2076j("MaxApertureValue", 37381, 5), new C2076j("MeteringMode", 37383, 3), new C2076j("LightSource", 37384, 3), new C2076j("Flash", 37385, 3), new C2076j("FocalLength", 37386, 5), new C2076j("SubSecTime", 37520, 2), new C2076j("SubSecTimeOriginal", 37521, 2), new C2076j("SubSecTimeDigitized", 37522, 2), new C2076j("FlashpixVersion", 40960, 7), new C2076j("ColorSpace", 40961, 3), new C2076j("PixelXDimension", 40962, 3, 4), new C2076j("PixelYDimension", 40963, 3, 4), new C2076j("InteroperabilityIFDPointer", 40965, 4), new C2076j("FocalPlaneResolutionUnit", 41488, 3), new C2076j("SensingMethod", 41495, 3), new C2076j("FileSource", 41728, 7), new C2076j("SceneType", 41729, 7), new C2076j("CustomRendered", 41985, 3), new C2076j("ExposureMode", 41986, 3), new C2076j("WhiteBalance", 41987, 3), new C2076j("SceneCaptureType", 41990, 3), new C2076j("Contrast", 41992, 3), new C2076j("Saturation", 41993, 3), new C2076j("Sharpness", 41994, 3)};
        f9518e = c2076jArr2;
        C2076j[] c2076jArr3 = {new C2076j("GPSVersionID", 0, 1), new C2076j("GPSLatitudeRef", 1, 2), new C2076j("GPSLatitude", 2, 5, 10), new C2076j("GPSLongitudeRef", 3, 2), new C2076j("GPSLongitude", 4, 5, 10), new C2076j("GPSAltitudeRef", 5, 1), new C2076j("GPSAltitude", 6, 5), new C2076j("GPSTimeStamp", 7, 5), new C2076j("GPSSpeedRef", 12, 2), new C2076j("GPSTrackRef", 14, 2), new C2076j("GPSImgDirectionRef", 16, 2), new C2076j("GPSDestBearingRef", 23, 2), new C2076j("GPSDestDistanceRef", 25, 2)};
        f9519f = c2076jArr3;
        f9520g = new C2076j[]{new C2076j("SubIFDPointer", 330, 4), new C2076j("ExifIFDPointer", 34665, 4), new C2076j("GPSInfoIFDPointer", 34853, 4), new C2076j("InteroperabilityIFDPointer", 40965, 4)};
        C2076j[] c2076jArr4 = {new C2076j("InteroperabilityIndex", 1, 2)};
        f9521h = c2076jArr4;
        f9522i = new C2076j[][]{c2076jArr, c2076jArr2, c2076jArr3, c2076jArr4};
        f9523j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public C2074h(ByteOrder byteOrder, List<Map<String, C2073g>> list) {
        C18595i.m90010j(list.size() == f9522i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f9525b = byteOrder;
        this.f9524a = list;
    }

    /* JADX INFO: renamed from: a */
    public static b m8899a() {
        return new b(ByteOrder.BIG_ENDIAN).m8905c("Orientation", String.valueOf(1)).m8905c("XResolution", "72/1").m8905c("YResolution", "72/1").m8905c("ResolutionUnit", String.valueOf(2)).m8905c("YCbCrPositioning", String.valueOf(1)).m8905c("Make", Build.MANUFACTURER).m8905c("Model", Build.MODEL);
    }

    /* JADX INFO: renamed from: b */
    public static C2074h m8900b(InterfaceC0667d interfaceC0667d, int i10) {
        b bVarM8899a = m8899a();
        if (interfaceC0667d.mo160e1() != null) {
            interfaceC0667d.mo160e1().mo166a(bVarM8899a);
        }
        bVarM8899a.m8915m(i10);
        return bVarM8899a.m8912j(interfaceC0667d.getWidth()).m8911i(interfaceC0667d.getHeight()).m8904a();
    }

    /* JADX INFO: renamed from: c */
    public Map<String, C2073g> m8901c(int i10) {
        C18595i.m90003c(i10, 0, f9522i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f9524a.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public ByteOrder m8902d() {
        return this.f9525b;
    }
}
