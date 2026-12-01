package p314eo;

import bo.InterfaceC2014e;
import co.C2524c;
import java.io.Serializable;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: eo.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13430a implements InterfaceC2014e<Object>, InterfaceC13434e, Serializable {
    private final InterfaceC2014e<Object> completion;

    public AbstractC13430a(InterfaceC2014e<Object> interfaceC2014e) {
        this.completion = interfaceC2014e;
    }

    public InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
        interfaceC2014e.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<Object> interfaceC2014e = this.completion;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    public final InterfaceC2014e<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return C13436g.m71968d(this);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // bo.InterfaceC2014e
    public final void resumeWith(Object obj) {
        InterfaceC2014e<Object> interfaceC2014e = this;
        while (true) {
            C13437h.m71970b(interfaceC2014e);
            AbstractC13430a abstractC13430a = (AbstractC13430a) interfaceC2014e;
            InterfaceC2014e<Object> interfaceC2014e2 = abstractC13430a.completion;
            interfaceC2014e2.getClass();
            try {
                Object objInvokeSuspend = abstractC13430a.invokeSuspend(obj);
                if (objInvokeSuspend == C2524c.m10689f()) {
                    return;
                } else {
                    obj = C20233o.m95611b(objInvokeSuspend);
                }
            } catch (Throwable th2) {
                C20233o.a aVar = C20233o.f100018b;
                obj = C20233o.m95611b(C20234p.m95620a(th2));
            }
            abstractC13430a.releaseIntercepted();
            if (!(interfaceC2014e2 instanceof AbstractC13430a)) {
                interfaceC2014e2.resumeWith(obj);
                return;
            }
            interfaceC2014e = interfaceC2014e2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        interfaceC2014e.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
