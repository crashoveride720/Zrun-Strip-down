package p791zo;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: zo.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C21379h {

    /* JADX INFO: renamed from: a */
    public static final AbstractC21378g f103412a;
    private static volatile Choreographer choreographer;

    static {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(new C21377f(m99591a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        f103412a = (AbstractC21378g) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m99591a(Looper looper, boolean z10) throws IllegalAccessException, InvocationTargetException {
        if (!z10) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        objInvoke.getClass();
        return (Handler) objInvoke;
    }
}
