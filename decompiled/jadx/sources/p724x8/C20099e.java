package p724x8;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.C8212a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p365h9.C14186a;
import p365h9.C14197l;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17417b;
import p597r6.C17999b;
import p597r6.C18000c;
import p614rp.C18217d1;
import p653u8.C18976b;

/* JADX INFO: renamed from: x8.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C20099e {

    /* JADX INFO: renamed from: a */
    public final List<ImageHeaderParser> f99706a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17417b f99707b;

    /* JADX INFO: renamed from: x8.e$a */
    public static final class a implements InterfaceC16723v<Drawable> {

        /* JADX INFO: renamed from: a */
        public final AnimatedImageDrawable f99708a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f99708a = animatedImageDrawable;
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: a */
        public void mo83702a() {
            this.f99708a.stop();
            this.f99708a.clearAnimationCallbacks();
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f99708a;
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: c */
        public Class<Drawable> mo83704c() {
            return Drawable.class;
        }

        @Override // p510o8.InterfaceC16723v
        public int getSize() {
            return this.f99708a.getIntrinsicWidth() * this.f99708a.getIntrinsicHeight() * C14197l.m74667j(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    /* JADX INFO: renamed from: x8.e$b */
    public static final class b implements InterfaceC15929k<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a */
        public final C20099e f99709a;

        public b(C20099e c20099e) {
            this.f99709a = c20099e;
        }

        @Override // p477m8.InterfaceC15929k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC16723v<Drawable> mo81379a(ByteBuffer byteBuffer, int i10, int i11, C15927i c15927i) throws IOException {
            return this.f99709a.m95294b(ImageDecoder.createSource(byteBuffer), i10, i11, c15927i);
        }

        @Override // p477m8.InterfaceC15929k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo81380b(ByteBuffer byteBuffer, C15927i c15927i) throws IOException {
            return this.f99709a.m95296d(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: x8.e$c */
    public static final class c implements InterfaceC15929k<InputStream, Drawable> {

        /* JADX INFO: renamed from: a */
        public final C20099e f99710a;

        public c(C20099e c20099e) {
            this.f99710a = c20099e;
        }

        @Override // p477m8.InterfaceC15929k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC16723v<Drawable> mo81379a(InputStream inputStream, int i10, int i11, C15927i c15927i) throws IOException {
            return this.f99710a.m95294b(ImageDecoder.createSource(C14186a.m74621b(inputStream)), i10, i11, c15927i);
        }

        @Override // p477m8.InterfaceC15929k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo81380b(InputStream inputStream, C15927i c15927i) throws IOException {
            return this.f99710a.m95295c(inputStream);
        }
    }

    public C20099e(List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
        this.f99706a = list;
        this.f99707b = interfaceC17417b;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15929k<ByteBuffer, Drawable> m95292a(List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
        return new b(new C20099e(list, interfaceC17417b));
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC15929k<InputStream, Drawable> m95293f(List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
        return new c(new C20099e(list, interfaceC17417b));
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC16723v<Drawable> m95294b(ImageDecoder.Source source, int i10, int i11, C15927i c15927i) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C18976b(i10, i11, c15927i));
        if (C17999b.m87764a(drawableDecodeDrawable)) {
            return new a(C18000c.m87765a(drawableDecodeDrawable));
        }
        C18217d1.m88556a("Received unexpected drawable type for animated image, failing: ", drawableDecodeDrawable);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m95295c(InputStream inputStream) throws IOException {
        return m95297e(C8212a.m43671f(this.f99706a, inputStream, this.f99707b));
    }

    /* JADX INFO: renamed from: d */
    public boolean m95296d(ByteBuffer byteBuffer) throws IOException {
        return m95297e(C8212a.m43672g(this.f99706a, byteBuffer));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m95297e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }
}
