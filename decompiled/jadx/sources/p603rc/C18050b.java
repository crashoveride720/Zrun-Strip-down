package p603rc;

import android.net.Uri;
import ec.C13330f;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p438kd.InterfaceC15314l;
import p456ld.C15678a;
import p456ld.C15703m0;
import p754yb.C20586e;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;

/* JADX INFO: renamed from: rc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18050b implements InterfaceC18090y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20594m f92724a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20589h f92725b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20590i f92726c;

    public C18050b(InterfaceC20594m interfaceC20594m) {
        this.f92724a = interfaceC20594m;
    }

    @Override // p603rc.InterfaceC18090y
    /* JADX INFO: renamed from: a */
    public void mo88001a(long j10, long j11) {
        ((InterfaceC20589h) C15678a.m80393e(this.f92725b)).mo807a(j10, j11);
    }

    @Override // p603rc.InterfaceC18090y
    /* JADX INFO: renamed from: b */
    public void mo88002b() {
        InterfaceC20589h interfaceC20589h = this.f92725b;
        if (interfaceC20589h instanceof C13330f) {
            ((C13330f) interfaceC20589h).m71739j();
        }
    }

    @Override // p603rc.InterfaceC18090y
    /* JADX INFO: renamed from: c */
    public long mo88003c() {
        InterfaceC20590i interfaceC20590i = this.f92726c;
        if (interfaceC20590i != null) {
            return interfaceC20590i.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // p603rc.InterfaceC18090y
    /* JADX INFO: renamed from: d */
    public void mo88004d(InterfaceC15314l interfaceC15314l, Uri uri, Map<String, List<String>> map, long j10, long j11, InterfaceC20591j interfaceC20591j) throws IOException {
        C20586e c20586e = new C20586e(interfaceC15314l, j10, j11);
        this.f92726c = c20586e;
        if (this.f92725b != null) {
            return;
        }
        InterfaceC20589h[] interfaceC20589hArrMo97104a = this.f92724a.mo97104a(uri, map);
        if (interfaceC20589hArrMo97104a.length == 1) {
            this.f92725b = interfaceC20589hArrMo97104a[0];
        } else {
            for (InterfaceC20589h interfaceC20589h : interfaceC20589hArrMo97104a) {
                try {
                    if (interfaceC20589h.mo814i(c20586e)) {
                        this.f92725b = interfaceC20589h;
                        C15678a.m80394f(true);
                        c20586e.mo97090d();
                        break;
                    } else {
                        boolean z10 = this.f92725b != null || c20586e.getPosition() == j10;
                        C15678a.m80394f(z10);
                        c20586e.mo97090d();
                    }
                } catch (EOFException unused) {
                    if (this.f92725b != null || c20586e.getPosition() == j10) {
                    }
                } catch (Throwable th2) {
                    C15678a.m80394f(this.f92725b != null || c20586e.getPosition() == j10);
                    c20586e.mo97090d();
                    throw th2;
                }
                C15678a.m80394f(z10);
                c20586e.mo97090d();
            }
            if (this.f92725b == null) {
                String strM80587G = C15703m0.m80587G(interfaceC20589hArrMo97104a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strM80587G).length() + 58);
                sb2.append("None of the available extractors (");
                sb2.append(strM80587G);
                sb2.append(") could read the stream.");
                throw new C18083r0(sb2.toString(), (Uri) C15678a.m80393e(uri));
            }
        }
        this.f92725b.mo812g(interfaceC20591j);
    }

    @Override // p603rc.InterfaceC18090y
    /* JADX INFO: renamed from: e */
    public int mo88005e(C20603v c20603v) throws IOException {
        return ((InterfaceC20589h) C15678a.m80393e(this.f92725b)).mo813h((InterfaceC20590i) C15678a.m80393e(this.f92726c), c20603v);
    }

    @Override // p603rc.InterfaceC18090y
    public void release() {
        InterfaceC20589h interfaceC20589h = this.f92725b;
        if (interfaceC20589h != null) {
            interfaceC20589h.release();
            this.f92725b = null;
        }
        this.f92726c = null;
    }
}
