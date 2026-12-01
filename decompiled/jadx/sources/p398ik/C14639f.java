package p398ik;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import p383i2.C14461a;

/* JADX INFO: renamed from: ik.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14639f {

    /* JADX INFO: renamed from: b */
    public static final byte[] f80115b = "Exif\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: c */
    public static final int[] f80116c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: a */
    public final b f80117a;

    /* JADX INFO: renamed from: ik.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f80118a;

        public a(byte[] bArr, int i10) {
            this.f80118a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        /* JADX INFO: renamed from: a */
        public short m76214a(int i10) {
            return this.f80118a.getShort(i10);
        }

        /* JADX INFO: renamed from: b */
        public int m76215b(int i10) {
            return this.f80118a.getInt(i10);
        }

        /* JADX INFO: renamed from: c */
        public int m76216c() {
            return this.f80118a.remaining();
        }

        /* JADX INFO: renamed from: d */
        public void m76217d(ByteOrder byteOrder) {
            this.f80118a.order(byteOrder);
        }
    }

    /* JADX INFO: renamed from: ik.f$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        int mo76218a() throws IOException;

        /* JADX INFO: renamed from: b */
        int mo76219b(byte[] bArr, int i10) throws IOException;

        /* JADX INFO: renamed from: c */
        short mo76220c() throws IOException;

        long skip(long j10) throws IOException;
    }

    /* JADX INFO: renamed from: ik.f$c */
    public static class c implements b {

        /* JADX INFO: renamed from: a */
        public final InputStream f80119a;

        public c(InputStream inputStream) {
            this.f80119a = inputStream;
        }

        @Override // p398ik.C14639f.b
        /* JADX INFO: renamed from: a */
        public int mo76218a() throws IOException {
            return ((this.f80119a.read() << 8) & 65280) | (this.f80119a.read() & 255);
        }

        @Override // p398ik.C14639f.b
        /* JADX INFO: renamed from: b */
        public int mo76219b(byte[] bArr, int i10) throws IOException {
            int i11 = i10;
            while (i11 > 0) {
                int i12 = this.f80119a.read(bArr, i10 - i11, i11);
                if (i12 == -1) {
                    break;
                }
                i11 -= i12;
            }
            return i10 - i11;
        }

        @Override // p398ik.C14639f.b
        /* JADX INFO: renamed from: c */
        public short mo76220c() throws IOException {
            return (short) (this.f80119a.read() & 255);
        }

        @Override // p398ik.C14639f.b
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f80119a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f80119a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    public C14639f(InputStream inputStream) {
        this.f80117a = new c(inputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m76206a(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    /* JADX INFO: renamed from: b */
    public static void m76207b(C14461a c14461a, int i10, int i11, String str) throws Throwable {
        String[] strArr = {"FNumber", "DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "PhotographicSensitivity", "Make", "Model", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal", "WhiteBalance"};
        try {
            C14461a c14461a2 = new C14461a(str);
            for (int i12 = 0; i12 < 22; i12++) {
                String str2 = strArr[i12];
                String strM75637k = c14461a.m75637k(str2);
                if (!TextUtils.isEmpty(strM75637k)) {
                    c14461a2.m75632h0(str2, strM75637k);
                }
            }
            c14461a2.m75632h0("ImageWidth", String.valueOf(i10));
            c14461a2.m75632h0("ImageLength", String.valueOf(i11));
            c14461a2.m75632h0("Orientation", "0");
            c14461a2.m75624c0();
        } catch (IOException e10) {
            Log.d("ImageHeaderParser", e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76208d(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    /* JADX INFO: renamed from: g */
    public static int m76209g(a aVar) {
        ByteOrder byteOrder;
        short sM76214a = aVar.m76214a(6);
        if (sM76214a == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sM76214a == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) sM76214a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.m76217d(byteOrder);
        int iM76215b = aVar.m76215b(10) + 6;
        short sM76214a2 = aVar.m76214a(iM76215b);
        for (int i10 = 0; i10 < sM76214a2; i10++) {
            int iM76206a = m76206a(iM76215b, i10);
            short sM76214a3 = aVar.m76214a(iM76206a);
            if (sM76214a3 == 274) {
                short sM76214a4 = aVar.m76214a(iM76206a + 2);
                if (sM76214a4 >= 1 && sM76214a4 <= 12) {
                    int iM76215b2 = aVar.m76215b(iM76206a + 4);
                    if (iM76215b2 >= 0) {
                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                            Log.d("ImageHeaderParser", "Got tagIndex=" + i10 + " tagType=" + ((int) sM76214a3) + " formatCode=" + ((int) sM76214a4) + " componentCount=" + iM76215b2);
                        }
                        int i11 = iM76215b2 + f80116c[sM76214a4];
                        if (i11 <= 4) {
                            int i12 = iM76206a + 8;
                            if (i12 >= 0 && i12 <= aVar.m76216c()) {
                                if (i11 >= 0 && i11 + i12 <= aVar.m76216c()) {
                                    return aVar.m76214a(i12);
                                }
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    Log.d("ImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sM76214a3));
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                Log.d("ImageHeaderParser", "Illegal tagValueOffset=" + i12 + " tagType=" + ((int) sM76214a3));
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            Log.d("ImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM76214a4));
                        }
                    } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                        Log.d("ImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Got invalid format code = " + ((int) sM76214a4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public int m76210c() throws IOException {
        int iMo76218a = this.f80117a.mo76218a();
        if (!m76208d(iMo76218a)) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + iMo76218a);
            }
            return -1;
        }
        int iM76212f = m76212f();
        if (iM76212f != -1) {
            return m76213h(new byte[iM76212f], iM76212f);
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m76211e(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > f80115b.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f80115b;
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

    /* JADX INFO: renamed from: f */
    public final int m76212f() throws IOException {
        short sMo76220c;
        int iMo76218a;
        long j10;
        long jSkip;
        do {
            short sMo76220c2 = this.f80117a.mo76220c();
            if (sMo76220c2 != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) sMo76220c2));
                }
                return -1;
            }
            sMo76220c = this.f80117a.mo76220c();
            if (sMo76220c == 218) {
                return -1;
            }
            if (sMo76220c == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iMo76218a = this.f80117a.mo76218a() - 2;
            if (sMo76220c == 225) {
                return iMo76218a;
            }
            j10 = iMo76218a;
            jSkip = this.f80117a.skip(j10);
        } while (jSkip == j10);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) sMo76220c) + ", wanted to skip: " + iMo76218a + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public final int m76213h(byte[] bArr, int i10) throws IOException {
        int iMo76219b = this.f80117a.mo76219b(bArr, i10);
        if (iMo76219b == i10) {
            if (m76211e(bArr, i10)) {
                return m76209g(new a(bArr, i10));
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to read exif segment data, length: " + i10 + ", actually read: " + iMo76219b);
        }
        return -1;
    }
}
