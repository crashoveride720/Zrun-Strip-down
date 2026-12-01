package p620s4;

import android.text.TextUtils;
import java.util.ArrayList;
import p405j4.C14739e;
import p405j4.C14743i;
import p405j4.InterfaceC14753s;
import p490n6.C16412h0;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: s4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C18360g implements InterfaceC14753s {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f93753a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final C18355b f93754b = new C18355b();

    /* JADX INFO: renamed from: d */
    public static int m89142d(C18615i0 c18615i0) {
        int i10 = -1;
        int iM90120g = 0;
        while (i10 == -1) {
            iM90120g = c18615i0.m90120g();
            String strM90134w = c18615i0.m90134w();
            if (strM90134w == null) {
                i10 = 0;
            } else if ("STYLE".equals(strM90134w)) {
                i10 = 2;
            } else {
                i10 = strM90134w.startsWith("NOTE") ? 1 : 3;
            }
        }
        c18615i0.m90112a0(iM90120g);
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static void m89143e(C18615i0 c18615i0) {
        while (!TextUtils.isEmpty(c18615i0.m90134w())) {
        }
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        C18357d c18357dM89118o;
        this.f93753a.m90109Y(bArr, i11 + i10);
        this.f93753a.m90112a0(i10);
        ArrayList arrayList = new ArrayList();
        try {
            C18361h.m89147d(this.f93753a);
            while (!TextUtils.isEmpty(this.f93753a.m90134w())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM89142d = m89142d(this.f93753a);
                if (iM89142d == 0) {
                    C14743i.m76474c(new C18363j(arrayList2), bVar, interfaceC18624n);
                    return;
                }
                if (iM89142d == 1) {
                    m89143e(this.f93753a);
                } else if (iM89142d == 2) {
                    if (!arrayList2.isEmpty()) {
                        C16412h0.m82600a("A style block was found after the first cue.");
                        return;
                    } else {
                        this.f93753a.m90134w();
                        arrayList.addAll(this.f93754b.m89075d(this.f93753a));
                    }
                } else if (iM89142d == 3 && (c18357dM89118o = C18358e.m89118o(this.f93753a, arrayList)) != null) {
                    arrayList2.add(c18357dM89118o);
                }
            }
        } catch (C17555d0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 1;
    }
}
