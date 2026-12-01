package p447l1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import com.baidu.p057b.p065d.C3573d;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p426k1.C15179e;

/* JADX INFO: renamed from: l1.l */
/* JADX INFO: loaded from: classes.dex */
public class C15617l extends C15621p {

    /* JADX INFO: renamed from: b */
    public static Class<?> f83556b = null;

    /* JADX INFO: renamed from: c */
    public static Constructor<?> f83557c = null;

    /* JADX INFO: renamed from: d */
    public static Method f83558d = null;

    /* JADX INFO: renamed from: e */
    public static Method f83559e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f83560f = false;

    /* JADX INFO: renamed from: h */
    public static boolean m80174h(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        m80176j();
        try {
            return ((Boolean) f83558d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private static Typeface m80175i(Object obj) throws NoSuchMethodException {
        m80176j();
        try {
            Object objNewInstance = Array.newInstance(f83556b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f83559e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m80176j() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f83560f) {
            return;
        }
        f83560f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f83557c = constructor;
        f83556b = cls;
        f83558d = method2;
        f83559e = method;
    }

    /* JADX INFO: renamed from: k */
    private static Object m80177k() throws NoSuchMethodException {
        m80176j();
        try {
            return f83557c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: a */
    public Typeface mo80178a(Context context, C15179e.c cVar, Resources resources, int i10) throws NoSuchMethodException {
        Object objM80177k = m80177k();
        for (C15179e.d dVar : cVar.m78377a()) {
            File fileM80209d = C15622q.m80209d(context);
            if (fileM80209d == null) {
                return null;
            }
            try {
                if (!C15622q.m80207b(fileM80209d, resources, dVar.m78379b())) {
                    return null;
                }
                if (!m80174h(objM80177k, fileM80209d.getPath(), dVar.m78382e(), dVar.m78383f())) {
                    return null;
                }
                fileM80209d.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM80209d.delete();
            }
        }
        return m80175i(objM80177k);
    }
}
