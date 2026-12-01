package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.C3119f0;
import com.umeng.analytics.pro.C11807bt;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.i18n.TextBundle;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p278d8.C13026c;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cf */
/* JADX INFO: loaded from: classes4.dex */
public final class C8854cf implements InterfaceC8817be {

    /* JADX INFO: renamed from: b */
    public static final Pattern f45275b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c */
    public static final Pattern f45276c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d */
    public static final Pattern f45277d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e */
    public static final Pattern f45278e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f */
    public static final Pattern f45279f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g */
    public static final Pattern f45280g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h */
    public static final Pattern f45281h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i */
    public static final C8780af f45282i = new C8780af(30.0f, 1, 1);

    /* JADX INFO: renamed from: a */
    public final XmlPullParserFactory f45283a;

    public C8854cf() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f45283a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            C13026c.m70180a("Couldn't create XmlPullParserFactory instance", e10);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String[] m47765c(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = m93.f52494a;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x0299  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:189:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0137 A[Catch: xd -> 0x01a0, TryCatch #0 {xd -> 0x01a0, blocks: (B:38:0x00c0, B:40:0x00dc, B:43:0x00f2, B:45:0x00f8, B:47:0x00fe, B:56:0x0116, B:65:0x0131, B:67:0x0137, B:68:0x0140, B:69:0x0141, B:70:0x015e, B:60:0x0122, B:64:0x012e, B:71:0x015f, B:72:0x0160, B:73:0x017d, B:42:0x00e5, B:74:0x017e, B:75:0x019f), top: B:174:0x00c0 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static C8966ff m47766d(XmlPullParser xmlPullParser, C8966ff c8966ff) {
        Matcher matcher;
        String strGroup;
        int attributeCount = xmlPullParser.getAttributeCount();
        C8966ff c8966ffM47767e = c8966ff;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49247w("italic".equalsIgnoreCase(attributeValue));
                        continue;
                    }
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49237m(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49249y(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49224P(m47768f(attributeValue));
                    } else {
                        continue;
                    }
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49235k(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        String strM53735a = o54.m53735a(attributeValue);
                        switch (strM53735a.hashCode()) {
                            case -1461280213:
                                if (strM53735a.equals("nounderline")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49245u(false);
                                }
                                break;
                            case -1026963764:
                                if (strM53735a.equals("underline")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49245u(true);
                                }
                                break;
                            case 913457136:
                                if (strM53735a.equals("nolinethrough")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49243s(false);
                                }
                                break;
                            case 1679736913:
                                if (strM53735a.equals("linethrough")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49243s(true);
                                }
                                break;
                        }
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49246v("bold".equalsIgnoreCase(attributeValue));
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id") && StyleAttr.NAME_STYLE.equals(xmlPullParser.getName())) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49217I(attributeValue);
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        String strM53735a2 = o54.m53735a(attributeValue);
                        switch (strM53735a2.hashCode()) {
                            case -618561360:
                                if (strM53735a2.equals("baseContainer")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(2);
                                }
                                break;
                            case -410956671:
                                if (strM53735a2.equals("container")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(1);
                                }
                                break;
                            case -250518009:
                                if (strM53735a2.equals("delimiter")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(4);
                                }
                                break;
                            case -136074796:
                                if (strM53735a2.equals("textContainer")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(3);
                                }
                                break;
                            case 3016401:
                                if (strM53735a2.equals("base")) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(2);
                                }
                                break;
                            case 3556653:
                                if (strM53735a2.equals(TextBundle.TEXT_ENTRY)) {
                                    c8966ffM47767e = m47767e(c8966ffM47767e);
                                    c8966ffM47767e.m49219K(3);
                                }
                                break;
                        }
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        try {
                            c8966ffM47767e.m49209A(ct1.m47929a(attributeValue));
                        } catch (IllegalArgumentException unused) {
                            t82.m56035c("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        C8966ff c8966ffM47767e2 = m47767e(c8966ffM47767e);
                        Matcher matcher2 = f45278e.matcher(attributeValue);
                        float fMin = Float.MAX_VALUE;
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(1);
                                if (strGroup2 == null) {
                                    throw null;
                                }
                                fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup2)));
                            } catch (NumberFormatException e10) {
                                t82.m56036d("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e10);
                            }
                        } else {
                            t82.m56035c("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                        }
                        c8966ffM47767e2.m49214F(fMin);
                        c8966ffM47767e = c8966ffM47767e2;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        String strM53735a3 = o54.m53735a(attributeValue);
                        int iHashCode = strM53735a3.hashCode();
                        if (iHashCode == 96673) {
                            if (strM53735a3.equals("all")) {
                                c8966ffM47767e = m47767e(c8966ffM47767e);
                                c8966ffM47767e.m49228d(true);
                            }
                        } else if (iHashCode == 3387192 && strM53735a3.equals("none")) {
                            c8966ffM47767e = m47767e(c8966ffM47767e);
                            c8966ffM47767e.m49228d(false);
                        }
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        try {
                            c8966ffM47767e = m47767e(c8966ffM47767e);
                            String str = m93.f52494a;
                            String[] strArrSplit = attributeValue.split("\\s+", -1);
                            int length = strArrSplit.length;
                            if (length == 1) {
                                matcher = f45277d.matcher(attributeValue);
                            } else {
                                if (length != 2) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 41);
                                    sb2.append("Invalid number of entries for fontSize: ");
                                    sb2.append(length);
                                    sb2.append(".");
                                    throw new C9635xd(sb2.toString());
                                }
                                matcher = f45277d.matcher(strArrSplit[1]);
                                t82.m56035c("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                            }
                            if (!matcher.matches()) {
                                StringBuilder sb3 = new StringBuilder(attributeValue.length() + 36);
                                sb3.append("Invalid expression for fontSize: '");
                                sb3.append(attributeValue);
                                sb3.append("'.");
                                throw new C9635xd(sb3.toString());
                            }
                            String strGroup3 = matcher.group(3);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            int iHashCode2 = strGroup3.hashCode();
                            if (iHashCode2 == 37) {
                                if (!strGroup3.equals("%")) {
                                    StringBuilder sb4 = new StringBuilder(strGroup3.length() + 30);
                                    sb4.append("Invalid unit for fontSize: '");
                                    sb4.append(strGroup3);
                                    sb4.append("'.");
                                    throw new C9635xd(sb4.toString());
                                }
                                c8966ffM47767e.m49232h(3);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                c8966ffM47767e.m49231g(Float.parseFloat(strGroup));
                            } else if (iHashCode2 == 3240) {
                                if (!strGroup3.equals("em")) {
                                    StringBuilder sb5 = new StringBuilder(strGroup3.length() + 30);
                                    sb5.append("Invalid unit for fontSize: '");
                                    sb5.append(strGroup3);
                                    sb5.append("'.");
                                    throw new C9635xd(sb5.toString());
                                }
                                c8966ffM47767e.m49232h(2);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                c8966ffM47767e.m49231g(Float.parseFloat(strGroup));
                            } else {
                                if (iHashCode2 != 3592 || !strGroup3.equals(DimenAttr.DIMEN_TYPE_PX)) {
                                    StringBuilder sb6 = new StringBuilder(strGroup3.length() + 30);
                                    sb6.append("Invalid unit for fontSize: '");
                                    sb6.append(strGroup3);
                                    sb6.append("'.");
                                    throw new C9635xd(sb6.toString());
                                }
                                c8966ffM47767e.m49232h(1);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                c8966ffM47767e.m49231g(Float.parseFloat(strGroup));
                            }
                        } catch (C9635xd unused2) {
                            t82.m56035c("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49230f(C9673ye.m58207a(attributeValue));
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        String strM53735a4 = o54.m53735a(attributeValue);
                        int iHashCode3 = strM53735a4.hashCode();
                        if (iHashCode3 != -1392885889) {
                            if (iHashCode3 == 92734940 && strM53735a4.equals("after")) {
                                c8966ffM47767e = m47767e(c8966ffM47767e);
                                c8966ffM47767e.m49221M(2);
                            }
                        } else if (strM53735a4.equals("before")) {
                            c8966ffM47767e = m47767e(c8966ffM47767e);
                            c8966ffM47767e.m49221M(1);
                        }
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        try {
                            c8966ffM47767e.m49212D(ct1.m47929a(attributeValue));
                        } catch (IllegalArgumentException unused3) {
                            t82.m56035c("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 1587328867:
                    if (attributeName.equals("displayAlign")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49239o(attributeValue);
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c8966ffM47767e = m47767e(c8966ffM47767e);
                        c8966ffM47767e.m49226b(m47768f(attributeValue));
                    }
                    break;
            }
        }
        return c8966ffM47767e;
    }

    /* JADX INFO: renamed from: e */
    public static C8966ff m47767e(C8966ff c8966ff) {
        return c8966ff == null ? new C8966ff() : c8966ff;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static Layout.Alignment m47768f(String str) {
        String strM53735a = o54.m53735a(str);
        switch (strM53735a.hashCode()) {
            case -1364013995:
                if (strM53735a.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!strM53735a.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!strM53735a.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!strM53735a.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!strM53735a.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: g */
    public static long m47769g(String str, C8780af c8780af) throws C9635xd {
        double d10;
        double d11;
        Matcher matcher = f45275b.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j10 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j11 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d12 = j10 + j11;
            double d13 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d14 = 0.0d;
            double d15 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d16 = d12 + d13;
            String strGroup5 = matcher.group(5);
            double d17 = strGroup5 != null ? Long.parseLong(strGroup5) / c8780af.f42723a : 0.0d;
            double d18 = d16 + d15;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d14 = (Long.parseLong(strGroup6) / ((double) c8780af.f42724b)) / ((double) c8780af.f42723a);
            }
            return (long) ((d18 + d17 + d14) * 1000000.0d);
        }
        Matcher matcher2 = f45276c.matcher(str);
        if (!matcher2.matches()) {
            throw new C9635xd("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d19 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode == 115) {
                            strGroup8.equals("s");
                        } else if (iHashCode == 116 && strGroup8.equals(C11807bt.f67031aO)) {
                            d10 = c8780af.f42725c;
                            d19 /= d10;
                        }
                    } else if (strGroup8.equals("ms")) {
                        d10 = 1000.0d;
                        d19 /= d10;
                    }
                } else if (strGroup8.equals("m")) {
                    d11 = 60.0d;
                    d19 *= d11;
                }
            } else if (strGroup8.equals(C11807bt.f67029aM)) {
                d11 = 3600.0d;
                d19 *= d11;
            }
        } else if (strGroup8.equals("f")) {
            d10 = c8780af.f42723a;
            d19 /= d10;
        }
        return (long) (d19 * 1000000.0d);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        C9560vd.m56931a(m47770b(bArr, i10, i11), c8779ae, ev1Var);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x030f A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0325  */
    /* JADX WARN: Code duplicated, block: B:160:0x032e A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0346, TryCatch #1 {NumberFormatException -> 0x0346, blocks: (B:158:0x0328, B:160:0x032e, B:162:0x033b, B:163:0x0344, B:164:0x0345), top: B:405:0x0328 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x033b A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0346, TryCatch #1 {NumberFormatException -> 0x0346, blocks: (B:158:0x0328, B:160:0x032e, B:162:0x033b, B:163:0x0344, B:164:0x0345), top: B:405:0x0328 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x034e A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0356 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0358 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0360  */
    /* JADX WARN: Code duplicated, block: B:174:0x0367 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0386, TryCatch #0 {NumberFormatException -> 0x0386, blocks: (B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385), top: B:404:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0372 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0386, TryCatch #0 {NumberFormatException -> 0x0386, blocks: (B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385), top: B:404:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x038f A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0398  */
    /* JADX WARN: Code duplicated, block: B:190:0x03bc A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d5 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x03ef, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03e2 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x03ef, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x03fc A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0402 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x0404 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0411  */
    /* JADX WARN: Code duplicated, block: B:209:0x0418 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0439, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0423 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, NumberFormatException -> 0x0439, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0446 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0453  */
    /* JADX WARN: Code duplicated, block: B:225:0x0473 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0480  */
    /* JADX WARN: Code duplicated, block: B:234:0x0495  */
    /* JADX WARN: Code duplicated, block: B:236:0x049d  */
    /* JADX WARN: Code duplicated, block: B:237:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:241:0x04b8 A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TRY_LEAVE, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:246:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:252:0x04da  */
    /* JADX WARN: Code duplicated, block: B:255:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:257:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:261:0x04fd A[Catch: IOException -> 0x0093, XmlPullParserException -> 0x0096, TryCatch #2 {IOException -> 0x0093, blocks: (B:3:0x0009, B:4:0x000b, B:7:0x005d, B:9:0x006c, B:12:0x0078, B:15:0x0084, B:17:0x008c, B:24:0x009c, B:26:0x00a4, B:30:0x00ba, B:32:0x00d5, B:34:0x00df, B:35:0x00e3, B:37:0x00ef, B:38:0x00f3, B:68:0x0168, B:88:0x01c5, B:91:0x01d9, B:93:0x01df, B:95:0x01e7, B:97:0x01ef, B:99:0x01f7, B:101:0x01ff, B:103:0x0207, B:105:0x020d, B:107:0x0215, B:109:0x021d, B:111:0x0223, B:113:0x0229, B:115:0x022f, B:117:0x0237, B:120:0x0240, B:390:0x071e, B:123:0x026e, B:125:0x0274, B:127:0x027d, B:129:0x028c, B:131:0x0299, B:133:0x02af, B:135:0x02b5, B:277:0x054d, B:137:0x02c0, B:140:0x02cc, B:261:0x04fd, B:144:0x02ea, B:146:0x02f2, B:148:0x02fa, B:150:0x0302, B:155:0x030f, B:158:0x0328, B:160:0x032e, B:162:0x033b, B:182:0x03a2, B:184:0x03a8, B:186:0x03ae, B:188:0x03b6, B:190:0x03bc, B:193:0x03cf, B:195:0x03d5, B:197:0x03e2, B:217:0x0457, B:219:0x045f, B:221:0x0465, B:223:0x046d, B:225:0x0473, B:239:0x04ae, B:241:0x04b8, B:259:0x04f0, B:198:0x03ed, B:199:0x03ee, B:200:0x03ef, B:201:0x03fc, B:204:0x0404, B:207:0x0412, B:209:0x0418, B:211:0x0423, B:212:0x0437, B:213:0x0438, B:214:0x0439, B:215:0x0446, B:163:0x0344, B:164:0x0345, B:165:0x0346, B:166:0x034e, B:169:0x0358, B:172:0x0361, B:174:0x0367, B:176:0x0372, B:177:0x0384, B:178:0x0385, B:179:0x0386, B:180:0x038f, B:264:0x0510, B:266:0x051d, B:268:0x0528, B:270:0x052e, B:272:0x053a, B:282:0x0567, B:284:0x058a, B:328:0x0641, B:289:0x05b1, B:292:0x05ba, B:365:0x06ae, B:305:0x05e1, B:311:0x05fb, B:317:0x0611, B:321:0x0625, B:325:0x0639, B:331:0x0652, B:335:0x065e, B:339:0x0667, B:347:0x0679, B:350:0x0680, B:354:0x0689, B:356:0x0697, B:358:0x069c, B:71:0x0175, B:73:0x0181, B:76:0x018a, B:78:0x0190, B:80:0x019b, B:81:0x01a7, B:82:0x01a8, B:83:0x01a9, B:42:0x010c, B:44:0x0118, B:47:0x0122, B:49:0x0128, B:51:0x012f, B:53:0x0135, B:60:0x014a, B:67:0x0160, B:63:0x0157, B:66:0x015f, B:369:0x06cf, B:371:0x06dd, B:374:0x06e1, B:376:0x06eb, B:378:0x06f5, B:382:0x06fe, B:380:0x06fb, B:385:0x0713, B:389:0x071b, B:395:0x073b), top: B:406:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x050d  */
    /* JADX WARN: Code duplicated, block: B:431:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x03ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x03ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x0437 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:285:0x0596. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v80, types: [com.google.android.gms.internal.ads.df, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v15, types: [com.google.android.gms.internal.ads.bf] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v2, types: [com.google.android.gms.internal.ads.wd] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v7, types: [com.google.android.gms.internal.ads.ff, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX INFO: renamed from: b */
    public final InterfaceC9598wd m47770b(byte[] bArr, int i10, int i11) {
        ?? r19;
        String str;
        String str2;
        HashMap map;
        ArrayDeque arrayDeque;
        ?? r17;
        float f10;
        boolean z10;
        ?? c8818bf;
        C8780af c8780af;
        ?? r18;
        C8780af c8780af2;
        C9710ze c9710ze;
        C9710ze c9710ze2;
        long j10;
        Object obj;
        String str3;
        String str4;
        String strM56987c;
        String str5;
        String strM49236l;
        String str6;
        HashMap map2;
        String str7;
        float f11;
        float f12;
        String strM56987c2;
        float f13;
        float f14;
        String strM56987c3;
        int i12;
        float f15;
        String strM56987c4;
        int i13;
        ?? c8892df;
        String strM53735a;
        int iHashCode;
        String strM53735a2;
        int iHashCode2;
        String strM56987c5;
        C8966ff c8966ff;
        Matcher matcher;
        Matcher matcher2;
        String strGroup;
        int i14;
        String strGroup2;
        String strGroup3;
        float f16;
        String strGroup4;
        String strM56987c6;
        C8966ff c8966ff2;
        Matcher matcher3;
        Matcher matcher4;
        String strGroup5;
        int i15;
        String strGroup6;
        String strGroup7;
        float f17;
        String strGroup8;
        C8966ff c8966ff3;
        String str8 = "";
        String str9 = "http://www.w3.org/ns/ttml#parameter";
        String str10 = "Ignoring unsupported tag: ";
        Object obj2 = null;
        try {
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = this.f45283a.newPullParser();
                    HashMap map3 = new HashMap();
                    HashMap map4 = new HashMap();
                    HashMap map5 = new HashMap();
                    map4.put("", new C8892df("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                    xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    int eventType = xmlPullParserNewPullParser.getEventType();
                    C8780af c8780af3 = f45282i;
                    C9004gf c9004gf = null;
                    ?? r110 = 0;
                    C8780af c8780af4 = c8780af3;
                    int i16 = 0;
                    int i17 = 15;
                    while (eventType != 1) {
                        C9710ze c9710ze3 = (C9710ze) arrayDeque2.peek();
                        ?? r111 = obj2;
                        if (i16 == 0) {
                            String name = xmlPullParserNewPullParser.getName();
                            str = str8;
                            if (eventType == 2) {
                                if ("tt".equals(name)) {
                                    try {
                                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str9, "frameRate");
                                        int i18 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str9, "frameRateMultiplier");
                                        if (attributeValue2 != null) {
                                            String str11 = m93.f52494a;
                                            String[] strArrSplit = attributeValue2.split(" ", -1);
                                            g64.m49631b(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                            f10 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                                        } else {
                                            f10 = 1.0f;
                                        }
                                        int i19 = c8780af3.f42724b;
                                        String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str9, "subFrameRate");
                                        if (attributeValue3 != null) {
                                            i19 = Integer.parseInt(attributeValue3);
                                        }
                                        int i20 = c8780af3.f42725c;
                                        String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str9, "tickRate");
                                        if (attributeValue4 != null) {
                                            i20 = Integer.parseInt(attributeValue4);
                                        }
                                        C8780af c8780af5 = new C8780af(i18 * f10, i19, i20);
                                        String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str9, "cellResolution");
                                        if (attributeValue5 == null) {
                                            str2 = str9;
                                            c8780af5 = c8780af5;
                                            i17 = 15;
                                        } else {
                                            Matcher matcher5 = f45281h.matcher(attributeValue5);
                                            if (matcher5.matches()) {
                                                try {
                                                    String strGroup9 = matcher5.group(1);
                                                    if (strGroup9 == null) {
                                                        throw r111;
                                                    }
                                                    int i21 = Integer.parseInt(strGroup9);
                                                    str2 = str9;
                                                    try {
                                                        String strGroup10 = matcher5.group(2);
                                                        if (strGroup10 == null) {
                                                            throw r111;
                                                        }
                                                        int i22 = Integer.parseInt(strGroup10);
                                                        try {
                                                            if (i21 != 0) {
                                                                if (i22 != 0) {
                                                                    z10 = true;
                                                                } else {
                                                                    i22 = 0;
                                                                    z10 = false;
                                                                }
                                                                g64.m49636g(z10, "Invalid cell resolution %s %s", i21, i22);
                                                                i17 = i22;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            g64.m49636g(z10, "Invalid cell resolution %s %s", i21, i22);
                                                            i17 = i22;
                                                        } catch (NumberFormatException unused) {
                                                            t82.m56035c("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                            i17 = 15;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                        c8780af5 = c8780af5;
                                                    }
                                                } catch (NumberFormatException unused3) {
                                                    str2 = str9;
                                                }
                                                c8780af5 = c8780af5;
                                                t82.m56035c("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                i17 = 15;
                                            } else {
                                                t82.m56035c("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                str2 = str9;
                                                c8780af5 = c8780af5;
                                                i17 = 15;
                                            }
                                        }
                                        String strM56987c7 = vi3.m56987c(xmlPullParserNewPullParser, "extent");
                                        if (strM56987c7 == null) {
                                            c8818bf = r111;
                                        } else {
                                            Matcher matcher6 = f45280g.matcher(strM56987c7);
                                            if (matcher6.matches()) {
                                                try {
                                                    String strGroup11 = matcher6.group(1);
                                                    if (strGroup11 == null) {
                                                        throw r111;
                                                    }
                                                    int i23 = Integer.parseInt(strGroup11);
                                                    String strGroup12 = matcher6.group(2);
                                                    if (strGroup12 == null) {
                                                        throw r111;
                                                    }
                                                    c8818bf = new C8818bf(i23, Integer.parseInt(strGroup12));
                                                } catch (NumberFormatException unused4) {
                                                    t82.m56035c("TtmlParser", "Ignoring malformed tts extent: ".concat(strM56987c7));
                                                    c8818bf = r111;
                                                }
                                            } else {
                                                t82.m56035c("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strM56987c7));
                                            }
                                            c8818bf = r111;
                                        }
                                        c8780af = c8780af5;
                                        r18 = c8818bf;
                                    } catch (XmlPullParserException e10) {
                                        e = e10;
                                        r19 = r111;
                                        C3119f0.m13693a("Unable to decode source", e);
                                        return r19;
                                    }
                                } else {
                                    str2 = str9;
                                    arrayDeque2 = arrayDeque2;
                                    i16 = i16;
                                    c8780af = c8780af4;
                                    r18 = r110;
                                }
                                r110 = r18;
                                i17 = i17;
                                String str12 = "image";
                                String str13 = "metadata";
                                String str14 = "region";
                                String str15 = "head";
                                c8780af4 = c8780af;
                                if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals(StyleAttr.NAME_STYLE) || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals("information")) {
                                    if ("head".equals(name)) {
                                        while (true) {
                                            xmlPullParserNewPullParser.next();
                                            if (vi3.m56986b(xmlPullParserNewPullParser, StyleAttr.NAME_STYLE)) {
                                                String strM56987c8 = vi3.m56987c(xmlPullParserNewPullParser, StyleAttr.NAME_STYLE);
                                                C8966ff c8966ffM47766d = m47766d(xmlPullParserNewPullParser, new C8966ff());
                                                if (strM56987c8 != null) {
                                                    String[] strArrM47765c = m47765c(strM56987c8);
                                                    int i24 = 0;
                                                    for (int length = strArrM47765c.length; i24 < length; length = length) {
                                                        c8966ffM47766d.m49216H((C8966ff) map3.get(strArrM47765c[i24]));
                                                        i24++;
                                                    }
                                                }
                                                String strM49218J = c8966ffM47766d.m49218J();
                                                if (strM49218J != null) {
                                                    map3.put(strM49218J, c8966ffM47766d);
                                                }
                                                str4 = str15;
                                                map = map5;
                                                str3 = str13;
                                            } else {
                                                str10 = str10;
                                                String str16 = str15;
                                                if (vi3.m56986b(xmlPullParserNewPullParser, str14)) {
                                                    HashMap map6 = map5;
                                                    String strM56987c9 = vi3.m56987c(xmlPullParserNewPullParser, "id");
                                                    if (strM56987c9 == null) {
                                                        str6 = str12;
                                                        map2 = map4;
                                                        str7 = str13;
                                                    } else {
                                                        String strM56987c10 = vi3.m56987c(xmlPullParserNewPullParser, "origin");
                                                        if (strM56987c10 == null) {
                                                            str5 = strM56987c10;
                                                            String strM56987c11 = vi3.m56987c(xmlPullParserNewPullParser, StyleAttr.NAME_STYLE);
                                                            if (strM56987c11 != null && (c8966ff3 = (C8966ff) map3.get(strM56987c11)) != null) {
                                                                strM49236l = c8966ff3.m49236l();
                                                            }
                                                            if (strM49236l != null) {
                                                                str6 = str12;
                                                                matcher3 = f45279f.matcher(strM49236l);
                                                                str7 = str13;
                                                                matcher4 = f45280g.matcher(strM49236l);
                                                                if (matcher3.matches()) {
                                                                    map2 = map4;
                                                                    try {
                                                                        strGroup7 = matcher3.group(1);
                                                                        if (strGroup7 != null) {
                                                                            throw r111;
                                                                        }
                                                                        f17 = Float.parseFloat(strGroup7) / 100.0f;
                                                                        strGroup8 = matcher3.group(2);
                                                                        if (strGroup8 != null) {
                                                                            throw r111;
                                                                        }
                                                                        f11 = Float.parseFloat(strGroup8) / 100.0f;
                                                                        f12 = f17;
                                                                    } catch (NumberFormatException unused5) {
                                                                        t82.m56035c("TtmlParser", "Ignoring region with malformed origin: ".concat(strM49236l));
                                                                    }
                                                                } else {
                                                                    map2 = map4;
                                                                    if (matcher4.matches()) {
                                                                        t82.m56035c("TtmlParser", "Ignoring region with unsupported origin: ".concat(strM49236l));
                                                                    } else if (r110 == 0) {
                                                                        t82.m56035c("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM49236l));
                                                                    } else {
                                                                        try {
                                                                            strGroup5 = matcher4.group(1);
                                                                            if (strGroup5 != null) {
                                                                                throw r111;
                                                                            }
                                                                            i15 = Integer.parseInt(strGroup5);
                                                                            strGroup6 = matcher4.group(2);
                                                                            if (strGroup6 != null) {
                                                                                throw r111;
                                                                            }
                                                                            int i25 = Integer.parseInt(strGroup6);
                                                                            float f18 = i15 / r110.f44425a;
                                                                            f11 = i25 / r110.f44426b;
                                                                            f12 = f18;
                                                                        } catch (NumberFormatException unused6) {
                                                                            t82.m56035c("TtmlParser", "Ignoring region with malformed origin: ".concat(strM49236l));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                str6 = str12;
                                                                map2 = map4;
                                                                str7 = str13;
                                                                f11 = 0.0f;
                                                                f12 = 0.0f;
                                                            }
                                                            strM56987c2 = vi3.m56987c(xmlPullParserNewPullParser, "extent");
                                                            if (strM56987c2 == null && (strM56987c6 = vi3.m56987c(xmlPullParserNewPullParser, StyleAttr.NAME_STYLE)) != null && (c8966ff2 = (C8966ff) map3.get(strM56987c6)) != null) {
                                                                strM56987c2 = c8966ff2.m49238n();
                                                            }
                                                            if (strM56987c2 != null) {
                                                                matcher = f45279f.matcher(strM56987c2);
                                                                matcher2 = f45280g.matcher(strM56987c2);
                                                                if (matcher.matches()) {
                                                                    try {
                                                                        strGroup3 = matcher.group(1);
                                                                        if (strGroup3 != null) {
                                                                            throw r111;
                                                                        }
                                                                        f16 = Float.parseFloat(strGroup3) / 100.0f;
                                                                        strGroup4 = matcher.group(2);
                                                                        if (strGroup4 != null) {
                                                                            throw r111;
                                                                        }
                                                                        f13 = f16;
                                                                        f14 = Float.parseFloat(strGroup4) / 100.0f;
                                                                    } catch (NumberFormatException unused7) {
                                                                        t82.m56035c("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strM49236l)));
                                                                        c8892df = r111;
                                                                    }
                                                                } else if (matcher2.matches()) {
                                                                    t82.m56035c("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strM49236l)));
                                                                } else if (r110 == 0) {
                                                                    t82.m56035c("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strM49236l)));
                                                                } else {
                                                                    try {
                                                                        strGroup = matcher2.group(1);
                                                                        if (strGroup != null) {
                                                                            throw r111;
                                                                        }
                                                                        i14 = Integer.parseInt(strGroup);
                                                                        strGroup2 = matcher2.group(2);
                                                                        if (strGroup2 != null) {
                                                                            throw r111;
                                                                        }
                                                                        int i26 = Integer.parseInt(strGroup2);
                                                                        float f19 = i14 / r110.f44425a;
                                                                        f14 = i26 / r110.f44426b;
                                                                        f13 = f19;
                                                                    } catch (NumberFormatException unused8) {
                                                                        t82.m56035c("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strM49236l)));
                                                                        c8892df = r111;
                                                                    }
                                                                }
                                                                if (c8892df != 0) {
                                                                    map4 = map2;
                                                                    map4.put(c8892df.f45914a, c8892df);
                                                                } else {
                                                                    map4 = map2;
                                                                }
                                                                str4 = str16;
                                                                map = map6;
                                                                str12 = str6;
                                                                str3 = str7;
                                                            } else {
                                                                f13 = 1.0f;
                                                                f14 = 1.0f;
                                                            }
                                                            strM56987c3 = vi3.m56987c(xmlPullParserNewPullParser, "displayAlign");
                                                            if (strM56987c3 == null && (strM56987c5 = vi3.m56987c(xmlPullParserNewPullParser, StyleAttr.NAME_STYLE)) != null && (c8966ff = (C8966ff) map3.get(strM56987c5)) != null) {
                                                                strM56987c3 = c8966ff.m49240p();
                                                            }
                                                            if (strM56987c3 != null) {
                                                                strM53735a2 = o54.m53735a(strM56987c3);
                                                                iHashCode2 = strM53735a2.hashCode();
                                                                if (iHashCode2 != -1364013995) {
                                                                    if (iHashCode2 != 92734940 && strM53735a2.equals("after")) {
                                                                        f15 = f11 + f14;
                                                                        i12 = 2;
                                                                    } else {
                                                                        i12 = 0;
                                                                        f15 = f11;
                                                                    }
                                                                } else if (strM53735a2.equals("center")) {
                                                                    f15 = f11 + (f14 / 2.0f);
                                                                    i12 = 1;
                                                                } else {
                                                                    i12 = 0;
                                                                    f15 = f11;
                                                                }
                                                            } else {
                                                                i12 = 0;
                                                                f15 = f11;
                                                            }
                                                            float f20 = 1.0f / i17;
                                                            strM56987c4 = vi3.m56987c(xmlPullParserNewPullParser, "writingMode");
                                                            if (strM56987c4 != null) {
                                                                strM53735a = o54.m53735a(strM56987c4);
                                                                iHashCode = strM53735a.hashCode();
                                                                if (iHashCode != 3694) {
                                                                    if (iHashCode != 3553396) {
                                                                        if (iHashCode == 3553576 && strM53735a.equals("tbrl")) {
                                                                            i13 = 1;
                                                                        }
                                                                    } else if (strM53735a.equals("tblr")) {
                                                                        i13 = 2;
                                                                    }
                                                                    i13 = Integer.MIN_VALUE;
                                                                } else if (strM53735a.equals("tb")) {
                                                                    i13 = 2;
                                                                } else {
                                                                    i13 = Integer.MIN_VALUE;
                                                                }
                                                            } else {
                                                                i13 = Integer.MIN_VALUE;
                                                            }
                                                            c8892df = new C8892df(strM56987c9, f12, f15, 0, i12, f13, f14, 1, f20, i13);
                                                            if (c8892df != 0) {
                                                                map4 = map2;
                                                                map4.put(c8892df.f45914a, c8892df);
                                                            } else {
                                                                map4 = map2;
                                                            }
                                                            str4 = str16;
                                                            map = map6;
                                                            str12 = str6;
                                                            str3 = str7;
                                                        } else {
                                                            str5 = strM56987c10;
                                                        }
                                                        strM49236l = str5;
                                                        if (strM49236l != null) {
                                                            str6 = str12;
                                                            matcher3 = f45279f.matcher(strM49236l);
                                                            str7 = str13;
                                                            matcher4 = f45280g.matcher(strM49236l);
                                                            if (matcher3.matches()) {
                                                                map2 = map4;
                                                                strGroup7 = matcher3.group(1);
                                                                if (strGroup7 != null) {
                                                                    throw r111;
                                                                }
                                                                f17 = Float.parseFloat(strGroup7) / 100.0f;
                                                                strGroup8 = matcher3.group(2);
                                                                if (strGroup8 != null) {
                                                                    throw r111;
                                                                }
                                                                f11 = Float.parseFloat(strGroup8) / 100.0f;
                                                                f12 = f17;
                                                            } else {
                                                                map2 = map4;
                                                                if (matcher4.matches()) {
                                                                    t82.m56035c("TtmlParser", "Ignoring region with unsupported origin: ".concat(strM49236l));
                                                                } else if (r110 == 0) {
                                                                    t82.m56035c("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM49236l));
                                                                } else {
                                                                    strGroup5 = matcher4.group(1);
                                                                    if (strGroup5 != null) {
                                                                        throw r111;
                                                                    }
                                                                    i15 = Integer.parseInt(strGroup5);
                                                                    strGroup6 = matcher4.group(2);
                                                                    if (strGroup6 != null) {
                                                                        throw r111;
                                                                    }
                                                                    int i27 = Integer.parseInt(strGroup6);
                                                                    float f110 = i15 / r110.f44425a;
                                                                    f11 = i27 / r110.f44426b;
                                                                    f12 = f110;
                                                                }
                                                            }
                                                        } else {
                                                            str6 = str12;
                                                            map2 = map4;
                                                            str7 = str13;
                                                            f11 = 0.0f;
                                                            f12 = 0.0f;
                                                        }
                                                        strM56987c2 = vi3.m56987c(xmlPullParserNewPullParser, "extent");
                                                        if (strM56987c2 == null) {
                                                            strM56987c2 = c8966ff2.m49238n();
                                                        }
                                                        if (strM56987c2 != null) {
                                                            matcher = f45279f.matcher(strM56987c2);
                                                            matcher2 = f45280g.matcher(strM56987c2);
                                                            if (matcher.matches()) {
                                                                strGroup3 = matcher.group(1);
                                                                if (strGroup3 != null) {
                                                                    throw r111;
                                                                }
                                                                f16 = Float.parseFloat(strGroup3) / 100.0f;
                                                                strGroup4 = matcher.group(2);
                                                                if (strGroup4 != null) {
                                                                    throw r111;
                                                                }
                                                                f13 = f16;
                                                                f14 = Float.parseFloat(strGroup4) / 100.0f;
                                                            } else if (matcher2.matches()) {
                                                                t82.m56035c("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strM49236l)));
                                                            } else if (r110 == 0) {
                                                                t82.m56035c("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strM49236l)));
                                                            } else {
                                                                strGroup = matcher2.group(1);
                                                                if (strGroup != null) {
                                                                    throw r111;
                                                                }
                                                                i14 = Integer.parseInt(strGroup);
                                                                strGroup2 = matcher2.group(2);
                                                                if (strGroup2 != null) {
                                                                    throw r111;
                                                                }
                                                                int i28 = Integer.parseInt(strGroup2);
                                                                float f111 = i14 / r110.f44425a;
                                                                f14 = i28 / r110.f44426b;
                                                                f13 = f111;
                                                            }
                                                            if (c8892df != 0) {
                                                                map4 = map2;
                                                                map4.put(c8892df.f45914a, c8892df);
                                                            } else {
                                                                map4 = map2;
                                                            }
                                                            str4 = str16;
                                                            map = map6;
                                                            str12 = str6;
                                                            str3 = str7;
                                                        } else {
                                                            f13 = 1.0f;
                                                            f14 = 1.0f;
                                                        }
                                                        strM56987c3 = vi3.m56987c(xmlPullParserNewPullParser, "displayAlign");
                                                        if (strM56987c3 == null) {
                                                            strM56987c3 = c8966ff.m49240p();
                                                        }
                                                        if (strM56987c3 != null) {
                                                            strM53735a2 = o54.m53735a(strM56987c3);
                                                            iHashCode2 = strM53735a2.hashCode();
                                                            if (iHashCode2 != -1364013995) {
                                                                if (iHashCode2 != 92734940) {
                                                                    i12 = 0;
                                                                    f15 = f11;
                                                                } else {
                                                                    f15 = f11 + f14;
                                                                    i12 = 2;
                                                                }
                                                            } else if (strM53735a2.equals("center")) {
                                                                f15 = f11 + (f14 / 2.0f);
                                                                i12 = 1;
                                                            } else {
                                                                i12 = 0;
                                                                f15 = f11;
                                                            }
                                                        } else {
                                                            i12 = 0;
                                                            f15 = f11;
                                                        }
                                                        float f21 = 1.0f / i17;
                                                        strM56987c4 = vi3.m56987c(xmlPullParserNewPullParser, "writingMode");
                                                        if (strM56987c4 != null) {
                                                            strM53735a = o54.m53735a(strM56987c4);
                                                            iHashCode = strM53735a.hashCode();
                                                            if (iHashCode != 3694) {
                                                                if (iHashCode != 3553396) {
                                                                    if (iHashCode == 3553576) {
                                                                        i13 = 1;
                                                                    }
                                                                } else if (strM53735a.equals("tblr")) {
                                                                    i13 = 2;
                                                                }
                                                                i13 = Integer.MIN_VALUE;
                                                            } else if (strM53735a.equals("tb")) {
                                                                i13 = 2;
                                                            } else {
                                                                i13 = Integer.MIN_VALUE;
                                                            }
                                                        } else {
                                                            i13 = Integer.MIN_VALUE;
                                                        }
                                                        c8892df = new C8892df(strM56987c9, f12, f15, 0, i12, f13, f14, 1, f21, i13);
                                                        if (c8892df != 0) {
                                                            map4 = map2;
                                                            map4.put(c8892df.f45914a, c8892df);
                                                        } else {
                                                            map4 = map2;
                                                        }
                                                        str4 = str16;
                                                        map = map6;
                                                        str12 = str6;
                                                        str3 = str7;
                                                    }
                                                    c8892df = r111;
                                                    if (c8892df != 0) {
                                                        map4 = map2;
                                                        map4.put(c8892df.f45914a, c8892df);
                                                    } else {
                                                        map4 = map2;
                                                    }
                                                    str4 = str16;
                                                    map = map6;
                                                    str12 = str6;
                                                    str3 = str7;
                                                } else {
                                                    String str17 = str12;
                                                    HashMap map7 = map5;
                                                    str3 = str13;
                                                    if (vi3.m56986b(xmlPullParserNewPullParser, str3)) {
                                                        while (true) {
                                                            xmlPullParserNewPullParser.next();
                                                            str12 = str17;
                                                            if (!vi3.m56986b(xmlPullParserNewPullParser, str12) || (strM56987c = vi3.m56987c(xmlPullParserNewPullParser, "id")) == null) {
                                                                map = map7;
                                                            } else {
                                                                map = map7;
                                                                map.put(strM56987c, xmlPullParserNewPullParser.nextText());
                                                            }
                                                            if (!vi3.m56985a(xmlPullParserNewPullParser, str3)) {
                                                                str17 = str12;
                                                                map7 = map;
                                                            }
                                                        }
                                                    } else {
                                                        map = map7;
                                                        str12 = str17;
                                                    }
                                                    str4 = str16;
                                                }
                                            }
                                            if (vi3.m56985a(xmlPullParserNewPullParser, str4)) {
                                                c8780af2 = c8780af4;
                                                arrayDeque = arrayDeque2;
                                            } else {
                                                str13 = str3;
                                                map5 = map;
                                                str14 = str14;
                                                str15 = str4;
                                                str10 = str10;
                                            }
                                        }
                                    } else {
                                        str10 = str10;
                                        map = map5;
                                        Object obj3 = "region";
                                        try {
                                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                            C8966ff c8966ffM47766d2 = m47766d(xmlPullParserNewPullParser, r111);
                                            int i29 = 0;
                                            String str18 = str;
                                            long jM47769g = -9223372036854775807L;
                                            long jM47769g2 = -9223372036854775807L;
                                            long jM47769g3 = -9223372036854775807L;
                                            String[] strArr = null;
                                            String strSubstring = null;
                                            while (i29 < attributeCount) {
                                                String attributeName = xmlPullParserNewPullParser.getAttributeName(i29);
                                                String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i29);
                                                switch (attributeName.hashCode()) {
                                                    case -934795532:
                                                        c8780af2 = c8780af4;
                                                        obj = obj3;
                                                        if (attributeName.equals(obj) && map4.containsKey(attributeValue6)) {
                                                            str18 = attributeValue6;
                                                        }
                                                        try {
                                                            i29++;
                                                            obj3 = obj;
                                                            c8780af4 = c8780af2;
                                                        } catch (C9635xd e11) {
                                                            e = e11;
                                                            arrayDeque = arrayDeque2;
                                                            t82.m56036d("TtmlParser", "Suppressing parser error", e);
                                                            c8780af4 = c8780af2;
                                                            i16 = 1;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            arrayDeque2 = arrayDeque;
                                                            map5 = map;
                                                            str8 = str;
                                                            c8780af3 = c8780af3;
                                                            str9 = str2;
                                                            str10 = str10;
                                                            obj2 = null;
                                                            r110 = r110;
                                                        }
                                                        break;
                                                    case 99841:
                                                        c8780af2 = c8780af4;
                                                        if (attributeName.equals("dur")) {
                                                            jM47769g3 = m47769g(attributeValue6, c8780af2);
                                                        }
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                    case 100571:
                                                        c8780af2 = c8780af4;
                                                        if (attributeName.equals("end")) {
                                                            jM47769g = m47769g(attributeValue6, c8780af2);
                                                        }
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                    case 93616297:
                                                        if (attributeName.equals("begin")) {
                                                            c8780af2 = c8780af4;
                                                            jM47769g2 = m47769g(attributeValue6, c8780af2);
                                                        } else {
                                                            c8780af2 = c8780af4;
                                                        }
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                    case 109780401:
                                                        if (attributeName.equals(StyleAttr.NAME_STYLE)) {
                                                            String[] strArrM47765c2 = m47765c(attributeValue6);
                                                            if (strArrM47765c2.length > 0) {
                                                                strArr = strArrM47765c2;
                                                            }
                                                        }
                                                        c8780af2 = c8780af4;
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                    case 1292595405:
                                                        if (attributeName.equals("backgroundImage")) {
                                                            try {
                                                                if (attributeValue6.startsWith("#")) {
                                                                    strSubstring = attributeValue6.substring(1);
                                                                }
                                                            } catch (C9635xd e12) {
                                                                e = e12;
                                                                c8780af2 = c8780af4;
                                                                arrayDeque = arrayDeque2;
                                                                t82.m56036d("TtmlParser", "Suppressing parser error", e);
                                                                c8780af4 = c8780af2;
                                                                i16 = 1;
                                                                xmlPullParserNewPullParser.next();
                                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                                arrayDeque2 = arrayDeque;
                                                                map5 = map;
                                                                str8 = str;
                                                                c8780af3 = c8780af3;
                                                                str9 = str2;
                                                                str10 = str10;
                                                                obj2 = null;
                                                                r110 = r110;
                                                            }
                                                        }
                                                        c8780af2 = c8780af4;
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                    default:
                                                        c8780af2 = c8780af4;
                                                        obj = obj3;
                                                        i29++;
                                                        obj3 = obj;
                                                        c8780af4 = c8780af2;
                                                        break;
                                                }
                                            }
                                            c8780af2 = c8780af4;
                                            if (c9710ze3 != null) {
                                                c9710ze = c9710ze3;
                                                long j11 = c9710ze.f61027d;
                                                if (j11 == -9223372036854775807L) {
                                                    c9710ze2 = c9710ze;
                                                } else {
                                                    jM47769g2 = jM47769g2 != -9223372036854775807L ? jM47769g2 + j11 : j11;
                                                    if (jM47769g != -9223372036854775807L) {
                                                        jM47769g += j11;
                                                        c9710ze2 = c9710ze;
                                                    } else {
                                                        c9710ze2 = c9710ze;
                                                        jM47769g = -9223372036854775807L;
                                                    }
                                                }
                                            } else {
                                                c9710ze = c9710ze3;
                                                c9710ze2 = null;
                                            }
                                            if (jM47769g != -9223372036854775807L) {
                                                j10 = jM47769g;
                                            } else {
                                                if (jM47769g3 != -9223372036854775807L) {
                                                    jM47769g = jM47769g2 + jM47769g3;
                                                } else {
                                                    if (c9710ze2 != null) {
                                                        jM47769g = c9710ze2.f61028e;
                                                        if (jM47769g != -9223372036854775807L) {
                                                        }
                                                    }
                                                    j10 = -9223372036854775807L;
                                                }
                                                j10 = jM47769g;
                                            }
                                            C9710ze c9710zeM58666b = C9710ze.m58666b(xmlPullParserNewPullParser.getName(), jM47769g2, j10, c8966ffM47766d2, strArr, str18, strSubstring, c9710ze2);
                                            arrayDeque = arrayDeque2;
                                            try {
                                                arrayDeque.push(c9710zeM58666b);
                                                if (c9710ze != null) {
                                                    c9710ze.m58669d(c9710zeM58666b);
                                                }
                                            } catch (C9635xd e13) {
                                                e = e13;
                                                t82.m56036d("TtmlParser", "Suppressing parser error", e);
                                                c8780af4 = c8780af2;
                                                i16 = 1;
                                            }
                                        } catch (C9635xd e14) {
                                            e = e14;
                                        }
                                    }
                                    c8780af4 = c8780af2;
                                    r17 = r110;
                                    i17 = i17;
                                } else {
                                    String name2 = xmlPullParserNewPullParser.getName();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 26);
                                    sb2.append(str10);
                                    sb2.append(name2);
                                    t82.m56034b("TtmlParser", sb2.toString());
                                    str10 = str10;
                                    map = map5;
                                    arrayDeque = arrayDeque2;
                                }
                                i16 = 1;
                            } else {
                                str2 = str9;
                                str10 = str10;
                                arrayDeque = arrayDeque2;
                                c8780af3 = c8780af3;
                                c9004gf = c9004gf;
                                i16 = i16;
                                map = map5;
                                if (eventType != 4) {
                                    r17 = r110;
                                    if (eventType == 3) {
                                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                            C9710ze c9710ze4 = (C9710ze) arrayDeque.peek();
                                            if (c9710ze4 == null) {
                                                throw null;
                                            }
                                            c9004gf = new C9004gf(c9710ze4, map3, map4, map);
                                        } else {
                                            c9004gf = c9004gf;
                                        }
                                        arrayDeque.pop();
                                        r110 = r110;
                                    }
                                    i16 = i16;
                                } else {
                                    if (c9710ze3 == null) {
                                        throw null;
                                    }
                                    c9710ze3.m58669d(C9710ze.m58665a(xmlPullParserNewPullParser.getText()));
                                    r17 = r110;
                                }
                            }
                            c9004gf = c9004gf;
                            r110 = r17;
                            i16 = i16;
                        } else {
                            str = str8;
                            str2 = str9;
                            str10 = str10;
                            map = map5;
                            arrayDeque = arrayDeque2;
                            c8780af3 = c8780af3;
                            c9004gf = c9004gf;
                            i16 = i16;
                            if (eventType == 2) {
                                i16++;
                            } else {
                                r17 = r110;
                                if (eventType == 3) {
                                    i16--;
                                }
                                c9004gf = c9004gf;
                                r110 = r17;
                                i16 = i16;
                            }
                            c9004gf = c9004gf;
                        }
                        xmlPullParserNewPullParser.next();
                        eventType = xmlPullParserNewPullParser.getEventType();
                        arrayDeque2 = arrayDeque;
                        map5 = map;
                        str8 = str;
                        c8780af3 = c8780af3;
                        str9 = str2;
                        str10 = str10;
                        obj2 = null;
                        r110 = r110;
                    }
                    C9004gf c9004gf2 = c9004gf;
                    if (c9004gf2 != null) {
                        return c9004gf2;
                    }
                    throw null;
                } catch (XmlPullParserException e15) {
                    e = e15;
                    r19 = 0;
                }
            } catch (IOException e16) {
                C3119f0.m13693a("Unexpected error when reading input.", e16);
                return null;
            }
        } catch (XmlPullParserException e17) {
            e = e17;
            r19 = 0;
        }
    }
}
