package p677v8;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.C17420e;
import p555p8.InterfaceC17419d;
import p653u8.C18976b;

/* JADX INFO: renamed from: v8.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19248e implements InterfaceC15929k<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17419d f97235a = new C17420e();

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC16723v<Bitmap> mo81379a(ImageDecoder.Source source, int i10, int i11, C15927i c15927i) throws IOException {
        return m92914c(C19246d.m92910a(source), i10, i11, c15927i);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo81380b(ImageDecoder.Source source, C15927i c15927i) throws IOException {
        return m92915d(C19246d.m92910a(source), c15927i);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC16723v<Bitmap> m92914c(ImageDecoder.Source source, int i10, int i11, C15927i c15927i) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C18976b(i10, i11, c15927i));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new C19250f(bitmapDecodeBitmap, this.f97235a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m92915d(ImageDecoder.Source source, C15927i c15927i) throws IOException {
        return true;
    }
}
