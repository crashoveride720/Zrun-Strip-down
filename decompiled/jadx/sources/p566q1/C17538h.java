package p566q1;

import android.p018os.OutcomeReceiver;
import bo.InterfaceC2014e;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: q1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C17538h<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2014e<R> f89352a;

    /* JADX WARN: Multi-variable type inference failed */
    public C17538h(InterfaceC2014e<? super R> interfaceC2014e) {
        super(false);
        this.f89352a = interfaceC2014e;
    }

    public void onError(E e10) {
        if (compareAndSet(false, true)) {
            InterfaceC2014e<R> interfaceC2014e = this.f89352a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(e10)));
        }
    }

    public void onResult(R r10) {
        if (compareAndSet(false, true)) {
            this.f89352a.resumeWith(C20233o.m95611b(r10));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
