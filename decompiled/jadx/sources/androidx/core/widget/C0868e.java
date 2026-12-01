package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: renamed from: androidx.core.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C0868e {

    /* JADX INFO: renamed from: androidx.core.widget.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ColorStateList m4403a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* JADX INFO: renamed from: b */
        public static PorterDuff.Mode m4404b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* JADX INFO: renamed from: c */
        public static void m4405c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static void m4406d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m4399a(ImageView imageView) {
        return a.m4403a(imageView);
    }

    /* JADX INFO: renamed from: b */
    public static PorterDuff.Mode m4400b(ImageView imageView) {
        return a.m4404b(imageView);
    }

    /* JADX INFO: renamed from: c */
    public static void m4401c(ImageView imageView, ColorStateList colorStateList) {
        a.m4405c(imageView, colorStateList);
    }

    /* JADX INFO: renamed from: d */
    public static void m4402d(ImageView imageView, PorterDuff.Mode mode) {
        a.m4406d(imageView, mode);
    }
}
