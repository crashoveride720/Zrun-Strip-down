package p294e1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p319f1.C13478i;
import p319f1.C13484o;

/* JADX INFO: renamed from: e1.j */
/* JADX INFO: loaded from: classes.dex */
public class C13250j extends C13245e implements InterfaceC13249i {

    /* JADX INFO: renamed from: V0 */
    public C13245e[] f74637V0 = new C13245e[4];

    /* JADX INFO: renamed from: W0 */
    public int f74638W0 = 0;

    @Override // p294e1.InterfaceC13249i
    /* JADX INFO: renamed from: a */
    public void mo71288a(C13245e c13245e) {
        if (c13245e == this || c13245e == null) {
            return;
        }
        int i10 = this.f74638W0 + 1;
        C13245e[] c13245eArr = this.f74637V0;
        if (i10 > c13245eArr.length) {
            this.f74637V0 = (C13245e[]) Arrays.copyOf(c13245eArr, c13245eArr.length * 2);
        }
        C13245e[] c13245eArr2 = this.f74637V0;
        int i11 = this.f74638W0;
        c13245eArr2[i11] = c13245e;
        this.f74638W0 = i11 + 1;
    }

    @Override // p294e1.InterfaceC13249i
    /* JADX INFO: renamed from: b */
    public void mo71289b() {
        this.f74638W0 = 0;
        Arrays.fill(this.f74637V0, (Object) null);
    }

    @Override // p294e1.InterfaceC13249i
    /* JADX INFO: renamed from: c */
    public void mo71290c(C13246f c13246f) {
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: n */
    public void mo71036n(C13245e c13245e, HashMap<C13245e, C13245e> map) {
        super.mo71036n(c13245e, map);
        C13250j c13250j = (C13250j) c13245e;
        this.f74638W0 = 0;
        int i10 = c13250j.f74638W0;
        for (int i11 = 0; i11 < i10; i11++) {
            mo71288a(map.get(c13250j.f74637V0[i11]));
        }
    }

    /* JADX INFO: renamed from: w1 */
    public void m71291w1(ArrayList<C13484o> arrayList, int i10, C13484o c13484o) {
        for (int i11 = 0; i11 < this.f74638W0; i11++) {
            c13484o.m72159a(this.f74637V0[i11]);
        }
        for (int i12 = 0; i12 < this.f74638W0; i12++) {
            C13478i.m72146a(this.f74637V0[i12], i10, arrayList, c13484o);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public int m71292x1(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.f74638W0; i13++) {
            C13245e c13245e = this.f74637V0[i13];
            if (i10 == 0 && (i12 = c13245e.f74488S0) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = c13245e.f74490T0) != -1) {
                return i11;
            }
        }
        return -1;
    }
}
