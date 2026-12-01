package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R$drawable;
import androidx.vectordrawable.graphics.drawable.C1242f;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p402j1.C14715a;
import p470m1.C15846a;
import p614rp.C18248r0;
import p743y0.C20371i;
import p743y0.C20373k;
import p743y0.C20374l;
import p743y0.C20375m;

/* JADX INFO: renamed from: androidx.appcompat.widget.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0626m0 {

    /* JADX INFO: renamed from: i */
    public static C0626m0 f2653i;

    /* JADX INFO: renamed from: a */
    public WeakHashMap<Context, C20375m<ColorStateList>> f2655a;

    /* JADX INFO: renamed from: b */
    public C20374l<String, b> f2656b;

    /* JADX INFO: renamed from: c */
    public C20375m<String> f2657c;

    /* JADX INFO: renamed from: d */
    public final WeakHashMap<Context, C20371i<WeakReference<Drawable.ConstantState>>> f2658d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e */
    public TypedValue f2659e;

    /* JADX INFO: renamed from: f */
    public boolean f2660f;

    /* JADX INFO: renamed from: g */
    public c f2661g;

    /* JADX INFO: renamed from: h */
    public static final PorterDuff.Mode f2652h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j */
    public static final a f2654j = new a(6);

    /* JADX INFO: renamed from: androidx.appcompat.widget.m0$a */
    public static class a extends C20373k<Integer, PorterDuffColorFilter> {
        public a(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: j */
        public static int m2690j(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: k */
        public PorterDuffColorFilter m2691k(int i10, PorterDuff.Mode mode) {
            return m96035d(Integer.valueOf(m2690j(i10, mode)));
        }

        /* JADX INFO: renamed from: l */
        public PorterDuffColorFilter m2692l(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m96036e(Integer.valueOf(m2690j(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.m0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        Drawable m2693a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.m0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Drawable mo2586a(C0626m0 c0626m0, Context context, int i10);

        /* JADX INFO: renamed from: b */
        ColorStateList mo2587b(Context context, int i10);

        /* JADX INFO: renamed from: c */
        boolean mo2588c(Context context, int i10, Drawable drawable);

        /* JADX INFO: renamed from: d */
        PorterDuff.Mode mo2589d(int i10);

        /* JADX INFO: renamed from: e */
        boolean mo2590e(Context context, int i10, Drawable drawable);
    }

    /* JADX INFO: renamed from: d */
    public static long m2667d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: f */
    public static PorterDuffColorFilter m2668f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m2670k(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized C0626m0 m2669g() {
        try {
            if (f2653i == null) {
                C0626m0 c0626m0 = new C0626m0();
                f2653i = c0626m0;
                m2671o(c0626m0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f2653i;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized PorterDuffColorFilter m2670k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM2691k;
        a aVar = f2654j;
        porterDuffColorFilterM2691k = aVar.m2691k(i10, mode);
        if (porterDuffColorFilterM2691k == null) {
            porterDuffColorFilterM2691k = new PorterDuffColorFilter(i10, mode);
            aVar.m2692l(i10, mode, porterDuffColorFilterM2691k);
        }
        return porterDuffColorFilterM2691k;
    }

    /* JADX INFO: renamed from: o */
    public static void m2671o(C0626m0 c0626m0) {
    }

    /* JADX INFO: renamed from: p */
    public static boolean m2672p(Drawable drawable) {
        return (drawable instanceof C1242f) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: v */
    public static void m2673v(Drawable drawable, C0642u0 c0642u0, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = c0642u0.f2749d;
        if (z10 || c0642u0.f2748c) {
            drawable.setColorFilter(m2668f(z10 ? c0642u0.f2746a : null, c0642u0.f2748c ? c0642u0.f2747b : f2652h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m2674a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C20371i<WeakReference<Drawable.ConstantState>> c20371i = this.f2658d.get(context);
            if (c20371i == null) {
                c20371i = new C20371i<>();
                this.f2658d.put(context, c20371i);
            }
            c20371i.m96028i(j10, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2675b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f2655a == null) {
            this.f2655a = new WeakHashMap<>();
        }
        C20375m<ColorStateList> c20375m = this.f2655a.get(context);
        if (c20375m == null) {
            c20375m = new C20375m<>();
            this.f2655a.put(context, c20375m);
        }
        c20375m.m96048a(i10, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    public final void m2676c(Context context) {
        if (this.f2660f) {
            return;
        }
        this.f2660f = true;
        Drawable drawableM2679i = m2679i(context, R$drawable.abc_vector_test);
        if (drawableM2679i == null || !m2672p(drawableM2679i)) {
            this.f2660f = false;
            C18248r0.m88772a("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m2677e(Context context, int i10) {
        if (this.f2659e == null) {
            this.f2659e = new TypedValue();
        }
        TypedValue typedValue = this.f2659e;
        context.getResources().getValue(i10, typedValue, true);
        long jM2667d = m2667d(typedValue);
        Drawable drawableM2678h = m2678h(context, jM2667d);
        if (drawableM2678h != null) {
            return drawableM2678h;
        }
        c cVar = this.f2661g;
        Drawable drawableMo2586a = cVar == null ? null : cVar.mo2586a(this, context, i10);
        if (drawableMo2586a != null) {
            drawableMo2586a.setChangingConfigurations(typedValue.changingConfigurations);
            m2674a(context, jM2667d, drawableMo2586a);
        }
        return drawableMo2586a;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Drawable m2678h(Context context, long j10) {
        C20371i<WeakReference<Drawable.ConstantState>> c20371i = this.f2658d.get(context);
        if (c20371i == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceM96024d = c20371i.m96024d(j10);
        if (weakReferenceM96024d != null) {
            Drawable.ConstantState constantState = weakReferenceM96024d.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c20371i.m96029j(j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public synchronized Drawable m2679i(Context context, int i10) {
        return m2680j(context, i10, false);
    }

    /* JADX INFO: renamed from: j */
    public synchronized Drawable m2680j(Context context, int i10, boolean z10) {
        Drawable drawableM2684q;
        try {
            m2676c(context);
            drawableM2684q = m2684q(context, i10);
            if (drawableM2684q == null) {
                drawableM2684q = m2677e(context, i10);
            }
            if (drawableM2684q == null) {
                drawableM2684q = C14715a.m76423d(context, i10);
            }
            if (drawableM2684q != null) {
                drawableM2684q = m2688u(context, i10, z10, drawableM2684q);
            }
            if (drawableM2684q != null) {
                C0612f0.m2538b(drawableM2684q);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableM2684q;
    }

    /* JADX INFO: renamed from: l */
    public synchronized ColorStateList m2681l(Context context, int i10) {
        ColorStateList colorStateListM2682m;
        colorStateListM2682m = m2682m(context, i10);
        if (colorStateListM2682m == null) {
            c cVar = this.f2661g;
            colorStateListM2682m = cVar == null ? null : cVar.mo2587b(context, i10);
            if (colorStateListM2682m != null) {
                m2675b(context, i10, colorStateListM2682m);
            }
        }
        return colorStateListM2682m;
    }

    /* JADX INFO: renamed from: m */
    public final ColorStateList m2682m(Context context, int i10) {
        C20375m<ColorStateList> c20375m;
        WeakHashMap<Context, C20375m<ColorStateList>> weakHashMap = this.f2655a;
        if (weakHashMap == null || (c20375m = weakHashMap.get(context)) == null) {
            return null;
        }
        return c20375m.m96051d(i10);
    }

    /* JADX INFO: renamed from: n */
    public PorterDuff.Mode m2683n(int i10) {
        c cVar = this.f2661g;
        if (cVar == null) {
            return null;
        }
        return cVar.mo2589d(i10);
    }

    /* JADX INFO: renamed from: q */
    public final Drawable m2684q(Context context, int i10) {
        int next;
        C20374l<String, b> c20374l = this.f2656b;
        if (c20374l == null || c20374l.isEmpty()) {
            return null;
        }
        C20375m<String> c20375m = this.f2657c;
        if (c20375m != null) {
            String strM96051d = c20375m.m96051d(i10);
            if ("appcompat_skip_skip".equals(strM96051d) || (strM96051d != null && this.f2656b.get(strM96051d) == null)) {
                return null;
            }
        } else {
            this.f2657c = new C20375m<>();
        }
        if (this.f2659e == null) {
            this.f2659e = new TypedValue();
        }
        TypedValue typedValue = this.f2659e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jM2667d = m2667d(typedValue);
        Drawable drawableM2678h = m2678h(context, jM2667d);
        if (drawableM2678h != null) {
            return drawableM2678h;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2657c.m96048a(i10, name);
                b bVar = this.f2656b.get(name);
                if (bVar != null) {
                    drawableM2678h = bVar.m2693a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM2678h != null) {
                    drawableM2678h.setChangingConfigurations(typedValue.changingConfigurations);
                    m2674a(context, jM2667d, drawableM2678h);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableM2678h == null) {
            this.f2657c.m96048a(i10, "appcompat_skip_skip");
        }
        return drawableM2678h;
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m2685r(Context context) {
        C20371i<WeakReference<Drawable.ConstantState>> c20371i = this.f2658d.get(context);
        if (c20371i != null) {
            c20371i.m96021a();
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized Drawable m2686s(Context context, C0604c1 c0604c1, int i10) {
        try {
            Drawable drawableM2684q = m2684q(context, i10);
            if (drawableM2684q == null) {
                drawableM2684q = c0604c1.m2694a(i10);
            }
            if (drawableM2684q == null) {
                return null;
            }
            return m2688u(context, i10, false, drawableM2684q);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m2687t(c cVar) {
        this.f2661g = cVar;
    }

    /* JADX INFO: renamed from: u */
    public final Drawable m2688u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListM2681l = m2681l(context, i10);
        if (colorStateListM2681l != null) {
            Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
            C15846a.m81059o(drawableM81062r, colorStateListM2681l);
            PorterDuff.Mode modeM2683n = m2683n(i10);
            if (modeM2683n != null) {
                C15846a.m81060p(drawableM81062r, modeM2683n);
            }
            return drawableM81062r;
        }
        c cVar = this.f2661g;
        if ((cVar == null || !cVar.mo2590e(context, i10, drawable)) && !m2689w(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: w */
    public boolean m2689w(Context context, int i10, Drawable drawable) {
        c cVar = this.f2661g;
        return cVar != null && cVar.mo2588c(context, i10, drawable);
    }
}
