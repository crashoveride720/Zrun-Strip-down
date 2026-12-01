package ag;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C10412w;

/* JADX INFO: renamed from: ag.i */
/* JADX INFO: loaded from: classes4.dex */
public class C0215i {
    /* JADX INFO: renamed from: a */
    public static C0211e m1002a(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? m1003b() : new C0212f();
        }
        return new C0217k();
    }

    /* JADX INFO: renamed from: b */
    public static C0211e m1003b() {
        return new C0217k();
    }

    /* JADX INFO: renamed from: c */
    public static C0213g m1004c() {
        return new C0213g();
    }

    /* JADX INFO: renamed from: d */
    public static void m1005d(View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof C0214h) {
            ((C0214h) background).m965a0(f10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1006e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C0214h) {
            m1007f(view, (C0214h) background);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1007f(View view, C0214h c0214h) {
        if (c0214h.m958S()) {
            c0214h.m969e0(C10412w.m60787f(view));
        }
    }
}
