package p789zl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import com.umeng.analytics.pro.C11869f;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: zl.g */
/* JADX INFO: loaded from: classes5.dex */
public class C21289g {
    /* JADX INFO: renamed from: a */
    public static Bitmap m99202a(Context context, Uri uri, int i10, int i11) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i12 = 1;
        options.inJustDecodeBounds = true;
        m99204c(context, uri, options);
        for (int i13 = 0; i13 < Integer.MAX_VALUE; i13++) {
            int i14 = options.outWidth;
            if (i14 / i12 <= i10 || i14 / i12 <= ((double) i10) * 1.4d) {
                int i15 = options.outHeight;
                if (i15 / i12 <= i11 || i15 / i12 <= ((double) i11) * 1.4d) {
                    break;
                }
            }
            i12++;
        }
        options.inSampleSize = i12;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        try {
            return m99203b(context, uri, options);
        } catch (Throwable th2) {
            Log.e("TAG", C11869f.f67394U + th2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static Bitmap m99203b(Context context, Uri uri, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamOpenInputStream;
        StringBuilder sb2;
        InputStream inputStream = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        Bitmap bitmapDecodeStream = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme)) {
            if ("android.resource".equals(scheme)) {
                Log.e("readBitmapData", "Unable to close content: " + uri);
                return null;
            }
            Log.e("readBitmapData", "Unable to close content: " + uri);
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            sb2 = new StringBuilder("Unable to close content: ");
                            sb2.append(uri);
                            Log.e("readBitmapData", sb2.toString(), e);
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    Log.e("readBitmapData", "Unable to open content: " + uri, e);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            sb2 = new StringBuilder("Unable to close content: ");
                            sb2.append(uri);
                            Log.e("readBitmapData", sb2.toString(), e);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e13) {
                        Log.e("readBitmapData", "Unable to close content: " + uri, e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: renamed from: c */
    public static void m99204c(Context context, Uri uri, BitmapFactory.Options options) throws Throwable {
        StringBuilder sb2;
        if (uri == null) {
            return;
        }
        String scheme = uri.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme)) {
            if ("android.resource".equals(scheme)) {
                Log.e("readBitmapScale", "Unable to close content: " + uri);
                return;
            } else {
                Log.e("readBitmapScale", "Unable to close content: " + uri);
                return;
            }
        }
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            sb2 = new StringBuilder("Unable to close content: ");
                            sb2.append(uri);
                            Log.e("readBitmapScale", sb2.toString(), e);
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    inputStream = inputStreamOpenInputStream;
                    Log.w("readBitmapScale", "Unable to open content: " + uri, e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            sb2 = new StringBuilder("Unable to close content: ");
                            sb2.append(uri);
                            Log.e("readBitmapScale", sb2.toString(), e);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e13) {
                            Log.e("readBitmapScale", "Unable to close content: " + uri, e13);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e14) {
            e = e14;
        }
    }
}
