package p646u1;

import android.annotation.SuppressLint;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: u1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18921b {
    @SuppressLint({"WrongConstant"})
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m91915a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m91916b(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setContentChangeTypes(i10);
    }
}
