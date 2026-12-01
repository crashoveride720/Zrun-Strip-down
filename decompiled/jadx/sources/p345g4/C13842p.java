package p345g4;

import java.nio.ByteBuffer;
import java.util.UUID;
import okhttp3.internal.http2.Http2Connection;
import p631t2.C18615i0;
import p631t2.C18642w;

/* JADX INFO: renamed from: g4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C13842p {

    /* JADX INFO: renamed from: g4.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final UUID f76972a;

        /* JADX INFO: renamed from: b */
        public final int f76973b;

        /* JADX INFO: renamed from: c */
        public final byte[] f76974c;

        /* JADX INFO: renamed from: d */
        public final UUID[] f76975d;

        public a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f76972a = uuid;
            this.f76973b = i10;
            this.f76974c = bArr;
            this.f76975d = uuidArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m73512a(UUID uuid, byte[] bArr) {
        return m73513b(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m73513b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m73514c(byte[] bArr) {
        return m73515d(bArr) != null;
    }

    /* JADX INFO: renamed from: d */
    public static a m73515d(byte[] bArr) {
        UUID[] uuidArr;
        C18615i0 c18615i0 = new C18615i0(bArr);
        if (c18615i0.m90121j() < 32) {
            return null;
        }
        c18615i0.m90112a0(0);
        int iM90111a = c18615i0.m90111a();
        int iM90132u = c18615i0.m90132u();
        if (iM90132u != iM90111a) {
            C18642w.m90344i("PsshAtomUtil", "Advertised atom size (" + iM90132u + ") does not match buffer size: " + iM90111a);
            return null;
        }
        int iM90132u2 = c18615i0.m90132u();
        if (iM90132u2 != 1886614376) {
            C18642w.m90344i("PsshAtomUtil", "Atom type is not pssh: " + iM90132u2);
            return null;
        }
        int iM73374q = C13828b.m73374q(c18615i0.m90132u());
        if (iM73374q > 1) {
            C18642w.m90344i("PsshAtomUtil", "Unsupported pssh version: " + iM73374q);
            return null;
        }
        UUID uuid = new UUID(c18615i0.m90089E(), c18615i0.m90089E());
        if (iM73374q == 1) {
            int iM90100P = c18615i0.m90100P();
            uuidArr = new UUID[iM90100P];
            for (int i10 = 0; i10 < iM90100P; i10++) {
                uuidArr[i10] = new UUID(c18615i0.m90089E(), c18615i0.m90089E());
            }
        } else {
            uuidArr = null;
        }
        int iM90100P2 = c18615i0.m90100P();
        int iM90111a2 = c18615i0.m90111a();
        if (iM90100P2 == iM90111a2) {
            byte[] bArr2 = new byte[iM90100P2];
            c18615i0.m90128q(bArr2, 0, iM90100P2);
            return new a(uuid, iM73374q, bArr2, uuidArr);
        }
        C18642w.m90344i("PsshAtomUtil", "Atom data size (" + iM90100P2 + ") does not match the bytes left: " + iM90111a2);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m73516e(byte[] bArr, UUID uuid) {
        a aVarM73515d = m73515d(bArr);
        if (aVarM73515d == null) {
            return null;
        }
        if (uuid.equals(aVarM73515d.f76972a)) {
            return aVarM73515d.f76974c;
        }
        C18642w.m90344i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarM73515d.f76972a + ".");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static UUID m73517f(byte[] bArr) {
        a aVarM73515d = m73515d(bArr);
        if (aVarM73515d == null) {
            return null;
        }
        return aVarM73515d.f76972a;
    }

    /* JADX INFO: renamed from: g */
    public static int m73518g(byte[] bArr) {
        a aVarM73515d = m73515d(bArr);
        if (aVarM73515d == null) {
            return -1;
        }
        return aVarM73515d.f76973b;
    }
}
