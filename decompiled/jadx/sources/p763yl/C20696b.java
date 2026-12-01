package p763yl;

import android.content.Context;
import android.net.Uri;
import android.util.Xml;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p467lq.C15836a;
import p687vo.C19602a0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: yl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C20696b {

    /* JADX INFO: renamed from: a */
    public static final C20696b f101609a = new C20696b();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final InputStream m97303a(Context context, Uri uri) throws a, FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new a("无法读取文件", null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final C20695a m97304b(Context context, Uri uri, String str) throws IllegalAccessException, a, IOException, InvocationTargetException {
        context.getClass();
        uri.getClass();
        str.getClass();
        if (C19606c0.m93813F(str, ".kmz", true)) {
            return m97308f(context, uri, str);
        }
        byte[] bArrM97309g = m97309g(context, uri, 4096);
        String str2 = new String(bArrM97309g, C19605c.f98122b);
        boolean z10 = false;
        C15836a.f84054a.m80962q("TrackFileParser").mo80953a("解析文件 " + str + "，头部特征：" + C19618i0.m93942u1(str2, 80), new Object[0]);
        int i10 = 2;
        if (bArrM97309g.length >= 2 && bArrM97309g[0] == 80 && bArrM97309g[1] == 75) {
            z10 = true;
        }
        Throwable th2 = null;
        Object[] objArr = 0;
        if (C19614g0.m93891Y(str2, "<gpx", true)) {
            InputStream inputStreamM97303a = m97303a(context, uri);
            try {
                C20695a c20695aM97305c = f101609a.m97305c(inputStreamM97303a, str);
                C15099c.m78093a(inputStreamM97303a, null);
                return c20695aM97305c;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C15099c.m78093a(inputStreamM97303a, th3);
                    throw th4;
                }
            }
        }
        if (C19614g0.m93891Y(str2, "<kml", true)) {
            InputStream inputStreamM97303a2 = m97303a(context, uri);
            try {
                C20695a c20695aM97306d = f101609a.m97306d(inputStreamM97303a2, str, "kml");
                C15099c.m78093a(inputStreamM97303a2, null);
                return c20695aM97306d;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    C15099c.m78093a(inputStreamM97303a2, th5);
                    throw th6;
                }
            }
        }
        if (z10) {
            return m97308f(context, uri, str);
        }
        if (C19606c0.m93813F(str, ".gpx", true)) {
            InputStream inputStreamM97303a3 = m97303a(context, uri);
            try {
                C20695a c20695aM97305c2 = f101609a.m97305c(inputStreamM97303a3, str);
                C15099c.m78093a(inputStreamM97303a3, null);
                return c20695aM97305c2;
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    C15099c.m78093a(inputStreamM97303a3, th7);
                    throw th8;
                }
            }
        }
        if (!C19606c0.m93813F(str, ".kml", true)) {
            throw new a("不支持的轨迹格式：" + str + "（仅支持 GPX/KML/KMZ）", th2, i10, objArr == true ? 1 : 0);
        }
        InputStream inputStreamM97303a4 = m97303a(context, uri);
        try {
            C20695a c20695aM97306d2 = f101609a.m97306d(inputStreamM97303a4, str, "kml");
            C15099c.m78093a(inputStreamM97303a4, null);
            return c20695aM97306d2;
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                C15099c.m78093a(inputStreamM97303a4, th9);
                throw th10;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        r6 = r0.getAttributeValue(null, "lat");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        r6 = p687vo.C19602a0.m93798s(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        r9 = r0.getAttributeValue(null, com.baidu.navisdk.jni.nativeif.JNISearchConst.JNI_LON);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r9 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r9 = p687vo.C19602a0.m93798s(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        if (r6 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r9 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        r11 = new p763yl.C20698d(r6.doubleValue(), r9.doubleValue(), null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        if (kotlin.jvm.internal.C15526s.m79938b(r3, "rtept") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a3, code lost:
    
        r1.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        r2.add(r11);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C20695a m97305c(InputStream inputStream, String str) throws XmlPullParserException, a, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(new BufferedReader(new InputStreamReader(inputStream, C19605c.f98122b)));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int eventType = xmlPullParserNewPullParser.getEventType();
        String strM97310h = "";
        while (true) {
            int i10 = 2;
            Throwable th2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (eventType == 1) {
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    throw new a("GPX 中未找到轨迹点（rtept/trkpt）", objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
                }
                if (strM97310h.length() == 0) {
                    strM97310h = f101609a.m97310h(str);
                }
                return new C20695a(strM97310h, arrayList, "gpx");
            }
            if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                name.getClass();
                String lowerCase = name.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String strM93890X0 = C19614g0.m93890X0(lowerCase, ':', null, 2, null);
                int iHashCode = strM93890X0.hashCode();
                if (iHashCode != 3373707) {
                    if (iHashCode != 108837799) {
                    }
                } else if (strM93890X0.equals("name") && strM97310h.length() == 0) {
                    xmlPullParserNewPullParser.next();
                    if (xmlPullParserNewPullParser.getEventType() == 4) {
                        String text = xmlPullParserNewPullParser.getText();
                        String string = text != null ? C19614g0.m93920m1(text).toString() : null;
                        strM97310h = string == null ? "" : string;
                    }
                }
            }
            if (arrayList.size() + arrayList2.size() > 100000) {
                throw new a("轨迹点数超限（>100000）", th2, i10, objArr3 == true ? 1 : 0);
            }
            eventType = xmlPullParserNewPullParser.next();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX INFO: renamed from: d */
    public final C20695a m97306d(InputStream inputStream, String str, String str2) throws XmlPullParserException, a, IOException {
        String strM93890X0;
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(new BufferedReader(new InputStreamReader(inputStream, C19605c.f98122b)));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int eventType = xmlPullParserNewPullParser.getEventType();
        String strM97310h = "";
        boolean z10 = false;
        while (true) {
            int i10 = 2;
            Throwable th2 = null;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            if (eventType == 1) {
                if (arrayList.isEmpty()) {
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    throw new a("KML 中未找到 LineString 轨迹点", z12 ? 1 : 0, i10, z11 ? 1 : 0);
                }
                if (strM97310h.length() == 0) {
                    strM97310h = f101609a.m97310h(str);
                }
                return new C20695a(strM97310h, arrayList, str2);
            }
            String name = xmlPullParserNewPullParser.getName();
            if (name != null) {
                String lowerCase = name.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase != null) {
                    strM93890X0 = C19614g0.m93890X0(lowerCase, ':', null, 2, null);
                } else {
                    strM93890X0 = null;
                }
            } else {
                strM93890X0 = null;
            }
            boolean z14 = z10;
            if (eventType != 2) {
                z14 = z10;
                if (eventType == 3) {
                    z14 = z10;
                    if (C15526s.m79938b(strM93890X0, "linestring")) {
                        z14 = false;
                    }
                }
            } else if (strM93890X0 != null) {
                int iHashCode = strM93890X0.hashCode();
                if (iHashCode == 3373707) {
                    z14 = z10;
                    if (strM93890X0.equals("name")) {
                        z14 = z10;
                        if (strM97310h.length() == 0) {
                            xmlPullParserNewPullParser.next();
                            z14 = z10;
                            if (xmlPullParserNewPullParser.getEventType() == 4) {
                                String text = xmlPullParserNewPullParser.getText();
                                String string = text != null ? C19614g0.m93920m1(text).toString() : null;
                                if (string == null) {
                                    strM97310h = "";
                                    z14 = z10;
                                } else {
                                    strM97310h = string;
                                    z14 = z10;
                                }
                            }
                        }
                    }
                } else if (iHashCode != 729368837) {
                    z14 = z10;
                    if (iHashCode == 1871919611) {
                        z14 = z10;
                        if (strM93890X0.equals("coordinates")) {
                            xmlPullParserNewPullParser.next();
                            z14 = z10;
                            if (xmlPullParserNewPullParser.getEventType() == 4) {
                                String text2 = xmlPullParserNewPullParser.getText();
                                if (text2 == null) {
                                    text2 = "";
                                }
                                List<C20698d> listM97307e = m97307e(text2);
                                arrayList2.addAll(listM97307e);
                                z14 = z10;
                                if (z10) {
                                    arrayList.addAll(listM97307e);
                                    z14 = z10;
                                }
                            }
                        }
                    }
                } else {
                    z14 = z10;
                    if (strM93890X0.equals("linestring")) {
                        z14 = true;
                    }
                }
            }
            if (arrayList2.size() > 100000) {
                throw new a("轨迹点数超限（>100000）", th2, i10, z13 ? 1 : 0);
            }
            eventType = xmlPullParserNewPullParser.next();
            z10 = z14;
        }
    }

    /* JADX INFO: renamed from: e */
    public final List<C20698d> m97307e(String str) {
        List<String> listM93977i = new C19626o("\\s+").m93977i(C19614g0.m93920m1(str).toString(), 0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM93977i.iterator();
        while (it.hasNext()) {
            List listM93878O0 = C19614g0.m93878O0((String) it.next(), new char[]{','}, false, 0, 6, null);
            C20698d c20698d = null;
            if (listM93878O0.size() >= 2) {
                Double dM93798s = C19602a0.m93798s((String) listM93878O0.get(0));
                Double dM93798s2 = C19602a0.m93798s((String) listM93878O0.get(1));
                String str2 = (String) C20771a0.m97535a0(listM93878O0, 2);
                Double dM93798s3 = str2 != null ? C19602a0.m93798s(str2) : null;
                if (dM93798s2 != null && dM93798s != null) {
                    c20698d = new C20698d(dM93798s2.doubleValue(), dM93798s.doubleValue(), dM93798s3);
                }
            }
            if (c20698d != null) {
                arrayList.add(c20698d);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final C20695a m97308f(Context context, Uri uri, String str) throws IllegalAccessException, a, IOException, InvocationTargetException {
        InputStream inputStreamM97303a = m97303a(context, uri);
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStreamM97303a);
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (true) {
                Throwable th2 = null;
                Object[] objArr = 0;
                if (nextEntry == null) {
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(inputStreamM97303a, null);
                    throw new a("KMZ 包内未找到 .kml 轨迹文件", th2, 2, objArr == true ? 1 : 0);
                }
                if (!nextEntry.isDirectory()) {
                    String name = nextEntry.getName();
                    name.getClass();
                    if (C19606c0.m93813F(name, ".kml", true)) {
                        C15836a.f84054a.m80962q("TrackFileParser").mo80953a("KMZ 内找到 " + nextEntry.getName() + "，按 KML 解析", new Object[0]);
                        C20695a c20695aM97306d = f101609a.m97306d(zipInputStream, str, "kmz");
                        C15099c.m78093a(inputStreamM97303a, null);
                        return c20695aM97306d;
                    }
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C15099c.m78093a(inputStreamM97303a, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m97309g(Context context, Uri uri, int i10) throws IllegalAccessException, a, IOException, InvocationTargetException {
        InputStream inputStreamM97303a = m97303a(context, uri);
        try {
            byte[] bArrCopyOf = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStreamM97303a.read(bArrCopyOf, i11, i10 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            }
            if (i11 != i10) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11);
            }
            C15099c.m78093a(inputStreamM97303a, null);
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(inputStreamM97303a, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m97310h(String str) {
        return C19614g0.m93910h1(str, '.', str);
    }

    /* JADX INFO: renamed from: yl.b$a */
    public static final class a extends Exception {
        public /* synthetic */ a(String str, Throwable th2, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? null : th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Throwable th2) {
            super(str, th2);
            str.getClass();
        }
    }
}
