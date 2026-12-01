package p426k1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R$attr;
import androidx.core.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p503o1.C16638a;

/* JADX INFO: renamed from: k1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15177c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f81963a = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m78348a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m78349b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m78349b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m78352e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: c */
    public static TypedValue m78350c() {
        ThreadLocal<TypedValue> threadLocal = f81963a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m78351d(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m78348a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m78352e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i10 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM78393a = new int[20];
        int i11 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i10 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM78355h = m78355h(resources, theme, attributeSet, R$styleable.ColorStateListItem);
                int resourceId = typedArrayM78355h.getResourceId(R$styleable.ColorStateListItem_android_color, -1);
                if (resourceId == -1 || m78353f(resources, resourceId)) {
                    color = typedArrayM78355h.getColor(R$styleable.ColorStateListItem_android_color, -65281);
                } else {
                    try {
                        color = m78348a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM78355h.getColor(R$styleable.ColorStateListItem_android_color, -65281);
                    }
                }
                float f10 = 1.0f;
                if (typedArrayM78355h.hasValue(R$styleable.ColorStateListItem_android_alpha)) {
                    f10 = typedArrayM78355h.getFloat(R$styleable.ColorStateListItem_android_alpha, 1.0f);
                } else if (typedArrayM78355h.hasValue(R$styleable.ColorStateListItem_alpha)) {
                    f10 = typedArrayM78355h.getFloat(R$styleable.ColorStateListItem_alpha, 1.0f);
                }
                float f11 = (Build.VERSION.SDK_INT < 31 || !typedArrayM78355h.hasValue(R$styleable.ColorStateListItem_android_lStar)) ? typedArrayM78355h.getFloat(R$styleable.ColorStateListItem_lStar, -1.0f) : typedArrayM78355h.getFloat(R$styleable.ColorStateListItem_android_lStar, -1.0f);
                typedArrayM78355h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i12 = 0;
                for (int i13 = 0; i13 < attributeCount; i13++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i13);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R$attr.alpha && attributeNameResource != R$attr.lStar) {
                        int i14 = i12 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i13, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i12] = attributeNameResource;
                        i12 = i14;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i12);
                iArrM78393a = C15181g.m78393a(iArrM78393a, i11, m78354g(color, f10, f11));
                iArr = (int[][]) C15181g.m78394b(iArr, i11, iArrTrimStateSet);
                i11++;
            }
            i10 = 1;
        }
        int[] iArr3 = new int[i11];
        int[][] iArr4 = new int[i11][];
        System.arraycopy(iArrM78393a, 0, iArr3, 0, i11);
        System.arraycopy(iArr, 0, iArr4, 0, i11);
        return new ColorStateList(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m78353f(Resources resources, int i10) {
        TypedValue typedValueM78350c = m78350c();
        resources.getValue(i10, typedValueM78350c, true);
        int i11 = typedValueM78350c.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: g */
    public static int m78354g(int i10, float f10, float f11) {
        boolean z10 = f11 >= LlmConfig.TEMPERATURE_MIN && f11 <= 100.0f;
        if (f10 == 1.0f && !z10) {
            return i10;
        }
        int iM83414b = C16638a.m83414b((int) ((Color.alpha(i10) * f10) + 0.5f), 0, 255);
        if (z10) {
            C15175a c15175aM78325c = C15175a.m78325c(i10);
            i10 = C15175a.m78329m(c15175aM78325c.m78335j(), c15175aM78325c.m78334i(), f11);
        }
        return (i10 & 16777215) | (iM83414b << 24);
    }

    /* JADX INFO: renamed from: h */
    public static TypedArray m78355h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
