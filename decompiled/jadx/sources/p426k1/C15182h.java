package p426k1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p447l1.C15616k;
import p630t1.C18589c;
import p630t1.C18595i;

/* JADX INFO: renamed from: k1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C15182h {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f81981a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap<d, SparseArray<c>> f81982b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c */
    public static final Object f81983c = new Object();

    /* JADX INFO: renamed from: k1.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Drawable m78411a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        /* JADX INFO: renamed from: b */
        public static Drawable m78412b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* JADX INFO: renamed from: k1.h$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m78413a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        /* JADX INFO: renamed from: b */
        public static ColorStateList m78414b(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: renamed from: k1.h$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final ColorStateList f81984a;

        /* JADX INFO: renamed from: b */
        public final Configuration f81985b;

        /* JADX INFO: renamed from: c */
        public final int f81986c;

        public c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f81984a = colorStateList;
            this.f81985b = configuration;
            this.f81986c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: k1.h$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Resources f81987a;

        /* JADX INFO: renamed from: b */
        public final Resources.Theme f81988b;

        public d(Resources resources, Resources.Theme theme) {
            this.f81987a = resources;
            this.f81988b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f81987a.equals(dVar.f81987a) && C18589c.m89993a(this.f81988b, dVar.f81988b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C18589c.m89994b(this.f81987a, this.f81988b);
        }
    }

    /* JADX INFO: renamed from: k1.h$e */
    public static abstract class e {
        /* JADX INFO: renamed from: e */
        public static Handler m78417e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: c */
        public final void m78418c(final int i10, Handler handler) {
            m78417e(handler).post(new Runnable() { // from class: k1.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81994a.mo2829f(i10);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final void m78419d(final Typeface typeface, Handler handler) {
            m78417e(handler).post(new Runnable() { // from class: k1.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81992a.mo2830g(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo2829f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract void mo2830g(Typeface typeface);
    }

    /* JADX INFO: renamed from: k1.h$f */
    public static final class f {

        /* JADX INFO: renamed from: k1.h$f$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final Object f81989a = new Object();

            /* JADX INFO: renamed from: b */
            public static Method f81990b;

            /* JADX INFO: renamed from: c */
            public static boolean f81991c;

            /* JADX WARN: Code duplicated, block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @SuppressLint({"BanUncheckedReflection"})
            /* JADX INFO: renamed from: a */
            public static void m78421a(Resources.Theme theme) {
                Method method;
                synchronized (f81989a) {
                    if (f81991c) {
                        method = f81990b;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f81990b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e10) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e10);
                        }
                        f81991c = true;
                        method = f81990b;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e11) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e11);
                                f81990b = null;
                            }
                        }
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: k1.h$f$b */
        public static class b {
            /* JADX INFO: renamed from: a */
            public static void m78422a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m78420a(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.m78422a(theme);
            } else {
                a.m78421a(theme);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78396a(d dVar, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f81983c) {
            try {
                WeakHashMap<d, SparseArray<c>> weakHashMap = f81982b;
                SparseArray<c> sparseArray = weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i10, new c(colorStateList, dVar.f81987a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f81986c == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m78397b(d dVar, int i10) {
        c cVar;
        synchronized (f81983c) {
            try {
                SparseArray<c> sparseArray = f81982b.get(dVar);
                if (sparseArray != null && sparseArray.size() > 0 && (cVar = sparseArray.get(i10)) != null) {
                    if (cVar.f81985b.equals(dVar.f81987a.getConfiguration())) {
                        Resources.Theme theme = dVar.f81988b;
                        if (theme != null || cVar.f81986c != 0) {
                            if (theme != null) {
                            }
                        }
                        return cVar.f81984a;
                    }
                    sparseArray.remove(i10);
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m78398c(Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m78409n(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: d */
    public static int m78399d(Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return b.m78413a(resources, i10, theme);
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m78400e(Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListM78397b = m78397b(dVar, i10);
        if (colorStateListM78397b != null) {
            return colorStateListM78397b;
        }
        ColorStateList colorStateListM78407l = m78407l(resources, i10, theme);
        if (colorStateListM78407l == null) {
            return b.m78414b(resources, i10, theme);
        }
        m78396a(dVar, i10, colorStateListM78407l, theme);
        return colorStateListM78407l;
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m78401f(Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return a.m78411a(resources, i10, theme);
    }

    /* JADX INFO: renamed from: g */
    public static Drawable m78402g(Resources resources, int i10, int i11, Resources.Theme theme) throws Resources.NotFoundException {
        return a.m78412b(resources, i10, i11, theme);
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m78403h(Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m78409n(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: i */
    public static Typeface m78404i(Context context, int i10, TypedValue typedValue, int i11, e eVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m78409n(context, i10, typedValue, i11, eVar, null, true, false);
    }

    /* JADX INFO: renamed from: j */
    public static void m78405j(Context context, int i10, e eVar, Handler handler) throws Resources.NotFoundException {
        C18595i.m90007g(eVar);
        if (context.isRestricted()) {
            eVar.m78418c(-4, handler);
        } else {
            m78409n(context, i10, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static TypedValue m78406k() {
        ThreadLocal<TypedValue> threadLocal = f81981a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: l */
    public static ColorStateList m78407l(Resources resources, int i10, Resources.Theme theme) {
        if (m78408m(resources, i10)) {
            return null;
        }
        try {
            return C15177c.m78348a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m78408m(Resources resources, int i10) {
        TypedValue typedValueM78406k = m78406k();
        resources.getValue(i10, typedValueM78406k, true);
        int i11 = typedValueM78406k.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: n */
    public static Typeface m78409n(Context context, int i10, TypedValue typedValue, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceM78410o = m78410o(context, resources, typedValue, i10, i11, eVar, handler, z10, z11);
        if (typefaceM78410o != null || eVar != null || z11) {
            return typefaceM78410o;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX INFO: renamed from: o */
    public static Typeface m78410o(Context context, Resources resources, TypedValue typedValue, int i10, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (eVar != null) {
                eVar.m78418c(-3, handler);
            }
            return null;
        }
        Typeface typefaceM80170g = C15616k.m80170g(resources, i10, string, typedValue.assetCookie, i11);
        if (typefaceM80170g != null) {
            if (eVar != null) {
                eVar.m78419d(typefaceM80170g, handler);
            }
            return typefaceM80170g;
        }
        if (z11) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceM80168e = C15616k.m80168e(context, resources, i10, string, typedValue.assetCookie, i11);
                if (eVar != null) {
                    if (typefaceM80168e != null) {
                        eVar.m78419d(typefaceM80168e, handler);
                        return typefaceM80168e;
                    }
                    eVar.m78418c(-3, handler);
                }
                return typefaceM80168e;
            }
            C15179e.b bVarM78369b = C15179e.m78369b(resources.getXml(i10), resources);
            if (bVarM78369b == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (eVar != null) {
                    eVar.m78418c(-3, handler);
                }
                return null;
            }
            try {
                return C15616k.m80167d(context, bVarM78369b, resources, i10, string, typedValue.assetCookie, i11, eVar, handler, z10);
            } catch (IOException e10) {
                e = e10;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                if (eVar != null) {
                    eVar.m78418c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e11) {
                e = e11;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e);
                if (eVar != null) {
                    eVar.m78418c(-3, handler);
                }
                return null;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (XmlPullParserException e13) {
            e = e13;
        }
    }
}
