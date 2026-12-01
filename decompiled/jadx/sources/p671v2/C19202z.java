package p671v2;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p631t2.C18598a;

/* JADX INFO: renamed from: v2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C19202z implements InterfaceC19182f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19182f f97104a;

    /* JADX INFO: renamed from: b */
    public long f97105b;

    /* JADX INFO: renamed from: c */
    public Uri f97106c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    public Map<String, List<String>> f97107d = Collections.EMPTY_MAP;

    public C19202z(InterfaceC19182f interfaceC19182f) {
        this.f97104a = (InterfaceC19182f) C18598a.m90016e(interfaceC19182f);
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo72530c() {
        return this.f97104a.mo72530c();
    }

    @Override // p671v2.InterfaceC19182f
    public void close() throws IOException {
        this.f97104a.close();
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        return this.f97104a.getUri();
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws IOException {
        this.f97106c = c19189m.f97022a;
        this.f97107d = Collections.EMPTY_MAP;
        try {
            return this.f97104a.mo72531l(c19189m);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.f97106c = uri;
            }
            this.f97107d = mo72530c();
        }
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: n */
    public void mo72532n(InterfaceC19176a0 interfaceC19176a0) {
        C18598a.m90016e(interfaceC19176a0);
        this.f97104a.mo72532n(interfaceC19176a0);
    }

    /* JADX INFO: renamed from: o */
    public long m92735o() {
        return this.f97105b;
    }

    /* JADX INFO: renamed from: p */
    public Uri m92736p() {
        return this.f97106c;
    }

    /* JADX INFO: renamed from: q */
    public Map<String, List<String>> m92737q() {
        return this.f97107d;
    }

    /* JADX INFO: renamed from: r */
    public void m92738r() {
        this.f97105b = 0L;
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f97104a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f97105b += (long) i12;
        }
        return i12;
    }
}
