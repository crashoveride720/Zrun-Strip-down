package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class kx5 implements dz5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8995g6 f51721a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8809b6 f51722b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8845c6 f51723c;

    public kx5(InterfaceC8995g6 interfaceC8995g6) {
        this.f51721a = interfaceC8995g6;
    }

    @Override // com.google.android.gms.internal.ads.dz5
    /* JADX INFO: renamed from: a */
    public final void mo48448a(long j10, long j11) {
        InterfaceC8809b6 interfaceC8809b6 = this.f51722b;
        interfaceC8809b6.getClass();
        interfaceC8809b6.mo46837a(j10, j11);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // com.google.android.gms.internal.ads.dz5
    /* JADX INFO: renamed from: b */
    public final void mo48449b(ti5 ti5Var, Uri uri, Map map, long j10, long j11, InterfaceC8919e6 interfaceC8919e6) throws IOException {
        C9440s5 c9440s5 = new C9440s5(ti5Var, j10, j11);
        this.f51723c = c9440s5;
        if (this.f51722b != null) {
            return;
        }
        InterfaceC8809b6[] interfaceC8809b6ArrMo49625a = this.f51721a.mo49625a(uri, map);
        int length = interfaceC8809b6ArrMo49625a.length;
        i94 i94VarM52734E = m94.m52734E(length);
        if (length == 1) {
            this.f51722b = interfaceC8809b6ArrMo49625a[0];
        } else {
            for (InterfaceC8809b6 interfaceC8809b6 : interfaceC8809b6ArrMo49625a) {
                try {
                    if (interfaceC8809b6.mo46838c(c9440s5)) {
                        this.f51722b = interfaceC8809b6;
                        g64.m49637h(true);
                        c9440s5.mo47642K0();
                        break;
                    } else {
                        i94VarM52734E.m50655i(interfaceC8809b6.mo46842p());
                        boolean z10 = this.f51722b != null || c9440s5.mo47644O0() == j10;
                        g64.m49637h(z10);
                        c9440s5.mo47642K0();
                    }
                } catch (EOFException unused) {
                    if (this.f51722b != null || c9440s5.mo47644O0() == j10) {
                    }
                } catch (Throwable th2) {
                    g64.m49637h(this.f51722b != null || c9440s5.mo47644O0() == j10);
                    c9440s5.mo47642K0();
                    throw th2;
                }
                g64.m49637h(z10);
                c9440s5.mo47642K0();
            }
            if (this.f51722b == null) {
                String strM46046d = a64.m46046d(oa4.m53778c(m94.m52743z(interfaceC8809b6ArrMo49625a), new x54() { // from class: com.google.android.gms.internal.ads.jx5
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        InterfaceC8809b6 interfaceC8809b7 = (InterfaceC8809b6) obj;
                        interfaceC8809b7.m46840e();
                        return interfaceC8809b7.getClass().getSimpleName();
                    }
                }), ", ");
                StringBuilder sb2 = new StringBuilder(strM46046d.length() + 58);
                sb2.append("None of the available extractors (");
                sb2.append(strM46046d);
                sb2.append(") could read the stream.");
                throw new o06(sb2.toString(), uri, i94VarM52734E.m50656j());
            }
        }
        this.f51722b.mo46841f(interfaceC8919e6);
    }

    @Override // com.google.android.gms.internal.ads.dz5
    /* JADX INFO: renamed from: c */
    public final int mo48450c(C8810b7 c8810b7) throws IOException {
        InterfaceC8845c6 interfaceC8845c6;
        InterfaceC8809b6 interfaceC8809b6 = this.f51722b;
        if (interfaceC8809b6 == null || (interfaceC8845c6 = this.f51723c) == null) {
            throw null;
        }
        return interfaceC8809b6.mo46839d(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.dz5
    /* JADX INFO: renamed from: j */
    public final long mo48451j() {
        InterfaceC8845c6 interfaceC8845c6 = this.f51723c;
        if (interfaceC8845c6 != null) {
            return interfaceC8845c6.mo47644O0();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.dz5
    /* JADX INFO: renamed from: p */
    public final void mo48452p() {
        InterfaceC8809b6 interfaceC8809b6 = this.f51722b;
        if (interfaceC8809b6 != null) {
            interfaceC8809b6.mo46836G0();
            this.f51722b = null;
        }
        this.f51723c = null;
    }

    @Override // com.google.android.gms.internal.ads.dz5
    public final void zzc() {
        InterfaceC8809b6 interfaceC8809b6 = this.f51722b;
        if (interfaceC8809b6 != null && (interfaceC8809b6 instanceof C9706za)) {
            ((C9706za) interfaceC8809b6).m58578b();
        }
    }
}
