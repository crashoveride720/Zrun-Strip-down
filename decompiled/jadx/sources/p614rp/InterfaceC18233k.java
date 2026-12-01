package p614rp;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: rp.k */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC18233k extends InterfaceC18258w0, WritableByteChannel {
    /* JADX INFO: renamed from: A */
    InterfaceC18233k mo88600A() throws IOException;

    /* JADX INFO: renamed from: E */
    InterfaceC18233k mo88608E() throws IOException;

    /* JADX INFO: renamed from: O */
    InterfaceC18233k mo88620O(String str) throws IOException;

    /* JADX INFO: renamed from: T */
    InterfaceC18233k mo88624T(String str, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: Y */
    InterfaceC18233k mo88627Y(C18241o c18241o) throws IOException;

    /* JADX INFO: renamed from: Z0 */
    InterfaceC18233k mo88629Z0(long j10) throws IOException;

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    void flush() throws IOException;

    /* JADX INFO: renamed from: q */
    C18231j mo88656q();

    /* JADX INFO: renamed from: r0 */
    long mo88658r0(InterfaceC18262y0 interfaceC18262y0) throws IOException;

    /* JADX INFO: renamed from: u0 */
    InterfaceC18233k mo88661u0(long j10) throws IOException;

    InterfaceC18233k write(byte[] bArr) throws IOException;

    InterfaceC18233k write(byte[] bArr, int i10, int i11) throws IOException;

    InterfaceC18233k writeByte(int i10) throws IOException;

    InterfaceC18233k writeInt(int i10) throws IOException;

    InterfaceC18233k writeShort(int i10) throws IOException;
}
