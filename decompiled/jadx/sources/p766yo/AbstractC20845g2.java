package p766yo;

import kotlin.jvm.internal.C15526s;
import p290dp.C13206p;

/* JADX INFO: renamed from: yo.g2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20845g2 extends C13206p implements InterfaceC20844g1, InterfaceC20914w1 {

    /* JADX INFO: renamed from: d */
    public C20855i2 f102051d;

    @Override // p766yo.InterfaceC20914w1
    /* JADX INFO: renamed from: b */
    public C20879n2 mo97843b() {
        return null;
    }

    @Override // p766yo.InterfaceC20844g1
    /* JADX INFO: renamed from: c */
    public void mo8674c() {
        m97844u().m97876C0(this);
    }

    @Override // p766yo.InterfaceC20914w1
    public boolean isActive() {
        return true;
    }

    @Override // p290dp.C13206p
    public String toString() {
        return C20893r0.m98038a(this) + '@' + C20893r0.m98039b(this) + "[job@" + C20893r0.m98039b(m97844u()) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final C20855i2 m97844u() {
        C20855i2 c20855i2 = this.f102051d;
        if (c20855i2 != null) {
            return c20855i2;
        }
        C15526s.m79949m("job");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public abstract boolean mo97766v();

    /* JADX INFO: renamed from: w */
    public abstract void mo97767w(Throwable th2);

    /* JADX INFO: renamed from: x */
    public final void m97845x(C20855i2 c20855i2) {
        this.f102051d = c20855i2;
    }
}
