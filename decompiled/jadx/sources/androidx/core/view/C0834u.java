package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.core.view.u */
/* JADX INFO: loaded from: classes.dex */
public class C0834u {

    /* JADX INFO: renamed from: a */
    public static boolean f3848a = false;

    /* JADX INFO: renamed from: b */
    public static Method f3849b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f3850c = false;

    /* JADX INFO: renamed from: d */
    public static Field f3851d;

    /* JADX INFO: renamed from: androidx.core.view.u$a */
    public interface a {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4304a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f3848a) {
            try {
                f3849b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f3848a = true;
        }
        Method method = f3849b;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4305b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m4304a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C0762c1.m4006i(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4306c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerM4309f = m4309f(dialog);
        if (onKeyListenerM4309f != null && onKeyListenerM4309f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C0762c1.m4006i(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4307d(View view, KeyEvent keyEvent) {
        return C0762c1.m4008j(view, keyEvent);
    }

    @SuppressLint({"LambdaLast"})
    /* JADX INFO: renamed from: e */
    public static boolean m4308e(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return aVar.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m4305b((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m4306c((Dialog) callback, keyEvent);
        }
        return (view != null && C0762c1.m4006i(view, keyEvent)) || aVar.superDispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: f */
    public static DialogInterface.OnKeyListener m4309f(Dialog dialog) {
        if (!f3850c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f3851d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3850c = true;
        }
        Field field = f3851d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
