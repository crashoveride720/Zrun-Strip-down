package p488n4;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ng.C16475f;
import p416jg.C14880c;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: n4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C16384c {

    /* JADX INFO: renamed from: a */
    public final String f85665a;

    /* JADX INFO: renamed from: b */
    public final int f85666b;

    /* JADX INFO: renamed from: c */
    public final Integer f85667c;

    /* JADX INFO: renamed from: d */
    public final Integer f85668d;

    /* JADX INFO: renamed from: e */
    public final float f85669e;

    /* JADX INFO: renamed from: f */
    public final boolean f85670f;

    /* JADX INFO: renamed from: g */
    public final boolean f85671g;

    /* JADX INFO: renamed from: h */
    public final boolean f85672h;

    /* JADX INFO: renamed from: i */
    public final boolean f85673i;

    /* JADX INFO: renamed from: j */
    public final int f85674j;

    /* JADX INFO: renamed from: n4.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f85675a;

        /* JADX INFO: renamed from: b */
        public final int f85676b;

        /* JADX INFO: renamed from: c */
        public final int f85677c;

        /* JADX INFO: renamed from: d */
        public final int f85678d;

        /* JADX INFO: renamed from: e */
        public final int f85679e;

        /* JADX INFO: renamed from: f */
        public final int f85680f;

        /* JADX INFO: renamed from: g */
        public final int f85681g;

        /* JADX INFO: renamed from: h */
        public final int f85682h;

        /* JADX INFO: renamed from: i */
        public final int f85683i;

        /* JADX INFO: renamed from: j */
        public final int f85684j;

        /* JADX INFO: renamed from: k */
        public final int f85685k;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f85675a = i10;
            this.f85676b = i11;
            this.f85677c = i12;
            this.f85678d = i13;
            this.f85679e = i14;
            this.f85680f = i15;
            this.f85681g = i16;
            this.f85682h = i17;
            this.f85683i = i18;
            this.f85684j = i19;
            this.f85685k = i20;
        }

        /* JADX INFO: renamed from: a */
        public static a m82526a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            for (int i20 = 0; i20 < strArrSplit.length; i20++) {
                String strM77251e = C14880c.m77251e(strArrSplit[i20].trim());
                strM77251e.getClass();
                switch (strM77251e) {
                    case "italic":
                        i16 = i20;
                        break;
                    case "underline":
                        i17 = i20;
                        break;
                    case "strikeout":
                        i18 = i20;
                        break;
                    case "primarycolour":
                        i12 = i20;
                        break;
                    case "bold":
                        i15 = i20;
                        break;
                    case "name":
                        i10 = i20;
                        break;
                    case "fontsize":
                        i14 = i20;
                        break;
                    case "borderstyle":
                        i19 = i20;
                        break;
                    case "alignment":
                        i11 = i20;
                        break;
                    case "outlinecolour":
                        i13 = i20;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: n4.c$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final Pattern f85686c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        public static final Pattern f85687d = Pattern.compile(C18643w0.m90358E("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        public static final Pattern f85688e = Pattern.compile(C18643w0.m90358E("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        public static final Pattern f85689f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f85690a;

        /* JADX INFO: renamed from: b */
        public final PointF f85691b;

        public b(int i10, PointF pointF) {
            this.f85690a = i10;
            this.f85691b = pointF;
        }

        /* JADX INFO: renamed from: a */
        public static int m82527a(String str) {
            Matcher matcher = f85689f.matcher(str);
            if (matcher.find()) {
                return C16384c.m82521e((String) C18598a.m90016e(matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static b m82528b(String str) {
            Matcher matcher = f85686c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) C18598a.m90016e(matcher.group(1));
                try {
                    PointF pointFM82529c = m82529c(str2);
                    if (pointFM82529c != null) {
                        pointF = pointFM82529c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM82527a = m82527a(str2);
                    if (iM82527a != -1) {
                        i10 = iM82527a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i10, pointF);
        }

        /* JADX INFO: renamed from: c */
        public static PointF m82529c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f85687d.matcher(str);
            Matcher matcher2 = f85688e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    C18642w.m90342g("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C18598a.m90016e(strGroup)).trim()), Float.parseFloat(((String) C18598a.m90016e(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m82530d(String str) {
            return f85686c.matcher(str).replaceAll("");
        }
    }

    public C16384c(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f85665a = str;
        this.f85666b = i10;
        this.f85667c = num;
        this.f85668d = num2;
        this.f85669e = f10;
        this.f85670f = z10;
        this.f85671g = z11;
        this.f85672h = z12;
        this.f85673i = z13;
        this.f85674j = i11;
    }

    /* JADX INFO: renamed from: b */
    public static C16384c m82518b(String str, a aVar) {
        C18598a.m90012a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), SystemInfoUtil.COMMA);
        int length = strArrSplit.length;
        int i10 = aVar.f85685k;
        if (length != i10) {
            C18642w.m90344i("SsaStyle", C18643w0.m90358E("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f85675a].trim();
            int i11 = aVar.f85676b;
            int iM82521e = i11 != -1 ? m82521e(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f85677c;
            Integer numM82524h = i12 != -1 ? m82524h(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f85678d;
            Integer numM82524h2 = i13 != -1 ? m82524h(strArrSplit[i13].trim()) : null;
            int i14 = aVar.f85679e;
            float fM82525i = i14 != -1 ? m82525i(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = aVar.f85680f;
            boolean z10 = false;
            boolean z11 = true;
            if (i15 != -1 && m82522f(strArrSplit[i15].trim())) {
                z10 = true;
            }
            int i16 = aVar.f85681g;
            if (i16 == -1 || !m82522f(strArrSplit[i16].trim())) {
                z11 = false;
            }
            int i17 = aVar.f85682h;
            if (i17 == -1 || !m82522f(strArrSplit[i17].trim())) {
                z11 = false;
            }
            int i18 = aVar.f85683i;
            boolean z12 = i18 != -1 && m82522f(strArrSplit[i18].trim());
            int i19 = aVar.f85684j;
            return new C16384c(strTrim, iM82521e, numM82524h, numM82524h2, fM82525i, z10, z11, z11, z12, i19 != -1 ? m82523g(strArrSplit[i19].trim()) : -1);
        } catch (RuntimeException e10) {
            C18642w.m90345j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m82519c(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m82520d(int i10) {
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: renamed from: e */
    public static int m82521e(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (m82519c(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        C18642w.m90344i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m82522f(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            C18642w.m90345j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m82523g(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (m82520d(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        C18642w.m90344i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static Integer m82524h(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C18598a.m90012a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(C16475f.m82782e(((j10 >> 24) & 255) ^ 255), C16475f.m82782e(j10 & 255), C16475f.m82782e((j10 >> 8) & 255), C16475f.m82782e((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            C18642w.m90345j("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m82525i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            C18642w.m90345j("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }
}
