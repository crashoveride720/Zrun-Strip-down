package p010a9;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p477m8.C15927i;
import p510o8.InterfaceC16723v;
import p698w8.C19682b;

/* JADX INFO: renamed from: a9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C0164a implements InterfaceC0168e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a */
    public final Bitmap.CompressFormat f665a;

    /* JADX INFO: renamed from: b */
    public final int f666b;

    public C0164a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // p010a9.InterfaceC0168e
    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<byte[]> mo787a(InterfaceC16723v<Bitmap> interfaceC16723v, C15927i c15927i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC16723v.get().compress(this.f665a, this.f666b, byteArrayOutputStream);
        interfaceC16723v.mo83702a();
        return new C19682b(byteArrayOutputStream.toByteArray());
    }

    public C0164a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f665a = compressFormat;
        this.f666b = i10;
    }
}
