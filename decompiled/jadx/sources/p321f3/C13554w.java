package p321f3;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p631t2.C18598a;
import p631t2.C18615i0;
import p671v2.C19189m;
import p671v2.InterfaceC19176a0;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: f3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C13554w implements InterfaceC19182f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19182f f75906a;

    /* JADX INFO: renamed from: b */
    public final int f75907b;

    /* JADX INFO: renamed from: c */
    public final a f75908c;

    /* JADX INFO: renamed from: d */
    public final byte[] f75909d;

    /* JADX INFO: renamed from: e */
    public int f75910e;

    /* JADX INFO: renamed from: f3.w$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo72512c(C18615i0 c18615i0);
    }

    public C13554w(InterfaceC19182f interfaceC19182f, int i10, a aVar) {
        C18598a.m90012a(i10 > 0);
        this.f75906a = interfaceC19182f;
        this.f75907b = i10;
        this.f75908c = aVar;
        this.f75909d = new byte[1];
        this.f75910e = i10;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo72530c() {
        return this.f75906a.mo72530c();
    }

    @Override // p671v2.InterfaceC19182f
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        return this.f75906a.getUri();
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) {
        throw new UnsupportedOperationException();
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: n */
    public void mo72532n(InterfaceC19176a0 interfaceC19176a0) {
        C18598a.m90016e(interfaceC19176a0);
        this.f75906a.mo72532n(interfaceC19176a0);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m72533o() throws IOException {
        if (this.f75906a.read(this.f75909d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f75909d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f75906a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f75908c.mo72512c(new C18615i0(bArr, i10));
        }
        return true;
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f75910e == 0) {
            if (!m72533o()) {
                return -1;
            }
            this.f75910e = this.f75907b;
        }
        int i12 = this.f75906a.read(bArr, i10, Math.min(this.f75910e, i11));
        if (i12 != -1) {
            this.f75910e -= i12;
        }
        return i12;
    }
}
