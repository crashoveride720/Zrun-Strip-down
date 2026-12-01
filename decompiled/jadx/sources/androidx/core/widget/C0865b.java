package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: renamed from: androidx.core.widget.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0865b {

    /* JADX INFO: renamed from: androidx.core.widget.b$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m4379a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* JADX INFO: renamed from: b */
        public static void m4380b(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Drawable m4376a(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    /* JADX INFO: renamed from: b */
    public static void m4377b(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        a.m4379a(checkedTextView, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    public static void m4378c(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        a.m4380b(checkedTextView, mode);
    }
}
