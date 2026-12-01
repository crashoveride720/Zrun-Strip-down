package p653u8;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.EnumC15920b;
import p477m8.EnumC15928j;
import p677v8.AbstractC19258n;
import p677v8.C19259o;
import p677v8.C19264t;

/* JADX INFO: renamed from: u8.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18976b implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    public final C19264t f96441a = C19264t.m92998b();

    /* JADX INFO: renamed from: b */
    public final int f96442b;

    /* JADX INFO: renamed from: c */
    public final int f96443c;

    /* JADX INFO: renamed from: d */
    public final EnumC15920b f96444d;

    /* JADX INFO: renamed from: e */
    public final AbstractC19258n f96445e;

    /* JADX INFO: renamed from: f */
    public final boolean f96446f;

    /* JADX INFO: renamed from: g */
    public final EnumC15928j f96447g;

    /* JADX INFO: renamed from: u8.b$a */
    public class a implements ImageDecoder$OnPartialImageListener {
        public a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C18976b(int i10, int i11, C15927i c15927i) {
        this.f96442b = i10;
        this.f96443c = i11;
        this.f96444d = (EnumC15920b) c15927i.m81374a(C19259o.f97270f);
        this.f96445e = (AbstractC19258n) c15927i.m81374a(AbstractC19258n.f97265h);
        C15926h<Boolean> c15926h = C19259o.f97274j;
        this.f96446f = c15927i.m81374a(c15926h) != null && ((Boolean) c15927i.m81374a(c15926h)).booleanValue();
        this.f96447g = (EnumC15928j) c15927i.m81374a(C19259o.f97271g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f96441a.m93003f(this.f96442b, this.f96443c, this.f96446f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f96444d == EnumC15920b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f96442b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f96443c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo92966b = this.f96445e.mo92966b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo92966b);
        int iRound2 = Math.round(size.getHeight() * fMo92966b);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fMo92966b);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        EnumC15928j enumC15928j = this.f96447g;
        if (enumC15928j != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((enumC15928j == EnumC15928j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
