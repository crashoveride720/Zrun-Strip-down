package p381i0;

import androidx.camera.core.InterfaceC0667d;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;
import p022b0.C1374h2;

/* JADX INFO: renamed from: i0.d */
/* JADX INFO: loaded from: classes.dex */
public class C14432d {

    /* JADX INFO: renamed from: a */
    public final IncorrectJpegMetadataQuirk f79256a;

    public C14432d(C1374h2 c1374h2) {
        this.f79256a = (IncorrectJpegMetadataQuirk) c1374h2.m7334b(IncorrectJpegMetadataQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m75368a(InterfaceC0667d interfaceC0667d) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f79256a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.m3129f(interfaceC0667d);
        }
        ByteBuffer byteBufferMo163q = interfaceC0667d.mo162z0()[0].mo163q();
        byte[] bArr = new byte[byteBufferMo163q.capacity()];
        byteBufferMo163q.rewind();
        byteBufferMo163q.get(bArr);
        return bArr;
    }
}
