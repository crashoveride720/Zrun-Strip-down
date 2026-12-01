package p417jh;

import p580qg.C17673h;
import p580qg.C17678m;
import p732xg.C20164a;

/* JADX INFO: renamed from: jh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C14903d extends AbstractC14907h {
    public C14903d(C20164a c20164a) {
        super(c20164a);
    }

    @Override // p417jh.AbstractC14909j
    /* JADX INFO: renamed from: d */
    public String mo77326d() throws C17678m, C17673h {
        if (m77334c().m95405l() < 48) {
            throw C17678m.m86252a();
        }
        StringBuilder sb2 = new StringBuilder();
        m77329f(sb2, 8);
        int iM77364f = m77333b().m77364f(48, 2);
        sb2.append("(393");
        sb2.append(iM77364f);
        sb2.append(')');
        int iM77364f2 = m77333b().m77364f(50, 10);
        if (iM77364f2 / 100 == 0) {
            sb2.append('0');
        }
        if (iM77364f2 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(iM77364f2);
        sb2.append(m77333b().m77361c(60, null).m77347b());
        return sb2.toString();
    }
}
