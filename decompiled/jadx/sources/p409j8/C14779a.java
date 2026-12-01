package p409j8;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.blankj.utilcode.util.C8196h;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: j8.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14779a {

    /* JADX INFO: renamed from: a */
    public static List<Field> f80531a;

    /* JADX INFO: renamed from: j8.a$a */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C14779a.m76613g();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m76608b(Resources resources, float f10) {
        resources.getDisplayMetrics().xdpi = f10;
        C8196h.m43469a().getResources().getDisplayMetrics().xdpi = f10;
        m76610d(resources, f10);
    }

    /* JADX INFO: renamed from: c */
    public static void m76609c(Resources resources, float f10) {
        Iterator<Field> it = f80531a.iterator();
        while (it.hasNext()) {
            try {
                DisplayMetrics displayMetrics = (DisplayMetrics) it.next().get(resources);
                if (displayMetrics != null) {
                    displayMetrics.xdpi = f10;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m76610d(Resources resources, float f10) {
        if (f80531a != null) {
            m76609c(resources, f10);
            return;
        }
        f80531a = new ArrayList();
        Class<?> superclass = resources.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    DisplayMetrics displayMetricsM76611e = m76611e(resources, field);
                    if (displayMetricsM76611e != null) {
                        f80531a.add(field);
                        displayMetricsM76611e.xdpi = f10;
                    }
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return;
            } else {
                declaredFields = superclass.getDeclaredFields();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static DisplayMetrics m76611e(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Runnable m76612f() {
        return new a();
    }

    /* JADX INFO: renamed from: g */
    public static void m76613g() {
        m76608b(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }
}
