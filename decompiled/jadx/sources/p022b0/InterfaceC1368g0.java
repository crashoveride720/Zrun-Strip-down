package p022b0;

import java.util.Collection;
import p742y.AbstractC20312j2;
import p742y.InterfaceC20317l;
import p742y.InterfaceC20321m;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: b0.g0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1368g0 extends InterfaceC20317l, AbstractC20312j2.b {

    /* JADX INFO: renamed from: b0.g0$a */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);


        /* JADX INFO: renamed from: a */
        public final boolean f6323a;

        a(boolean z10) {
            this.f6323a = z10;
        }

        /* JADX INFO: renamed from: b */
        public boolean m7305b() {
            return this.f6323a;
        }
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: a */
    default InterfaceC20321m mo7291a() {
        return mo7293e();
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: b */
    default InterfaceC20336r mo7292b() {
        return mo7299k();
    }

    /* JADX INFO: renamed from: e */
    InterfaceC1349c0 mo7293e();

    /* JADX INFO: renamed from: f */
    default InterfaceC1439y mo7294f() {
        return C1344b0.m7184a();
    }

    /* JADX INFO: renamed from: g */
    default void mo7295g(boolean z10) {
    }

    /* JADX INFO: renamed from: h */
    void mo7296h(Collection<AbstractC20312j2> collection);

    /* JADX INFO: renamed from: i */
    default void mo7297i(InterfaceC1439y interfaceC1439y) {
    }

    /* JADX INFO: renamed from: j */
    void mo7298j(Collection<AbstractC20312j2> collection);

    /* JADX INFO: renamed from: k */
    InterfaceC1364f0 mo7299k();

    /* JADX INFO: renamed from: m */
    default boolean m7300m() {
        return mo7292b().mo7283d() == 0;
    }

    /* JADX INFO: renamed from: n */
    InterfaceC1437x1<a> mo7301n();

    /* JADX INFO: renamed from: o */
    default boolean mo7302o() {
        return true;
    }

    /* JADX INFO: renamed from: p */
    default void mo7303p(boolean z10) {
    }
}
