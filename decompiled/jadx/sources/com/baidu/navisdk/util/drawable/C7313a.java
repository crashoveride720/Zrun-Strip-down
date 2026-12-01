package com.baidu.navisdk.util.drawable;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.baidu.navisdk.util.cache.C7250a;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drawable.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7313a {

    /* JADX INFO: renamed from: a */
    private static boolean f34880a = false;

    /* JADX INFO: renamed from: b */
    public static C7250a f34881b;

    /* JADX INFO: renamed from: c */
    private static final String f34882c = C7285q0.m38240j().m38245b() + "/ImageCache/ugcurliview";

    /* JADX INFO: renamed from: a */
    private static Drawable m38398a(Bitmap bitmap, int i10, int i11, boolean z10) {
        Bitmap bitmap2;
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        float width = i10 / bitmap.getWidth();
        float height = i11 / bitmap.getHeight();
        if (z10) {
            if (height < width) {
                width = height;
            } else {
                height = width;
            }
        }
        matrix.postScale(width, height);
        try {
            bitmap2 = bitmap;
            try {
                return new BitmapDrawable(Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true));
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                return new BitmapDrawable(bitmap2);
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap2 = bitmap;
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m38399a() {
        try {
            if (!f34880a) {
                f34881b = new C7250a(f34882c, 80);
            }
            f34880a = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38400a(String str, ImageView imageView, boolean z10) {
        if (imageView == null || str == null) {
            return;
        }
        m38399a();
        Bitmap bitmapM37969c = f34881b.m37969c(str);
        if (z10) {
            imageView.setImageDrawable(m38398a(bitmapM37969c, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels(), true));
        } else {
            imageView.setBackgroundDrawable(new BitmapDrawable(bitmapM37969c));
        }
    }
}
