package p766yo;

/* JADX INFO: renamed from: yo.d2 */
/* JADX INFO: loaded from: classes5.dex */
public class C20830d2 extends C20855i2 implements InterfaceC20920y {

    /* JADX INFO: renamed from: c */
    public final boolean f102034c;

    public C20830d2(InterfaceC20820b2 interfaceC20820b2) {
        super(true);
        m97902h0(interfaceC20820b2);
        this.f102034c = m97799R0();
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m97799R0() {
        C20855i2 c20855i2M97844u;
        InterfaceC20896s interfaceC20896sM97899X = m97899X();
        C20900t c20900t = interfaceC20896sM97899X instanceof C20900t ? (C20900t) interfaceC20896sM97899X : null;
        if (c20900t != null && (c20855i2M97844u = c20900t.m97844u()) != null) {
            while (!c20855i2M97844u.mo97800S()) {
                InterfaceC20896s interfaceC20896sM97899X2 = c20855i2M97844u.m97899X();
                C20900t c20900t2 = interfaceC20896sM97899X2 instanceof C20900t ? (C20900t) interfaceC20896sM97899X2 : null;
                if (c20900t2 == null || (c20855i2M97844u = c20900t2.m97844u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: S */
    public boolean mo97800S() {
        return this.f102034c;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: T */
    public boolean mo97801T() {
        return true;
    }
}
