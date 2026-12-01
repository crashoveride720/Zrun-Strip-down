package com.github.gzuliyujiang.imagepicker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.baidu.p055ar.npc.C3389a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import p383i2.C14461a;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8514d {

    /* JADX INFO: renamed from: a */
    public static final Rect f41508a = new Rect();

    /* JADX INFO: renamed from: b */
    public static final RectF f41509b = new RectF();

    /* JADX INFO: renamed from: c */
    public static final RectF f41510c = new RectF();

    /* JADX INFO: renamed from: d */
    public static final float[] f41511d = new float[6];

    /* JADX INFO: renamed from: e */
    public static final float[] f41512e = new float[6];

    /* JADX INFO: renamed from: f */
    public static int f41513f;

    /* JADX INFO: renamed from: g */
    public static Pair<String, WeakReference<Bitmap>> f41514g;

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Bitmap f41515a;

        /* JADX INFO: renamed from: b */
        public final int f41516b;

        public a(Bitmap bitmap, int i10) {
            this.f41515a = bitmap;
            this.f41516b = i10;
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Bitmap f41517a;

        /* JADX INFO: renamed from: b */
        public final int f41518b;

        public b(Bitmap bitmap, int i10) {
            this.f41517a = bitmap;
            this.f41518b = i10;
        }
    }

    /* JADX INFO: renamed from: A */
    public static b m44871A(Bitmap bitmap, Context context, Uri uri) {
        try {
            File fileM44889o = m44889o(context, uri);
            if (fileM44889o.exists()) {
                return m44872B(bitmap, new C14461a(fileM44889o.getAbsolutePath()));
            }
        } catch (Exception unused) {
        }
        return new b(bitmap, 0);
    }

    /* JADX INFO: renamed from: B */
    public static b m44872B(Bitmap bitmap, C14461a c14461a) {
        int i10;
        int iM75640m = c14461a.m75640m("Orientation", 1);
        if (iM75640m == 3) {
            i10 = 180;
        } else if (iM75640m != 6) {
            i10 = iM75640m != 8 ? 0 : 270;
        } else {
            i10 = 90;
        }
        return new b(bitmap, i10);
    }

    /* JADX INFO: renamed from: C */
    public static Bitmap m44873C(Bitmap bitmap, int i10) {
        if (i10 <= 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: D */
    public static void m44874D(Context context, Bitmap bitmap, Uri uri, Bitmap.CompressFormat compressFormat, int i10) throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            bitmap.compress(compressFormat, i10, outputStreamOpenOutputStream);
        } finally {
            m44877c(outputStreamOpenOutputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m44875a(int i10, int i11) {
        if (f41513f == 0) {
            f41513f = m44890p();
        }
        int i12 = 1;
        if (f41513f <= 0) {
            return 1;
        }
        while (true) {
            int i13 = i11 / i12;
            int i14 = f41513f;
            if (i13 <= i14 && i10 / i12 <= i14) {
                return i12;
            }
            i12 *= 2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m44876b(int i10, int i11, int i12, int i13) {
        int i14 = 1;
        if (i11 <= i13 && i10 <= i12) {
            return 1;
        }
        while ((i11 / 2) / i14 > i13 && (i10 / 2) / i14 > i12) {
            i14 *= 2;
        }
        return i14;
    }

    /* JADX INFO: renamed from: c */
    public static void m44877c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static a m44878d(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16) {
        int i17 = 1;
        Context context2 = context;
        while (true) {
            try {
                return m44879e(context2, uri, fArr, i10, i11, i12, z10, i13, i14, i15, i16, i17);
            } catch (OutOfMemoryError e10) {
                int i18 = i17 * 2;
                if (i18 > 16) {
                    StringBuilder sb2 = new StringBuilder("Failed to handle OOM by sampling (");
                    sb2.append(i18);
                    sb2.append("): ");
                    sb2.append(uri);
                    String message = e10.getMessage();
                    sb2.append("\r\n");
                    sb2.append(message);
                    throw new RuntimeException(sb2.toString(), e10);
                }
                i17 = i18;
                context2 = context;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static a m44879e(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, int i17) throws Throwable {
        int i18;
        OutOfMemoryError outOfMemoryError;
        Rect rectM44894t = m44894t(fArr, i11, i12, z10, i13, i14);
        int iWidth = i15 > 0 ? i15 : rectM44894t.width();
        int iHeight = i16 > 0 ? i16 : rectM44894t.height();
        Bitmap bitmap = null;
        int i19 = iWidth;
        try {
            a aVarM44887m = m44887m(context, uri, rectM44894t, i19, iHeight, i17);
            try {
                bitmap = aVarM44887m.f41515a;
                i18 = aVarM44887m.f41516b;
            } catch (Exception unused) {
                i18 = 1;
            }
        } catch (Exception unused2) {
            rectM44894t = rectM44894t;
            iWidth = i19;
        }
        if (bitmap == null) {
            return m44880f(context, uri, fArr, i10, z10, i13, i14, i17, rectM44894t, iWidth, iHeight);
        }
        try {
            Bitmap bitmapM44873C = m44873C(bitmap, i10);
            try {
                if (i10 % 90 != 0) {
                    bitmapM44873C = m44883i(bitmapM44873C, fArr, rectM44894t, i10, z10, i13, i14);
                }
                return new a(bitmapM44873C, i18);
            } catch (OutOfMemoryError e10) {
                outOfMemoryError = e10;
                bitmap = bitmapM44873C;
                if (bitmap == null) {
                    throw outOfMemoryError;
                }
                bitmap.recycle();
                throw outOfMemoryError;
            }
        } catch (OutOfMemoryError e11) {
            outOfMemoryError = e11;
        }
    }

    /* JADX INFO: renamed from: f */
    public static a m44880f(Context context, Uri uri, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, Rect rect, int i14, int i15) {
        Bitmap bitmapM44882h = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int iM44876b = m44876b(rect.width(), rect.height(), i14, i15) * i13;
            options.inSampleSize = iM44876b;
            Bitmap bitmapM44884j = m44884j(context.getContentResolver(), uri, options);
            if (bitmapM44884j != null) {
                try {
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                    for (int i16 = 0; i16 < length; i16++) {
                        fArr2[i16] = fArr2[i16] / options.inSampleSize;
                    }
                    bitmapM44882h = m44882h(bitmapM44884j, fArr2, i10, z10, i11, i12, 1.0f);
                    if (bitmapM44882h != bitmapM44884j) {
                        bitmapM44884j.recycle();
                    }
                } catch (Throwable th2) {
                    bitmapM44884j.recycle();
                    throw th2;
                }
            }
            return new a(bitmapM44882h, iM44876b);
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder("Failed to load sampled bitmap: ");
            sb2.append(uri);
            String message = e10.getMessage();
            sb2.append("\r\n");
            sb2.append(message);
            throw new RuntimeException(sb2.toString(), e10);
        } catch (OutOfMemoryError e11) {
            if (bitmapM44882h == null) {
                throw e11;
            }
            bitmapM44882h.recycle();
            throw e11;
        }
    }

    /* JADX INFO: renamed from: g */
    public static a m44881g(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12) {
        int i13 = 1;
        while (true) {
            Bitmap bitmap2 = bitmap;
            float[] fArr2 = fArr;
            int i14 = i10;
            boolean z11 = z10;
            int i15 = i11;
            int i16 = i12;
            try {
                return new a(m44882h(bitmap2, fArr2, i14, z11, i15, i16, 1.0f / i13), i13);
            } catch (OutOfMemoryError e10) {
                i13 *= 2;
                if (i13 > 8) {
                    throw e10;
                }
                bitmap = bitmap2;
                fArr = fArr2;
                i10 = i14;
                z10 = z11;
                i11 = i15;
                i12 = i16;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static Bitmap m44882h(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, float f10) {
        Rect rectM44894t = m44894t(fArr, bitmap.getWidth(), bitmap.getHeight(), z10, i11, i12);
        Matrix matrix = new Matrix();
        matrix.setScale(f10, f10);
        matrix.postRotate(i10, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rectM44894t.left, rectM44894t.top, rectM44894t.width(), rectM44894t.height(), matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            bitmapCreateBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        return i10 % 90 != 0 ? m44883i(bitmap2, fArr, rectM44894t, i10, z10, i11, i12) : bitmap2;
    }

    /* JADX INFO: renamed from: i */
    public static Bitmap m44883i(Bitmap bitmap, float[] fArr, Rect rect, int i10, boolean z10, int i11, int i12) {
        int iAbs;
        int iAbs2;
        int iAbs3;
        if (i10 % 90 == 0) {
            return bitmap;
        }
        double radians = Math.toRadians(i10);
        int i13 = (i10 < 90 || (i10 > 180 && i10 < 270)) ? rect.left : rect.right;
        int iAbs4 = 0;
        int i14 = 0;
        while (true) {
            if (i14 >= fArr.length) {
                iAbs = 0;
                iAbs2 = 0;
                iAbs3 = 0;
                break;
            }
            float f10 = fArr[i14];
            if (f10 >= i13 - 1 && f10 <= i13 + 1) {
                int i15 = i14 + 1;
                iAbs4 = (int) Math.abs(Math.sin(radians) * ((double) (rect.bottom - fArr[i15])));
                iAbs2 = (int) Math.abs(Math.cos(radians) * ((double) (fArr[i15] - rect.top)));
                iAbs3 = (int) Math.abs(((double) (fArr[i15] - rect.top)) / Math.sin(radians));
                iAbs = (int) Math.abs(((double) (rect.bottom - fArr[i15])) / Math.cos(radians));
                break;
            }
            i14 += 2;
        }
        rect.set(iAbs4, iAbs2, iAbs3 + iAbs4, iAbs + iAbs2);
        if (z10) {
            m44888n(rect, i11, i12);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: j */
    public static Bitmap m44884j(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) throws FileNotFoundException {
        do {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, f41508a, options);
                    m44877c(inputStreamOpenInputStream);
                    return bitmapDecodeStream;
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    m44877c(inputStreamOpenInputStream);
                }
            } catch (Throwable th2) {
                m44877c(inputStreamOpenInputStream);
                throw th2;
            }
        } while (options.inSampleSize <= 512);
        C3389a.m14818a("Failed to decode image: ", uri);
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static BitmapFactory.Options m44885k(ContentResolver contentResolver, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, f41508a, options);
                options.inJustDecodeBounds = false;
                m44877c(inputStreamOpenInputStream);
                return options;
            } catch (Throwable th2) {
                th = th2;
                m44877c(inputStreamOpenInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static a m44886l(Context context, Uri uri, int i10, int i11) throws Throwable {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            BitmapFactory.Options optionsM44885k = m44885k(contentResolver, uri);
            optionsM44885k.inSampleSize = Math.max(m44876b(optionsM44885k.outWidth, optionsM44885k.outHeight, i10, i11), m44875a(optionsM44885k.outWidth, optionsM44885k.outHeight));
            return new a(m44884j(contentResolver, uri, optionsM44885k), optionsM44885k.inSampleSize);
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder("Failed to load sampled bitmap: ");
            sb2.append(uri);
            String message = e10.getMessage();
            sb2.append("\r\n");
            sb2.append(message);
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX INFO: renamed from: m */
    public static a m44887m(Context context, Uri uri, Rect rect, int i10, int i11, int i12) throws Throwable {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int i13;
        InputStream inputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i12 * m44876b(rect.width(), rect.height(), i10, i11);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                do {
                    try {
                        try {
                            a aVar = new a(bitmapRegionDecoderNewInstance.decodeRegion(rect, options), options.inSampleSize);
                            m44877c(inputStreamOpenInputStream);
                            bitmapRegionDecoderNewInstance.recycle();
                            return aVar;
                        } catch (OutOfMemoryError unused) {
                            i13 = options.inSampleSize * 2;
                            options.inSampleSize = i13;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        inputStream = inputStreamOpenInputStream;
                        try {
                            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e.getMessage(), e);
                        } catch (Throwable th2) {
                            th = th2;
                            m44877c(inputStream);
                            if (bitmapRegionDecoderNewInstance != null) {
                                bitmapRegionDecoderNewInstance.recycle();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStreamOpenInputStream;
                        m44877c(inputStream);
                        if (bitmapRegionDecoderNewInstance != null) {
                            bitmapRegionDecoderNewInstance.recycle();
                        }
                        throw th;
                    }
                } while (i13 <= 512);
                m44877c(inputStreamOpenInputStream);
                if (bitmapRegionDecoderNewInstance != null) {
                    bitmapRegionDecoderNewInstance.recycle();
                }
                return new a(null, 1);
            } catch (Exception e11) {
                e = e11;
                bitmapRegionDecoderNewInstance = null;
            } catch (Throwable th4) {
                th = th4;
                bitmapRegionDecoderNewInstance = null;
            }
        } catch (Exception e12) {
            e = e12;
            bitmapRegionDecoderNewInstance = null;
        } catch (Throwable th5) {
            th = th5;
            bitmapRegionDecoderNewInstance = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m44888n(Rect rect, int i10, int i11) {
        if (i10 != i11 || rect.width() == rect.height()) {
            return;
        }
        if (rect.height() > rect.width()) {
            rect.bottom -= rect.height() - rect.width();
        } else {
            rect.right -= rect.width() - rect.height();
        }
    }

    /* JADX INFO: renamed from: o */
    public static File m44889o(Context context, Uri uri) {
        File file = new File(uri.getPath());
        if (!file.exists()) {
            Cursor cursorQuery = null;
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    cursorQuery.moveToFirst();
                    file = new File(cursorQuery.getString(columnIndexOrThrow));
                }
                return file;
            } catch (Exception unused) {
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: p */
    public static int m44890p() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            int[] iArr = new int[1];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
            int i10 = iArr[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i10, iArr);
            int[] iArr2 = new int[1];
            int i11 = 0;
            for (int i12 = 0; i12 < iArr[0]; i12++) {
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i12], 12332, iArr2);
                int i13 = iArr2[0];
                if (i11 < i13) {
                    i11 = i13;
                }
            }
            egl10.eglTerminate(eGLDisplayEglGetDisplay);
            return Math.max(i11, 2048);
        } catch (Exception unused) {
            return 2048;
        }
    }

    /* JADX INFO: renamed from: q */
    public static float m44891q(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    /* JADX INFO: renamed from: r */
    public static float m44892r(float[] fArr) {
        return (m44897w(fArr) + m44896v(fArr)) / 2.0f;
    }

    /* JADX INFO: renamed from: s */
    public static float m44893s(float[] fArr) {
        return (m44891q(fArr) + m44898x(fArr)) / 2.0f;
    }

    /* JADX INFO: renamed from: t */
    public static Rect m44894t(float[] fArr, int i10, int i11, boolean z10, int i12, int i13) {
        Rect rect = new Rect(Math.round(Math.max(LlmConfig.TEMPERATURE_MIN, m44896v(fArr))), Math.round(Math.max(LlmConfig.TEMPERATURE_MIN, m44898x(fArr))), Math.round(Math.min(i10, m44897w(fArr))), Math.round(Math.min(i11, m44891q(fArr))));
        if (z10) {
            m44888n(rect, i12, i13);
        }
        return rect;
    }

    /* JADX INFO: renamed from: u */
    public static float m44895u(float[] fArr) {
        return m44891q(fArr) - m44898x(fArr);
    }

    /* JADX INFO: renamed from: v */
    public static float m44896v(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    /* JADX INFO: renamed from: w */
    public static float m44897w(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    /* JADX INFO: renamed from: x */
    public static float m44898x(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    /* JADX INFO: renamed from: y */
    public static float m44899y(float[] fArr) {
        return m44897w(fArr) - m44896v(fArr);
    }

    /* JADX INFO: renamed from: z */
    public static Bitmap m44900z(Bitmap bitmap, int i10, int i11, CropImageView.EnumC8506g enumC8506g) {
        Bitmap bitmapCreateScaledBitmap;
        if (i10 > 0 && i11 > 0) {
            try {
                CropImageView.EnumC8506g enumC8506g2 = CropImageView.EnumC8506g.RESIZE_FIT;
                if (enumC8506g == enumC8506g2 || enumC8506g == CropImageView.EnumC8506g.RESIZE_INSIDE || enumC8506g == CropImageView.EnumC8506g.RESIZE_EXACT) {
                    if (enumC8506g == CropImageView.EnumC8506g.RESIZE_EXACT) {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, false);
                    } else {
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float fMax = Math.max(width / i10, height / i11);
                        bitmapCreateScaledBitmap = (fMax > 1.0f || enumC8506g == enumC8506g2) ? Bitmap.createScaledBitmap(bitmap, (int) (width / fMax), (int) (height / fMax), false) : null;
                    }
                    if (bitmapCreateScaledBitmap != null) {
                        if (bitmapCreateScaledBitmap != bitmap) {
                            bitmap.recycle();
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }
            } catch (Exception e10) {
                Log.w("AIC", "Failed to resize cropped image, return bitmap before resize", e10);
            }
        }
        return bitmap;
    }
}
