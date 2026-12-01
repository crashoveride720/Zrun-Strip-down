package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8774a9 {

    /* JADX INFO: renamed from: a */
    public static final String[] f42634a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    public static final String[] f42635b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    public static final String[] f42636c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static C9704z8 m46106a(String str) throws IOException {
        long j10;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!vi3.m56986b(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw C8896dj.m48237b("Couldn't find xmp metadata", null);
            }
            m94 m94VarM52735r = m94.m52735r();
            long j11 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (vi3.m56986b(xmlPullParserNewPullParser, "rdf:Description")) {
                    String[] strArr = f42634a;
                    int i10 = 0;
                    for (int i11 = 0; i11 < 4; i11++) {
                        String strM56987c = vi3.m56987c(xmlPullParserNewPullParser, strArr[i11]);
                        if (strM56987c != null) {
                            if (Integer.parseInt(strM56987c) != 1) {
                                return null;
                            }
                            String[] strArr2 = f42635b;
                            int i12 = 0;
                            while (true) {
                                if (i12 < 4) {
                                    String strM56987c2 = vi3.m56987c(xmlPullParserNewPullParser, strArr2[i12]);
                                    if (strM56987c2 != null) {
                                        j10 = Long.parseLong(strM56987c2);
                                        if (j10 != -1) {
                                            break;
                                        }
                                        break;
                                    }
                                    i12++;
                                }
                                j10 = -9223372036854775807L;
                                break;
                            }
                            String[] strArr3 = f42636c;
                            while (true) {
                                if (i10 >= 2) {
                                    m94VarM52735r = m94.m52735r();
                                    break;
                                }
                                String strM56987c3 = vi3.m56987c(xmlPullParserNewPullParser, strArr3[i10]);
                                if (strM56987c3 != null) {
                                    m94VarM52735r = m94.m52737t(new C9667y8("image/jpeg", "Primary", 0L, 0L), new C9667y8("video/mp4", "MotionPhoto", Long.parseLong(strM56987c3), 0L));
                                    break;
                                }
                                i10++;
                            }
                            j11 = j10;
                        }
                    }
                    return null;
                }
                if (vi3.m56986b(xmlPullParserNewPullParser, "Container:Directory")) {
                    m94VarM52735r = m46108c(xmlPullParserNewPullParser, "Container", "Item");
                } else if (vi3.m56986b(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    m94VarM52735r = m46108c(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!vi3.m56985a(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (m94VarM52735r.isEmpty()) {
                return null;
            }
            return new C9704z8(j11, m94VarM52735r);
        } catch (C8896dj | NumberFormatException | XmlPullParserException unused) {
            t82.m56035c("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46107b(String str) {
        if (str == null) {
            return false;
        }
        String[] strArr = f42634a;
        for (int i10 = 0; i10 < 4; i10++) {
            if (str.contains(String.valueOf(strArr[i10]).concat("=\"1\""))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static m94 m46108c(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (vi3.m56986b(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strM56987c = vi3.m56987c(xmlPullParser, strConcat2);
                String strM56987c2 = vi3.m56987c(xmlPullParser, strConcat3);
                String strM56987c3 = vi3.m56987c(xmlPullParser, strConcat4);
                String strM56987c4 = vi3.m56987c(xmlPullParser, strConcat5);
                if (strM56987c == null || strM56987c2 == null) {
                    return m94.m52735r();
                }
                i94Var.m50653g(new C9667y8(strM56987c, strM56987c2, strM56987c3 != null ? Long.parseLong(strM56987c3) : 0L, strM56987c4 != null ? Long.parseLong(strM56987c4) : 0L));
            }
        } while (!vi3.m56985a(xmlPullParser, str.concat(":Directory")));
        return i94Var.m50656j();
    }
}
