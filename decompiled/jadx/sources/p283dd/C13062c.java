package p283dd;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ng.C16475f;
import p416jg.C14880c;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: dd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C13062c {

    /* JADX INFO: renamed from: a */
    public final String f73684a;

    /* JADX INFO: renamed from: b */
    public final int f73685b;

    /* JADX INFO: renamed from: c */
    public final Integer f73686c;

    /* JADX INFO: renamed from: d */
    public final float f73687d;

    /* JADX INFO: renamed from: e */
    public final boolean f73688e;

    /* JADX INFO: renamed from: f */
    public final boolean f73689f;

    /* JADX INFO: renamed from: g */
    public final boolean f73690g;

    /* JADX INFO: renamed from: h */
    public final boolean f73691h;

    /* JADX INFO: renamed from: dd.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f73692a;

        /* JADX INFO: renamed from: b */
        public final int f73693b;

        /* JADX INFO: renamed from: c */
        public final int f73694c;

        /* JADX INFO: renamed from: d */
        public final int f73695d;

        /* JADX INFO: renamed from: e */
        public final int f73696e;

        /* JADX INFO: renamed from: f */
        public final int f73697f;

        /* JADX INFO: renamed from: g */
        public final int f73698g;

        /* JADX INFO: renamed from: h */
        public final int f73699h;

        /* JADX INFO: renamed from: i */
        public final int f73700i;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f73692a = i10;
            this.f73693b = i11;
            this.f73694c = i12;
            this.f73695d = i13;
            this.f73696e = i14;
            this.f73697f = i15;
            this.f73698g = i16;
            this.f73699h = i17;
            this.f73700i = i18;
        }

        /* JADX INFO: renamed from: a */
        public static a m70349a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                String strM77251e = C14880c.m77251e(strArrSplit[i18].trim());
                strM77251e.getClass();
                switch (strM77251e) {
                    case "italic":
                        i15 = i18;
                        break;
                    case "underline":
                        i16 = i18;
                        break;
                    case "strikeout":
                        i17 = i18;
                        break;
                    case "primarycolour":
                        i12 = i18;
                        break;
                    case "bold":
                        i14 = i18;
                        break;
                    case "name":
                        i10 = i18;
                        break;
                    case "fontsize":
                        i13 = i18;
                        break;
                    case "alignment":
                        i11 = i18;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: dd.c$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final Pattern f73701c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        public static final Pattern f73702d = Pattern.compile(C15703m0.m80666z("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        public static final Pattern f73703e = Pattern.compile(C15703m0.m80666z("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        public static final Pattern f73704f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f73705a;

        /* JADX INFO: renamed from: b */
        public final PointF f73706b;

        public b(int i10, PointF pointF) {
            this.f73705a = i10;
            this.f73706b = pointF;
        }

        /* JADX INFO: renamed from: a */
        public static int m70350a(String str) {
            Matcher matcher = f73704f.matcher(str);
            if (matcher.find()) {
                return C13062c.m70345d((String) C15678a.m80393e(matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static b m70351b(String str) {
            Matcher matcher = f73701c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) C15678a.m80393e(matcher.group(1));
                try {
                    PointF pointFM70352c = m70352c(str2);
                    if (pointFM70352c != null) {
                        pointF = pointFM70352c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM70350a = m70350a(str2);
                    if (iM70350a != -1) {
                        i10 = iM70350a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i10, pointF);
        }

        /* JADX INFO: renamed from: c */
        public static PointF m70352c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f73702d.matcher(str);
            Matcher matcher2 = f73703e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 82);
                    sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb2.append(str);
                    sb2.append("'");
                    C15710s.m80714f("SsaStyle.Overrides", sb2.toString());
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
            return new PointF(Float.parseFloat(((String) C15678a.m80393e(strGroup)).trim()), Float.parseFloat(((String) C15678a.m80393e(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m70353d(String str) {
            return f73701c.matcher(str).replaceAll("");
        }
    }

    public C13062c(String str, int i10, Integer num, float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f73684a = str;
        this.f73685b = i10;
        this.f73686c = num;
        this.f73687d = f10;
        this.f73688e = z10;
        this.f73689f = z11;
        this.f73690g = z12;
        this.f73691h = z13;
    }

    /* JADX INFO: renamed from: b */
    public static C13062c m70343b(String str, a aVar) {
        C15678a.m80389a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), SystemInfoUtil.COMMA);
        int length = strArrSplit.length;
        int i10 = aVar.f73700i;
        if (length != i10) {
            C15710s.m80717i("SsaStyle", C15703m0.m80666z("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f73692a].trim();
            int i11 = aVar.f73693b;
            int iM70345d = i11 != -1 ? m70345d(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f73694c;
            Integer numM70347f = i12 != -1 ? m70347f(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f73695d;
            float fM70348g = i13 != -1 ? m70348g(strArrSplit[i13].trim()) : -3.4028235E38f;
            int i14 = aVar.f73696e;
            boolean z10 = false;
            boolean z11 = true;
            if (i14 != -1 && m70346e(strArrSplit[i14].trim())) {
                z10 = true;
            }
            int i15 = aVar.f73697f;
            if (i15 == -1 || !m70346e(strArrSplit[i15].trim())) {
                z11 = z10;
            }
            int i16 = aVar.f73698g;
            if (i16 == -1 || !m70346e(strArrSplit[i16].trim())) {
                z11 = z10;
            }
            int i17 = aVar.f73699h;
            if (i17 == -1 || !m70346e(strArrSplit[i17].trim())) {
                z11 = false;
            }
            return new C13062c(strTrim, iM70345d, numM70347f, fM70348g, z10, z11, z11, z11);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder(str.length() + 36);
            sb2.append("Skipping malformed 'Style:' line: '");
            sb2.append(str);
            sb2.append("'");
            C15710s.m80718j("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m70344c(int i10) {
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
    public static int m70345d(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (m70344c(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        C15710s.m80717i("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m70346e(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 33);
            sb2.append("Failed to parse boolean value: '");
            sb2.append(str);
            sb2.append("'");
            C15710s.m80718j("SsaStyle", sb2.toString(), e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Integer m70347f(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C15678a.m80389a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(C16475f.m82782e(((j10 >> 24) & 255) ^ 255), C16475f.m82782e(j10 & 255), C16475f.m82782e((j10 >> 8) & 255), C16475f.m82782e((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Failed to parse color expression: '");
            sb2.append(str);
            sb2.append("'");
            C15710s.m80718j("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static float m70348g(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 29);
            sb2.append("Failed to parse font size: '");
            sb2.append(str);
            sb2.append("'");
            C15710s.m80718j("SsaStyle", sb2.toString(), e10);
            return -3.4028235E38f;
        }
    }
}
