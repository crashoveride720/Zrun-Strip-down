package p456ld;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ld.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C15680b {

    /* JADX INFO: renamed from: a */
    public static Method f83770a;

    /* JADX INFO: renamed from: a */
    public static IBinder m80417a(Bundle bundle, String str) {
        return C15703m0.f83822a >= 18 ? bundle.getBinder(str) : m80418b(bundle, str);
    }

    /* JADX INFO: renamed from: b */
    public static IBinder m80418b(Bundle bundle, String str) {
        Method method = f83770a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f83770a = method2;
                method2.setAccessible(true);
                method = f83770a;
            } catch (NoSuchMethodException e10) {
                C15710s.m80715g("BundleUtil", "Failed to retrieve getIBinder method", e10);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            C15710s.m80715g("BundleUtil", "Failed to invoke getIBinder via reflection", e11);
            return null;
        }
    }
}
