package p671v2;

import android.net.Uri;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C19181e extends AbstractC19177b {

    /* JADX INFO: renamed from: e */
    public C19189m f97004e;

    /* JADX INFO: renamed from: f */
    public byte[] f97005f;

    /* JADX INFO: renamed from: g */
    public int f97006g;

    /* JADX INFO: renamed from: h */
    public int f97007h;

    public C19181e() {
        super(false);
    }

    @Override // p671v2.InterfaceC19182f
    public void close() {
        if (this.f97005f != null) {
            this.f97005f = null;
            m92675p();
        }
        this.f97004e = null;
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        C19189m c19189m = this.f97004e;
        if (c19189m != null) {
            return c19189m.f97022a;
        }
        return null;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws IOException {
        m92676q(c19189m);
        this.f97004e = c19189m;
        Uri uriNormalizeScheme = c19189m.f97022a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C18598a.m90013b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM90404a1 = C18643w0.m90404a1(uriNormalizeScheme.getSchemeSpecificPart(), SystemInfoUtil.COMMA);
        if (strArrM90404a1.length != 2) {
            throw C17555d0.m85645b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM90404a1[1];
        if (strArrM90404a1[0].contains(";base64")) {
            try {
                this.f97005f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw C17555d0.m85645b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f97005f = C18643w0.m90439o0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j10 = c19189m.f97028g;
        byte[] bArr = this.f97005f;
        if (j10 > bArr.length) {
            this.f97005f = null;
            throw new C19186j(2008);
        }
        int i10 = (int) j10;
        this.f97006g = i10;
        int length = bArr.length - i10;
        this.f97007h = length;
        long j11 = c19189m.f97029h;
        if (j11 != -1) {
            this.f97007h = (int) Math.min(length, j11);
        }
        m92677r(c19189m);
        long j12 = c19189m.f97029h;
        return j12 != -1 ? j12 : this.f97007h;
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f97007h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(C18643w0.m90423h(this.f97005f), this.f97006g, bArr, i10, iMin);
        this.f97006g += iMin;
        this.f97007h -= iMin;
        m92674o(iMin);
        return iMin;
    }
}
