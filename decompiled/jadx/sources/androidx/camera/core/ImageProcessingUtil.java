package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0667d;
import java.nio.ByteBuffer;
import java.util.Locale;
import p022b0.InterfaceC1389l1;
import p341g0.C13805a;
import p490n6.C16412h0;
import p614rp.C18237m;
import p630t1.C18595i;
import p742y.C20303h1;
import p742y.C20353w1;

/* JADX INFO: loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a */
    public static int f2871a;

    /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$a */
    public enum EnumC0663a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3074a(InterfaceC0667d interfaceC0667d, InterfaceC0667d interfaceC0667d2, InterfaceC0667d interfaceC0667d3) {
        if (interfaceC0667d == null || interfaceC0667d2 == null) {
            return;
        }
        interfaceC0667d2.close();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m3075b(InterfaceC0667d interfaceC0667d, InterfaceC0667d interfaceC0667d2, InterfaceC0667d interfaceC0667d3) {
        if (interfaceC0667d == null || interfaceC0667d2 == null) {
            return;
        }
        interfaceC0667d2.close();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3076c(InterfaceC0667d interfaceC0667d) {
        if (!m3085l(interfaceC0667d)) {
            C20303h1.m95786c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (m3077d(interfaceC0667d) != EnumC0663a.ERROR_CONVERSION) {
            return true;
        }
        C20303h1.m95786c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC0663a m3077d(InterfaceC0667d interfaceC0667d) {
        int width = interfaceC0667d.getWidth();
        int height = interfaceC0667d.getHeight();
        int iMo164r = interfaceC0667d.mo162z0()[0].mo164r();
        int iMo164r2 = interfaceC0667d.mo162z0()[1].mo164r();
        int iMo164r3 = interfaceC0667d.mo162z0()[2].mo164r();
        int iMo165s = interfaceC0667d.mo162z0()[0].mo165s();
        int iMo165s2 = interfaceC0667d.mo162z0()[1].mo165s();
        return nativeShiftPixel(interfaceC0667d.mo162z0()[0].mo163q(), iMo164r, interfaceC0667d.mo162z0()[1].mo163q(), iMo164r2, interfaceC0667d.mo162z0()[2].mo163q(), iMo164r3, iMo165s, iMo165s2, width, height, iMo165s, iMo165s2, iMo165s2) != 0 ? EnumC0663a.ERROR_CONVERSION : EnumC0663a.SUCCESS;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC0667d m3078e(InterfaceC1389l1 interfaceC1389l1, byte[] bArr) {
        C18595i.m90001a(interfaceC1389l1.mo52c() == 256);
        C18595i.m90007g(bArr);
        Surface surface = interfaceC1389l1.getSurface();
        C18595i.m90007g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            C20303h1.m95786c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
        if (interfaceC0667dMo51a == null) {
            C20303h1.m95786c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return interfaceC0667dMo51a;
    }

    /* JADX INFO: renamed from: f */
    public static Bitmap m3079f(InterfaceC0667d interfaceC0667d) {
        if (interfaceC0667d.getFormat() != 35) {
            C16412h0.m82600a("Input image format must be YUV_420_888");
            return null;
        }
        int width = interfaceC0667d.getWidth();
        int height = interfaceC0667d.getHeight();
        int iMo164r = interfaceC0667d.mo162z0()[0].mo164r();
        int iMo164r2 = interfaceC0667d.mo162z0()[1].mo164r();
        int iMo164r3 = interfaceC0667d.mo162z0()[2].mo164r();
        int iMo165s = interfaceC0667d.mo162z0()[0].mo165s();
        int iMo165s2 = interfaceC0667d.mo162z0()[1].mo165s();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC0667d.getWidth(), interfaceC0667d.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC0667d.mo162z0()[0].mo163q(), iMo164r, interfaceC0667d.mo162z0()[1].mo163q(), iMo164r2, interfaceC0667d.mo162z0()[2].mo163q(), iMo164r3, iMo165s, iMo165s2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        C18237m.m88688a("YUV to RGB conversion failed");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC0667d m3080g(final InterfaceC0667d interfaceC0667d, InterfaceC1389l1 interfaceC1389l1, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!m3085l(interfaceC0667d)) {
            C20303h1.m95786c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m3084k(i10)) {
            C20303h1.m95786c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (m3081h(interfaceC0667d, interfaceC1389l1.getSurface(), byteBuffer, i10, z10) == EnumC0663a.ERROR_CONVERSION) {
            C20303h1.m95786c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            C20303h1.m95784a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f2871a)));
            f2871a++;
        }
        final InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
        if (interfaceC0667dMo51a == null) {
            C20303h1.m95786c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        C20353w1 c20353w1 = new C20353w1(interfaceC0667dMo51a);
        c20353w1.m3090c(new AbstractC0665b.a() { // from class: y.z0
            @Override // androidx.camera.core.AbstractC0665b.a
            /* JADX INFO: renamed from: b */
            public final void mo223b(InterfaceC0667d interfaceC0667d2) {
                ImageProcessingUtil.m3075b(interfaceC0667dMo51a, interfaceC0667d, interfaceC0667d2);
            }
        });
        return c20353w1;
    }

    /* JADX INFO: renamed from: h */
    public static EnumC0663a m3081h(InterfaceC0667d interfaceC0667d, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = interfaceC0667d.getWidth();
        int height = interfaceC0667d.getHeight();
        int iMo164r = interfaceC0667d.mo162z0()[0].mo164r();
        int iMo164r2 = interfaceC0667d.mo162z0()[1].mo164r();
        int iMo164r3 = interfaceC0667d.mo162z0()[2].mo164r();
        int iMo165s = interfaceC0667d.mo162z0()[0].mo165s();
        int iMo165s2 = interfaceC0667d.mo162z0()[1].mo165s();
        return nativeConvertAndroid420ToABGR(interfaceC0667d.mo162z0()[0].mo163q(), iMo164r, interfaceC0667d.mo162z0()[1].mo163q(), iMo164r2, interfaceC0667d.mo162z0()[2].mo163q(), iMo164r3, iMo165s, iMo165s2, surface, byteBuffer, width, height, z10 ? iMo165s : 0, z10 ? iMo165s2 : 0, z10 ? iMo165s2 : 0, i10) != 0 ? EnumC0663a.ERROR_CONVERSION : EnumC0663a.SUCCESS;
    }

    /* JADX INFO: renamed from: i */
    public static void m3082i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    /* JADX INFO: renamed from: j */
    public static void m3083j(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m3084k(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m3085l(InterfaceC0667d interfaceC0667d) {
        return interfaceC0667d.getFormat() == 35 && interfaceC0667d.mo162z0().length == 3;
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC0667d m3086m(InterfaceC0667d interfaceC0667d, InterfaceC1389l1 interfaceC1389l1, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        final InterfaceC0667d interfaceC0667d2;
        EnumC0663a enumC0663aM3087n;
        if (!m3085l(interfaceC0667d)) {
            C20303h1.m95786c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!m3084k(i10)) {
            C20303h1.m95786c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        EnumC0663a enumC0663a = EnumC0663a.ERROR_CONVERSION;
        if (i10 > 0) {
            interfaceC0667d2 = interfaceC0667d;
            enumC0663aM3087n = m3087n(interfaceC0667d2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            interfaceC0667d2 = interfaceC0667d;
            enumC0663aM3087n = enumC0663a;
        }
        if (enumC0663aM3087n == enumC0663a) {
            C20303h1.m95786c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
        if (interfaceC0667dMo51a == null) {
            C20303h1.m95786c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        C20353w1 c20353w1 = new C20353w1(interfaceC0667dMo51a);
        c20353w1.m3090c(new AbstractC0665b.a() { // from class: y.a1
            @Override // androidx.camera.core.AbstractC0665b.a
            /* JADX INFO: renamed from: b */
            public final void mo223b(InterfaceC0667d interfaceC0667d3) {
                ImageProcessingUtil.m3074a(interfaceC0667dMo51a, interfaceC0667d2, interfaceC0667d3);
            }
        });
        return c20353w1;
    }

    /* JADX INFO: renamed from: n */
    public static EnumC0663a m3087n(InterfaceC0667d interfaceC0667d, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = interfaceC0667d.getWidth();
        int height = interfaceC0667d.getHeight();
        int iMo164r = interfaceC0667d.mo162z0()[0].mo164r();
        int iMo164r2 = interfaceC0667d.mo162z0()[1].mo164r();
        int iMo164r3 = interfaceC0667d.mo162z0()[2].mo164r();
        int iMo165s = interfaceC0667d.mo162z0()[1].mo165s();
        Image imageM73264b = C13805a.m73264b(imageWriter);
        if (imageM73264b != null && nativeRotateYUV(interfaceC0667d.mo162z0()[0].mo163q(), iMo164r, interfaceC0667d.mo162z0()[1].mo163q(), iMo164r2, interfaceC0667d.mo162z0()[2].mo163q(), iMo164r3, iMo165s, imageM73264b.getPlanes()[0].getBuffer(), imageM73264b.getPlanes()[0].getRowStride(), imageM73264b.getPlanes()[0].getPixelStride(), imageM73264b.getPlanes()[1].getBuffer(), imageM73264b.getPlanes()[1].getRowStride(), imageM73264b.getPlanes()[1].getPixelStride(), imageM73264b.getPlanes()[2].getBuffer(), imageM73264b.getPlanes()[2].getRowStride(), imageM73264b.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) == 0) {
            C13805a.m73266d(imageWriter, imageM73264b);
            return EnumC0663a.SUCCESS;
        }
        return EnumC0663a.ERROR_CONVERSION;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    /* JADX INFO: renamed from: o */
    public static boolean m3088o(Surface surface, byte[] bArr) {
        C18595i.m90007g(bArr);
        C18595i.m90007g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        C20303h1.m95786c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
