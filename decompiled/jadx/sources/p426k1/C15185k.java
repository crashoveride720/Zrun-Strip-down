package p426k1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: k1.k */
/* JADX INFO: loaded from: classes.dex */
public class C15185k {
    /* JADX INFO: renamed from: a */
    public static boolean m78423a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, boolean z10) {
        return !m78430h(xmlPullParser, str) ? z10 : typedArray.getBoolean(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m78424b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !m78430h(xmlPullParser, str) ? i11 : typedArray.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m78425c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10) {
        if (!m78430h(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i10, typedValue);
        int i11 = typedValue.type;
        if (i11 != 2) {
            return (i11 < 28 || i11 > 31) ? C15177c.m78351d(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme) : m78426d(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i10 + ": " + typedValue);
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m78426d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* JADX INFO: renamed from: e */
    public static C15178d m78427e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10, int i11) {
        if (m78430h(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i10, typedValue);
            int i12 = typedValue.type;
            if (i12 >= 28 && i12 <= 31) {
                return C15178d.m78357b(typedValue.data);
            }
            C15178d c15178dM78360g = C15178d.m78360g(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme);
            if (c15178dM78360g != null) {
                return c15178dM78360g;
            }
        }
        return C15178d.m78357b(i11);
    }

    /* JADX INFO: renamed from: f */
    public static float m78428f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, float f10) {
        return !m78430h(xmlPullParser, str) ? f10 : typedArray.getFloat(i10, f10);
    }

    /* JADX INFO: renamed from: g */
    public static int m78429g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !m78430h(xmlPullParser, str) ? i11 : typedArray.getInt(i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m78430h(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: i */
    public static TypedArray m78431i(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
