package p417jh;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import p580qg.C17678m;
import p732xg.C20164a;

/* JADX INFO: renamed from: jh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C14904e extends AbstractC14908i {

    /* JADX INFO: renamed from: c */
    public final String f81086c;

    /* JADX INFO: renamed from: d */
    public final String f81087d;

    public C14904e(C20164a c20164a, String str, String str2) {
        super(c20164a);
        this.f81086c = str2;
        this.f81087d = str;
    }

    @Override // p417jh.AbstractC14909j
    /* JADX INFO: renamed from: d */
    public String mo77326d() throws C17678m {
        if (m77334c().m95405l() != 84) {
            throw C17678m.m86252a();
        }
        StringBuilder sb2 = new StringBuilder();
        m77329f(sb2, 8);
        m77331j(sb2, 48, 20);
        m77327k(sb2, 68);
        return sb2.toString();
    }

    @Override // p417jh.AbstractC14908i
    /* JADX INFO: renamed from: h */
    public void mo77324h(StringBuilder sb2, int i10) {
        sb2.append('(');
        sb2.append(this.f81087d);
        sb2.append(i10 / ComplexPt.TEN_THOUSAND);
        sb2.append(')');
    }

    @Override // p417jh.AbstractC14908i
    /* JADX INFO: renamed from: i */
    public int mo77325i(int i10) {
        return i10 % ComplexPt.TEN_THOUSAND;
    }

    /* JADX INFO: renamed from: k */
    public final void m77327k(StringBuilder sb2, int i10) {
        int iM77364f = m77333b().m77364f(i10, 16);
        if (iM77364f == 38400) {
            return;
        }
        sb2.append('(');
        sb2.append(this.f81086c);
        sb2.append(')');
        int i11 = iM77364f % 32;
        int i12 = iM77364f / 32;
        int i13 = (i12 % 12) + 1;
        int i14 = i12 / 12;
        if (i14 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i14);
        if (i13 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i13);
        if (i11 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i11);
    }
}
