package p649u4;

import android.util.Pair;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.util.Arrays;
import p472m3.InterfaceC15891q;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: u4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C18962d {

    /* JADX INFO: renamed from: a */
    public static final byte[] f96401a = {0, 0, 0, 0, 16, 0, -128, 0, 0, CommandCode.COMMAND_TEST_GET_FLASH, 0, CommandCode.COMMAND_RET_BF_DATA, -101, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO};

    /* JADX INFO: renamed from: b */
    public static final byte[] f96402b = {0, 0, CommandCode.COMMAND_RET_SYNCH_STATE, 7, -45, 17, CommandCode.COMMAND_CONRQ_GeoInfo, 68, -56, CommandCode.COMMAND_RET_UPDATE, -54, 0, 0, 0};

    /* JADX INFO: renamed from: u4.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f96403a;

        /* JADX INFO: renamed from: b */
        public final long f96404b;

        public a(int i10, long j10) {
            this.f96403a = i10;
            this.f96404b = j10;
        }

        /* JADX INFO: renamed from: a */
        public static a m92166a(InterfaceC15891q interfaceC15891q, C18615i0 c18615i0) throws IOException {
            interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 8);
            c18615i0.m90112a0(0);
            return new a(c18615i0.m90132u(), c18615i0.m90086B());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m92161a(InterfaceC15891q interfaceC15891q) throws IOException {
        C18615i0 c18615i0 = new C18615i0(8);
        int i10 = a.m92166a(interfaceC15891q, c18615i0).f96403a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 4);
        c18615i0.m90112a0(0);
        int iM90132u = c18615i0.m90132u();
        if (iM90132u == 1463899717) {
            return true;
        }
        C18642w.m90339d("WavHeaderReader", "Unsupported form type: " + iM90132u);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static C18961c m92162b(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr;
        C18615i0 c18615i0 = new C18615i0(16);
        a aVarM92164d = m92164d(1718449184, interfaceC15891q, c18615i0);
        C18598a.m90018g(aVarM92164d.f96404b >= 16);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 16);
        c18615i0.m90112a0(0);
        int iM90088D = c18615i0.m90088D();
        int iM90088D2 = c18615i0.m90088D();
        int iM90087C = c18615i0.m90087C();
        int iM90087C2 = c18615i0.m90087C();
        int iM90088D3 = c18615i0.m90088D();
        int iM90088D4 = c18615i0.m90088D();
        int i10 = ((int) aVarM92164d.f96404b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC15891q.mo81226k(bArr, 0, i10);
            if (iM90088D == 65534 && i10 == 24) {
                C18615i0 c18615i1 = new C18615i0(bArr);
                c18615i1.m90088D();
                int iM90088D5 = c18615i1.m90088D();
                if (iM90088D5 != 0 && iM90088D5 != iM90088D4) {
                    throw C17555d0.m85646c("validBits ( " + iM90088D5 + ")  != bitsPerSample( " + iM90088D4 + ") are not supported");
                }
                int iM90087C3 = c18615i1.m90087C();
                if ((iM90087C3 >> 18) != 0) {
                    throw C17555d0.m85646c("invalid channel mask " + iM90087C3);
                }
                if (iM90087C3 != 0 && Integer.bitCount(iM90087C3) != iM90088D2) {
                    throw C17555d0.m85646c("invalid number of channels (" + Integer.bitCount(iM90087C3) + ") in channel mask " + iM90087C3);
                }
                iM90088D = c18615i1.m90088D();
                byte[] bArr2 = new byte[14];
                c18615i1.m90128q(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, f96401a) && !Arrays.equals(bArr2, f96402b)) {
                    throw C17555d0.m85646c("invalid wav format extension guid");
                }
            }
        } else {
            bArr = C18643w0.f94552f;
        }
        byte[] bArr3 = bArr;
        int i11 = iM90088D;
        interfaceC15891q.mo81224i((int) (interfaceC15891q.mo81221f() - interfaceC15891q.getPosition()));
        return new C18961c(i11, iM90088D2, iM90087C, iM90087C2, iM90088D3, iM90088D4, bArr3);
    }

    /* JADX INFO: renamed from: c */
    public static long m92163c(InterfaceC15891q interfaceC15891q) throws IOException {
        C18615i0 c18615i0 = new C18615i0(8);
        a aVarM92166a = a.m92166a(interfaceC15891q, c18615i0);
        if (aVarM92166a.f96403a != 1685272116) {
            interfaceC15891q.mo81219d();
            return -1L;
        }
        interfaceC15891q.mo81222g(8);
        c18615i0.m90112a0(0);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 8);
        long jM90137z = c18615i0.m90137z();
        interfaceC15891q.mo81224i(((int) aVarM92166a.f96404b) + 8);
        return jM90137z;
    }

    /* JADX INFO: renamed from: d */
    public static a m92164d(int i10, InterfaceC15891q interfaceC15891q, C18615i0 c18615i0) throws IOException {
        a aVarM92166a = a.m92166a(interfaceC15891q, c18615i0);
        while (aVarM92166a.f96403a != i10) {
            C18642w.m90344i("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarM92166a.f96403a);
            long j10 = aVarM92166a.f96404b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw C17555d0.m85646c("Chunk is too large (~2GB+) to skip; id: " + aVarM92166a.f96403a);
            }
            interfaceC15891q.mo81224i((int) j11);
            aVarM92166a = a.m92166a(interfaceC15891q, c18615i0);
        }
        return aVarM92166a;
    }

    /* JADX INFO: renamed from: e */
    public static Pair<Long, Long> m92165e(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81219d();
        a aVarM92164d = m92164d(1684108385, interfaceC15891q, new C18615i0(8));
        interfaceC15891q.mo81224i(8);
        return Pair.create(Long.valueOf(interfaceC15891q.getPosition()), Long.valueOf(aVarM92164d.f96404b));
    }
}
