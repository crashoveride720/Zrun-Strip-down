package p022b0;

import java.util.ArrayList;
import java.util.List;
import p630t1.C18595i;
import p742y.InterfaceC20333q;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: b0.n1 */
/* JADX INFO: loaded from: classes.dex */
public class C1397n1 implements InterfaceC20333q {

    /* JADX INFO: renamed from: b */
    public final int f6423b;

    public C1397n1(int i10) {
        this.f6423b = i10;
    }

    @Override // p742y.InterfaceC20333q
    /* JADX INFO: renamed from: b */
    public List<InterfaceC20336r> mo7429b(List<InterfaceC20336r> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC20336r interfaceC20336r : list) {
            C18595i.m90002b(interfaceC20336r instanceof InterfaceC1364f0, "The camera info doesn't contain internal implementation.");
            if (interfaceC20336r.mo7283d() == this.f6423b) {
                arrayList.add(interfaceC20336r);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public int m7430c() {
        return this.f6423b;
    }
}
