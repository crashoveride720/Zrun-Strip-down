package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import com.baidu.p055ar.C3091e0;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p614rp.C18229i;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.appcompat.widget.z */
/* JADX INFO: loaded from: classes.dex */
public class C0651z {

    /* JADX INFO: renamed from: l */
    public static final RectF f2786l = new RectF();

    /* JADX INFO: renamed from: m */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> f2787m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public int f2788a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f2789b = false;

    /* JADX INFO: renamed from: c */
    public float f2790c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f2791d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f2792e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f2793f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f2794g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f2795h;

    /* JADX INFO: renamed from: i */
    public final TextView f2796i;

    /* JADX INFO: renamed from: j */
    public final Context f2797j;

    /* JADX INFO: renamed from: k */
    public final d f2798k;

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static StaticLayout m2864a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.mo2865a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$b */
    public static class b extends d {
        @Override // androidx.appcompat.widget.C0651z.d
        /* JADX INFO: renamed from: a */
        public void mo2865a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C0651z.m2839m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$c */
    public static class c extends b {
        @Override // androidx.appcompat.widget.C0651z.b, androidx.appcompat.widget.C0651z.d
        /* JADX INFO: renamed from: a */
        public void mo2865a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C0651z.d
        /* JADX INFO: renamed from: b */
        public boolean mo2866b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public void mo2865a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo2866b(TextView textView) {
            return ((Boolean) C0651z.m2839m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public C0651z(TextView textView) {
        this.f2796i = textView;
        this.f2797j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f2798k = new c();
        } else {
            this.f2798k = new b();
        }
    }

    /* JADX INFO: renamed from: k */
    public static Method m2838k(String str) {
        try {
            Method declaredMethod = f2787m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f2787m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: m */
    public static <T> T m2839m(Object obj, String str, T t10) {
        try {
            return (T) m2838k(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return t10;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2840a() {
        if (m2851n()) {
            if (this.f2789b) {
                if (this.f2796i.getMeasuredHeight() <= 0 || this.f2796i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f2798k.mo2866b(this.f2796i) ? 1048576 : (this.f2796i.getMeasuredWidth() - this.f2796i.getTotalPaddingLeft()) - this.f2796i.getTotalPaddingRight();
                int height = (this.f2796i.getHeight() - this.f2796i.getCompoundPaddingBottom()) - this.f2796i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f2786l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM2844e = m2844e(rectF);
                        if (fM2844e != this.f2796i.getTextSize()) {
                            m2857t(0, fM2844e);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f2789b = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int[] m2841b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m2842c() {
        this.f2788a = 0;
        this.f2791d = -1.0f;
        this.f2792e = -1.0f;
        this.f2790c = -1.0f;
        this.f2793f = new int[0];
        this.f2789b = false;
    }

    /* JADX INFO: renamed from: d */
    public StaticLayout m2843d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return a.m2864a(charSequence, alignment, i10, i11, this.f2796i, this.f2795h, this.f2798k);
    }

    /* JADX INFO: renamed from: e */
    public final int m2844e(RectF rectF) {
        int length = this.f2793f.length;
        if (length == 0) {
            C18248r0.m88772a("No available text sizes to choose from.");
            return 0;
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f2793f;
            if (i10 > i11) {
                return iArr[i12];
            }
            int i13 = (i10 + i11) / 2;
            if (m2861x(iArr[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public int m2845f() {
        return Math.round(this.f2792e);
    }

    /* JADX INFO: renamed from: g */
    public int m2846g() {
        return Math.round(this.f2791d);
    }

    /* JADX INFO: renamed from: h */
    public int m2847h() {
        return Math.round(this.f2790c);
    }

    /* JADX INFO: renamed from: i */
    public int[] m2848i() {
        return this.f2793f;
    }

    /* JADX INFO: renamed from: j */
    public int m2849j() {
        return this.f2788a;
    }

    /* JADX INFO: renamed from: l */
    public void m2850l(int i10) {
        TextPaint textPaint = this.f2795h;
        if (textPaint == null) {
            this.f2795h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f2795h.set(this.f2796i.getPaint());
        this.f2795h.setTextSize(i10);
    }

    /* JADX INFO: renamed from: n */
    public boolean m2851n() {
        return m2862y() && this.f2788a != 0;
    }

    /* JADX INFO: renamed from: o */
    public void m2852o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f2797j.obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i10, 0);
        TextView textView = this.f2796i;
        C0762c1.m4015m0(textView, textView.getContext(), R$styleable.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeTextType)) {
            this.f2788a = typedArrayObtainStyledAttributes.getInt(R$styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m2859v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m2862y()) {
            this.f2788a = 0;
            return;
        }
        if (this.f2788a == 1) {
            if (!this.f2794g) {
                DisplayMetrics displayMetrics = this.f2797j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m2863z(dimension2, dimension3, dimension);
            }
            m2858u();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m2853p(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (m2862y()) {
            DisplayMetrics displayMetrics = this.f2797j.getResources().getDisplayMetrics();
            m2863z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (m2858u()) {
                m2840a();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m2854q(int[] iArr, int i10) throws IllegalArgumentException {
        if (m2862y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f2797j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f2793f = m2841b(iArrCopyOf);
                if (!m2860w()) {
                    C18229i.m88596a("None of the preset sizes is valid: ", Arrays.toString(iArr));
                    return;
                }
            } else {
                this.f2794g = false;
            }
            if (m2858u()) {
                m2840a();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m2855r(int i10) {
        if (m2862y()) {
            if (i10 == 0) {
                m2842c();
                return;
            }
            if (i10 != 1) {
                C3091e0.m13616a("Unknown auto-size text type: ", i10);
                return;
            }
            DisplayMetrics displayMetrics = this.f2797j.getResources().getDisplayMetrics();
            m2863z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m2858u()) {
                m2840a();
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: s */
    public final void m2856s(float f10) {
        if (f10 != this.f2796i.getPaint().getTextSize()) {
            this.f2796i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f2796i.isInLayout();
            if (this.f2796i.getLayout() != null) {
                this.f2789b = false;
                try {
                    Method methodM2838k = m2838k("nullLayouts");
                    if (methodM2838k != null) {
                        methodM2838k.invoke(this.f2796i, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                TextView textView = this.f2796i;
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                this.f2796i.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m2857t(int i10, float f10) {
        Context context = this.f2797j;
        m2856s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2858u() {
        if (m2862y() && this.f2788a == 1) {
            if (!this.f2794g || this.f2793f.length == 0) {
                int iFloor = ((int) Math.floor((this.f2792e - this.f2791d) / this.f2790c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f2791d + (i10 * this.f2790c));
                }
                this.f2793f = m2841b(iArr);
            }
            this.f2789b = true;
        } else {
            this.f2789b = false;
        }
        return this.f2789b;
    }

    /* JADX INFO: renamed from: v */
    public final void m2859v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f2793f = m2841b(iArr);
            m2860w();
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m2860w() {
        int[] iArr = this.f2793f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f2794g = z10;
        if (z10) {
            this.f2788a = 1;
            this.f2791d = iArr[0];
            this.f2792e = iArr[length - 1];
            this.f2790c = -1.0f;
        }
        return z10;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m2861x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f2796i.getText();
        TransformationMethod transformationMethod = this.f2796i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f2796i)) != null) {
            text = transformation;
        }
        int maxLines = this.f2796i.getMaxLines();
        m2850l(i10);
        StaticLayout staticLayoutM2843d = m2843d(text, (Layout.Alignment) m2839m(this.f2796i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM2843d.getLineCount() <= maxLines && staticLayoutM2843d.getLineEnd(staticLayoutM2843d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM2843d.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m2862y() {
        return !(this.f2796i instanceof C0619j);
    }

    /* JADX INFO: renamed from: z */
    public final void m2863z(float f10, float f11, float f12) throws IllegalArgumentException {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= LlmConfig.TEMPERATURE_MIN) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f2788a = 1;
        this.f2791d = f10;
        this.f2792e = f11;
        this.f2790c = f12;
        this.f2794g = false;
    }
}
