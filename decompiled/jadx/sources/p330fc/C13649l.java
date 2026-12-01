package p330fc;

import java.nio.ByteBuffer;
import java.util.UUID;
import okhttp3.internal.http2.Http2Connection;
import p456ld.C15681b0;
import p456ld.C15710s;

/* JADX INFO: renamed from: fc.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C13649l {

    /* JADX INFO: renamed from: fc.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final UUID f76319a;

        /* JADX INFO: renamed from: b */
        public final int f76320b;

        /* JADX INFO: renamed from: c */
        public final byte[] f76321c;

        public a(UUID uuid, int i10, byte[] bArr) {
            this.f76319a = uuid;
            this.f76320b = i10;
            this.f76321c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m72843a(UUID uuid, byte[] bArr) {
        return m72844b(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m72844b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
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
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m72845c(byte[] bArr) {
        return m72846d(bArr) != null;
    }

    /* JADX INFO: renamed from: d */
    public static a m72846d(byte[] bArr) {
        C15681b0 c15681b0 = new C15681b0(bArr);
        if (c15681b0.m80441f() < 32) {
            return null;
        }
        c15681b0.m80434P(0);
        if (c15681b0.m80449n() != c15681b0.m80436a() + 4 || c15681b0.m80449n() != 1886614376) {
            return null;
        }
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        if (iM72717c > 1) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Unsupported pssh version: ");
            sb2.append(iM72717c);
            C15710s.m80717i("PsshAtomUtil", sb2.toString());
            return null;
        }
        UUID uuid = new UUID(c15681b0.m80458w(), c15681b0.m80458w());
        if (iM72717c == 1) {
            c15681b0.m80435Q(c15681b0.m80426H() * 16);
        }
        int iM80426H = c15681b0.m80426H();
        if (iM80426H != c15681b0.m80436a()) {
            return null;
        }
        byte[] bArr2 = new byte[iM80426H];
        c15681b0.m80445j(bArr2, 0, iM80426H);
        return new a(uuid, iM72717c, bArr2);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m72847e(byte[] bArr, UUID uuid) {
        a aVarM72846d = m72846d(bArr);
        if (aVarM72846d == null) {
            return null;
        }
        if (uuid.equals(aVarM72846d.f76319a)) {
            return aVarM72846d.f76321c;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(aVarM72846d.f76319a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb2.append("UUID mismatch. Expected: ");
        sb2.append(strValueOf);
        sb2.append(", got: ");
        sb2.append(strValueOf2);
        sb2.append(".");
        C15710s.m80717i("PsshAtomUtil", sb2.toString());
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static UUID m72848f(byte[] bArr) {
        a aVarM72846d = m72846d(bArr);
        if (aVarM72846d == null) {
            return null;
        }
        return aVarM72846d.f76319a;
    }

    /* JADX INFO: renamed from: g */
    public static int m72849g(byte[] bArr) {
        a aVarM72846d = m72846d(bArr);
        if (aVarM72846d == null) {
            return -1;
        }
        return aVarM72846d.f76320b;
    }
}
