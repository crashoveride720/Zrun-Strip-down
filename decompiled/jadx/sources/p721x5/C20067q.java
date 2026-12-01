package p721x5;

import android.os.Build;
import android.webkit.WebView;
import com.baidu.p057b.p065d.C3573d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p667up.C19142a;

/* JADX INFO: renamed from: x5.q */
/* JADX INFO: loaded from: classes.dex */
public class C20067q {

    /* JADX INFO: renamed from: x5.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final InterfaceC20069s f99621a = C20067q.m95175a();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC20069s m95175a() {
        try {
            return new C20070t((WebViewProviderFactoryBoundaryInterface) C19142a.m92620a(WebViewProviderFactoryBoundaryInterface.class, m95176b()));
        } catch (ClassNotFoundException unused) {
            return new C20056f();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InvocationHandler m95176b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, m95178d()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC20069s m95177c() {
        return a.f99621a;
    }

    /* JADX INFO: renamed from: d */
    public static ClassLoader m95178d() {
        return Build.VERSION.SDK_INT >= 28 ? C20054d.m95165a() : m95179e().getClass().getClassLoader();
    }

    /* JADX INFO: renamed from: e */
    public static Object m95179e() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
