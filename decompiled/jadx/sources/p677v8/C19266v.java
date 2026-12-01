package p677v8;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;
import p365h9.C14186a;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C19266v implements InterfaceC15929k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C19248e f97305a = new C19248e();

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(InputStream inputStream, int i10, int i11, C15927i c15927i) throws IOException {
        return this.f97305a.m92914c(ImageDecoder.createSource(C14186a.m74621b(inputStream)), i10, i11, c15927i);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(InputStream inputStream, C15927i c15927i) throws IOException {
        return true;
    }
}
