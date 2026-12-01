package p447l1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p426k1.C15179e;
import p592r1.C17971g;

/* JADX INFO: renamed from: l1.m */
/* JADX INFO: loaded from: classes.dex */
public class C15618m extends C15617l {

    /* JADX INFO: renamed from: g */
    public final Class<?> f83561g;

    /* JADX INFO: renamed from: h */
    public final Constructor<?> f83562h;

    /* JADX INFO: renamed from: i */
    public final Method f83563i;

    /* JADX INFO: renamed from: j */
    public final Method f83564j;

    /* JADX INFO: renamed from: k */
    public final Method f83565k;

    /* JADX INFO: renamed from: l */
    public final Method f83566l;

    /* JADX INFO: renamed from: m */
    public final Method f83567m;

    public C15618m() {
        Class<?> clsM80193u;
        Constructor<?> constructorM80194v;
        Method methodM80190r;
        Method methodM80191s;
        Method methodM80195w;
        Method methodM80189q;
        Method methodMo80192t;
        try {
            clsM80193u = m80193u();
            constructorM80194v = m80194v(clsM80193u);
            methodM80190r = m80190r(clsM80193u);
            methodM80191s = m80191s(clsM80193u);
            methodM80195w = m80195w(clsM80193u);
            methodM80189q = m80189q(clsM80193u);
            methodMo80192t = mo80192t(clsM80193u);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            clsM80193u = null;
            constructorM80194v = null;
            methodM80190r = null;
            methodM80191s = null;
            methodM80195w = null;
            methodM80189q = null;
            methodMo80192t = null;
        }
        this.f83561g = clsM80193u;
        this.f83562h = constructorM80194v;
        this.f83563i = methodM80190r;
        this.f83564j = methodM80191s;
        this.f83565k = methodM80195w;
        this.f83566l = methodM80189q;
        this.f83567m = methodMo80192t;
    }

    @Override // p447l1.C15617l, p447l1.C15621p
    /* JADX INFO: renamed from: a */
    public Typeface mo80178a(Context context, C15179e.c cVar, Resources resources, int i10) {
        if (!m80188p()) {
            return super.mo80178a(context, cVar, resources, i10);
        }
        Object objM80183k = m80183k();
        if (objM80183k == null) {
            return null;
        }
        C15179e.d[] dVarArrM78377a = cVar.m78377a();
        int length = dVarArrM78377a.length;
        int i11 = 0;
        while (i11 < length) {
            C15179e.d dVar = dVarArrM78377a[i11];
            Context context2 = context;
            if (!m80185m(context2, objM80183k, dVar.m78378a(), dVar.m78380c(), dVar.m78382e(), dVar.m78383f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.m78381d()))) {
                m80184l(objM80183k);
                return null;
            }
            i11++;
            context = context2;
        }
        if (m80187o(objM80183k)) {
            return mo80182i(objM80183k);
        }
        return null;
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: b */
    public Typeface mo80179b(Context context, CancellationSignal cancellationSignal, C17971g.b[] bVarArr, int i10) {
        Typeface typefaceMo80182i;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!m80188p()) {
            C17971g.b bVarM80201g = m80201g(bVarArr, i10);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarM80201g.m87621d(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(bVarM80201g.m87622e()).setItalic(bVarM80201g.m87623f()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapM80211f = C15622q.m80211f(context, bVarArr, cancellationSignal);
        Object objM80183k = m80183k();
        if (objM80183k == null) {
            return null;
        }
        int length = bVarArr.length;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            C17971g.b bVar = bVarArr[i11];
            ByteBuffer byteBuffer = mapM80211f.get(bVar.m87621d());
            if (byteBuffer == null) {
                obj = objM80183k;
            } else {
                boolean zM80186n = m80186n(objM80183k, byteBuffer, bVar.m87620c(), bVar.m87622e(), bVar.m87623f() ? 1 : 0);
                obj = objM80183k;
                if (!zM80186n) {
                    m80184l(obj);
                    return null;
                }
                z10 = true;
            }
            i11++;
            objM80183k = obj;
            z10 = z10;
        }
        Object obj2 = objM80183k;
        if (!z10) {
            m80184l(obj2);
            return null;
        }
        if (m80187o(obj2) && (typefaceMo80182i = mo80182i(obj2)) != null) {
            return Typeface.create(typefaceMo80182i, i10);
        }
        return null;
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ Typeface mo80180c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        return super.mo80180c(context, cancellationSignal, list, i10);
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: d */
    public Typeface mo80181d(Context context, Resources resources, int i10, String str, int i11) {
        if (!m80188p()) {
            return super.mo80181d(context, resources, i10, str, i11);
        }
        Object objM80183k = m80183k();
        if (objM80183k == null) {
            return null;
        }
        if (!m80185m(context, objM80183k, str, 0, -1, -1, null)) {
            m80184l(objM80183k);
            return null;
        }
        if (m80187o(objM80183k)) {
            return mo80182i(objM80183k);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Typeface mo80182i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f83561g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f83567m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m80183k() {
        try {
            return this.f83562h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m80184l(Object obj) {
        try {
            this.f83566l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m80185m(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f83563i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m80186n(Object obj, ByteBuffer byteBuffer, int i10, int i11, int i12) {
        try {
            return ((Boolean) this.f83564j.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Integer.valueOf(i12))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m80187o(Object obj) {
        try {
            return ((Boolean) this.f83565k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m80188p() {
        if (this.f83563i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f83563i != null;
    }

    /* JADX INFO: renamed from: q */
    public Method m80189q(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: r */
    public Method m80190r(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: s */
    public Method m80191s(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: t */
    public Method mo80192t(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: u */
    public Class<?> m80193u() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    /* JADX INFO: renamed from: v */
    public Constructor<?> m80194v(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(null);
    }

    /* JADX INFO: renamed from: w */
    public Method m80195w(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", null);
    }
}
