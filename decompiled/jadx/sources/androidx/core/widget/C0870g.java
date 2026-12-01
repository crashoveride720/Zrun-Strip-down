package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: androidx.core.widget.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0870g {

    /* JADX INFO: renamed from: androidx.core.widget.g$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m4410a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }

        /* JADX INFO: renamed from: b */
        public static void m4411b(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4407a(PopupWindow popupWindow, boolean z10) {
        a.m4410a(popupWindow, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m4408b(PopupWindow popupWindow, int i10) {
        a.m4411b(popupWindow, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static void m4409c(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
        popupWindow.showAsDropDown(view, i10, i11, i12);
    }
}
