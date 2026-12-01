package p490n6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: n6.u */
/* JADX INFO: loaded from: classes.dex */
public final class C16427u {
    /* JADX INFO: renamed from: a */
    public static final Drawable m82654a(InterfaceC16420n interfaceC16420n, Resources resources) {
        if (interfaceC16420n instanceof C16413i) {
            return ((C16413i) interfaceC16420n).m82601c();
        }
        return interfaceC16420n instanceof C16397a ? new BitmapDrawable(resources, ((C16397a) interfaceC16420n).m82559c()) : new C16421o(interfaceC16420n);
    }

    /* JADX INFO: renamed from: b */
    public static final C16397a m82655b(Bitmap bitmap, boolean z10) {
        return new C16397a(bitmap, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC16420n m82656c(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? m82657d(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new C16413i(drawable, false);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C16397a m82657d(Bitmap bitmap, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m82655b(bitmap, z10);
    }
}
