package p777z8;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.C8212a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p365h9.C14192g;
import p365h9.C14197l;
import p454l8.C15656c;
import p454l8.C15657d;
import p454l8.C15658e;
import p454l8.InterfaceC15654a;
import p477m8.C15927i;
import p477m8.EnumC15920b;
import p477m8.InterfaceC15929k;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;
import p653u8.C18978d;

/* JADX INFO: renamed from: z8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C21103a implements InterfaceC15929k<ByteBuffer, C21105c> {

    /* JADX INFO: renamed from: f */
    public static final a f102564f = new a();

    /* JADX INFO: renamed from: g */
    public static final b f102565g = new b();

    /* JADX INFO: renamed from: a */
    public final Context f102566a;

    /* JADX INFO: renamed from: b */
    public final List<ImageHeaderParser> f102567b;

    /* JADX INFO: renamed from: c */
    public final b f102568c;

    /* JADX INFO: renamed from: d */
    public final a f102569d;

    /* JADX INFO: renamed from: e */
    public final C21104b f102570e;

    /* JADX INFO: renamed from: z8.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public InterfaceC15654a m98581a(InterfaceC15654a.a aVar, C15656c c15656c, ByteBuffer byteBuffer, int i10) {
            return new C15658e(aVar, c15656c, byteBuffer, i10);
        }
    }

    /* JADX INFO: renamed from: z8.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Queue<C15657d> f102571a = C14197l.m74664g(0);

        /* JADX INFO: renamed from: a */
        public synchronized C15657d m98582a(ByteBuffer byteBuffer) {
            C15657d c15657dPoll;
            try {
                c15657dPoll = this.f102571a.poll();
                if (c15657dPoll == null) {
                    c15657dPoll = new C15657d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return c15657dPoll.m80351p(byteBuffer);
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m98583b(C15657d c15657d) {
            c15657d.m80336a();
            this.f102571a.offer(c15657d);
        }
    }

    public C21103a(Context context, List<ImageHeaderParser> list, InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b, b bVar, a aVar) {
        this.f102566a = context.getApplicationContext();
        this.f102567b = list;
        this.f102569d = aVar;
        this.f102570e = new C21104b(interfaceC17419d, interfaceC17417b);
        this.f102568c = bVar;
    }

    /* JADX INFO: renamed from: e */
    public static int m98577e(C15656c c15656c, int i10, int i11) {
        int iMin = Math.min(c15656c.m80332a() / i11, c15656c.m80335d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + c15656c.m80335d() + "x" + c15656c.m80332a() + "]");
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    public final C21107e m98578c(ByteBuffer byteBuffer, int i10, int i11, C15657d c15657d, C15927i c15927i) {
        StringBuilder sb2;
        long jM74640b = C14192g.m74640b();
        try {
            C15656c c15656cM80338c = c15657d.m80338c();
            if (c15656cM80338c.m80333b() > 0 && c15656cM80338c.m80334c() == 0) {
                Bitmap.Config config = c15927i.m81374a(C21111i.f102611a) == EnumC15920b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC15654a interfaceC15654aM98581a = this.f102569d.m98581a(this.f102570e, c15656cM80338c, byteBuffer, m98577e(c15656cM80338c, i10, i11));
                interfaceC15654aM98581a.mo80320d(config);
                interfaceC15654aM98581a.mo80318b();
                Bitmap bitmapMo80317a = interfaceC15654aM98581a.mo80317a();
                if (bitmapMo80317a == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder("Decoded GIF from stream in ");
                    }
                    return null;
                }
                C21107e c21107e = new C21107e(new C21105c(this.f102566a, interfaceC15654aM98581a, C18978d.m92210a(), i10, i11, bitmapMo80317a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C14192g.m74639a(jM74640b));
                }
                return c21107e;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb2 = new StringBuilder("Decoded GIF from stream in ");
            sb2.append(C14192g.m74639a(jM74640b));
            Log.v("BufferGifDecoder", sb2.toString());
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C14192g.m74639a(jM74640b));
            }
            throw th2;
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C21107e mo81379a(ByteBuffer byteBuffer, int i10, int i11, C15927i c15927i) {
        C15657d c15657dM98582a = this.f102568c.m98582a(byteBuffer);
        try {
            return m98578c(byteBuffer, i10, i11, c15657dM98582a, c15927i);
        } finally {
            this.f102568c.m98583b(c15657dM98582a);
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(ByteBuffer byteBuffer, C15927i c15927i) throws IOException {
        return !((Boolean) c15927i.m81374a(C21111i.f102612b)).booleanValue() && C8212a.m43672g(this.f102567b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public C21103a(Context context, List<ImageHeaderParser> list, InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b) {
        this(context, list, interfaceC17419d, interfaceC17417b, f102565g, f102564f);
    }
}
