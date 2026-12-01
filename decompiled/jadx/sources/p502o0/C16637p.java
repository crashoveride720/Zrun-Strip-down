package p502o0;

import java.util.UUID;
import p022b0.C1365f1;
import p022b0.InterfaceC1364f0;
import p038c0.C2083q;

/* JADX INFO: renamed from: o0.p */
/* JADX INFO: loaded from: classes.dex */
public class C16637p extends C1365f1 {

    /* JADX INFO: renamed from: b */
    public final String f86487b;

    /* JADX INFO: renamed from: c */
    public int f86488c;

    public C16637p(InterfaceC1364f0 interfaceC1364f0) {
        super(interfaceC1364f0);
        this.f86487b = "virtual-" + interfaceC1364f0.mo7276b() + "-" + UUID.randomUUID().toString();
    }

    @Override // p022b0.C1365f1, p742y.InterfaceC20336r
    /* JADX INFO: renamed from: a */
    public int mo7282a() {
        return mo7286j(0);
    }

    @Override // p022b0.C1365f1, p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: b */
    public String mo7276b() {
        return this.f86487b;
    }

    @Override // p022b0.C1365f1, p742y.InterfaceC20336r
    /* JADX INFO: renamed from: j */
    public int mo7286j(int i10) {
        return C2083q.m8957u(super.mo7286j(i10) - this.f86488c);
    }

    /* JADX INFO: renamed from: l */
    public void m83412l(int i10) {
        this.f86488c = i10;
    }
}
