package p398ik;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.util.Log;
import android.view.WindowManager;
import hk.AsyncTaskC14380b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executors;
import p310ek.InterfaceC13393b;

/* JADX INFO: renamed from: ik.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14634a {
    /* JADX INFO: renamed from: a */
    public static int m76181a(BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        int i14 = 1;
        if (i12 <= i11 && i13 <= i10) {
            return 1;
        }
        while (true) {
            if (i12 / i14 <= i11 && i13 / i14 <= i10) {
                return i14;
            }
            i14 *= 2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m76182b(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        int iSqrt = (int) Math.sqrt(Math.pow(point.x, 2.0d) + Math.pow(point.y, 2.0d));
        Canvas canvas = new Canvas();
        int iMin = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
        if (iMin > 0) {
            iSqrt = Math.min(iSqrt, iMin);
        }
        int iM76192b = C14636c.m76192b();
        if (iM76192b > 0) {
            iSqrt = Math.min(iSqrt, iM76192b);
        }
        Log.d("BitmapLoadUtils", "maxBitmapSize: " + iSqrt);
        return iSqrt;
    }

    /* JADX INFO: renamed from: c */
    public static void m76183c(Closeable closeable) {
        if (closeable == null || !(closeable instanceof Closeable)) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m76184d(Context context, Uri uri, Uri uri2, int i10, int i11, InterfaceC13393b interfaceC13393b) {
        new AsyncTaskC14380b(context, uri, uri2, i10, i11, interfaceC13393b).executeOnExecutor(Executors.newCachedThreadPool(), new Void[0]);
    }

    /* JADX INFO: renamed from: e */
    public static int m76185e(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m76186f(int i10) {
        return (i10 == 2 || i10 == 7 || i10 == 4 || i10 == 5) ? -1 : 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m76187g(Context context, Uri uri) {
        int iM76210c = 0;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return 0;
            }
            iM76210c = new C14639f(inputStreamOpenInputStream).m76210c();
            m76183c(inputStreamOpenInputStream);
            return iM76210c;
        } catch (IOException e10) {
            Log.e("BitmapLoadUtils", "getExifOrientation: " + uri.toString(), e10);
            return iM76210c;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Bitmap m76188h(Bitmap bitmap, Matrix matrix) {
        Bitmap bitmap2;
        try {
            bitmap2 = bitmap;
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                return !bitmap2.sameAs(bitmapCreateBitmap) ? bitmapCreateBitmap : bitmap2;
            } catch (OutOfMemoryError e10) {
                e = e10;
                Log.e("BitmapLoadUtils", "transformBitmap: ", e);
                return bitmap2;
            }
        } catch (OutOfMemoryError e11) {
            e = e11;
            bitmap2 = bitmap;
        }
    }
}
