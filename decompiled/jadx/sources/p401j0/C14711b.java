package p401j0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0667d;
import com.baidu.p051a.C2896l;
import com.baidu.p057b.p058a.C3533o;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import p038c0.C2074h;
import p038c0.C2075i;
import p614rp.C18237m;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: j0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14711b {

    /* JADX INFO: renamed from: j0.b$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final EnumC21717a f80311a;

        /* JADX INFO: renamed from: j0.b$a$a, reason: collision with other inner class name */
        public enum EnumC21717a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        public a(String str, EnumC21717a enumC21717a) {
            super(str);
            this.f80311a = enumC21717a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Rect m76399a(Size size, Rational rational) {
        int i10;
        if (!m76407i(rational)) {
            C20303h1.m95795l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f12) {
            int iRound = Math.round((f10 / numerator) * denominator);
            i10 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - iRound2) / 2;
            width = iRound2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m76400b(InterfaceC0667d interfaceC0667d) {
        int format = interfaceC0667d.getFormat();
        if (format == 1) {
            return m76403e(interfaceC0667d);
        }
        if (format == 35) {
            return ImageProcessingUtil.m3079f(interfaceC0667d);
        }
        if (format == 256 || format == 4101) {
            return m76401c(interfaceC0667d);
        }
        C2896l.m12728a("Incorrect image format of the input image proxy: ", interfaceC0667d.getFormat(), ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m76401c(InterfaceC0667d interfaceC0667d) {
        byte[] bArrM76409k = m76409k(interfaceC0667d);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM76409k, 0, bArrM76409k.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        C18237m.m88688a("Decode jpeg byte array failed");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m76402d(InterfaceC0667d.a[] aVarArr, int i10, int i11) {
        C18595i.m90002b(aVarArr.length == 1, "Expect a single plane");
        C18595i.m90002b(aVarArr[0].mo165s() == 4, "Expect pixelStride=4");
        C18595i.m90002b(aVarArr[0].mo164r() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].mo163q().rewind();
        ImageProcessingUtil.m3083j(bitmapCreateBitmap, aVarArr[0].mo163q(), aVarArr[0].mo164r());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m76403e(InterfaceC0667d interfaceC0667d) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC0667d.getWidth(), interfaceC0667d.getHeight(), Bitmap.Config.ARGB_8888);
        interfaceC0667d.mo162z0()[0].mo163q().rewind();
        ImageProcessingUtil.m3083j(bitmapCreateBitmap, interfaceC0667d.mo162z0()[0].mo163q(), interfaceC0667d.mo162z0()[0].mo164r());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: f */
    public static ByteBuffer m76404f(Bitmap bitmap) {
        C18595i.m90002b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.m3082i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: renamed from: g */
    public static Rational m76405g(int i10, Rational rational) {
        return (i10 == 90 || i10 == 270) ? m76406h(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    /* JADX INFO: renamed from: h */
    public static Rational m76406h(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m76407i(Rational rational) {
        return (rational == null || rational.floatValue() <= LlmConfig.TEMPERATURE_MIN || rational.isNaN()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m76408j(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m76409k(InterfaceC0667d interfaceC0667d) {
        if (!m76408j(interfaceC0667d.getFormat())) {
            C3533o.m15302a("Incorrect image format of the input image proxy: ", interfaceC0667d.getFormat());
            return null;
        }
        ByteBuffer byteBufferMo163q = interfaceC0667d.mo162z0()[0].mo163q();
        byte[] bArr = new byte[byteBufferMo163q.capacity()];
        byteBufferMo163q.rewind();
        byteBufferMo163q.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: l */
    public static Bitmap m76410l(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m76411m(InterfaceC0667d interfaceC0667d, Rect rect, int i10, int i11) throws a {
        if (interfaceC0667d.getFormat() != 35) {
            C3533o.m15302a("Incorrect image format of the input image proxy: ", interfaceC0667d.getFormat());
            return null;
        }
        YuvImage yuvImage = new YuvImage(m76412n(interfaceC0667d), 17, interfaceC0667d.getWidth(), interfaceC0667d.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C2075i c2075i = new C2075i(byteArrayOutputStream, C2074h.m8900b(interfaceC0667d, i11));
        if (rect == null) {
            rect = new Rect(0, 0, interfaceC0667d.getWidth(), interfaceC0667d.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i10, c2075i)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new a("YuvImage failed to encode jpeg.", a.EnumC21717a.ENCODE_FAILED);
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m76412n(InterfaceC0667d interfaceC0667d) {
        InterfaceC0667d.a aVar = interfaceC0667d.mo162z0()[0];
        InterfaceC0667d.a aVar2 = interfaceC0667d.mo162z0()[1];
        InterfaceC0667d.a aVar3 = interfaceC0667d.mo162z0()[2];
        ByteBuffer byteBufferMo163q = aVar.mo163q();
        ByteBuffer byteBufferMo163q2 = aVar2.mo163q();
        ByteBuffer byteBufferMo163q3 = aVar3.mo163q();
        byteBufferMo163q.rewind();
        byteBufferMo163q2.rewind();
        byteBufferMo163q3.rewind();
        int iRemaining = byteBufferMo163q.remaining();
        byte[] bArr = new byte[((interfaceC0667d.getWidth() * interfaceC0667d.getHeight()) / 2) + iRemaining];
        int width = 0;
        for (int i10 = 0; i10 < interfaceC0667d.getHeight(); i10++) {
            byteBufferMo163q.get(bArr, width, interfaceC0667d.getWidth());
            width += interfaceC0667d.getWidth();
            byteBufferMo163q.position(Math.min(iRemaining, (byteBufferMo163q.position() - interfaceC0667d.getWidth()) + aVar.mo164r()));
        }
        int height = interfaceC0667d.getHeight() / 2;
        int width2 = interfaceC0667d.getWidth() / 2;
        int iMo164r = aVar3.mo164r();
        int iMo164r2 = aVar2.mo164r();
        int iMo165s = aVar3.mo165s();
        int iMo165s2 = aVar2.mo165s();
        byte[] bArr2 = new byte[iMo164r];
        byte[] bArr3 = new byte[iMo164r2];
        for (int i11 = 0; i11 < height; i11++) {
            byteBufferMo163q3.get(bArr2, 0, Math.min(iMo164r, byteBufferMo163q3.remaining()));
            byteBufferMo163q2.get(bArr3, 0, Math.min(iMo164r2, byteBufferMo163q2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < width2; i14++) {
                int i15 = width + 1;
                bArr[width] = bArr2[i12];
                width += 2;
                bArr[i15] = bArr3[i13];
                i12 += iMo165s;
                i13 += iMo165s2;
            }
        }
        return bArr;
    }
}
