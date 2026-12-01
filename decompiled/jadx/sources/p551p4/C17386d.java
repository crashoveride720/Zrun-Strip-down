package p551p4;

import android.text.Layout;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.C3119f0;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p278d8.C13026c;
import p405j4.C14739e;
import p405j4.C14743i;
import p405j4.C14747m;
import p405j4.InterfaceC14745k;
import p405j4.InterfaceC14753s;
import p416jg.C14880c;
import p631t2.C18598a;
import p631t2.C18618k;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18645x0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: p4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17386d implements InterfaceC14753s {

    /* JADX INFO: renamed from: b */
    public static final Pattern f88808b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c */
    public static final Pattern f88809c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d */
    public static final Pattern f88810d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e */
    public static final Pattern f88811e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f */
    public static final Pattern f88812f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g */
    public static final Pattern f88813g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h */
    public static final Pattern f88814h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i */
    public static final a f88815i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a */
    public final XmlPullParserFactory f88816a;

    /* JADX INFO: renamed from: p4.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f88817a;

        /* JADX INFO: renamed from: b */
        public final int f88818b;

        /* JADX INFO: renamed from: c */
        public final int f88819c;

        public a(float f10, int i10, int i11) {
            this.f88817a = f10;
            this.f88818b = i10;
            this.f88819c = i11;
        }
    }

    /* JADX INFO: renamed from: p4.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f88820a;

        /* JADX INFO: renamed from: b */
        public final int f88821b;

        public b(int i10, int i11) {
            this.f88820a = i10;
            this.f88821b = i11;
        }
    }

    public C17386d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f88816a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            C13026c.m70180a("Couldn't create XmlPullParserFactory instance", e10);
            throw null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C17389g m85005d(C17389g c17389g) {
        return c17389g == null ? new C17389g() : c17389g;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m85006e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals(StyleAttr.NAME_STYLE) || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: f */
    public static Layout.Alignment m85007f(String str) {
        String strM77251e = C14880c.m77251e(str);
        strM77251e.getClass();
        switch (strM77251e) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m85008g(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f88814h.matcher(attributeValue);
        if (!matcher.matches()) {
            C18642w.m90344i("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i10;
        }
        boolean z10 = true;
        try {
            int i11 = Integer.parseInt((String) C18598a.m90016e(matcher.group(1)));
            int i12 = Integer.parseInt((String) C18598a.m90016e(matcher.group(2)));
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            C18598a.m90013b(z10, "Invalid cell resolution " + i11 + " " + i12);
            return i12;
        } catch (NumberFormatException unused) {
            C18642w.m90344i("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i10;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m85009h(String str, C17389g c17389g) throws C14747m {
        Matcher matcher;
        String[] strArrM90404a1 = C18643w0.m90404a1(str, "\\s+");
        if (strArrM90404a1.length == 1) {
            matcher = f88810d.matcher(str);
        } else {
            if (strArrM90404a1.length != 2) {
                throw new C14747m("Invalid number of entries for fontSize: " + strArrM90404a1.length + ".");
            }
            matcher = f88810d.matcher(strArrM90404a1[1]);
            C18642w.m90344i("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new C14747m("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) C18598a.m90016e(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                c17389g.m85028C(3);
                break;
            case "em":
                c17389g.m85028C(2);
                break;
            case "px":
                c17389g.m85028C(1);
                break;
            default:
                throw new C14747m("Invalid unit for fontSize: '" + str2 + "'.");
        }
        c17389g.m85027B(Float.parseFloat((String) C18598a.m90016e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: i */
    public static a m85010i(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM90404a1 = C18643w0.m90404a1(attributeValue2, " ");
            C18598a.m90013b(strArrM90404a1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(strArrM90404a1[0]) / Integer.parseInt(strArrM90404a1[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f88815i;
        int i11 = aVar.f88818b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f88819c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public static Map<String, C17389g> m85011j(XmlPullParser xmlPullParser, Map<String, C17389g> map, int i10, b bVar, Map<String, C17387e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (C18645x0.m90470e(xmlPullParser, StyleAttr.NAME_STYLE)) {
                String strM90466a = C18645x0.m90466a(xmlPullParser, StyleAttr.NAME_STYLE);
                C17389g c17389gM85016o = m85016o(xmlPullParser, new C17389g());
                if (strM90466a != null) {
                    for (String str : m85017p(strM90466a)) {
                        c17389gM85016o.m85041a(map.get(str));
                    }
                }
                String strM85048h = c17389gM85016o.m85048h();
                if (strM85048h != null) {
                    map.put(strM85048h, c17389gM85016o);
                }
            } else if (C18645x0.m90470e(xmlPullParser, "region")) {
                C17387e c17387eM85014m = m85014m(xmlPullParser, i10, bVar, map);
                if (c17387eM85014m != null) {
                    map2.put(c17387eM85014m.f88822a, c17387eM85014m);
                }
            } else if (C18645x0.m90470e(xmlPullParser, "metadata")) {
                m85012k(xmlPullParser, map3);
            }
        } while (!C18645x0.m90468c(xmlPullParser, "head"));
        return map;
    }

    /* JADX INFO: renamed from: k */
    public static void m85012k(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strM90466a;
        do {
            xmlPullParser.next();
            if (C18645x0.m90470e(xmlPullParser, "image") && (strM90466a = C18645x0.m90466a(xmlPullParser, "id")) != null) {
                map.put(strM90466a, xmlPullParser.nextText());
            }
        } while (!C18645x0.m90468c(xmlPullParser, "metadata"));
    }

    /* JADX INFO: renamed from: l */
    public static C17385c m85013l(XmlPullParser xmlPullParser, C17385c c17385c, Map<String, C17387e> map, a aVar) throws C14747m {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        C17389g c17389gM85016o = m85016o(xmlPullParser2, null);
        long jM85018q = -9223372036854775807L;
        long jM85018q2 = -9223372036854775807L;
        long jM85018q3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i10 = 0;
        while (i10 < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i10);
            int i11 = attributeCount;
            String attributeValue = xmlPullParser2.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i10++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i11;
                    break;
                case "dur":
                    jM85018q3 = m85018q(attributeValue, aVar);
                    break;
                case "end":
                    jM85018q2 = m85018q(attributeValue, aVar);
                    break;
                case "begin":
                    jM85018q = m85018q(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrM85017p = m85017p(attributeValue);
                    if (strArrM85017p.length > 0) {
                        strArr = strArrM85017p;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i10++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i11;
        }
        if (c17385c != null) {
            long j10 = c17385c.f88798d;
            if (j10 != -9223372036854775807L) {
                if (jM85018q != -9223372036854775807L) {
                    jM85018q += j10;
                }
                if (jM85018q2 != -9223372036854775807L) {
                    jM85018q2 += j10;
                }
            }
        }
        long j11 = jM85018q;
        if (jM85018q2 == -9223372036854775807L) {
            if (jM85018q3 != -9223372036854775807L) {
                jM85018q2 = j11 + jM85018q3;
            } else if (c17385c != null) {
                long j12 = c17385c.f88799e;
                if (j12 != -9223372036854775807L) {
                    jM85018q2 = j12;
                }
            }
        }
        return C17385c.m84989c(xmlPullParser.getName(), j11, jM85018q2, c17389gM85016o, strArr, str, strSubstring, c17385c);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0204  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m */
    public static C17387e m85014m(XmlPullParser xmlPullParser, int i10, b bVar, Map<String, C17389g> map) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        int i11;
        float f16;
        float f17;
        String strM90466a;
        C17389g c17389g;
        String strM90466a2;
        C17389g c17389g2;
        String strM90466a3 = C18645x0.m90466a(xmlPullParser, "id");
        if (strM90466a3 == null) {
            return null;
        }
        String strM90466a4 = C18645x0.m90466a(xmlPullParser, "origin");
        if (strM90466a4 == null && (strM90466a2 = C18645x0.m90466a(xmlPullParser, StyleAttr.NAME_STYLE)) != null && (c17389g2 = map.get(strM90466a2)) != null) {
            strM90466a4 = c17389g2.m85050j();
        }
        int i12 = 2;
        if (strM90466a4 != null) {
            Matcher matcher = f88812f.matcher(strM90466a4);
            Matcher matcher2 = f88813g.matcher(strM90466a4);
            if (matcher.matches()) {
                try {
                    f11 = Float.parseFloat((String) C18598a.m90016e(matcher.group(1))) / 100.0f;
                    f10 = Float.parseFloat((String) C18598a.m90016e(matcher.group(2))) / 100.0f;
                } catch (NumberFormatException unused) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with malformed origin: ".concat(strM90466a4));
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with unsupported origin: ".concat(strM90466a4));
                    return null;
                }
                if (bVar == null) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM90466a4));
                    return null;
                }
                try {
                    int i13 = Integer.parseInt((String) C18598a.m90016e(matcher2.group(1)));
                    int i14 = Integer.parseInt((String) C18598a.m90016e(matcher2.group(2)));
                    float f18 = i13 / bVar.f88820a;
                    float f19 = i14 / bVar.f88821b;
                    f11 = f18;
                    f10 = f19;
                } catch (NumberFormatException unused2) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with malformed origin: ".concat(strM90466a4));
                    return null;
                }
            }
        } else {
            f10 = LlmConfig.TEMPERATURE_MIN;
            f11 = 0.0f;
        }
        String strM90466a5 = C18645x0.m90466a(xmlPullParser, "extent");
        if (strM90466a5 == null && (strM90466a = C18645x0.m90466a(xmlPullParser, StyleAttr.NAME_STYLE)) != null && (c17389g = map.get(strM90466a)) != null) {
            strM90466a5 = c17389g.m85043c();
        }
        if (strM90466a5 != null) {
            Matcher matcher3 = f88812f.matcher(strM90466a5);
            Matcher matcher4 = f88813g.matcher(strM90466a5);
            f12 = 1.0f;
            if (matcher3.matches()) {
                try {
                    f13 = Float.parseFloat((String) C18598a.m90016e(matcher3.group(1))) / 100.0f;
                    f17 = Float.parseFloat((String) C18598a.m90016e(matcher3.group(2))) / 100.0f;
                } catch (NumberFormatException unused3) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with malformed extent: " + strM90466a4);
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with unsupported extent: " + strM90466a4);
                    return null;
                }
                if (bVar == null) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with missing tts:extent: " + strM90466a4);
                    return null;
                }
                try {
                    int i15 = Integer.parseInt((String) C18598a.m90016e(matcher4.group(1)));
                    int i16 = Integer.parseInt((String) C18598a.m90016e(matcher4.group(2)));
                    float f20 = i15 / bVar.f88820a;
                    f17 = i16 / bVar.f88821b;
                    f13 = f20;
                } catch (NumberFormatException unused4) {
                    C18642w.m90344i("TtmlParser", "Ignoring region with malformed extent: " + strM90466a4);
                    return null;
                }
            }
            f14 = f17;
        } else {
            f12 = 1.0f;
            f13 = 1.0f;
            f14 = 1.0f;
        }
        String strM90466a6 = C18645x0.m90466a(xmlPullParser, "displayAlign");
        int i17 = 0;
        if (strM90466a6 != null) {
            String strM77251e = C14880c.m77251e(strM90466a6);
            strM77251e.getClass();
            if (strM77251e.equals("center")) {
                f16 = f10 + (f14 / 2.0f);
                i12 = 1;
            } else if (strM77251e.equals("after")) {
                f16 = f10 + f14;
            } else {
                i10 = i10;
                i12 = 2;
                f15 = f10;
                i12 = 0;
            }
            f15 = f16;
        } else {
            i10 = i10;
            i12 = 2;
            f15 = f10;
            i12 = 0;
        }
        float f21 = f12 / i10;
        String strM90466a7 = C18645x0.m90466a(xmlPullParser, "writingMode");
        if (strM90466a7 != null) {
            String strM77251e2 = C14880c.m77251e(strM90466a7);
            strM77251e2.getClass();
            switch (strM77251e2.hashCode()) {
                case 3694:
                    if (!strM77251e2.equals("tb")) {
                        i17 = -1;
                    }
                    break;
                case 3553396:
                    i17 = !strM77251e2.equals("tblr") ? -1 : 1;
                    break;
                case 3553576:
                    i17 = !strM77251e2.equals("tbrl") ? -1 : i12;
                    break;
                default:
                    i17 = -1;
                    break;
            }
            switch (i17) {
                case 0:
                case 1:
                    i11 = i12;
                    break;
                case 2:
                    i11 = 1;
                    break;
                default:
                    i11 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i11 = Integer.MIN_VALUE;
        }
        return new C17387e(strM90466a3, f11, f15, 0, i12, f13, f14, 1, f21, i11);
    }

    /* JADX INFO: renamed from: n */
    public static float m85015n(String str) {
        Matcher matcher = f88811e.matcher(str);
        if (!matcher.matches()) {
            C18642w.m90344i("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C18598a.m90016e(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            C18642w.m90345j("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: o */
    public static C17389g m85016o(XmlPullParser xmlPullParser, C17389g c17389g) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    c17389g = m85005d(c17389g).m85030E("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "extent":
                    c17389g = m85005d(c17389g).m85065y(attributeValue);
                    break;
                case "fontFamily":
                    c17389g = m85005d(c17389g).m85026A(attributeValue);
                    break;
                case "textAlign":
                    c17389g = m85005d(c17389g).m85037L(m85007f(attributeValue));
                    break;
                case "origin":
                    c17389g = m85005d(c17389g).m85033H(attributeValue);
                    break;
                case "textDecoration":
                    String strM77251e = C14880c.m77251e(attributeValue);
                    strM77251e.getClass();
                    switch (strM77251e) {
                        case "nounderline":
                            c17389g = m85005d(c17389g).m85040O(false);
                            break;
                        case "underline":
                            c17389g = m85005d(c17389g).m85040O(true);
                            break;
                        case "nolinethrough":
                            c17389g = m85005d(c17389g).m85031F(false);
                            break;
                        case "linethrough":
                            c17389g = m85005d(c17389g).m85031F(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    c17389g = m85005d(c17389g).m85064x("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!StyleAttr.NAME_STYLE.equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        c17389g = m85005d(c17389g).m85029D(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strM77251e2 = C14880c.m77251e(attributeValue);
                    strM77251e2.getClass();
                    switch (strM77251e2) {
                        case "baseContainer":
                        case "base":
                            c17389g = m85005d(c17389g).m85035J(2);
                            break;
                        case "container":
                            c17389g = m85005d(c17389g).m85035J(1);
                            break;
                        case "delimiter":
                            c17389g = m85005d(c17389g).m85035J(4);
                            break;
                        case "textContainer":
                        case "text":
                            c17389g = m85005d(c17389g).m85035J(3);
                            break;
                    }
                    break;
                case "color":
                    c17389g = m85005d(c17389g);
                    try {
                        c17389g.m85066z(C18618k.m90175c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        C18642w.m90344i("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    c17389g = m85005d(c17389g).m85036K(m85015n(attributeValue));
                    break;
                case "textCombine":
                    String strM77251e3 = C14880c.m77251e(attributeValue);
                    strM77251e3.getClass();
                    if (!strM77251e3.equals("all")) {
                        if (strM77251e3.equals("none")) {
                            c17389g = m85005d(c17389g).m85038M(false);
                        }
                        break;
                    } else {
                        c17389g = m85005d(c17389g).m85038M(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        c17389g = m85005d(c17389g);
                        m85009h(attributeValue, c17389g);
                        break;
                    } catch (C14747m unused2) {
                        C18642w.m90344i("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    c17389g = m85005d(c17389g).m85039N(C17384b.m84987a(attributeValue));
                    break;
                case "rubyPosition":
                    String strM77251e4 = C14880c.m77251e(attributeValue);
                    strM77251e4.getClass();
                    if (!strM77251e4.equals("before")) {
                        if (strM77251e4.equals("after")) {
                            c17389g = m85005d(c17389g).m85034I(2);
                        }
                        break;
                    } else {
                        c17389g = m85005d(c17389g).m85034I(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    c17389g = m85005d(c17389g);
                    try {
                        c17389g.m85063w(C18618k.m90175c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        C18642w.m90344i("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    c17389g = m85005d(c17389g).m85032G(m85007f(attributeValue));
                    break;
            }
        }
        return c17389g;
    }

    /* JADX INFO: renamed from: p */
    public static String[] m85017p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : C18643w0.m90404a1(strTrim, "\\s+");
    }

    /* JADX INFO: renamed from: q */
    public static long m85018q(String str, a aVar) throws C14747m {
        double d10;
        double d11;
        Matcher matcher = f88808b.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) C18598a.m90016e(matcher.group(1))) * 3600) + (Long.parseLong((String) C18598a.m90016e(matcher.group(2))) * 60) + Long.parseLong((String) C18598a.m90016e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f88817a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f88818b)) / ((double) aVar.f88817a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f88809c.matcher(str);
        if (!matcher2.matches()) {
            throw new C14747m("Malformed time expression: " + str);
        }
        double d15 = Double.parseDouble((String) C18598a.m90016e(matcher2.group(1)));
        String str2 = (String) C18598a.m90016e(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d10 = aVar.f88817a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case "h":
                d11 = 3600.0d;
                break;
            case "m":
                d11 = 60.0d;
                break;
            case "t":
                d10 = aVar.f88819c;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case "ms":
                d10 = 1000.0d;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            default:
                return (long) (d15 * 1000000.0d);
        }
        d15 *= d11;
        return (long) (d15 * 1000000.0d);
    }

    /* JADX INFO: renamed from: r */
    public static b m85019r(XmlPullParser xmlPullParser) {
        String strM90466a = C18645x0.m90466a(xmlPullParser, "extent");
        if (strM90466a == null) {
            return null;
        }
        Matcher matcher = f88813g.matcher(strM90466a);
        if (!matcher.matches()) {
            C18642w.m90344i("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strM90466a));
            return null;
        }
        try {
            return new b(Integer.parseInt((String) C18598a.m90016e(matcher.group(1))), Integer.parseInt((String) C18598a.m90016e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C18642w.m90344i("TtmlParser", "Ignoring malformed tts extent: ".concat(strM90466a));
            return null;
        }
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        C14743i.m76474c(mo76492b(bArr, i10, i11), bVar, interfaceC18624n);
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: b */
    public InterfaceC14745k mo76492b(byte[] bArr, int i10, int i11) {
        char c10;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f88816a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C17387e(""));
            C17390h c17390h = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = 0;
            int iM85008g = 15;
            a aVarM85010i = f88815i;
            b bVarM85019r = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C17385c c17385c = (C17385c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarM85010i = m85010i(xmlPullParserNewPullParser);
                            c10 = 15;
                            iM85008g = m85008g(xmlPullParserNewPullParser, 15);
                            bVarM85019r = m85019r(xmlPullParserNewPullParser);
                        } else {
                            c10 = 15;
                        }
                        a aVar = aVarM85010i;
                        b bVar = bVarM85019r;
                        int i13 = iM85008g;
                        if (m85006e(name)) {
                            if ("head".equals(name)) {
                                m85011j(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                try {
                                    C17385c c17385cM85013l = m85013l(xmlPullParserNewPullParser, c17385c, map2, aVar);
                                    arrayDeque.push(c17385cM85013l);
                                    if (c17385c != null) {
                                        c17385c.m84993a(c17385cM85013l);
                                    }
                                } catch (C14747m e10) {
                                    C18642w.m90345j("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            iM85008g = i13;
                            bVarM85019r = bVar;
                            aVarM85010i = aVar;
                        } else {
                            C18642w.m90342g("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        iM85008g = i13;
                        bVarM85019r = bVar;
                        aVarM85010i = aVar;
                    } else {
                        c10 = 15;
                        if (eventType == 4) {
                            ((C17385c) C18598a.m90016e(c17385c)).m84993a(C17385c.m84990d(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                c17390h = new C17390h((C17385c) C18598a.m90016e((C17385c) arrayDeque.peek()), map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (InterfaceC14745k) C18598a.m90016e(c17390h);
        } catch (IOException e11) {
            C3119f0.m13693a("Unexpected error when reading input.", e11);
            return null;
        } catch (XmlPullParserException e12) {
            C3119f0.m13693a("Unable to decode source", e12);
            return null;
        }
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 1;
    }
}
