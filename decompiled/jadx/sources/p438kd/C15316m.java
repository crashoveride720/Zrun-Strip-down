package p438kd;

import android.net.Uri;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.net.URLDecoder;
import p416jg.C14882e;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18798j2;

/* JADX INFO: renamed from: kd.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C15316m extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public C15321r f82784e;

    /* JADX INFO: renamed from: f */
    public byte[] f82785f;

    /* JADX INFO: renamed from: g */
    public int f82786g;

    /* JADX INFO: renamed from: h */
    public int f82787h;

    public C15316m() {
        super(false);
    }

    @Override // p438kd.InterfaceC15317n
    public void close() {
        if (this.f82785f != null) {
            this.f82785f = null;
            m79198o();
        }
        this.f82784e = null;
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        C15321r c15321r = this.f82784e;
        if (c15321r != null) {
            return c15321r.f82795a;
        }
        return null;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws IOException {
        m79199p(c15321r);
        this.f82784e = c15321r;
        Uri uri = c15321r.f82795a;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        C15678a.m80390b(zEquals, strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        String[] strArrM80586F0 = C15703m0.m80586F0(uri.getSchemeSpecificPart(), SystemInfoUtil.COMMA);
        if (strArrM80586F0.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw C18798j2.m91185b(sb2.toString(), null);
        }
        String str = strArrM80586F0[1];
        if (strArrM80586F0[0].contains(";base64")) {
            try {
                this.f82785f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                String strValueOf3 = String.valueOf(str);
                throw C18798j2.m91185b(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e10);
            }
        } else {
            this.f82785f = C15703m0.m80631h0(URLDecoder.decode(str, C14882e.f81048a.name()));
        }
        long j10 = c15321r.f82801g;
        byte[] bArr = this.f82785f;
        if (j10 > bArr.length) {
            this.f82785f = null;
            throw new C15318o(2008);
        }
        int i10 = (int) j10;
        this.f82786g = i10;
        int length = bArr.length - i10;
        this.f82787h = length;
        long j11 = c15321r.f82802h;
        if (j11 != -1) {
            this.f82787h = (int) Math.min(length, j11);
        }
        m79200q(c15321r);
        long j12 = c15321r.f82802h;
        return j12 != -1 ? j12 : this.f82787h;
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f82787h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(C15703m0.m80634j(this.f82785f), this.f82786g, bArr, i10, iMin);
        this.f82786g += iMin;
        this.f82787h -= iMin;
        m79197n(iMin);
        return iMin;
    }
}
