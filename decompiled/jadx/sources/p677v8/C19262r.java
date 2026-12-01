package p677v8;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p365h9.C14186a;
import p383i2.C14461a;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: v8.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C19262r implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: a */
    public int mo43661a(InputStream inputStream, InterfaceC17417b interfaceC17417b) throws IOException {
        int iM75640m = new C14461a(inputStream).m75640m("Orientation", 1);
        if (iM75640m == 0) {
            return -1;
        }
        return iM75640m;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public ImageHeaderParser.ImageType mo43662b(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public ImageHeaderParser.ImageType mo43663c(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public int mo43664d(ByteBuffer byteBuffer, InterfaceC17417b interfaceC17417b) throws IOException {
        return mo43661a(C14186a.m74626g(byteBuffer), interfaceC17417b);
    }
}
