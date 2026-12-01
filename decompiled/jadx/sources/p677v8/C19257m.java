package p677v8;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p365h9.C14196k;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: v8.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C19257m implements ImageHeaderParser {

    /* JADX INFO: renamed from: a */
    public static final byte[] f97253a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b */
    public static final int[] f97254b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: v8.m$a */
    public static final class a implements c {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f97255a;

        public a(ByteBuffer byteBuffer) {
            this.f97255a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: a */
        public int mo92957a() throws c.a {
            return (mo92959c() << 8) | mo92959c();
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: b */
        public int mo92958b(byte[] bArr, int i10) {
            int iMin = Math.min(i10, this.f97255a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f97255a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: c */
        public short mo92959c() throws c.a {
            if (this.f97255a.remaining() >= 1) {
                return (short) (this.f97255a.get() & 255);
            }
            throw new c.a();
        }

        @Override // p677v8.C19257m.c
        public long skip(long j10) {
            int iMin = (int) Math.min(this.f97255a.remaining(), j10);
            ByteBuffer byteBuffer = this.f97255a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: v8.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f97256a;

        public b(byte[] bArr, int i10) {
            this.f97256a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        /* JADX INFO: renamed from: a */
        public short m92960a(int i10) {
            if (m92962c(i10, 2)) {
                return this.f97256a.getShort(i10);
            }
            return (short) -1;
        }

        /* JADX INFO: renamed from: b */
        public int m92961b(int i10) {
            if (m92962c(i10, 4)) {
                return this.f97256a.getInt(i10);
            }
            return -1;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m92962c(int i10, int i11) {
            return this.f97256a.remaining() - i10 >= i11;
        }

        /* JADX INFO: renamed from: d */
        public int m92963d() {
            return this.f97256a.remaining();
        }

        /* JADX INFO: renamed from: e */
        public void m92964e(ByteOrder byteOrder) {
            this.f97256a.order(byteOrder);
        }
    }

    /* JADX INFO: renamed from: v8.m$c */
    public interface c {

        /* JADX INFO: renamed from: v8.m$c$a */
        public static final class a extends IOException {
            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* JADX INFO: renamed from: a */
        int mo92957a() throws IOException;

        /* JADX INFO: renamed from: b */
        int mo92958b(byte[] bArr, int i10) throws IOException;

        /* JADX INFO: renamed from: c */
        short mo92959c() throws IOException;

        long skip(long j10) throws IOException;
    }

    /* JADX INFO: renamed from: v8.m$d */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public final InputStream f97257a;

        public d(InputStream inputStream) {
            this.f97257a = inputStream;
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: a */
        public int mo92957a() throws IOException {
            return (mo92959c() << 8) | mo92959c();
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: b */
        public int mo92958b(byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f97257a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new c.a();
            }
            return i11;
        }

        @Override // p677v8.C19257m.c
        /* JADX INFO: renamed from: c */
        public short mo92959c() throws IOException {
            int i10 = this.f97257a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new c.a();
        }

        @Override // p677v8.C19257m.c
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f97257a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f97257a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m92948e(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m92949h(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    /* JADX INFO: renamed from: k */
    public static int m92950k(b bVar) {
        ByteOrder byteOrder;
        short sM92960a = bVar.m92960a(6);
        if (sM92960a != 18761) {
            if (sM92960a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sM92960a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.m92964e(byteOrder);
        int iM92961b = bVar.m92961b(10) + 6;
        short sM92960a2 = bVar.m92960a(iM92961b);
        for (int i10 = 0; i10 < sM92960a2; i10++) {
            int iM92948e = m92948e(iM92961b, i10);
            short sM92960a3 = bVar.m92960a(iM92948e);
            if (sM92960a3 == 274) {
                short sM92960a4 = bVar.m92960a(iM92948e + 2);
                if (sM92960a4 >= 1 && sM92960a4 <= 12) {
                    int iM92961b2 = bVar.m92961b(iM92948e + 4);
                    if (iM92961b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i10 + " tagType=" + ((int) sM92960a3) + " formatCode=" + ((int) sM92960a4) + " componentCount=" + iM92961b2);
                        }
                        int i11 = iM92961b2 + f97254b[sM92960a4];
                        if (i11 <= 4) {
                            int i12 = iM92948e + 8;
                            if (i12 >= 0 && i12 <= bVar.m92963d()) {
                                if (i11 >= 0 && i11 + i12 <= bVar.m92963d()) {
                                    return bVar.m92960a(i12);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sM92960a3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i12 + " tagType=" + ((int) sM92960a3));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM92960a4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sM92960a4));
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: a */
    public int mo43661a(InputStream inputStream, InterfaceC17417b interfaceC17417b) throws IOException {
        return m92951f(new d((InputStream) C14196k.m74656d(inputStream)), (InterfaceC17417b) C14196k.m74656d(interfaceC17417b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public ImageHeaderParser.ImageType mo43662b(ByteBuffer byteBuffer) throws IOException {
        return m92952g(new a((ByteBuffer) C14196k.m74656d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public ImageHeaderParser.ImageType mo43663c(InputStream inputStream) throws IOException {
        return m92952g(new d((InputStream) C14196k.m74656d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public int mo43664d(ByteBuffer byteBuffer, InterfaceC17417b interfaceC17417b) throws IOException {
        return m92951f(new a((ByteBuffer) C14196k.m74656d(byteBuffer)), (InterfaceC17417b) C14196k.m74656d(interfaceC17417b));
    }

    /* JADX INFO: renamed from: f */
    public final int m92951f(c cVar, InterfaceC17417b interfaceC17417b) throws IOException {
        try {
            int iMo92957a = cVar.mo92957a();
            if (!m92949h(iMo92957a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iMo92957a);
                }
                return -1;
            }
            int iM92954j = m92954j(cVar);
            if (iM92954j == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC17417b.mo85175c(iM92954j, byte[].class);
            try {
                return m92955l(cVar, bArr, iM92954j);
            } finally {
                interfaceC17417b.put(bArr);
            }
        } catch (c.a unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    public final ImageHeaderParser.ImageType m92952g(c cVar) throws IOException {
        try {
            int iMo92957a = cVar.mo92957a();
            if (iMo92957a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo92959c = (iMo92957a << 8) | cVar.mo92959c();
            if (iMo92959c == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo92959c2 = (iMo92959c << 8) | cVar.mo92959c();
            if (iMo92959c2 == -1991225785) {
                cVar.skip(21L);
                try {
                    return cVar.mo92959c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo92959c2 != 1380533830) {
                return m92956m(cVar, iMo92959c2);
            }
            cVar.skip(4L);
            if (((cVar.mo92957a() << 16) | cVar.mo92957a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo92957a2 = (cVar.mo92957a() << 16) | cVar.mo92957a();
            if ((iMo92957a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i10 = iMo92957a2 & 255;
            if (i10 != 88) {
                if (i10 != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                }
                cVar.skip(4L);
                return (cVar.mo92959c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            cVar.skip(4L);
            short sMo92959c = cVar.mo92959c();
            if ((sMo92959c & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            return (sMo92959c & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m92953i(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > f97253a.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f97253a;
                if (i11 >= bArr2.length) {
                    break;
                }
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public final int m92954j(c cVar) throws IOException {
        short sMo92959c;
        int iMo92957a;
        long j10;
        long jSkip;
        do {
            short sMo92959c2 = cVar.mo92959c();
            if (sMo92959c2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sMo92959c2));
                }
                return -1;
            }
            sMo92959c = cVar.mo92959c();
            if (sMo92959c == 218) {
                return -1;
            }
            if (sMo92959c == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iMo92957a = cVar.mo92957a() - 2;
            if (sMo92959c == 225) {
                return iMo92957a;
            }
            j10 = iMo92957a;
            jSkip = cVar.skip(j10);
        } while (jSkip == j10);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sMo92959c) + ", wanted to skip: " + iMo92957a + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public final int m92955l(c cVar, byte[] bArr, int i10) throws IOException {
        int iMo92958b = cVar.mo92958b(bArr, i10);
        if (iMo92958b == i10) {
            if (m92953i(bArr, i10)) {
                return m92950k(new b(bArr, i10));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i10 + ", actually read: " + iMo92958b);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final ImageHeaderParser.ImageType m92956m(c cVar, int i10) throws IOException {
        if (((cVar.mo92957a() << 16) | cVar.mo92957a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iMo92957a = (cVar.mo92957a() << 16) | cVar.mo92957a();
        if (iMo92957a == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i11 = 0;
        boolean z10 = iMo92957a == 1635150182;
        cVar.skip(4L);
        int i12 = i10 - 16;
        if (i12 % 4 == 0) {
            while (i11 < 5 && i12 > 0) {
                int iMo92957a2 = (cVar.mo92957a() << 16) | cVar.mo92957a();
                if (iMo92957a2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iMo92957a2 == 1635150182) {
                    z10 = true;
                }
                i11++;
                i12 -= 4;
            }
        }
        return z10 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }
}
