package p331fd;

import android.text.Layout;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.C3119f0;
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
import p416jg.C14880c;
import p456ld.C15678a;
import p456ld.C15688f;
import p456ld.C15703m0;
import p456ld.C15705n0;
import p456ld.C15710s;
import p755yc.AbstractC20612e;
import p755yc.C20615h;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: fd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C13658c extends AbstractC20612e {

    /* JADX INFO: renamed from: p */
    public static final Pattern f76381p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q */
    public static final Pattern f76382q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r */
    public static final Pattern f76383r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s */
    public static final Pattern f76384s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t */
    public static final Pattern f76385t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: u */
    public static final Pattern f76386u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: v */
    public static final Pattern f76387v = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: w */
    public static final b f76388w = new b(30.0f, 1, 1);

    /* JADX INFO: renamed from: x */
    public static final a f76389x = new a(32, 15);

    /* JADX INFO: renamed from: o */
    public final XmlPullParserFactory f76390o;

    /* JADX INFO: renamed from: fd.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76391a;

        /* JADX INFO: renamed from: b */
        public final int f76392b;

        public a(int i10, int i11) {
            this.f76391a = i10;
            this.f76392b = i11;
        }
    }

    /* JADX INFO: renamed from: fd.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final float f76393a;

        /* JADX INFO: renamed from: b */
        public final int f76394b;

        /* JADX INFO: renamed from: c */
        public final int f76395c;

        public b(float f10, int i10, int i11) {
            this.f76393a = f10;
            this.f76394b = i10;
            this.f76395c = i11;
        }
    }

    /* JADX INFO: renamed from: fd.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f76396a;

        /* JADX INFO: renamed from: b */
        public final int f76397b;

        public c(int i10, int i11) {
            this.f76396a = i10;
            this.f76397b = i11;
        }
    }

    public C13658c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f76390o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            C13026c.m70180a("Couldn't create XmlPullParserFactory instance", e10);
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static C13662g m72877B(C13662g c13662g) {
        return c13662g == null ? new C13662g() : c13662g;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m72878C(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals(StyleAttr.NAME_STYLE) || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: D */
    public static Layout.Alignment m72879D(String str) {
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

    /* JADX INFO: renamed from: E */
    public static a m72880E(XmlPullParser xmlPullParser, a aVar) throws C20615h {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f76387v.matcher(attributeValue);
        if (!matcher.matches()) {
            C15710s.m80717i("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
        try {
            int i10 = Integer.parseInt((String) C15678a.m80393e(matcher.group(1)));
            int i11 = Integer.parseInt((String) C15678a.m80393e(matcher.group(2)));
            if (i10 != 0 && i11 != 0) {
                return new a(i10, i11);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append(i11);
            throw new C20615h(sb2.toString());
        } catch (NumberFormatException unused) {
            C15710s.m80717i("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m72881F(String str, C13662g c13662g) throws C20615h {
        Matcher matcher;
        String[] strArrM80586F0 = C15703m0.m80586F0(str, "\\s+");
        if (strArrM80586F0.length == 1) {
            matcher = f76383r.matcher(str);
        } else {
            if (strArrM80586F0.length != 2) {
                int length = strArrM80586F0.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length);
                sb2.append(".");
                throw new C20615h(sb2.toString());
            }
            matcher = f76383r.matcher(strArrM80586F0[1]);
            C15710s.m80717i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 36);
            sb3.append("Invalid expression for fontSize: '");
            sb3.append(str);
            sb3.append("'.");
            throw new C20615h(sb3.toString());
        }
        String str2 = (String) C15678a.m80393e(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                c13662g.m72950z(3);
                break;
            case "em":
                c13662g.m72950z(2);
                break;
            case "px":
                c13662g.m72950z(1);
                break;
            default:
                StringBuilder sb4 = new StringBuilder(str2.length() + 30);
                sb4.append("Invalid unit for fontSize: '");
                sb4.append(str2);
                sb4.append("'.");
                throw new C20615h(sb4.toString());
        }
        c13662g.m72949y(Float.parseFloat((String) C15678a.m80393e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: G */
    public static b m72882G(XmlPullParser xmlPullParser) throws C20615h {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM80586F0 = C15703m0.m80586F0(attributeValue2, " ");
            if (strArrM80586F0.length != 2) {
                throw new C20615h("frameRateMultiplier doesn't have 2 parts");
            }
            f10 = Integer.parseInt(strArrM80586F0[0]) / Integer.parseInt(strArrM80586F0[1]);
        } else {
            f10 = 1.0f;
        }
        b bVar = f76388w;
        int i11 = bVar.f76394b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = bVar.f76395c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new b(i10 * f10, i11, i12);
    }

    /* JADX INFO: renamed from: H */
    public static Map<String, C13662g> m72883H(XmlPullParser xmlPullParser, Map<String, C13662g> map, a aVar, c cVar, Map<String, C13660e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (C15705n0.m80693e(xmlPullParser, StyleAttr.NAME_STYLE)) {
                String strM80689a = C15705n0.m80689a(xmlPullParser, StyleAttr.NAME_STYLE);
                C13662g c13662gM72888M = m72888M(xmlPullParser, new C13662g());
                if (strM80689a != null) {
                    for (String str : m72889N(strM80689a)) {
                        c13662gM72888M.m72925a(map.get(str));
                    }
                }
                String strM72931g = c13662gM72888M.m72931g();
                if (strM72931g != null) {
                    map.put(strM72931g, c13662gM72888M);
                }
            } else if (C15705n0.m80693e(xmlPullParser, "region")) {
                C13660e c13660eM72886K = m72886K(xmlPullParser, aVar, cVar);
                if (c13660eM72886K != null) {
                    map2.put(c13660eM72886K.f76411a, c13660eM72886K);
                }
            } else if (C15705n0.m80693e(xmlPullParser, "metadata")) {
                m72884I(xmlPullParser, map3);
            }
        } while (!C15705n0.m80691c(xmlPullParser, "head"));
        return map;
    }

    /* JADX INFO: renamed from: I */
    public static void m72884I(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strM80689a;
        do {
            xmlPullParser.next();
            if (C15705n0.m80693e(xmlPullParser, "image") && (strM80689a = C15705n0.m80689a(xmlPullParser, "id")) != null) {
                map.put(strM80689a, xmlPullParser.nextText());
            }
        } while (!C15705n0.m80691c(xmlPullParser, "metadata"));
    }

    /* JADX INFO: renamed from: J */
    public static C13659d m72885J(XmlPullParser xmlPullParser, C13659d c13659d, Map<String, C13660e> map, b bVar) throws C20615h {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        C13662g c13662gM72888M = m72888M(xmlPullParser2, null);
        long jM72890O = -9223372036854775807L;
        long jM72890O2 = -9223372036854775807L;
        long jM72890O3 = -9223372036854775807L;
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
                    jM72890O3 = m72890O(attributeValue, bVar);
                    break;
                case "end":
                    jM72890O2 = m72890O(attributeValue, bVar);
                    break;
                case "begin":
                    jM72890O = m72890O(attributeValue, bVar);
                    break;
                case "style":
                    String[] strArrM72889N = m72889N(attributeValue);
                    if (strArrM72889N.length > 0) {
                        strArr = strArrM72889N;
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
        if (c13659d != null) {
            long j10 = c13659d.f76401d;
            if (j10 != -9223372036854775807L) {
                if (jM72890O != -9223372036854775807L) {
                    jM72890O += j10;
                }
                if (jM72890O2 != -9223372036854775807L) {
                    jM72890O2 += j10;
                }
            }
        }
        long j11 = jM72890O;
        if (jM72890O2 == -9223372036854775807L) {
            if (jM72890O3 != -9223372036854775807L) {
                jM72890O2 = j11 + jM72890O3;
            } else if (c13659d != null) {
                long j12 = c13659d.f76402e;
                if (j12 != -9223372036854775807L) {
                    jM72890O2 = j12;
                }
            }
        }
        return C13659d.m72892c(xmlPullParser.getName(), j11, jM72890O2, c13662gM72888M, strArr, str, strSubstring, c13659d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b9  */
    /* JADX INFO: renamed from: K */
    public static C13660e m72886K(XmlPullParser xmlPullParser, a aVar, c cVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10;
        float f14;
        int i11;
        String strM80689a = C15705n0.m80689a(xmlPullParser, "id");
        if (strM80689a == null) {
            return null;
        }
        String strM80689a2 = C15705n0.m80689a(xmlPullParser, "origin");
        if (strM80689a2 == null) {
            C15710s.m80717i("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f76385t;
        Matcher matcher = pattern.matcher(strM80689a2);
        Pattern pattern2 = f76386u;
        Matcher matcher2 = pattern2.matcher(strM80689a2);
        int i12 = 2;
        if (matcher.matches()) {
            try {
                f10 = Float.parseFloat((String) C15678a.m80393e(matcher.group(1))) / 100.0f;
                f11 = Float.parseFloat((String) C15678a.m80393e(matcher.group(2))) / 100.0f;
            } catch (NumberFormatException unused) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strM80689a2) : new String("Ignoring region with malformed origin: "));
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with unsupported origin: ".concat(strM80689a2) : new String("Ignoring region with unsupported origin: "));
                return null;
            }
            if (cVar == null) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strM80689a2) : new String("Ignoring region with missing tts:extent: "));
                return null;
            }
            try {
                int i13 = Integer.parseInt((String) C15678a.m80393e(matcher2.group(1)));
                int i14 = Integer.parseInt((String) C15678a.m80393e(matcher2.group(2)));
                float f15 = i13 / cVar.f76396a;
                float f16 = i14 / cVar.f76397b;
                f10 = f15;
                f11 = f16;
            } catch (NumberFormatException unused2) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strM80689a2) : new String("Ignoring region with malformed origin: "));
                return null;
            }
        }
        String strM80689a3 = C15705n0.m80689a(xmlPullParser, "extent");
        if (strM80689a3 == null) {
            C15710s.m80717i("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strM80689a3);
        Matcher matcher4 = pattern2.matcher(strM80689a3);
        if (matcher3.matches()) {
            try {
                f12 = Float.parseFloat((String) C15678a.m80393e(matcher3.group(1))) / 100.0f;
                f13 = Float.parseFloat((String) C15678a.m80393e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strM80689a2) : new String("Ignoring region with malformed extent: "));
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with unsupported extent: ".concat(strM80689a2) : new String("Ignoring region with unsupported extent: "));
                return null;
            }
            if (cVar == null) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strM80689a2) : new String("Ignoring region with missing tts:extent: "));
                return null;
            }
            try {
                int i15 = Integer.parseInt((String) C15678a.m80393e(matcher4.group(1)));
                int i16 = Integer.parseInt((String) C15678a.m80393e(matcher4.group(2)));
                float f17 = i15 / cVar.f76396a;
                f13 = i16 / cVar.f76397b;
                f12 = f17;
            } catch (NumberFormatException unused4) {
                C15710s.m80717i("TtmlDecoder", strM80689a2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strM80689a2) : new String("Ignoring region with malformed extent: "));
                return null;
            }
        }
        float f18 = f13;
        String strM80689a4 = C15705n0.m80689a(xmlPullParser, "displayAlign");
        if (strM80689a4 != null) {
            String strM77251e = C14880c.m77251e(strM80689a4);
            strM77251e.getClass();
            if (strM77251e.equals("center")) {
                f14 = f11 + (f18 / 2.0f);
                i10 = 1;
            } else if (strM77251e.equals("after")) {
                f14 = f11 + f18;
                i10 = 2;
            } else {
                i10 = 0;
                f14 = f11;
            }
        } else {
            i10 = 0;
            f14 = f11;
        }
        float f19 = 1.0f / aVar.f76392b;
        String strM80689a5 = C15705n0.m80689a(xmlPullParser, "writingMode");
        if (strM80689a5 != null) {
            String strM77251e2 = C14880c.m77251e(strM80689a5);
            strM77251e2.getClass();
            switch (strM77251e2) {
                case "tb":
                case "tblr":
                    i11 = i12;
                    break;
                case "tbrl":
                    i11 = 1;
                    break;
                default:
                    i12 = Integer.MIN_VALUE;
                    i11 = i12;
                    break;
            }
        } else {
            i12 = Integer.MIN_VALUE;
            i11 = i12;
        }
        return new C13660e(strM80689a, f10, f14, 0, i10, f12, f18, 1, f19, i11);
    }

    /* JADX INFO: renamed from: L */
    public static float m72887L(String str) {
        Matcher matcher = f76384s.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            C15710s.m80717i("TtmlDecoder", strValueOf.length() != 0 ? "Invalid value for shear: ".concat(strValueOf) : new String("Invalid value for shear: "));
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C15678a.m80393e(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            String strValueOf2 = String.valueOf(str);
            C15710s.m80718j("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e10);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: M */
    public static C13662g m72888M(XmlPullParser xmlPullParser, C13662g c13662g) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    c13662g = m72877B(c13662g).m72915B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    c13662g = m72877B(c13662g).m72948x(attributeValue);
                    break;
                case "textAlign":
                    c13662g = m72877B(c13662g).m72921H(m72879D(attributeValue));
                    break;
                case "textDecoration":
                    String strM77251e = C14880c.m77251e(attributeValue);
                    strM77251e.getClass();
                    switch (strM77251e) {
                        case "nounderline":
                            c13662g = m72877B(c13662g).m72924K(false);
                            break;
                        case "underline":
                            c13662g = m72877B(c13662g).m72924K(true);
                            break;
                        case "nolinethrough":
                            c13662g = m72877B(c13662g).m72916C(false);
                            break;
                        case "linethrough":
                            c13662g = m72877B(c13662g).m72916C(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    c13662g = m72877B(c13662g).m72946v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!StyleAttr.NAME_STYLE.equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        c13662g = m72877B(c13662g).m72914A(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strM77251e2 = C14880c.m77251e(attributeValue);
                    strM77251e2.getClass();
                    switch (strM77251e2) {
                        case "baseContainer":
                        case "base":
                            c13662g = m72877B(c13662g).m72919F(2);
                            break;
                        case "container":
                            c13662g = m72877B(c13662g).m72919F(1);
                            break;
                        case "delimiter":
                            c13662g = m72877B(c13662g).m72919F(4);
                            break;
                        case "textContainer":
                        case "text":
                            c13662g = m72877B(c13662g).m72919F(3);
                            break;
                    }
                    break;
                case "color":
                    c13662g = m72877B(c13662g);
                    try {
                        c13662g.m72947w(C15688f.m80496c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        String strValueOf = String.valueOf(attributeValue);
                        C15710s.m80717i("TtmlDecoder", strValueOf.length() != 0 ? "Failed parsing color value: ".concat(strValueOf) : new String("Failed parsing color value: "));
                        break;
                    }
                    break;
                case "shear":
                    c13662g = m72877B(c13662g).m72920G(m72887L(attributeValue));
                    break;
                case "textCombine":
                    String strM77251e3 = C14880c.m77251e(attributeValue);
                    strM77251e3.getClass();
                    if (!strM77251e3.equals("all")) {
                        if (strM77251e3.equals("none")) {
                            c13662g = m72877B(c13662g).m72922I(false);
                        }
                        break;
                    } else {
                        c13662g = m72877B(c13662g).m72922I(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        c13662g = m72877B(c13662g);
                        m72881F(attributeValue, c13662g);
                        break;
                    } catch (C20615h unused2) {
                        String strValueOf2 = String.valueOf(attributeValue);
                        C15710s.m80717i("TtmlDecoder", strValueOf2.length() != 0 ? "Failed parsing fontSize value: ".concat(strValueOf2) : new String("Failed parsing fontSize value: "));
                        break;
                    }
                    break;
                case "textEmphasis":
                    c13662g = m72877B(c13662g).m72923J(C13657b.m72875a(attributeValue));
                    break;
                case "rubyPosition":
                    String strM77251e4 = C14880c.m77251e(attributeValue);
                    strM77251e4.getClass();
                    if (!strM77251e4.equals("before")) {
                        if (strM77251e4.equals("after")) {
                            c13662g = m72877B(c13662g).m72918E(2);
                        }
                        break;
                    } else {
                        c13662g = m72877B(c13662g).m72918E(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    c13662g = m72877B(c13662g);
                    try {
                        c13662g.m72945u(C15688f.m80496c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        String strValueOf3 = String.valueOf(attributeValue);
                        C15710s.m80717i("TtmlDecoder", strValueOf3.length() != 0 ? "Failed parsing background value: ".concat(strValueOf3) : new String("Failed parsing background value: "));
                        break;
                    }
                    break;
                case "multiRowAlign":
                    c13662g = m72877B(c13662g).m72917D(m72879D(attributeValue));
                    break;
            }
        }
        return c13662g;
    }

    /* JADX INFO: renamed from: N */
    public static String[] m72889N(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : C15703m0.m80586F0(strTrim, "\\s+");
    }

    /* JADX INFO: renamed from: O */
    public static long m72890O(String str, b bVar) throws C20615h {
        double d10;
        double d11;
        Matcher matcher = f76381p.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) C15678a.m80393e(matcher.group(1))) * 3600) + (Long.parseLong((String) C15678a.m80393e(matcher.group(2))) * 60) + Long.parseLong((String) C15678a.m80393e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / bVar.f76393a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) bVar.f76394b)) / ((double) bVar.f76393a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f76382q.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw new C20615h(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        double d15 = Double.parseDouble((String) C15678a.m80393e(matcher2.group(1)));
        String str2 = (String) C15678a.m80393e(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d10 = bVar.f76393a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case "h":
                d11 = 3600.0d;
                break;
            case "m":
                d11 = 60.0d;
                break;
            case "t":
                d10 = bVar.f76395c;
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

    /* JADX INFO: renamed from: P */
    public static c m72891P(XmlPullParser xmlPullParser) {
        String strM80689a = C15705n0.m80689a(xmlPullParser, "extent");
        if (strM80689a == null) {
            return null;
        }
        Matcher matcher = f76386u.matcher(strM80689a);
        if (!matcher.matches()) {
            C15710s.m80717i("TtmlDecoder", strM80689a.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strM80689a) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new c(Integer.parseInt((String) C15678a.m80393e(matcher.group(1))), Integer.parseInt((String) C15678a.m80393e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C15710s.m80717i("TtmlDecoder", strM80689a.length() != 0 ? "Ignoring malformed tts extent: ".concat(strM80689a) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f76390o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C13660e(""));
            int i11 = 0;
            c cVarM72891P = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarM72882G = f76388w;
            a aVarM72880E = f76389x;
            C13663h c13663h = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C13659d c13659d = (C13659d) arrayDeque.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarM72882G = m72882G(xmlPullParserNewPullParser);
                            aVarM72880E = m72880E(xmlPullParserNewPullParser, f76389x);
                            cVarM72891P = m72891P(xmlPullParserNewPullParser);
                        }
                        b bVar = bVarM72882G;
                        c cVar = cVarM72891P;
                        a aVar = aVarM72880E;
                        if (m72878C(name)) {
                            if ("head".equals(name)) {
                                m72883H(xmlPullParserNewPullParser, map, aVar, cVar, map2, map3);
                            } else {
                                try {
                                    C13659d c13659dM72885J = m72885J(xmlPullParserNewPullParser, c13659d, map2, bVar);
                                    arrayDeque.push(c13659dM72885J);
                                    if (c13659d != null) {
                                        c13659d.m72896a(c13659dM72885J);
                                    }
                                } catch (C20615h e10) {
                                    C15710s.m80718j("TtmlDecoder", "Suppressing parser error", e10);
                                    i11++;
                                }
                            }
                            aVarM72880E = aVar;
                            cVarM72891P = cVar;
                            bVarM72882G = bVar;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            C15710s.m80714f("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                        }
                        i11++;
                        aVarM72880E = aVar;
                        cVarM72891P = cVar;
                        bVarM72882G = bVar;
                    } else if (eventType == 4) {
                        ((C13659d) C15678a.m80393e(c13659d)).m72896a(C13659d.m72893d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            c13663h = new C13663h((C13659d) C15678a.m80393e((C13659d) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (c13663h != null) {
                return c13663h;
            }
            throw new C20615h("No TTML subtitles found");
        } catch (IOException e11) {
            C3119f0.m13693a("Unexpected error when reading input.", e11);
            return null;
        } catch (XmlPullParserException e12) {
            throw new C20615h("Unable to decode source", e12);
        }
    }
}
