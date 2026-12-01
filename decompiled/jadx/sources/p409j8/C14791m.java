package p409j8;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.blankj.utilcode.util.C8196h;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: j8.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C14791m {
    /* JADX INFO: renamed from: a */
    public static void m76660a(Activity activity) {
        m76661b(activity.getWindow());
    }

    /* JADX INFO: renamed from: b */
    public static void m76661b(Window window) {
        InputMethodManager inputMethodManager = (InputMethodManager) C8196h.m43469a().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        String[] strArr = {"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"};
        for (int i10 = 0; i10 < 4; i10++) {
            try {
                Field declaredField = InputMethodManager.class.getDeclaredField(strArr[i10]);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Object obj = declaredField.get(inputMethodManager);
                if ((obj instanceof View) && ((View) obj).getRootView() == window.getDecorView().getRootView()) {
                    declaredField.set(inputMethodManager, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m76662c(Activity activity) {
        if (activity == null) {
            return;
        }
        m76664e(activity.getWindow());
    }

    /* JADX INFO: renamed from: d */
    public static void m76663d(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) C8196h.m43469a().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: e */
    public static void m76664e(Window window) {
        if (window == null) {
            return;
        }
        View currentFocus = window.getCurrentFocus();
        if (currentFocus == null) {
            View decorView = window.getDecorView();
            View viewFindViewWithTag = decorView.findViewWithTag("keyboardTagView");
            if (viewFindViewWithTag == null) {
                viewFindViewWithTag = new EditText(window.getContext());
                viewFindViewWithTag.setTag("keyboardTagView");
                ((ViewGroup) decorView).addView(viewFindViewWithTag, 0, 0);
            }
            currentFocus = viewFindViewWithTag;
            currentFocus.requestFocus();
        }
        m76663d(currentFocus);
    }
}
