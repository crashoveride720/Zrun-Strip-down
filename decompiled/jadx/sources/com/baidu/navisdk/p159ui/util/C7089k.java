package com.baidu.navisdk.p159ui.util;

import android.R;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.k */
/* JADX INFO: loaded from: classes3.dex */
public class C7089k {
    /* JADX INFO: renamed from: a */
    public static boolean m37848a(TextView textView, int i10, String str, int i11) {
        if (i10 >= 0) {
            return new DynamicLayout(str, textView.getPaint(), i10, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding()).getLineCount() <= i11;
        }
        LogUtil.m37974e("UiUtil", "isTextFullDisplay viewWidth < 0");
        LogUtil.printCallStack();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m37849b(ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setImageBitmap(null);
                imageView.setBackgroundResource(R.color.transparent);
                imageView.setBackgroundDrawable(null);
            } catch (Exception e10) {
                LogUtil.m37974e("UIUtils", "releaseImageView Exception :" + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37846a(ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setImageBitmap(null);
                imageView.setBackgroundResource(R.color.transparent);
                imageView.setBackgroundDrawable(null);
            } catch (Exception e10) {
                LogUtil.m37974e("UIUtils", "releaseImageView Exception :" + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37847a(TextView textView, int i10, String str) {
        return ((float) i10) >= textView.getPaint().measureText(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m37843a(TextView textView, String str) {
        TextPaint paint = textView.getPaint();
        if (paint == null) {
            return -1;
        }
        return (int) paint.measureText(str);
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m37845a(Drawable drawable, float f10) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapM37844a = m37844a(drawable);
        Matrix matrix = new Matrix();
        matrix.postScale(f10, f10);
        return new BitmapDrawable((Resources) null, Bitmap.createBitmap(bitmapM37844a, 0, 0, intrinsicWidth, intrinsicHeight, matrix, true));
    }

    /* JADX INFO: renamed from: a */
    private static Bitmap m37844a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
