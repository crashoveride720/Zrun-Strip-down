package p585ql;

/* JADX INFO: renamed from: ql.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17750l0 {

    /* JADX INFO: renamed from: a */
    public static final C17750l0 f90799a = new C17750l0();

    /* JADX INFO: renamed from: a */
    public final EnumC17747k0 m86609a(Integer num, boolean z10) {
        if (!m86610b(num) && !z10) {
            return EnumC17747k0.NORMAL_CHECK;
        }
        return EnumC17747k0.SKIP;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m86610b(Integer num) {
        return num == null || num.intValue() < 30;
    }
}
