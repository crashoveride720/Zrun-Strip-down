package p766yo;

/* JADX INFO: renamed from: yo.j1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20859j1 implements InterfaceC20914w1 {

    /* JADX INFO: renamed from: a */
    public final boolean f102070a;

    public C20859j1(boolean z10) {
        this.f102070a = z10;
    }

    @Override // p766yo.InterfaceC20914w1
    /* JADX INFO: renamed from: b */
    public C20879n2 mo97843b() {
        return null;
    }

    @Override // p766yo.InterfaceC20914w1
    public boolean isActive() {
        return this.f102070a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
