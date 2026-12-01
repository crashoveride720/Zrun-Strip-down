package p791zo;

import android.os.Build;
import bo.AbstractC2010a;
import bo.InterfaceC2018i;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p766yo.InterfaceC20863k0;

/* JADX INFO: renamed from: zo.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C21373b extends AbstractC2010a implements InterfaceC20863k0 {
    private volatile Object _preHandler;

    public C21373b() {
        super(InterfaceC20863k0.f102079o1);
        this._preHandler = this;
    }

    @Override // p766yo.InterfaceC20863k0
    /* JADX INFO: renamed from: A0 */
    public void mo11678A0(InterfaceC2018i interfaceC2018i, Throwable th2) {
        if (Build.VERSION.SDK_INT < 28) {
            Method methodM99585w1 = m99585w1();
            Object objInvoke = methodM99585w1 != null ? methodM99585w1.invoke(null, null) : null;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final Method m99585w1() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }
}
