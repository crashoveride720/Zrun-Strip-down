package p319f1;

/* JADX INFO: renamed from: f1.g */
/* JADX INFO: loaded from: classes.dex */
public class C13476g extends C13475f {

    /* JADX INFO: renamed from: m */
    public int f75484m;

    public C13476g(AbstractC13485p abstractC13485p) {
        super(abstractC13485p);
        if (abstractC13485p instanceof C13481l) {
            this.f75467e = C13475f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f75467e = C13475f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p319f1.C13475f
    /* JADX INFO: renamed from: d */
    public void mo72135d(int i10) {
        if (this.f75472j) {
            return;
        }
        this.f75472j = true;
        this.f75469g = i10;
        for (InterfaceC13473d interfaceC13473d : this.f75473k) {
            interfaceC13473d.mo72110a(interfaceC13473d);
        }
    }
}
