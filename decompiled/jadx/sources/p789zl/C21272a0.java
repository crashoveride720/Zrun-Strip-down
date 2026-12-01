package p789zl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.zijun.voicelib.llm.LlmConfig;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;
import p739xn.C20221e0;
import p739xn.C20230l;
import to.C18912h;

/* JADX INFO: renamed from: zl.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21272a0 {

    /* JADX INFO: renamed from: a */
    public static final C21272a0 f103067a = new C21272a0();

    /* JADX INFO: renamed from: zl.a0$a */
    public enum a {
        CROP_WIDTH,
        CROP_HEIGHT;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f103071d = C13782b.m73170a(m99151a());
    }

    /* JADX INFO: renamed from: zl.a0$b */
    public enum b {
        PNG,
        JPEG,
        WEBP;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f103076e = C13782b.m73170a(m99152a());
    }

    /* JADX INFO: renamed from: zl.a0$c */
    public enum c {
        FAST,
        STANDARD,
        HIGH;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f103081e = C13782b.m73170a(m99153a());
    }

    /* JADX INFO: renamed from: zl.a0$d */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103082a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f103083b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f103084c;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CROP_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CROP_HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f103082a = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[b.JPEG.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[b.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f103083b = iArr2;
            int[] iArr3 = new int[c.values().length];
            try {
                iArr3[c.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[c.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[c.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f103084c = iArr3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m99135b(C21272a0 c21272a0, String str, int i10, int i11, String str2, b bVar, c cVar, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i12 & 16) != 0) {
            bVar = b.PNG;
        }
        b bVar2 = bVar;
        if ((i12 & 32) != 0) {
            cVar = c.STANDARD;
        }
        return c21272a0.m99139a(str, i10, i11, str3, bVar2, cVar);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Bitmap m99136e(C21272a0 c21272a0, Bitmap bitmap, int i10, int i11, c cVar, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            cVar = c.STANDARD;
        }
        return c21272a0.m99141d(bitmap, i10, i11, cVar);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ String m99138k(C21272a0 c21272a0, String str, int i10, int i11, String str2, String str3, b bVar, int i12, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            str2 = null;
        }
        if ((i13 & 16) != 0) {
            str3 = null;
        }
        if ((i13 & 32) != 0) {
            bVar = b.PNG;
        }
        if ((i13 & 64) != 0) {
            i12 = 90;
        }
        return c21272a0.m99145j(str, i10, i11, str2, str3, bVar, i12);
    }

    /* JADX INFO: renamed from: a */
    public final String m99139a(String str, int i10, int i11, String str2, b bVar, c cVar) {
        Bitmap bitmapDecodeFile;
        b bVar2;
        str.getClass();
        bVar.getClass();
        cVar.getClass();
        try {
            if (!new File(str).exists() || (bitmapDecodeFile = BitmapFactory.decodeFile(str)) == null) {
                return null;
            }
            Bitmap bitmapM99141d = m99141d(bitmapDecodeFile, i10, i11, cVar);
            bitmapDecodeFile.recycle();
            if (bitmapM99141d == null) {
                return null;
            }
            if (str2 == null) {
                bVar2 = bVar;
                try {
                    str2 = m99143h(str, i10, i11, null, bVar2);
                } catch (Exception e10) {
                    e = e10;
                }
            } else {
                bVar2 = bVar;
            }
            boolean zM99146l = m99146l(bitmapM99141d, str2, bVar2, 100);
            bitmapM99141d.recycle();
            if (zM99146l) {
                return str2;
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m99140c(Bitmap bitmap, int i10, int i11, a aVar) {
        Rect rect;
        float f10 = i10 / i11;
        int i12 = d.f103082a[aVar.ordinal()];
        if (i12 == 1) {
            int height = (int) (bitmap.getHeight() * f10);
            int width = (bitmap.getWidth() - height) / 2;
            rect = new Rect(width, 0, height + width, bitmap.getHeight());
        } else {
            if (i12 != 2) {
                C16666h.m83504a();
                return null;
            }
            int width2 = (int) (bitmap.getWidth() / f10);
            int height2 = (bitmap.getHeight() - width2) / 2;
            rect = new Rect(0, height2, bitmap.getWidth(), width2 + height2);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        bitmapCreateBitmap.getClass();
        Bitmap bitmapM99148n = m99148n(bitmapCreateBitmap, i10, i11);
        if (!C15526s.m79938b(bitmapCreateBitmap, bitmapM99148n)) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapM99148n;
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap m99141d(Bitmap bitmap, int i10, int i11, c cVar) {
        Rect rect;
        bitmap.getClass();
        cVar.getClass();
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f10 = i10 / i11;
            float f11 = width;
            float f12 = height;
            if (f10 > f11 / f12) {
                int i12 = (int) (f11 / f10);
                int i13 = (height - i12) / 2;
                rect = new Rect(0, i13, width, i12 + i13);
            } else {
                int i14 = (int) (f12 * f10);
                int i15 = (width - i14) / 2;
                rect = new Rect(i15, 0, i14 + i15, height);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
            bitmapCreateBitmap.getClass();
            Bitmap bitmapM99147m = m99147m(bitmapCreateBitmap, i10, i11, cVar);
            if (bitmapCreateBitmap != bitmapM99147m) {
                bitmapCreateBitmap.recycle();
            }
            return bitmapM99147m;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Bitmap m99142f(Bitmap bitmap, int i10, int i11, float f10, float f11, c cVar, float f12, float f13, int i12) {
        bitmap.getClass();
        cVar.getClass();
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return null;
            }
            float fM91891c = C18912h.m91891c(f10, 0.1f);
            float fM91899k = C18912h.m91899k(f11, LlmConfig.TEMPERATURE_MIN, 1.0f);
            int iM91900l = C18912h.m91900l((int) (width * fM91891c), 1, height);
            int i13 = height - iM91900l;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, C18912h.m91900l((int) (i13 * fM91899k), 0, i13), width, iM91900l);
            bitmapCreateBitmap.getClass();
            float fM91899k2 = C18912h.m91899k(f12, 0.1f, 1.0f);
            float f14 = i10;
            int iM91892d = C18912h.m91892d((int) (f14 * fM91899k2), 1);
            float f15 = i11;
            int iM91892d2 = C18912h.m91892d((int) (fM91899k2 * f15), 1);
            try {
                Bitmap bitmapM99147m = m99147m(bitmapCreateBitmap, iM91892d, iM91892d2, cVar);
                if (bitmapM99147m != bitmapCreateBitmap) {
                    bitmapCreateBitmap.recycle();
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap2.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                canvas.drawColor(i12);
                float fMin = Math.min(iM91892d, iM91892d2) / 2.0f;
                Path path = new Path();
                path.addCircle(f14 / 2.0f, f15 / 2.0f, fMin, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
                canvas.drawBitmap(bitmapM99147m, ((i10 - iM91892d) / 2.0f) + (f14 * C18912h.m91899k(f13, -1.0f, 1.0f)), (i11 - iM91892d2) / 2.0f, (Paint) null);
                canvas.restore();
                bitmapM99147m.recycle();
                return bitmapCreateBitmap2;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final String m99143h(String str, int i10, int i11, String str2, b bVar) {
        String str3;
        File file = new File(str);
        String parent = file.getParent();
        if (parent == null) {
            parent = "";
        }
        if (str2 == null) {
            str2 = C15110n.m78134y(file) + JNISearchConst.LAYER_ID_DIVIDER + i10 + "x" + i11;
        }
        int i12 = d.f103083b[bVar.ordinal()];
        if (i12 == 1) {
            str3 = "png";
        } else if (i12 == 2) {
            str3 = "jpg";
        } else {
            if (i12 != 3) {
                C16666h.m83504a();
                return null;
            }
            str3 = "webp";
        }
        String absolutePath = new File(parent, str2 + "." + str3).getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: i */
    public final Bitmap m99144i(Bitmap bitmap, int i10, int i11) {
        float f10 = i10 / i11;
        float width = bitmap.getWidth() / bitmap.getHeight();
        if (Math.abs(f10 - width) < 0.01f) {
            return m99148n(bitmap, i10, i11);
        }
        return f10 > width ? m99140c(bitmap, i10, i11, a.CROP_HEIGHT) : m99140c(bitmap, i10, i11, a.CROP_WIDTH);
    }

    /* JADX INFO: renamed from: j */
    public final String m99145j(String str, int i10, int i11, String str2, String str3, b bVar, int i12) {
        Bitmap bitmapDecodeFile;
        str.getClass();
        bVar.getClass();
        try {
            if (!new File(str).exists() || (bitmapDecodeFile = BitmapFactory.decodeFile(str)) == null) {
                return null;
            }
            if (bitmapDecodeFile.getWidth() == 512 && bitmapDecodeFile.getHeight() == 512) {
                Bitmap bitmapM99144i = m99144i(bitmapDecodeFile, i10, i11);
                bitmapDecodeFile.recycle();
                if (bitmapM99144i == null) {
                    return null;
                }
                if (str2 == null) {
                    str2 = m99143h(str, i10, i11, str3, bVar);
                }
                boolean zM99146l = m99146l(bitmapM99144i, str2, bVar, i12);
                bitmapM99144i.recycle();
                if (zM99146l) {
                    return str2;
                }
                return null;
            }
            bitmapDecodeFile.recycle();
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m99146l(Bitmap bitmap, String str, b bVar, int i10) throws IllegalAccessException, InvocationTargetException {
        Bitmap.CompressFormat compressFormat;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            int[] iArr = d.f103083b;
            int i11 = iArr[bVar.ordinal()];
            if (i11 == 1) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else if (i11 == 2) {
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                compressFormat = Bitmap.CompressFormat.WEBP;
            }
            int i12 = iArr[bVar.ordinal()];
            int iM91900l = 100;
            if (i12 != 1) {
                if (i12 != 2 && i12 != 3) {
                    throw new C20230l();
                }
                iM91900l = C18912h.m91900l(i10, 1, 100);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(compressFormat, iM91900l, fileOutputStream);
                fileOutputStream.flush();
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(fileOutputStream, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Bitmap m99147m(Bitmap bitmap, int i10, int i11, c cVar) {
        int i12 = d.f103084c[cVar.ordinal()];
        if (i12 == 1) {
            return Bitmap.createScaledBitmap(bitmap, i10, i11, false);
        }
        if (i12 == 2) {
            return m99149o(bitmap, i10, i11);
        }
        if (i12 == 3) {
            return m99150p(bitmap, i10, i11);
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final Bitmap m99148n(Bitmap bitmap, int i10, int i11) {
        Matrix matrix = new Matrix();
        matrix.setScale(i10 / bitmap.getWidth(), i11 / bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: o */
    public final Bitmap m99149o(Bitmap bitmap, int i10, int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        float width = i10 / bitmap.getWidth();
        float height = i11 / bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setScale(width, height);
        canvas.drawBitmap(bitmap, matrix, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: p */
    public final Bitmap m99150p(Bitmap bitmap, int i10, int i11) {
        float f10 = i10;
        float f11 = i11;
        if (Math.min(f10 / bitmap.getWidth(), f11 / bitmap.getHeight()) >= 0.5f) {
            return m99149o(bitmap, i10, i11);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = bitmap;
        while (true) {
            float f12 = width;
            float f13 = height;
            if (Math.min(f10 / f12, f11 / f13) >= 0.5f) {
                break;
            }
            width = C18912h.m91892d((int) (f12 * 0.5f), i10);
            height = C18912h.m91892d((int) (f13 * 0.5f), i11);
            Bitmap bitmapM99149o = m99149o(bitmap2, width, height);
            if (bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            bitmap2 = bitmapM99149o;
        }
        Bitmap bitmapM99149o2 = m99149o(bitmap2, i10, i11);
        if (bitmap2 != bitmap) {
            bitmap2.recycle();
        }
        return bitmapM99149o2;
    }
}
