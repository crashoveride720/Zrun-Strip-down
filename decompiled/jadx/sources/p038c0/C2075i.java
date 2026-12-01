package p038c0;

import com.baidu.p055ar.C2923a0;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import p630t1.C18595i;

/* JADX INFO: renamed from: c0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2075i extends FilterOutputStream {

    /* JADX INFO: renamed from: g */
    public static final byte[] f9541g = "Exif\u0000\u0000".getBytes(C2073g.f9508e);

    /* JADX INFO: renamed from: a */
    public final C2074h f9542a;

    /* JADX INFO: renamed from: b */
    public final byte[] f9543b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f9544c;

    /* JADX INFO: renamed from: d */
    public int f9545d;

    /* JADX INFO: renamed from: e */
    public int f9546e;

    /* JADX INFO: renamed from: f */
    public int f9547f;

    /* JADX INFO: renamed from: c0.i$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m8923a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public C2075i(OutputStream outputStream, C2074h c2074h) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f9543b = new byte[1];
        this.f9544c = ByteBuffer.allocate(4);
        this.f9545d = 0;
        this.f9542a = c2074h;
    }

    /* JADX INFO: renamed from: c */
    public final int m8921c(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f9544c.position());
        this.f9544c.put(bArr, i11, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    public final void m8922d(C2068b c2068b) throws IOException {
        C2074h c2074h;
        C2076j[][] c2076jArr = C2074h.f9522i;
        int[] iArr = new int[c2076jArr.length];
        int[] iArr2 = new int[c2076jArr.length];
        for (C2076j c2076j : C2074h.f9520g) {
            for (int i10 = 0; i10 < C2074h.f9522i.length; i10++) {
                this.f9542a.m8901c(i10).remove(c2076j.f9549b);
            }
        }
        if (!this.f9542a.m8901c(1).isEmpty()) {
            this.f9542a.m8901c(0).put(C2074h.f9520g[1].f9549b, C2073g.m8894f(0L, this.f9542a.m8902d()));
        }
        if (!this.f9542a.m8901c(2).isEmpty()) {
            this.f9542a.m8901c(0).put(C2074h.f9520g[2].f9549b, C2073g.m8894f(0L, this.f9542a.m8902d()));
        }
        if (!this.f9542a.m8901c(3).isEmpty()) {
            this.f9542a.m8901c(1).put(C2074h.f9520g[3].f9549b, C2073g.m8894f(0L, this.f9542a.m8902d()));
        }
        for (int i11 = 0; i11 < C2074h.f9522i.length; i11++) {
            Iterator<Map.Entry<String, C2073g>> it = this.f9542a.m8901c(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iM8898j = it.next().getValue().m8898j();
                if (iM8898j > 4) {
                    i12 += iM8898j;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        int i13 = 0;
        while (true) {
            int length = C2074h.f9522i.length;
            c2074h = this.f9542a;
            if (i13 >= length) {
                break;
            }
            if (!c2074h.m8901c(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.f9542a.m8901c(i13).size() * 12) + 6 + iArr2[i13];
            }
            i13++;
        }
        int i14 = size + 8;
        if (!c2074h.m8901c(1).isEmpty()) {
            this.f9542a.m8901c(0).put(C2074h.f9520g[1].f9549b, C2073g.m8894f(iArr[1], this.f9542a.m8902d()));
        }
        if (!this.f9542a.m8901c(2).isEmpty()) {
            this.f9542a.m8901c(0).put(C2074h.f9520g[2].f9549b, C2073g.m8894f(iArr[2], this.f9542a.m8902d()));
        }
        if (!this.f9542a.m8901c(3).isEmpty()) {
            this.f9542a.m8901c(1).put(C2074h.f9520g[3].f9549b, C2073g.m8894f(iArr[3], this.f9542a.m8902d()));
        }
        c2068b.m8845k(i14);
        c2068b.write(f9541g);
        c2068b.m8843g(this.f9542a.m8902d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c2068b.m8840c(this.f9542a.m8902d());
        c2068b.m8845k(42);
        c2068b.m8844j(8L);
        for (int i15 = 0; i15 < C2074h.f9522i.length; i15++) {
            if (!this.f9542a.m8901c(i15).isEmpty()) {
                c2068b.m8845k(this.f9542a.m8901c(i15).size());
                int size2 = iArr[i15] + 2 + (this.f9542a.m8901c(i15).size() * 12) + 4;
                for (Map.Entry<String, C2073g> entry : this.f9542a.m8901c(i15).entrySet()) {
                    int i16 = ((C2076j) C18595i.m90008h(C2074h.b.f9530f.get(i15).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f9548a;
                    C2073g value = entry.getValue();
                    int iM8898j2 = value.m8898j();
                    c2068b.m8845k(i16);
                    c2068b.m8845k(value.f9512a);
                    c2068b.m8842e(value.f9513b);
                    if (iM8898j2 > 4) {
                        c2068b.m8844j(size2);
                        size2 += iM8898j2;
                    } else {
                        c2068b.write(value.f9515d);
                        if (iM8898j2 < 4) {
                            while (iM8898j2 < 4) {
                                c2068b.m8841d(0);
                                iM8898j2++;
                            }
                        }
                    }
                }
                c2068b.m8844j(0L);
                Iterator<Map.Entry<String, C2073g>> it2 = this.f9542a.m8901c(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f9515d;
                    if (bArr.length > 4) {
                        c2068b.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        c2068b.m8840c(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f9546e;
            if ((i12 <= 0 && this.f9547f <= 0 && this.f9545d == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.f9546e -= iMin;
                i10 += iMin;
            }
            int i13 = this.f9547f;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.f9547f -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.f9545d;
            if (i14 == 0) {
                int iM8921c = m8921c(2, bArr, i10, i11);
                i10 += iM8921c;
                i11 -= iM8921c;
                if (this.f9544c.position() < 2) {
                    return;
                }
                this.f9544c.rewind();
                if (this.f9544c.getShort() != -40) {
                    C2923a0.m12816a("Not a valid jpeg image, cannot write exif");
                    return;
                }
                ((FilterOutputStream) this).out.write(this.f9544c.array(), 0, 2);
                this.f9545d = 1;
                this.f9544c.rewind();
                C2068b c2068b = new C2068b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                c2068b.m8843g((short) -31);
                m8922d(c2068b);
            } else if (i14 != 1) {
                continue;
            } else {
                int iM8921c2 = m8921c(4, bArr, i10, i11);
                i10 += iM8921c2;
                i11 -= iM8921c2;
                if (this.f9544c.position() == 2 && this.f9544c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f9544c.array(), 0, 2);
                    this.f9544c.rewind();
                }
                if (this.f9544c.position() < 4) {
                    return;
                }
                this.f9544c.rewind();
                short s10 = this.f9544c.getShort();
                if (s10 == -31) {
                    this.f9546e = (this.f9544c.getShort() & 65535) - 2;
                    this.f9545d = 2;
                } else {
                    boolean zM8923a = a.m8923a(s10);
                    OutputStream outputStream = ((FilterOutputStream) this).out;
                    if (zM8923a) {
                        outputStream.write(this.f9544c.array(), 0, 4);
                        this.f9545d = 2;
                    } else {
                        outputStream.write(this.f9544c.array(), 0, 4);
                        this.f9547f = (this.f9544c.getShort() & 65535) - 2;
                    }
                }
                this.f9544c.rewind();
            }
        }
        if (i11 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f9543b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
