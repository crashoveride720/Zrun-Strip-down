package p777z8;

import android.util.Log;
import com.bumptech.glide.load.C8212a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: z8.j */
/* JADX INFO: loaded from: classes3.dex */
public class C21112j implements InterfaceC15929k<InputStream, C21105c> {

    /* JADX INFO: renamed from: a */
    public final List<ImageHeaderParser> f102613a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15929k<ByteBuffer, C21105c> f102614b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17417b f102615c;

    public C21112j(List<ImageHeaderParser> list, InterfaceC15929k<ByteBuffer, C21105c> interfaceC15929k, InterfaceC17417b interfaceC17417b) {
        this.f102613a = list;
        this.f102614b = interfaceC15929k;
        this.f102615c = interfaceC17417b;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m98627e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<C21105c> mo81379a(InputStream inputStream, int i10, int i11, C15927i c15927i) throws IOException {
        byte[] bArrM98627e = m98627e(inputStream);
        if (bArrM98627e == null) {
            return null;
        }
        return this.f102614b.mo81379a(ByteBuffer.wrap(bArrM98627e), i10, i11, c15927i);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(InputStream inputStream, C15927i c15927i) throws IOException {
        return !((Boolean) c15927i.m81374a(C21111i.f102612b)).booleanValue() && C8212a.m43671f(this.f102613a, inputStream, this.f102615c) == ImageHeaderParser.ImageType.GIF;
    }
}
