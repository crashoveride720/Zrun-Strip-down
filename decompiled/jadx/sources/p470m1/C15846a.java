package p470m1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: m1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15846a {

    /* JADX INFO: renamed from: m1.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m81063a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m81064b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* JADX INFO: renamed from: c */
        public static ColorFilter m81065c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* JADX INFO: renamed from: d */
        public static void m81066d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* JADX INFO: renamed from: e */
        public static void m81067e(Drawable drawable, float f10, float f11) {
            drawable.setHotspot(f10, f11);
        }

        /* JADX INFO: renamed from: f */
        public static void m81068f(Drawable drawable, int i10, int i11, int i12, int i13) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: g */
        public static void m81069g(Drawable drawable, int i10) {
            drawable.setTint(i10);
        }

        /* JADX INFO: renamed from: h */
        public static void m81070h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* JADX INFO: renamed from: i */
        public static void m81071i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: m1.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m81072a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m81073b(Drawable drawable, int i10) {
            return drawable.setLayoutDirection(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81045a(Drawable drawable, Resources.Theme theme) {
        a.m81063a(drawable, theme);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81046b(Drawable drawable) {
        return a.m81064b(drawable);
    }

    /* JADX INFO: renamed from: c */
    public static void m81047c(Drawable drawable) {
        drawable.clearColorFilter();
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static int m81048d(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* JADX INFO: renamed from: e */
    public static ColorFilter m81049e(Drawable drawable) {
        return a.m81065c(drawable);
    }

    /* JADX INFO: renamed from: f */
    public static int m81050f(Drawable drawable) {
        return b.m81072a(drawable);
    }

    /* JADX INFO: renamed from: g */
    public static void m81051g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        a.m81066d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public static boolean m81052h(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static void m81053i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static void m81054j(Drawable drawable, boolean z10) {
        drawable.setAutoMirrored(z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m81055k(Drawable drawable, float f10, float f11) {
        a.m81067e(drawable, f10, f11);
    }

    /* JADX INFO: renamed from: l */
    public static void m81056l(Drawable drawable, int i10, int i11, int i12, int i13) {
        a.m81068f(drawable, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m81057m(Drawable drawable, int i10) {
        return b.m81073b(drawable, i10);
    }

    /* JADX INFO: renamed from: n */
    public static void m81058n(Drawable drawable, int i10) {
        a.m81069g(drawable, i10);
    }

    /* JADX INFO: renamed from: o */
    public static void m81059o(Drawable drawable, ColorStateList colorStateList) {
        a.m81070h(drawable, colorStateList);
    }

    /* JADX INFO: renamed from: p */
    public static void m81060p(Drawable drawable, PorterDuff.Mode mode) {
        a.m81071i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static <T extends Drawable> T m81061q(Drawable drawable) {
        return drawable instanceof InterfaceC15850e ? (T) ((InterfaceC15850e) drawable).m81082a() : drawable;
    }

    /* JADX INFO: renamed from: r */
    public static Drawable m81062r(Drawable drawable) {
        return drawable;
    }
}
