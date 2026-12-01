package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: androidx.core.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0866c {

    /* JADX INFO: renamed from: androidx.core.widget.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ColorStateList m4386a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* JADX INFO: renamed from: b */
        public static PorterDuff.Mode m4387b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* JADX INFO: renamed from: c */
        public static void m4388c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static void m4389d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.c$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Drawable m4390a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m4381a(CompoundButton compoundButton) {
        return b.m4390a(compoundButton);
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m4382b(CompoundButton compoundButton) {
        return a.m4386a(compoundButton);
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m4383c(CompoundButton compoundButton) {
        return a.m4387b(compoundButton);
    }

    /* JADX INFO: renamed from: d */
    public static void m4384d(CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m4388c(compoundButton, colorStateList);
    }

    /* JADX INFO: renamed from: e */
    public static void m4385e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m4389d(compoundButton, mode);
    }
}
