package p505o3;

import androidx.media3.common.C1072a;
import kg.AbstractC15407z;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: o3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C16646g implements InterfaceC16640a {

    /* JADX INFO: renamed from: a */
    public final C1072a f86537a;

    public C16646g(C1072a c1072a) {
        this.f86537a = c1072a;
    }

    /* JADX INFO: renamed from: a */
    public static String m83449a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83450b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC16640a m83451c(C18615i0 c18615i0) {
        c18615i0.m90114b0(4);
        int iM90136y = c18615i0.m90136y();
        int iM90136y2 = c18615i0.m90136y();
        c18615i0.m90114b0(4);
        int iM90136y3 = c18615i0.m90136y();
        String strM83449a = m83449a(iM90136y3);
        if (strM83449a != null) {
            C1072a.b bVar = new C1072a.b();
            bVar.m5453D0(iM90136y).m5472h0(iM90136y2).m5489y0(strM83449a);
            return new C16646g(bVar.m5454P());
        }
        C18642w.m90344i("StreamFormatChunk", "Ignoring track with unsupported compression " + iM90136y3);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC16640a m83452d(int i10, C18615i0 c18615i0) {
        if (i10 == 2) {
            return m83451c(c18615i0);
        }
        if (i10 == 1) {
            return m83453e(c18615i0);
        }
        C18642w.m90344i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + C18643w0.m90437n0(i10));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC16640a m83453e(C18615i0 c18615i0) {
        int iM90088D = c18615i0.m90088D();
        String strM83450b = m83450b(iM90088D);
        if (strM83450b == null) {
            C18642w.m90344i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM90088D);
            return null;
        }
        int iM90088D2 = c18615i0.m90088D();
        int iM90136y = c18615i0.m90136y();
        c18615i0.m90114b0(6);
        int iM90409c0 = C18643w0.m90409c0(c18615i0.m90088D());
        int iM90088D3 = c18615i0.m90111a() > 0 ? c18615i0.m90088D() : 0;
        C1072a.b bVar = new C1072a.b();
        bVar.m5489y0(strM83450b).m5458T(iM90088D2).m5490z0(iM90136y);
        if (strM83450b.equals("audio/raw") && iM90409c0 != 0) {
            bVar.m5483s0(iM90409c0);
        }
        if (strM83450b.equals("audio/mp4a-latm") && iM90088D3 > 0) {
            byte[] bArr = new byte[iM90088D3];
            c18615i0.m90128q(bArr, 0, iM90088D3);
            bVar.m5475k0(AbstractC15407z.m79720D(bArr));
        }
        return new C16646g(bVar.m5454P());
    }

    @Override // p505o3.InterfaceC16640a
    public int getType() {
        return 1718776947;
    }
}
