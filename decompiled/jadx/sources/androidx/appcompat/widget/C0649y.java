package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0872i;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p426k1.C15182h;
import p630t1.C18597k;
import p691w1.C19643a;

/* JADX INFO: renamed from: androidx.appcompat.widget.y */
/* JADX INFO: loaded from: classes.dex */
public class C0649y {

    /* JADX INFO: renamed from: a */
    public final TextView f2764a;

    /* JADX INFO: renamed from: b */
    public C0642u0 f2765b;

    /* JADX INFO: renamed from: c */
    public C0642u0 f2766c;

    /* JADX INFO: renamed from: d */
    public C0642u0 f2767d;

    /* JADX INFO: renamed from: e */
    public C0642u0 f2768e;

    /* JADX INFO: renamed from: f */
    public C0642u0 f2769f;

    /* JADX INFO: renamed from: g */
    public C0642u0 f2770g;

    /* JADX INFO: renamed from: h */
    public C0642u0 f2771h;

    /* JADX INFO: renamed from: i */
    public final C0651z f2772i;

    /* JADX INFO: renamed from: j */
    public int f2773j = 0;

    /* JADX INFO: renamed from: k */
    public int f2774k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f2775l;

    /* JADX INFO: renamed from: m */
    public boolean f2776m;

    /* JADX INFO: renamed from: androidx.appcompat.widget.y$a */
    public class a extends C15182h.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f2777a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f2778b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WeakReference f2779c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f2777a = i10;
            this.f2778b = i11;
            this.f2779c = weakReference;
        }

        @Override // p426k1.C15182h.e
        /* JADX INFO: renamed from: f */
        public void mo2829f(int i10) {
        }

        @Override // p426k1.C15182h.e
        /* JADX INFO: renamed from: g */
        public void mo2830g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f2777a) != -1) {
                typeface = e.m2837a(typeface, i10, (this.f2778b & 2) != 0);
            }
            C0649y.this.m2816n(this.f2779c, typeface);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.y$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f2781a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Typeface f2782b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f2783c;

        public b(TextView textView, Typeface typeface, int i10) {
            this.f2781a = textView;
            this.f2782b = typeface;
            this.f2783c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2781a.setTypeface(this.f2782b, this.f2783c);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.y$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static LocaleList m2831a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* JADX INFO: renamed from: b */
        public static void m2832b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.y$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static int m2833a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: b */
        public static void m2834b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: c */
        public static void m2835c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        /* JADX INFO: renamed from: d */
        public static boolean m2836d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.y$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static Typeface m2837a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public C0649y(TextView textView) {
        this.f2764a = textView;
        this.f2772i = new C0651z(textView);
    }

    /* JADX INFO: renamed from: d */
    public static C0642u0 m2800d(Context context, C0617i c0617i, int i10) {
        ColorStateList colorStateListM2584f = c0617i.m2584f(context, i10);
        if (colorStateListM2584f == null) {
            return null;
        }
        C0642u0 c0642u0 = new C0642u0();
        c0642u0.f2749d = true;
        c0642u0.f2746a = colorStateListM2584f;
        return c0642u0;
    }

    /* JADX INFO: renamed from: A */
    public void m2801A(int i10, float f10) {
        if (C0607d1.f2530c || m2814l()) {
            return;
        }
        m2802B(i10, f10);
    }

    /* JADX INFO: renamed from: B */
    public final void m2802B(int i10, float f10) {
        this.f2772i.m2857t(i10, f10);
    }

    /* JADX INFO: renamed from: C */
    public final void m2803C(Context context, C0646w0 c0646w0) {
        String strM2790o;
        this.f2773j = c0646w0.m2786k(R$styleable.TextAppearance_android_textStyle, this.f2773j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iM2786k = c0646w0.m2786k(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.f2774k = iM2786k;
            if (iM2786k != -1) {
                this.f2773j &= 2;
            }
        }
        if (!c0646w0.m2794s(R$styleable.TextAppearance_android_fontFamily) && !c0646w0.m2794s(R$styleable.TextAppearance_fontFamily)) {
            if (c0646w0.m2794s(R$styleable.TextAppearance_android_typeface)) {
                this.f2776m = false;
                int iM2786k2 = c0646w0.m2786k(R$styleable.TextAppearance_android_typeface, 1);
                if (iM2786k2 == 1) {
                    this.f2775l = Typeface.SANS_SERIF;
                    return;
                } else if (iM2786k2 == 2) {
                    this.f2775l = Typeface.SERIF;
                    return;
                } else {
                    if (iM2786k2 != 3) {
                        return;
                    }
                    this.f2775l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f2775l = null;
        int i11 = c0646w0.m2794s(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i12 = this.f2774k;
        int i13 = this.f2773j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM2785j = c0646w0.m2785j(i11, this.f2773j, new a(i12, i13, new WeakReference(this.f2764a)));
                if (typefaceM2785j != null) {
                    if (i10 < 28 || this.f2774k == -1) {
                        this.f2775l = typefaceM2785j;
                    } else {
                        this.f2775l = e.m2837a(Typeface.create(typefaceM2785j, 0), this.f2774k, (this.f2773j & 2) != 0);
                    }
                }
                this.f2776m = this.f2775l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2775l != null || (strM2790o = c0646w0.m2790o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2774k == -1) {
            this.f2775l = Typeface.create(strM2790o, this.f2773j);
        } else {
            this.f2775l = e.m2837a(Typeface.create(strM2790o, 0), this.f2774k, (this.f2773j & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2804a(Drawable drawable, C0642u0 c0642u0) {
        if (drawable == null || c0642u0 == null) {
            return;
        }
        C0617i.m2581i(drawable, c0642u0, this.f2764a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public void m2805b() {
        if (this.f2765b != null || this.f2766c != null || this.f2767d != null || this.f2768e != null) {
            Drawable[] compoundDrawables = this.f2764a.getCompoundDrawables();
            m2804a(compoundDrawables[0], this.f2765b);
            m2804a(compoundDrawables[1], this.f2766c);
            m2804a(compoundDrawables[2], this.f2767d);
            m2804a(compoundDrawables[3], this.f2768e);
        }
        if (this.f2769f == null && this.f2770g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f2764a.getCompoundDrawablesRelative();
        m2804a(compoundDrawablesRelative[0], this.f2769f);
        m2804a(compoundDrawablesRelative[2], this.f2770g);
    }

    /* JADX INFO: renamed from: c */
    public void m2806c() {
        this.f2772i.m2840a();
    }

    /* JADX INFO: renamed from: e */
    public int m2807e() {
        return this.f2772i.m2845f();
    }

    /* JADX INFO: renamed from: f */
    public int m2808f() {
        return this.f2772i.m2846g();
    }

    /* JADX INFO: renamed from: g */
    public int m2809g() {
        return this.f2772i.m2847h();
    }

    /* JADX INFO: renamed from: h */
    public int[] m2810h() {
        return this.f2772i.m2848i();
    }

    /* JADX INFO: renamed from: i */
    public int m2811i() {
        return this.f2772i.m2849j();
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m2812j() {
        C0642u0 c0642u0 = this.f2771h;
        if (c0642u0 != null) {
            return c0642u0.f2746a;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode m2813k() {
        C0642u0 c0642u0 = this.f2771h;
        if (c0642u0 != null) {
            return c0642u0.f2747b;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2814l() {
        return this.f2772i.m2851n();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: m */
    public void m2815m(AttributeSet attributeSet, int i10) {
        boolean zM2776a;
        boolean z10;
        String strM2790o;
        String strM2790o2;
        int iM90011a;
        float fM2781f;
        Context context = this.f2764a.getContext();
        C0617i c0617iM2578b = C0617i.m2578b();
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, R$styleable.AppCompatTextHelper, i10, 0);
        TextView textView = this.f2764a;
        C0762c1.m4015m0(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        int iM2789n = c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f2765b = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f2766c = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f2767d = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f2768e = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f2769f = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (c0646w0M2775v.m2794s(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.f2770g = m2800d(context, c0617iM2578b, c0646w0M2775v.m2789n(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        c0646w0M2775v.m2796x();
        boolean z11 = this.f2764a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iM2789n != -1) {
            C0646w0 c0646w0M2773t = C0646w0.m2773t(context, iM2789n, R$styleable.TextAppearance);
            if (z11 || !c0646w0M2773t.m2794s(R$styleable.TextAppearance_textAllCaps)) {
                zM2776a = false;
                z10 = false;
            } else {
                zM2776a = c0646w0M2773t.m2776a(R$styleable.TextAppearance_textAllCaps, false);
                z10 = true;
            }
            m2803C(context, c0646w0M2773t);
            strM2790o = c0646w0M2773t.m2794s(R$styleable.TextAppearance_textLocale) ? c0646w0M2773t.m2790o(R$styleable.TextAppearance_textLocale) : null;
            strM2790o2 = c0646w0M2773t.m2794s(R$styleable.TextAppearance_fontVariationSettings) ? c0646w0M2773t.m2790o(R$styleable.TextAppearance_fontVariationSettings) : null;
            c0646w0M2773t.m2796x();
        } else {
            zM2776a = false;
            z10 = false;
            strM2790o = null;
            strM2790o2 = null;
        }
        C0646w0 c0646w0M2775v2 = C0646w0.m2775v(context, attributeSet, R$styleable.TextAppearance, i10, 0);
        if (z11 || !c0646w0M2775v2.m2794s(R$styleable.TextAppearance_textAllCaps)) {
            z12 = z10;
        } else {
            zM2776a = c0646w0M2775v2.m2776a(R$styleable.TextAppearance_textAllCaps, false);
        }
        if (c0646w0M2775v2.m2794s(R$styleable.TextAppearance_textLocale)) {
            strM2790o = c0646w0M2775v2.m2790o(R$styleable.TextAppearance_textLocale);
        }
        if (c0646w0M2775v2.m2794s(R$styleable.TextAppearance_fontVariationSettings)) {
            strM2790o2 = c0646w0M2775v2.m2790o(R$styleable.TextAppearance_fontVariationSettings);
        }
        if (Build.VERSION.SDK_INT >= 28 && c0646w0M2775v2.m2794s(R$styleable.TextAppearance_android_textSize) && c0646w0M2775v2.m2781f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f2764a.setTextSize(0, LlmConfig.TEMPERATURE_MIN);
        }
        m2803C(context, c0646w0M2775v2);
        c0646w0M2775v2.m2796x();
        if (!z11 && z12) {
            m2821s(zM2776a);
        }
        Typeface typeface = this.f2775l;
        if (typeface != null) {
            int i11 = this.f2774k;
            TextView textView2 = this.f2764a;
            if (i11 == -1) {
                textView2.setTypeface(typeface, this.f2773j);
            } else {
                textView2.setTypeface(typeface);
            }
        }
        if (strM2790o2 != null) {
            d.m2836d(this.f2764a, strM2790o2);
        }
        if (strM2790o != null) {
            c.m2832b(this.f2764a, c.m2831a(strM2790o));
        }
        this.f2772i.m2852o(attributeSet, i10);
        if (C0607d1.f2530c && this.f2772i.m2849j() != 0) {
            int[] iArrM2848i = this.f2772i.m2848i();
            if (iArrM2848i.length > 0) {
                float fM2833a = d.m2833a(this.f2764a);
                TextView textView3 = this.f2764a;
                if (fM2833a != -1.0f) {
                    d.m2834b(textView3, this.f2772i.m2846g(), this.f2772i.m2845f(), this.f2772i.m2847h(), 0);
                } else {
                    d.m2835c(textView3, iArrM2848i, 0);
                }
            }
        }
        C0646w0 c0646w0M2774u = C0646w0.m2774u(context, attributeSet, R$styleable.AppCompatTextView);
        int iM2789n2 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableM2582c = iM2789n2 != -1 ? c0617iM2578b.m2582c(context, iM2789n2) : null;
        int iM2789n3 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableM2582c2 = iM2789n3 != -1 ? c0617iM2578b.m2582c(context, iM2789n3) : null;
        int iM2789n4 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableM2582c3 = iM2789n4 != -1 ? c0617iM2578b.m2582c(context, iM2789n4) : null;
        int iM2789n5 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableM2582c4 = iM2789n5 != -1 ? c0617iM2578b.m2582c(context, iM2789n5) : null;
        int iM2789n6 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableM2582c5 = iM2789n6 != -1 ? c0617iM2578b.m2582c(context, iM2789n6) : null;
        int iM2789n7 = c0646w0M2774u.m2789n(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        m2827y(drawableM2582c, drawableM2582c2, drawableM2582c3, drawableM2582c4, drawableM2582c5, iM2789n7 != -1 ? c0617iM2578b.m2582c(context, iM2789n7) : null);
        if (c0646w0M2774u.m2794s(R$styleable.AppCompatTextView_drawableTint)) {
            C0872i.m4427h(this.f2764a, c0646w0M2774u.m2778c(R$styleable.AppCompatTextView_drawableTint));
        }
        if (c0646w0M2774u.m2794s(R$styleable.AppCompatTextView_drawableTintMode)) {
            C0872i.m4428i(this.f2764a, C0612f0.m2540d(c0646w0M2774u.m2786k(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iM2781f = c0646w0M2774u.m2781f(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iM2781f2 = c0646w0M2774u.m2781f(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if (c0646w0M2774u.m2794s(R$styleable.AppCompatTextView_lineHeight)) {
            TypedValue typedValueM2795w = c0646w0M2774u.m2795w(R$styleable.AppCompatTextView_lineHeight);
            if (typedValueM2795w == null || typedValueM2795w.type != 5) {
                fM2781f = c0646w0M2774u.m2781f(R$styleable.AppCompatTextView_lineHeight, -1);
                iM90011a = -1;
            } else {
                iM90011a = C18597k.m90011a(typedValueM2795w.data);
                fM2781f = TypedValue.complexToFloat(typedValueM2795w.data);
            }
        } else {
            iM90011a = -1;
            fM2781f = -1.0f;
        }
        c0646w0M2774u.m2796x();
        if (iM2781f != -1) {
            C0872i.m4430k(this.f2764a, iM2781f);
        }
        if (iM2781f2 != -1) {
            C0872i.m4431l(this.f2764a, iM2781f2);
        }
        if (fM2781f != -1.0f) {
            TextView textView4 = this.f2764a;
            if (iM90011a == -1) {
                C0872i.m4432m(textView4, (int) fM2781f);
            } else {
                C0872i.m4433n(textView4, iM90011a, fM2781f);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m2816n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f2776m) {
            this.f2775l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i10 = this.f2773j;
                if (zIsAttachedToWindow) {
                    textView.post(new b(textView, typeface, i10));
                } else {
                    textView.setTypeface(typeface, i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m2817o(boolean z10, int i10, int i11, int i12, int i13) {
        if (C0607d1.f2530c) {
            return;
        }
        m2806c();
    }

    /* JADX INFO: renamed from: p */
    public void m2818p() {
        m2805b();
    }

    /* JADX INFO: renamed from: q */
    public void m2819q(Context context, int i10) {
        String strM2790o;
        C0646w0 c0646w0M2773t = C0646w0.m2773t(context, i10, R$styleable.TextAppearance);
        if (c0646w0M2773t.m2794s(R$styleable.TextAppearance_textAllCaps)) {
            m2821s(c0646w0M2773t.m2776a(R$styleable.TextAppearance_textAllCaps, false));
        }
        if (c0646w0M2773t.m2794s(R$styleable.TextAppearance_android_textSize) && c0646w0M2773t.m2781f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f2764a.setTextSize(0, LlmConfig.TEMPERATURE_MIN);
        }
        m2803C(context, c0646w0M2773t);
        if (c0646w0M2773t.m2794s(R$styleable.TextAppearance_fontVariationSettings) && (strM2790o = c0646w0M2773t.m2790o(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            d.m2836d(this.f2764a, strM2790o);
        }
        c0646w0M2773t.m2796x();
        Typeface typeface = this.f2775l;
        if (typeface != null) {
            this.f2764a.setTypeface(typeface, this.f2773j);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m2820r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C19643a.m94022e(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: s */
    public void m2821s(boolean z10) {
        this.f2764a.setAllCaps(z10);
    }

    /* JADX INFO: renamed from: t */
    public void m2822t(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        this.f2772i.m2853p(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: u */
    public void m2823u(int[] iArr, int i10) throws IllegalArgumentException {
        this.f2772i.m2854q(iArr, i10);
    }

    /* JADX INFO: renamed from: v */
    public void m2824v(int i10) {
        this.f2772i.m2855r(i10);
    }

    /* JADX INFO: renamed from: w */
    public void m2825w(ColorStateList colorStateList) {
        if (this.f2771h == null) {
            this.f2771h = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2771h;
        c0642u0.f2746a = colorStateList;
        c0642u0.f2749d = colorStateList != null;
        m2828z();
    }

    /* JADX INFO: renamed from: x */
    public void m2826x(PorterDuff.Mode mode) {
        if (this.f2771h == null) {
            this.f2771h = new C0642u0();
        }
        C0642u0 c0642u0 = this.f2771h;
        c0642u0.f2747b = mode;
        c0642u0.f2748c = mode != null;
        m2828z();
    }

    /* JADX INFO: renamed from: y */
    public final void m2827y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f2764a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f2764a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f2764a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f2764a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f2764a.getCompoundDrawables();
        TextView textView2 = this.f2764a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: z */
    public final void m2828z() {
        C0642u0 c0642u0 = this.f2771h;
        this.f2765b = c0642u0;
        this.f2766c = c0642u0;
        this.f2767d = c0642u0;
        this.f2768e = c0642u0;
        this.f2769f = c0642u0;
        this.f2770g = c0642u0;
    }
}
