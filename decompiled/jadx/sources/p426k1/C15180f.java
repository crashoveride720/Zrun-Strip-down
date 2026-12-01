package p426k1;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.core.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: k1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C15180f {
    /* JADX INFO: renamed from: a */
    public static a m78389a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static Shader m78390b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, R$styleable.GradientColor);
        float fM78428f = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "startX", R$styleable.GradientColor_android_startX, LlmConfig.TEMPERATURE_MIN);
        float fM78428f2 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "startY", R$styleable.GradientColor_android_startY, LlmConfig.TEMPERATURE_MIN);
        float fM78428f3 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "endX", R$styleable.GradientColor_android_endX, LlmConfig.TEMPERATURE_MIN);
        float fM78428f4 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "endY", R$styleable.GradientColor_android_endY, LlmConfig.TEMPERATURE_MIN);
        float fM78428f5 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "centerX", R$styleable.GradientColor_android_centerX, LlmConfig.TEMPERATURE_MIN);
        float fM78428f6 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "centerY", R$styleable.GradientColor_android_centerY, LlmConfig.TEMPERATURE_MIN);
        int iM78429g = C15185k.m78429g(typedArrayM78431i, xmlPullParser, "type", R$styleable.GradientColor_android_type, 0);
        int iM78424b = C15185k.m78424b(typedArrayM78431i, xmlPullParser, "startColor", R$styleable.GradientColor_android_startColor, 0);
        boolean zM78430h = C15185k.m78430h(xmlPullParser, "centerColor");
        int iM78424b2 = C15185k.m78424b(typedArrayM78431i, xmlPullParser, "centerColor", R$styleable.GradientColor_android_centerColor, 0);
        int iM78424b3 = C15185k.m78424b(typedArrayM78431i, xmlPullParser, "endColor", R$styleable.GradientColor_android_endColor, 0);
        int iM78429g2 = C15185k.m78429g(typedArrayM78431i, xmlPullParser, "tileMode", R$styleable.GradientColor_android_tileMode, 0);
        float fM78428f7 = C15185k.m78428f(typedArrayM78431i, xmlPullParser, "gradientRadius", R$styleable.GradientColor_android_gradientRadius, LlmConfig.TEMPERATURE_MIN);
        typedArrayM78431i.recycle();
        a aVarM78389a = m78389a(m78391c(resources, xmlPullParser, attributeSet, theme), iM78424b, iM78424b3, zM78430h, iM78424b2);
        if (iM78429g != 1) {
            return iM78429g != 2 ? new LinearGradient(fM78428f, fM78428f2, fM78428f3, fM78428f4, aVarM78389a.f81979a, aVarM78389a.f81980b, m78392d(iM78429g2)) : new SweepGradient(fM78428f5, fM78428f6, aVarM78389a.f81979a, aVarM78389a.f81980b);
        }
        if (fM78428f7 > LlmConfig.TEMPERATURE_MIN) {
            return new RadialGradient(fM78428f5, fM78428f6, fM78428f7, aVarM78389a.f81979a, aVarM78389a.f81980b, m78392d(iM78429g2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: c */
    public static a m78391c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, R$styleable.GradientColorItem);
                boolean zHasValue = typedArrayM78431i.hasValue(R$styleable.GradientColorItem_android_color);
                boolean zHasValue2 = typedArrayM78431i.hasValue(R$styleable.GradientColorItem_android_offset);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM78431i.getColor(R$styleable.GradientColorItem_android_color, 0);
                float f10 = typedArrayM78431i.getFloat(R$styleable.GradientColorItem_android_offset, LlmConfig.TEMPERATURE_MIN);
                typedArrayM78431i.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Shader.TileMode m78392d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: k1.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int[] f81979a;

        /* JADX INFO: renamed from: b */
        public final float[] f81980b;

        public a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f81979a = new int[size];
            this.f81980b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f81979a[i10] = list.get(i10).intValue();
                this.f81980b[i10] = list2.get(i10).floatValue();
            }
        }

        public a(int i10, int i11) {
            this.f81979a = new int[]{i10, i11};
            this.f81980b = new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f};
        }

        public a(int i10, int i11, int i12) {
            this.f81979a = new int[]{i10, i11, i12};
            this.f81980b = new float[]{LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f};
        }
    }
}
