package p614rp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: rp.l */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC18235l extends InterfaceC18262y0, ReadableByteChannel {
    /* JADX INFO: renamed from: B0 */
    C18241o mo88603B0(long j10) throws IOException;

    /* JADX INFO: renamed from: H */
    String mo88613H(long j10) throws IOException;

    /* JADX INFO: renamed from: K0 */
    byte[] mo88617K0() throws IOException;

    /* JADX INFO: renamed from: M0 */
    boolean mo88618M0() throws IOException;

    /* JADX INFO: renamed from: N0 */
    boolean mo88619N0(long j10, C18241o c18241o) throws IOException;

    /* JADX INFO: renamed from: Q */
    long mo88622Q(InterfaceC18258w0 interfaceC18258w0) throws IOException;

    /* JADX INFO: renamed from: Q0 */
    long mo88623Q0() throws IOException;

    /* JADX INFO: renamed from: X */
    boolean mo88625X(long j10) throws IOException;

    /* JADX INFO: renamed from: X0 */
    String mo88626X0(Charset charset) throws IOException;

    /* JADX INFO: renamed from: b1 */
    long mo88631b1(C18241o c18241o) throws IOException;

    /* JADX INFO: renamed from: c1 */
    C18241o mo88633c1() throws IOException;

    /* JADX INFO: renamed from: d0 */
    String mo88634d0() throws IOException;

    /* JADX INFO: renamed from: d1 */
    int mo88635d1(C18232j0 c18232j0) throws IOException;

    /* JADX INFO: renamed from: g0 */
    byte[] mo88640g0(long j10) throws IOException;

    /* JADX INFO: renamed from: j0 */
    short mo88645j0() throws IOException;

    /* JADX INFO: renamed from: j1 */
    int mo88646j1() throws IOException;

    /* JADX INFO: renamed from: k0 */
    long mo88648k0(C18241o c18241o) throws IOException;

    /* JADX INFO: renamed from: l0 */
    long mo88650l0() throws IOException;

    InterfaceC18235l peek();

    /* JADX INFO: renamed from: q */
    C18231j mo88656q();

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    /* JADX INFO: renamed from: s0 */
    void mo88659s0(long j10) throws IOException;

    /* JADX INFO: renamed from: s1 */
    long mo88660s1() throws IOException;

    void skip(long j10) throws IOException;

    /* JADX INFO: renamed from: u1 */
    InputStream mo88662u1();

    /* JADX INFO: renamed from: v1 */
    void mo88663v1(C18231j c18231j, long j10) throws IOException;

    /* JADX INFO: renamed from: x */
    C18231j mo88665x();

    /* JADX INFO: renamed from: y0 */
    String mo88668y0(long j10) throws IOException;
}
