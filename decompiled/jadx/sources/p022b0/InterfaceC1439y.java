package p022b0;

/* JADX INFO: renamed from: b0.y */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1439y extends InterfaceC1378i2 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1420t0.a<InterfaceC1362e3> f6595a = InterfaceC1420t0.a.m7581a("camerax.core.camera.useCaseConfigFactory", InterfaceC1362e3.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1420t0.a<AbstractC1369g1> f6596b = InterfaceC1420t0.a.m7581a("camerax.core.camera.compatibilityId", AbstractC1369g1.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1420t0.a<Integer> f6597c = InterfaceC1420t0.a.m7581a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1420t0.a<InterfaceC1406p2> f6598d = InterfaceC1420t0.a.m7581a("camerax.core.camera.SessionProcessor", InterfaceC1406p2.class);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1420t0.a<Boolean> f6599e = InterfaceC1420t0.a.m7581a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1420t0.a<Boolean> f6600f = InterfaceC1420t0.a.m7581a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: g */
    public static final InterfaceC1420t0.a<Boolean> f6601g = InterfaceC1420t0.a.m7581a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    /* JADX INFO: renamed from: M */
    default boolean m7623M() {
        return ((Boolean) mo7353h(f6600f, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    AbstractC1369g1 mo7185S();

    /* JADX INFO: renamed from: T */
    default boolean m7624T() {
        return ((Boolean) mo7353h(f6601g, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: m */
    default InterfaceC1362e3 m7625m() {
        return (InterfaceC1362e3) mo7353h(f6595a, InterfaceC1362e3.f6294a);
    }

    /* JADX INFO: renamed from: o */
    default InterfaceC1406p2 m7626o(InterfaceC1406p2 interfaceC1406p2) {
        return (InterfaceC1406p2) mo7353h(f6598d, interfaceC1406p2);
    }

    /* JADX INFO: renamed from: u */
    default int m7627u() {
        return ((Integer) mo7353h(f6597c, 0)).intValue();
    }
}
