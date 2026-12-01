package p456ld;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: ld.n0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15705n0 {
    /* JADX INFO: renamed from: a */
    public static String m80689a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80690b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m80691c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m80690b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m80692d(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m80693e(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m80692d(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
