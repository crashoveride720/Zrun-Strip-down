package p692w2;

/* JADX INFO: renamed from: w2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19647a {

    /* JADX INFO: renamed from: a */
    public int f98230a;

    /* JADX INFO: renamed from: e */
    public final void m94041e(int i10) {
        this.f98230a = i10 | this.f98230a;
    }

    /* JADX INFO: renamed from: f */
    public void mo9047f() {
        this.f98230a = 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m94042g(int i10) {
        return (this.f98230a & i10) == i10;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94043h() {
        return m94042g(268435456);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m94044l() {
        return m94042g(4);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m94045m() {
        return m94042g(134217728);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m94046n() {
        return m94042g(1);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m94047o() {
        return m94042g(536870912);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m94048q() {
        return m94042g(67108864);
    }

    /* JADX INFO: renamed from: r */
    public final void m94049r(int i10) {
        this.f98230a = i10;
    }
}
