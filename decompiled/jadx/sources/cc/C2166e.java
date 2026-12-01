package cc;

import java.io.IOException;
import java.io.StringReader;
import kg.AbstractC15407z;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p456ld.C15705n0;
import p456ld.C15710s;
import p640tb.C18798j2;

/* JADX INFO: renamed from: cc.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C2166e {

    /* JADX INFO: renamed from: a */
    public static final String[] f9839a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    public static final String[] f9840b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    public static final String[] f9841c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static C2163b m9220a(String str) throws IOException {
        try {
            return m9221b(str);
        } catch (NumberFormatException | XmlPullParserException | C18798j2 unused) {
            C15710s.m80717i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C2163b m9221b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!C15705n0.m80693e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C18798j2.m91184a("Couldn't find xmp metadata", null);
        }
        AbstractC15407z<C2163b.a> abstractC15407zM79719C = AbstractC15407z.m79719C();
        long jM9224e = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (C15705n0.m80693e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m9223d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM9224e = m9224e(xmlPullParserNewPullParser);
                abstractC15407zM79719C = m9222c(xmlPullParserNewPullParser);
            } else if (C15705n0.m80693e(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC15407zM79719C = m9225f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (C15705n0.m80693e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC15407zM79719C = m9225f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!C15705n0.m80691c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC15407zM79719C.isEmpty()) {
            return null;
        }
        return new C2163b(jM9224e, abstractC15407zM79719C);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC15407z<C2163b.a> m9222c(XmlPullParser xmlPullParser) {
        for (String str : f9841c) {
            String strM80689a = C15705n0.m80689a(xmlPullParser, str);
            if (strM80689a != null) {
                return AbstractC15407z.m79721E(new C2163b.a("image/jpeg", "Primary", 0L, 0L), new C2163b.a("video/mp4", "MotionPhoto", Long.parseLong(strM80689a), 0L));
            }
        }
        return AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m9223d(XmlPullParser xmlPullParser) {
        for (String str : f9839a) {
            String strM80689a = C15705n0.m80689a(xmlPullParser, str);
            if (strM80689a != null) {
                return Integer.parseInt(strM80689a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static long m9224e(XmlPullParser xmlPullParser) {
        for (String str : f9840b) {
            String strM80689a = C15705n0.m80689a(xmlPullParser, str);
            if (strM80689a != null) {
                long j10 = Long.parseLong(strM80689a);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC15407z<C2163b.a> m9225f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        String strConcat = String.valueOf(str).concat(":Item");
        String strConcat2 = String.valueOf(str).concat(":Directory");
        do {
            xmlPullParser.next();
            if (C15705n0.m80693e(xmlPullParser, strConcat)) {
                String strConcat3 = String.valueOf(str2).concat(":Mime");
                String strConcat4 = String.valueOf(str2).concat(":Semantic");
                String strConcat5 = String.valueOf(str2).concat(":Length");
                String strConcat6 = String.valueOf(str2).concat(":Padding");
                String strM80689a = C15705n0.m80689a(xmlPullParser, strConcat3);
                String strM80689a2 = C15705n0.m80689a(xmlPullParser, strConcat4);
                String strM80689a3 = C15705n0.m80689a(xmlPullParser, strConcat5);
                String strM80689a4 = C15705n0.m80689a(xmlPullParser, strConcat6);
                if (strM80689a == null || strM80689a2 == null) {
                    return AbstractC15407z.m79719C();
                }
                aVarM79731s.mo79454a(new C2163b.a(strM80689a, strM80689a2, strM80689a3 != null ? Long.parseLong(strM80689a3) : 0L, strM80689a4 != null ? Long.parseLong(strM80689a4) : 0L));
            }
        } while (!C15705n0.m80691c(xmlPullParser, strConcat2));
        return aVarM79731s.m79747m();
    }
}
