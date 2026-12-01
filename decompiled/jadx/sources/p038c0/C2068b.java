package p038c0;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: c0.b */
/* JADX INFO: loaded from: classes.dex */
public class C2068b extends FilterOutputStream {

    /* JADX INFO: renamed from: a */
    public final OutputStream f9496a;

    /* JADX INFO: renamed from: b */
    public ByteOrder f9497b;

    public C2068b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f9496a = outputStream;
        this.f9497b = byteOrder;
    }

    /* JADX INFO: renamed from: c */
    public void m8840c(ByteOrder byteOrder) {
        this.f9497b = byteOrder;
    }

    /* JADX INFO: renamed from: d */
    public void m8841d(int i10) throws IOException {
        this.f9496a.write(i10);
    }

    /* JADX INFO: renamed from: e */
    public void m8842e(int i10) throws IOException {
        ByteOrder byteOrder = this.f9497b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f9496a.write(i10 & 255);
            this.f9496a.write((i10 >>> 8) & 255);
            this.f9496a.write((i10 >>> 16) & 255);
            this.f9496a.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f9496a.write((i10 >>> 24) & 255);
            this.f9496a.write((i10 >>> 16) & 255);
            this.f9496a.write((i10 >>> 8) & 255);
            this.f9496a.write(i10 & 255);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m8843g(short s10) throws IOException {
        ByteOrder byteOrder = this.f9497b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f9496a.write(s10 & 255);
            this.f9496a.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f9496a.write((s10 >>> 8) & 255);
            this.f9496a.write(s10 & 255);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m8844j(long j10) throws IOException {
        m8842e((int) j10);
    }

    /* JADX INFO: renamed from: k */
    public void m8845k(int i10) throws IOException {
        m8843g((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f9496a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f9496a.write(bArr, i10, i11);
    }
}
