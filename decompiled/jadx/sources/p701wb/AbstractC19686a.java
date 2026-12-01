package p701wb;

/* JADX INFO: renamed from: wb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19686a {

    /* JADX INFO: renamed from: a */
    public int f98345a;

    /* JADX INFO: renamed from: e */
    public final void m94169e(int i10) {
        this.f98345a = i10 | this.f98345a;
    }

    /* JADX INFO: renamed from: f */
    public void mo76911f() {
        this.f98345a = 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m94170g(int i10) {
        this.f98345a = (~i10) & this.f98345a;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94171h(int i10) {
        return (this.f98345a & i10) == i10;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m94172l() {
        return m94171h(268435456);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m94173m() {
        return m94171h(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m94174n() {
        return m94171h(4);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m94175o() {
        return m94171h(1);
    }

    /* JADX INFO: renamed from: q */
    public final void m94176q(int i10) {
        this.f98345a = i10;
    }
}
