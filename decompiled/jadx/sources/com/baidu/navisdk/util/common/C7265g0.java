package com.baidu.navisdk.util.common;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7265g0 {

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.g0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f34714a = null;

        /* JADX INFO: renamed from: b */
        public Bitmap f34715b = null;

        public String toString() {
            return "PicProcessResInfo{filePath='" + this.f34714a + "'}";
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m38083a(ContentResolver contentResolver, Uri uri, int i10, int i11) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
        options.inJustDecodeBounds = false;
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i12 > i13) {
            i13 = i12;
            i12 = i13;
        }
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        int iMin = (i12 <= i10 || i13 <= i11) ? 1 : Math.min((int) Math.round((((double) i12) * 1.0d) / ((double) i10)), (int) Math.round((((double) i13) * 1.0d) / ((double) i11)));
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PicDialog", "compressBitmap() be=" + iMin);
        }
        int i14 = iMin > 0 ? iMin : 1;
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream.close();
        }
        options.inSampleSize = i14;
        InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
        if (inputStreamOpenInputStream2 != null) {
            inputStreamOpenInputStream2.close();
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: renamed from: a */
    public static a m38087a(ContentResolver contentResolver, Uri uri, String str) throws Exception {
        a aVar = new a();
        Bitmap bitmapM38084a = m38084a(m38083a(contentResolver, uri, ScreenUtil.SCREEN_SIZE_Y_LARGE, 800), m38082a(str));
        String strM38090a = m38090a(bitmapM38084a);
        aVar.f34715b = bitmapM38084a;
        aVar.f34714a = strM38090a;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static a m38086a(ContentResolver contentResolver, Uri uri) throws Exception {
        a aVar = new a();
        Bitmap bitmapM38083a = m38083a(contentResolver, uri, ScreenUtil.SCREEN_SIZE_Y_LARGE, 800);
        String strM38090a = m38090a(bitmapM38083a);
        aVar.f34715b = bitmapM38083a;
        aVar.f34714a = strM38090a;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static a m38088a(ContentResolver contentResolver, Uri uri, String str, int i10, int i11) throws Exception {
        a aVar = new a();
        Bitmap bitmapM38084a = m38084a(m38083a(contentResolver, uri, i10, i11), m38082a(str));
        aVar.f34714a = m38090a(bitmapM38084a);
        if (bitmapM38084a != null && bitmapM38084a.isRecycled()) {
            bitmapM38084a.recycle();
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m38090a(Bitmap bitmap) throws Throwable {
        if (bitmap == null) {
            return null;
        }
        String strM38089a = m38089a();
        m38092a(strM38089a, bitmap);
        return strM38089a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m38092a(String str, Bitmap bitmap) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        if (bitmap == null || TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.createNewFile();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return true;
            } catch (Throwable th3) {
                th2 = th3;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38091a(Bitmap bitmap, String str, String str2) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return m38092a(str + WatchConstant.FAT_FS_ROOT + str2, bitmap);
    }

    /* JADX INFO: renamed from: a */
    private static int m38082a(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Bitmap m38084a(Bitmap bitmap, int i10) {
        Bitmap bitmap2;
        Bitmap bitmapCreateBitmap;
        if (i10 == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        try {
            bitmap2 = bitmap;
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (OutOfMemoryError e10) {
                e = e10;
                e.printStackTrace();
                bitmapCreateBitmap = null;
            }
        } catch (OutOfMemoryError e11) {
            e = e11;
            bitmap2 = bitmap;
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = bitmap2;
        }
        if (bitmap2 != bitmapCreateBitmap) {
            bitmap2.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m38085a(Bitmap bitmap, int i10, int i11) {
        float f10;
        float f11;
        if (bitmap == null) {
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (height < i10 && width < i11) {
            return bitmap;
        }
        if (height > width) {
            f10 = i10;
            f11 = height;
        } else {
            f10 = i11;
            f11 = width;
        }
        float f12 = f10 / f11;
        Matrix matrix = new Matrix();
        matrix.postScale(f12, f12);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* JADX INFO: renamed from: a */
    private static String m38089a() {
        return C7285q0.m38240j().m38245b() + WatchConstant.FAT_FS_ROOT + new Object().hashCode();
    }
}
