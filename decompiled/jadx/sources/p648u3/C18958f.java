package p648u3;

import java.io.IOException;
import java.io.StringReader;
import kg.AbstractC15407z;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p567q2.C17555d0;
import p631t2.C18642w;
import p631t2.C18645x0;

/* JADX INFO: renamed from: u3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18958f {

    /* JADX INFO: renamed from: a */
    public static final String[] f96361a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    public static final String[] f96362b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    public static final String[] f96363c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static C18955c m92139a(String str) throws IOException {
        try {
            return m92140b(str);
        } catch (NumberFormatException | XmlPullParserException | C17555d0 unused) {
            C18642w.m90344i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C18955c m92140b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!C18645x0.m90470e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C17555d0.m85644a("Couldn't find xmp metadata", null);
        }
        AbstractC15407z<C18955c.a> abstractC15407zM79719C = AbstractC15407z.m79719C();
        long jM92143e = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (C18645x0.m90470e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m92142d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM92143e = m92143e(xmlPullParserNewPullParser);
                abstractC15407zM79719C = m92141c(xmlPullParserNewPullParser);
            } else if (C18645x0.m90470e(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC15407zM79719C = m92144f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (C18645x0.m90470e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC15407zM79719C = m92144f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!C18645x0.m90468c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC15407zM79719C.isEmpty()) {
            return null;
        }
        return new C18955c(jM92143e, abstractC15407zM79719C);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC15407z<C18955c.a> m92141c(XmlPullParser xmlPullParser) {
        for (String str : f96363c) {
            String strM90466a = C18645x0.m90466a(xmlPullParser, str);
            if (strM90466a != null) {
                return AbstractC15407z.m79721E(new C18955c.a("image/jpeg", "Primary", 0L, 0L), new C18955c.a("video/mp4", "MotionPhoto", Long.parseLong(strM90466a), 0L));
            }
        }
        return AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m92142d(XmlPullParser xmlPullParser) {
        for (String str : f96361a) {
            String strM90466a = C18645x0.m90466a(xmlPullParser, str);
            if (strM90466a != null) {
                return Integer.parseInt(strM90466a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static long m92143e(XmlPullParser xmlPullParser) {
        for (String str : f96362b) {
            String strM90466a = C18645x0.m90466a(xmlPullParser, str);
            if (strM90466a != null) {
                long j10 = Long.parseLong(strM90466a);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC15407z<C18955c.a> m92144f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (C18645x0.m90470e(xmlPullParser, str3)) {
                String strM90466a = C18645x0.m90466a(xmlPullParser, str2 + ":Mime");
                String strM90466a2 = C18645x0.m90466a(xmlPullParser, str2 + ":Semantic");
                String strM90466a3 = C18645x0.m90466a(xmlPullParser, str2 + ":Length");
                String strM90466a4 = C18645x0.m90466a(xmlPullParser, str2 + ":Padding");
                if (strM90466a == null || strM90466a2 == null) {
                    return AbstractC15407z.m79719C();
                }
                aVarM79731s.mo79454a(new C18955c.a(strM90466a, strM90466a2, strM90466a3 != null ? Long.parseLong(strM90466a3) : 0L, strM90466a4 != null ? Long.parseLong(strM90466a4) : 0L));
            }
        } while (!C18645x0.m90468c(xmlPullParser, str4));
        return aVarM79731s.m79747m();
    }
}
