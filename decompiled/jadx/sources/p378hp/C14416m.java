package p378hp;

import bo.InterfaceC2018i;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p290dp.AbstractC13179b0;

/* JADX INFO: renamed from: hp.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C14416m extends AbstractC13179b0<C14416m> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f79230e;

    public C14416m(long j10, C14416m c14416m, int i10) {
        super(j10, c14416m, i10);
        this.f79230e = new AtomicReferenceArray(C14415l.f79229f);
    }

    @Override // p290dp.AbstractC13179b0
    /* JADX INFO: renamed from: r */
    public int mo7128r() {
        return C14415l.f79229f;
    }

    @Override // p290dp.AbstractC13179b0
    /* JADX INFO: renamed from: s */
    public void mo7129s(int i10, Throwable th2, InterfaceC2018i interfaceC2018i) {
        m75323v().set(i10, C14415l.f79228e);
        m70824t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f74279c + ", hashCode=" + hashCode() + ']';
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ AtomicReferenceArray m75323v() {
        return this.f79230e;
    }
}
