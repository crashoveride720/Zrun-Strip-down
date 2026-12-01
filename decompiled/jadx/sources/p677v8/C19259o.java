package p677v8;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p365h9.C14192g;
import p365h9.C14196k;
import p365h9.C14197l;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.EnumC15920b;
import p477m8.EnumC15928j;
import p490n6.C16412h0;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C19259o {

    /* JADX INFO: renamed from: f */
    public static final C15926h<EnumC15920b> f97270f = C15926h.m81368f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC15920b.f84413c);

    /* JADX INFO: renamed from: g */
    public static final C15926h<EnumC15928j> f97271g = C15926h.m81367e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h */
    @Deprecated
    public static final C15926h<AbstractC19258n> f97272h = AbstractC19258n.f97265h;

    /* JADX INFO: renamed from: i */
    public static final C15926h<Boolean> f97273i;

    /* JADX INFO: renamed from: j */
    public static final C15926h<Boolean> f97274j;

    /* JADX INFO: renamed from: k */
    public static final Set<String> f97275k;

    /* JADX INFO: renamed from: l */
    public static final b f97276l;

    /* JADX INFO: renamed from: m */
    public static final Set<ImageHeaderParser.ImageType> f97277m;

    /* JADX INFO: renamed from: n */
    public static final Queue<BitmapFactory.Options> f97278n;

    /* JADX INFO: renamed from: a */
    public final InterfaceC17419d f97279a;

    /* JADX INFO: renamed from: b */
    public final DisplayMetrics f97280b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17417b f97281c;

    /* JADX INFO: renamed from: d */
    public final List<ImageHeaderParser> f97282d;

    /* JADX INFO: renamed from: e */
    public final C19264t f97283e = C19264t.m92998b();

    /* JADX INFO: renamed from: v8.o$a */
    public class a implements b {
        @Override // p677v8.C19259o.b
        /* JADX INFO: renamed from: a */
        public void mo92889a() {
        }

        @Override // p677v8.C19259o.b
        /* JADX INFO: renamed from: b */
        public void mo92890b(InterfaceC17419d interfaceC17419d, Bitmap bitmap) {
        }
    }

    /* JADX INFO: renamed from: v8.o$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo92889a();

        /* JADX INFO: renamed from: b */
        void mo92890b(InterfaceC17419d interfaceC17419d, Bitmap bitmap) throws IOException;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f97273i = C15926h.m81368f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f97274j = C15926h.m81368f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f97275k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f97276l = new a();
        f97277m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f97278n = C14197l.m74664g(0);
    }

    public C19259o(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b) {
        this.f97282d = list;
        this.f97280b = (DisplayMetrics) C14196k.m74656d(displayMetrics);
        this.f97279a = (InterfaceC17419d) C14196k.m74656d(interfaceC17419d);
        this.f97281c = (InterfaceC17417b) C14196k.m74656d(interfaceC17417b);
    }

    /* JADX INFO: renamed from: a */
    public static int m92968a(double d10) {
        int iM92973l = m92973l(d10);
        int iM92982x = m92982x(((double) iM92973l) * d10);
        return m92982x((d10 / ((double) (iM92982x / iM92973l))) * ((double) iM92982x));
    }

    /* JADX INFO: renamed from: c */
    public static void m92969c(ImageHeaderParser.ImageType imageType, InterfaceC19265u interfaceC19265u, b bVar, InterfaceC17419d interfaceC17419d, AbstractC19258n abstractC19258n, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int i15;
        int i16;
        int i17;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i13 + "x" + i14 + "]");
                return;
            }
            return;
        }
        if (m92976r(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float fMo92966b = abstractC19258n.mo92966b(i15, i16, i13, i14);
        if (fMo92966b <= LlmConfig.TEMPERATURE_MIN) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo92966b + " from: " + abstractC19258n + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        AbstractC19258n.g gVarMo92965a = abstractC19258n.mo92965a(i15, i16, i13, i14);
        if (gVarMo92965a == null) {
            C16412h0.m82600a("Cannot round with null rounding");
            return;
        }
        float f10 = i15;
        float f11 = i16;
        int i18 = i15;
        int i19 = i16;
        int iM92982x = i18 / m92982x(fMo92966b * f10);
        int iM92982x2 = i19 / m92982x(fMo92966b * f11);
        AbstractC19258n.g gVar = AbstractC19258n.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarMo92965a == gVar ? Math.max(iM92982x, iM92982x2) : Math.min(iM92982x, iM92982x2)));
        if (gVarMo92965a == gVar && iMax < 1.0f / fMo92966b) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i17 = 0;
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i20 = iMax / 8;
            if (i20 > 0) {
                iFloor /= i20;
                iFloor2 /= i20;
            }
        } else {
            i17 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = iMax;
                iFloor = (int) Math.floor(f10 / f12);
                iFloor2 = (int) Math.floor(f11 / f12);
            } else if (imageType.isWebp()) {
                float f13 = iMax;
                iFloor = Math.round(f10 / f13);
                iFloor2 = Math.round(f11 / f13);
            } else if (i18 % iMax == 0 && i19 % iMax == 0) {
                iFloor = i18 / iMax;
                iFloor2 = i19 / iMax;
            } else {
                int[] iArrM92974m = m92974m(interfaceC19265u, options, bVar, interfaceC17419d);
                iFloor = iArrM92974m[0];
                iFloor2 = iArrM92974m[1];
            }
        }
        double dMo92966b = abstractC19258n.mo92966b(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = m92968a(dMo92966b);
        options.inDensity = m92973l(dMo92966b);
        if (m92977s(options)) {
            options.inScaled = true;
        } else {
            int i21 = i17;
            options.inTargetDensity = i21;
            options.inDensity = i21;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i11 + "x" + i12 + "], degreesToRotate: " + i10 + ", target: [" + i13 + "x" + i14 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fMo92966b + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dMo92966b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m92970i(InterfaceC19265u interfaceC19265u, BitmapFactory.Options options, b bVar, InterfaceC17419d interfaceC17419d) throws IOException {
        Bitmap bitmapM92970i;
        if (!options.inJustDecodeBounds) {
            bVar.mo92889a();
            interfaceC19265u.mo93007b();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        C19245c0.m92900h().lock();
        try {
            try {
                bitmapM92970i = interfaceC19265u.mo93006a(options);
            } catch (IllegalArgumentException e10) {
                IOException iOExceptionM92979u = m92979u(e10, i10, i11, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionM92979u);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionM92979u;
                }
                try {
                    interfaceC17419d.mo85182c(bitmap);
                    options.inBitmap = null;
                    bitmapM92970i = m92970i(interfaceC19265u, options, bVar, interfaceC17419d);
                } catch (IOException unused) {
                    throw iOExceptionM92979u;
                }
            }
            C19245c0.m92900h().unlock();
            return bitmapM92970i;
        } catch (Throwable th2) {
            C19245c0.m92900h().unlock();
            throw th2;
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: j */
    public static String m92971j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: k */
    public static synchronized BitmapFactory.Options m92972k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f97278n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            m92981w(optionsPoll);
        }
        return optionsPoll;
    }

    /* JADX INFO: renamed from: l */
    public static int m92973l(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    /* JADX INFO: renamed from: m */
    public static int[] m92974m(InterfaceC19265u interfaceC19265u, BitmapFactory.Options options, b bVar, InterfaceC17419d interfaceC17419d) throws IOException {
        options.inJustDecodeBounds = true;
        m92970i(interfaceC19265u, options, bVar, interfaceC17419d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX INFO: renamed from: n */
    public static String m92975n(BitmapFactory.Options options) {
        return m92971j(options.inBitmap);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m92976r(int i10) {
        return i10 == 90 || i10 == 270;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m92977s(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    /* JADX INFO: renamed from: t */
    public static void m92978t(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("Downsampler", "Decoded " + m92971j(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + m92975n(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C14192g.m74639a(j10));
    }

    /* JADX INFO: renamed from: u */
    public static IOException m92979u(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + m92975n(options), illegalArgumentException);
    }

    /* JADX INFO: renamed from: v */
    public static void m92980v(BitmapFactory.Options options) {
        m92981w(options);
        Queue<BitmapFactory.Options> queue = f97278n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m92981w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX INFO: renamed from: x */
    public static int m92982x(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: y */
    public static void m92983y(BitmapFactory.Options options, InterfaceC17419d interfaceC17419d, int i10, int i11) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = interfaceC17419d.mo85184e(i10, i11, config);
    }

    /* JADX INFO: renamed from: b */
    public final void m92984b(InterfaceC19265u interfaceC19265u, EnumC15920b enumC15920b, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.f97283e.m93004g(i10, i11, options, z10, z11)) {
            return;
        }
        if (enumC15920b == EnumC15920b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC19265u.mo93009d().hasAlpha();
        } catch (IOException e10) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC15920b, e10);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC16723v<Bitmap> m92985d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, C15927i c15927i) throws IOException {
        return m92988g(new InterfaceC19265u.c(parcelFileDescriptor, this.f97282d, this.f97281c), i10, i11, c15927i, f97276l);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC16723v<Bitmap> m92986e(InputStream inputStream, int i10, int i11, C15927i c15927i, b bVar) throws IOException {
        return m92988g(new InterfaceC19265u.b(inputStream, this.f97282d, this.f97281c), i10, i11, c15927i, bVar);
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC16723v<Bitmap> m92987f(ByteBuffer byteBuffer, int i10, int i11, C15927i c15927i) throws IOException {
        return m92988g(new InterfaceC19265u.a(byteBuffer, this.f97282d, this.f97281c), i10, i11, c15927i, f97276l);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC16723v<Bitmap> m92988g(InterfaceC19265u interfaceC19265u, int i10, int i11, C15927i c15927i, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f97281c.mo85175c(65536, byte[].class);
        BitmapFactory.Options optionsM92972k = m92972k();
        optionsM92972k.inTempStorage = bArr;
        EnumC15920b enumC15920b = (EnumC15920b) c15927i.m81374a(f97270f);
        EnumC15928j enumC15928j = (EnumC15928j) c15927i.m81374a(f97271g);
        AbstractC19258n abstractC19258n = (AbstractC19258n) c15927i.m81374a(AbstractC19258n.f97265h);
        boolean zBooleanValue = ((Boolean) c15927i.m81374a(f97273i)).booleanValue();
        C15926h<Boolean> c15926h = f97274j;
        try {
            return C19250f.m92939e(m92989h(interfaceC19265u, optionsM92972k, abstractC19258n, enumC15920b, enumC15928j, c15927i.m81374a(c15926h) != null && ((Boolean) c15927i.m81374a(c15926h)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f97279a);
        } finally {
            m92980v(optionsM92972k);
            this.f97281c.put(bArr);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Bitmap m92989h(InterfaceC19265u interfaceC19265u, BitmapFactory.Options options, AbstractC19258n abstractC19258n, EnumC15920b enumC15920b, EnumC15928j enumC15928j, boolean z10, int i10, int i11, boolean z11, b bVar) throws IOException {
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jM74640b = C14192g.m74640b();
        int[] iArrM92974m = m92974m(interfaceC19265u, options, bVar, this.f97279a);
        int i12 = iArrM92974m[0];
        int i13 = iArrM92974m[1];
        String str2 = options.outMimeType;
        boolean z12 = (i12 == -1 || i13 == -1) ? false : z10;
        int iMo93008c = interfaceC19265u.mo93008c();
        int iM92901i = C19245c0.m92901i(iMo93008c);
        boolean zM92904l = C19245c0.m92904l(iMo93008c);
        int i14 = i10;
        if (i14 == Integer.MIN_VALUE) {
            i14 = m92976r(iM92901i) ? i13 : i12;
        }
        if (i11 == -2147483648) {
            i11 = m92976r(iM92901i) ? i12 : i13;
        }
        ImageHeaderParser.ImageType imageTypeMo93009d = interfaceC19265u.mo93009d();
        m92969c(imageTypeMo93009d, interfaceC19265u, bVar, this.f97279a, abstractC19258n, iM92901i, i12, i13, i14, i11, options);
        int i15 = i14;
        int i16 = i11;
        m92984b(interfaceC19265u, enumC15920b, z12, zM92904l, options, i15, i16);
        if (m92993z(imageTypeMo93009d)) {
            if (i12 < 0 || i13 < 0 || !z11) {
                float f10 = m92977s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i17 = options.inSampleSize;
                float f11 = i12;
                float f12 = i17;
                int iCeil = (int) Math.ceil(f11 / f12);
                int iCeil2 = (int) Math.ceil(i13 / f12);
                int iRound2 = Math.round(iCeil * f10);
                iRound = Math.round(iCeil2 * f10);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound2 + "x" + iRound + "] for source [" + i12 + "x" + i13 + "], sampleSize: " + i17 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f10);
                }
                i15 = iRound2;
            } else {
                str = "Downsampler";
                iRound = i16;
            }
            if (i15 > 0 && iRound > 0) {
                m92983y(options, this.f97279a, i15, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (enumC15928j != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((enumC15928j == EnumC15928j.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM92970i = m92970i(interfaceC19265u, options, bVar, this.f97279a);
        bVar.mo92890b(this.f97279a, bitmapM92970i);
        if (Log.isLoggable(str, 2)) {
            m92978t(i12, i13, str2, options, bitmapM92970i, i10, i11, jM74640b);
        }
        if (bitmapM92970i == null) {
            return null;
        }
        bitmapM92970i.setDensity(this.f97280b.densityDpi);
        Bitmap bitmapM92905m = C19245c0.m92905m(this.f97279a, bitmapM92970i, iMo93008c);
        if (!bitmapM92970i.equals(bitmapM92905m)) {
            this.f97279a.mo85182c(bitmapM92970i);
        }
        return bitmapM92905m;
    }

    /* JADX INFO: renamed from: o */
    public boolean m92990o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m43676c();
    }

    /* JADX INFO: renamed from: p */
    public boolean m92991p(InputStream inputStream) {
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean m92992q(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m92993z(ImageHeaderParser.ImageType imageType) {
        return true;
    }
}
