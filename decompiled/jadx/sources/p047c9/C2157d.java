package p047c9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.baidu.p055ar.npc.C3389a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: c9.d */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C2157d {

    /* JADX INFO: renamed from: a */
    public final Context f9799a;

    public C2157d(Context context) {
        this.f9799a = context;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2155b m9154c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e10) {
                m9155d(cls, e10);
            } catch (InstantiationException e11) {
                m9155d(cls, e11);
            } catch (NoSuchMethodException e12) {
                m9155d(cls, e12);
            } catch (InvocationTargetException e13) {
                m9155d(cls, e13);
            }
            if (objNewInstance instanceof InterfaceC2155b) {
                return (InterfaceC2155b) objNewInstance;
            }
            C3389a.m14818a("Expected instanceof GlideModule, but found: ", objNewInstance);
            return null;
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9155d(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo m9156a() throws PackageManager.NameNotFoundException {
        return this.f9799a.getPackageManager().getApplicationInfo(this.f9799a.getPackageName(), 128);
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC2155b> m9157b() {
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoM9156a = m9156a();
            if (applicationInfoM9156a != null && applicationInfoM9156a.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfoM9156a.metaData);
                }
                for (String str : applicationInfoM9156a.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoM9156a.metaData.get(str))) {
                        arrayList.add(m9154c(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                    return arrayList;
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
                return arrayList;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e10);
            }
        }
        return arrayList;
    }
}
