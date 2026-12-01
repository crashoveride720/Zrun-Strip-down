package p677v8;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import aq.C1332b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p272d2.C12946b;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;
import p614rp.C18248r0;

/* JADX INFO: renamed from: v8.e0 */
/* JADX INFO: loaded from: classes3.dex */
public class C19249e0<T> implements InterfaceC15929k<T, Bitmap> {

    /* JADX INFO: renamed from: d */
    public static final C15926h<Long> f97236d = C15926h.m81365a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e */
    public static final C15926h<Integer> f97237e = C15926h.m81365a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f */
    public static final f f97238f = new f();

    /* JADX INFO: renamed from: g */
    public static final List<String> f97239g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: a */
    public final e<T> f97240a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17419d f97241b;

    /* JADX INFO: renamed from: c */
    public final f f97242c;

    /* JADX INFO: renamed from: v8.e0$a */
    public class a implements C15926h.b<Long> {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f97243a = ByteBuffer.allocate(8);

        @Override // p477m8.C15926h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81372a(byte[] bArr, Long l10, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f97243a) {
                this.f97243a.position(0);
                messageDigest.update(this.f97243a.putLong(l10.longValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: v8.e0$b */
    public class b implements C15926h.b<Integer> {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f97244a = ByteBuffer.allocate(4);

        @Override // p477m8.C15926h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81372a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f97244a) {
                this.f97244a.position(0);
                messageDigest.update(this.f97244a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: v8.e0$d */
    public static final class d implements e<ByteBuffer> {

        /* JADX INFO: renamed from: v8.e0$d$a */
        public class a extends MediaDataSource {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ByteBuffer f97245a;

            public a(ByteBuffer byteBuffer) {
                this.f97245a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f97245a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j10, byte[] bArr, int i10, int i11) {
                if (j10 >= this.f97245a.limit()) {
                    return -1;
                }
                this.f97245a.position((int) j10);
                int iMin = Math.min(i11, this.f97245a.remaining());
                this.f97245a.get(bArr, i10, iMin);
                return iMin;
            }
        }

        /* JADX INFO: renamed from: c */
        public final MediaDataSource m92933c(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo92929a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(m92933c(byteBuffer));
        }

        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo92930b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(m92933c(byteBuffer));
        }
    }

    /* JADX INFO: renamed from: v8.e0$e */
    public interface e<T> {
        /* JADX INFO: renamed from: a */
        void mo92929a(MediaExtractor mediaExtractor, T t10) throws IOException;

        /* JADX INFO: renamed from: b */
        void mo92930b(MediaMetadataRetriever mediaMetadataRetriever, T t10);
    }

    /* JADX INFO: renamed from: v8.e0$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public MediaMetadataRetriever m92936a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: renamed from: v8.e0$g */
    public static final class g implements e<ParcelFileDescriptor> {
        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo92929a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo92930b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: renamed from: v8.e0$h */
    public static final class h extends RuntimeException {
        public h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public C19249e0(InterfaceC17419d interfaceC17419d, e<T> eVar, f fVar) {
        this.f97241b = interfaceC17419d;
        this.f97240a = eVar;
        this.f97242c = fVar;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15929k<AssetFileDescriptor, Bitmap> m92916c(InterfaceC17419d interfaceC17419d) {
        return new C19249e0(interfaceC17419d, new c(null));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15929k<ByteBuffer, Bitmap> m92917d(InterfaceC17419d interfaceC17419d) {
        return new C19249e0(interfaceC17419d, new d());
    }

    @TargetApi(30)
    /* JADX INFO: renamed from: e */
    public static Bitmap m92918e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m92922j()) {
            try {
                if (m92921i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                if (!Log.isLoggable("VideoDecoder", 3)) {
                    return bitmap;
                }
                Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                return bitmap;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: g */
    public static Bitmap m92919g(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10) {
        return mediaMetadataRetriever.getFrameAtTime(j10, i10);
    }

    @TargetApi(27)
    /* JADX INFO: renamed from: h */
    public static Bitmap m92920h(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, AbstractC19258n abstractC19258n) {
        try {
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i15 == 90 || i15 == 270) {
                i14 = i13;
                i13 = i14;
            }
            float fMo92966b = abstractC19258n.mo92966b(i13, i14, i11, i12);
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i13 * fMo92966b), Math.round(fMo92966b * i14));
        } catch (Throwable th2) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m92921i(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i10 = Integer.parseInt(strExtractMetadata);
        return (i10 == 7 || i10 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m92922j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m92923k();
        }
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 30 && i10 < 33;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m92923k() {
        Iterator<String> it = f97239g.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC15929k<ParcelFileDescriptor, Bitmap> m92924m(InterfaceC17419d interfaceC17419d) {
        return new C19249e0(interfaceC17419d, new g());
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<Bitmap> mo81379a(T t10, int i10, int i11, C15927i c15927i) throws Exception {
        long jLongValue = ((Long) c15927i.m81374a(f97236d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            C1332b.m7157a("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", jLongValue);
            return null;
        }
        Integer num = (Integer) c15927i.m81374a(f97237e);
        if (num == null) {
            num = 2;
        }
        AbstractC19258n abstractC19258n = (AbstractC19258n) c15927i.m81374a(AbstractC19258n.f97265h);
        if (abstractC19258n == null) {
            abstractC19258n = AbstractC19258n.f97264g;
        }
        AbstractC19258n abstractC19258n2 = abstractC19258n;
        MediaMetadataRetriever mediaMetadataRetrieverM92936a = this.f97242c.m92936a();
        try {
            this.f97240a.mo92930b(mediaMetadataRetrieverM92936a, t10);
            try {
                Bitmap bitmapM92925f = m92925f(t10, mediaMetadataRetrieverM92936a, jLongValue, num.intValue(), i10, i11, abstractC19258n2);
                if (Build.VERSION.SDK_INT >= 29) {
                    C12946b.m69853a(mediaMetadataRetrieverM92936a);
                } else {
                    mediaMetadataRetrieverM92936a.release();
                }
                return C19250f.m92939e(bitmapM92925f, this.f97241b);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (Build.VERSION.SDK_INT >= 29) {
                    C12946b.m69853a(mediaMetadataRetrieverM92936a);
                    throw th3;
                }
                mediaMetadataRetrieverM92936a.release();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: b */
    public boolean mo81380b(T t10, C15927i c15927i) {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final Bitmap m92925f(T t10, MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, AbstractC19258n abstractC19258n) {
        if (m92926l(t10, mediaMetadataRetriever)) {
            C18248r0.m88772a("Cannot decode VP8 video on CrOS.");
            return null;
        }
        Bitmap bitmapM92920h = (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || abstractC19258n == AbstractC19258n.f97263f) ? null : m92920h(mediaMetadataRetriever, j10, i10, i11, i12, abstractC19258n);
        if (bitmapM92920h == null) {
            bitmapM92920h = m92919g(mediaMetadataRetriever, j10, i10);
        }
        Bitmap bitmapM92918e = m92918e(mediaMetadataRetriever, bitmapM92920h);
        if (bitmapM92918e != null) {
            return bitmapM92918e;
        }
        throw new h();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #2 {all -> 0x005f, blocks: (B:23:0x0053, B:25:0x0059), top: B:40:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: l */
    public final boolean m92926l(T t10, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    return false;
                }
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    this.f97240a.mo92929a(mediaExtractor2, t10);
                    int trackCount = mediaExtractor2.getTrackCount();
                    for (int i10 = 0; i10 < trackCount; i10++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i10).getString("mime"))) {
                            mediaExtractor2.release();
                            return true;
                        }
                    }
                    mediaExtractor2.release();
                } catch (Throwable th2) {
                    th = th2;
                    mediaExtractor = mediaExtractor2;
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                    }
                }
                return false;
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                }
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: v8.e0$c */
    public static final class c implements e<AssetFileDescriptor> {
        public c() {
        }

        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo92929a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // p677v8.C19249e0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo92930b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public C19249e0(InterfaceC17419d interfaceC17419d, e<T> eVar) {
        this(interfaceC17419d, eVar, f97238f);
    }
}
