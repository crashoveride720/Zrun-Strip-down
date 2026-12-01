package p631t2;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: t2.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18645x0 {
    /* JADX INFO: renamed from: a */
    public static String m90466a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m90467b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m90468c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m90467b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m90469d(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m90470e(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m90469d(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
