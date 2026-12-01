package p426k1;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.core.R$styleable;
import com.baidu.platform.comapi.UIMsg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p592r1.C17969e;

/* JADX INFO: renamed from: k1.e */
/* JADX INFO: loaded from: classes.dex */
public class C15179e {

    /* JADX INFO: renamed from: k1.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m78376a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: renamed from: k1.e$b */
    public interface b {
    }

    /* JADX INFO: renamed from: k1.e$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final d[] f81967a;

        public c(d[] dVarArr) {
            this.f81967a = dVarArr;
        }

        /* JADX INFO: renamed from: a */
        public d[] m78377a() {
            return this.f81967a;
        }
    }

    /* JADX INFO: renamed from: k1.e$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f81968a;

        /* JADX INFO: renamed from: b */
        public final int f81969b;

        /* JADX INFO: renamed from: c */
        public final boolean f81970c;

        /* JADX INFO: renamed from: d */
        public final String f81971d;

        /* JADX INFO: renamed from: e */
        public final int f81972e;

        /* JADX INFO: renamed from: f */
        public final int f81973f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f81968a = str;
            this.f81969b = i10;
            this.f81970c = z10;
            this.f81971d = str2;
            this.f81972e = i11;
            this.f81973f = i12;
        }

        /* JADX INFO: renamed from: a */
        public String m78378a() {
            return this.f81968a;
        }

        /* JADX INFO: renamed from: b */
        public int m78379b() {
            return this.f81973f;
        }

        /* JADX INFO: renamed from: c */
        public int m78380c() {
            return this.f81972e;
        }

        /* JADX INFO: renamed from: d */
        public String m78381d() {
            return this.f81971d;
        }

        /* JADX INFO: renamed from: e */
        public int m78382e() {
            return this.f81969b;
        }

        /* JADX INFO: renamed from: f */
        public boolean m78383f() {
            return this.f81970c;
        }
    }

    /* JADX INFO: renamed from: k1.e$e */
    public static final class e implements b {

        /* JADX INFO: renamed from: a */
        public final C17969e f81974a;

        /* JADX INFO: renamed from: b */
        public final C17969e f81975b;

        /* JADX INFO: renamed from: c */
        public final int f81976c;

        /* JADX INFO: renamed from: d */
        public final int f81977d;

        /* JADX INFO: renamed from: e */
        public final String f81978e;

        public e(C17969e c17969e, C17969e c17969e2, int i10, int i11, String str) {
            this.f81974a = c17969e;
            this.f81975b = c17969e2;
            this.f81977d = i10;
            this.f81976c = i11;
            this.f81978e = str;
        }

        /* JADX INFO: renamed from: a */
        public C17969e m78384a() {
            return this.f81975b;
        }

        /* JADX INFO: renamed from: b */
        public int m78385b() {
            return this.f81977d;
        }

        /* JADX INFO: renamed from: c */
        public C17969e m78386c() {
            return this.f81974a;
        }

        /* JADX INFO: renamed from: d */
        public String m78387d() {
            return this.f81978e;
        }

        /* JADX INFO: renamed from: e */
        public int m78388e() {
            return this.f81976c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m78368a(TypedArray typedArray, int i10) {
        return a.m78376a(typedArray, i10);
    }

    /* JADX INFO: renamed from: b */
    public static b m78369b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m78371d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: c */
    public static List<List<byte[]>> m78370c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m78368a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(m78375h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m78375h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public static b m78371d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m78372e(xmlPullParser, resources);
        }
        m78374g(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static b m78372e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.FontFamily);
        String string = typedArrayObtainAttributes.getString(R$styleable.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(R$styleable.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(R$styleable.FontFamily_fontProviderQuery);
        String string4 = typedArrayObtainAttributes.getString(R$styleable.FontFamily_fontProviderFallbackQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(R$styleable.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(R$styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(R$styleable.FontFamily_fontProviderFetchTimeout, 500);
        String string5 = typedArrayObtainAttributes.getString(R$styleable.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m78374g(xmlPullParser);
            }
            List<List<byte[]>> listM78370c = m78370c(resources, resourceId);
            return new e(new C17969e(string, string2, string3, listM78370c), string4 != null ? new C17969e(string, string2, string4, listM78370c) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m78373f(xmlPullParser, resources));
                } else {
                    m78374g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    /* JADX INFO: renamed from: f */
    public static d m78373f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.FontFamilyFont);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(R$styleable.FontFamilyFont_fontWeight) ? R$styleable.FontFamilyFont_fontWeight : R$styleable.FontFamilyFont_android_fontWeight, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(R$styleable.FontFamilyFont_fontStyle) ? R$styleable.FontFamilyFont_fontStyle : R$styleable.FontFamilyFont_android_fontStyle, 0);
        int i11 = typedArrayObtainAttributes.hasValue(R$styleable.FontFamilyFont_ttcIndex) ? R$styleable.FontFamilyFont_ttcIndex : R$styleable.FontFamilyFont_android_ttcIndex;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(R$styleable.FontFamilyFont_fontVariationSettings) ? R$styleable.FontFamilyFont_fontVariationSettings : R$styleable.FontFamilyFont_android_fontVariationSettings);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(R$styleable.FontFamilyFont_font) ? R$styleable.FontFamilyFont_font : R$styleable.FontFamilyFont_android_font;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m78374g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    /* JADX INFO: renamed from: g */
    public static void m78374g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static List<byte[]> m78375h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
