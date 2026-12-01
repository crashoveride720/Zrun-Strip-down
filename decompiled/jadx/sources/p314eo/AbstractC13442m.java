package p314eo;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.InterfaceC15517n;

/* JADX INFO: renamed from: eo.m */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13442m extends AbstractC13433d implements InterfaceC15517n<Object> {
    private final int arity;

    public AbstractC13442m(int i10, InterfaceC2014e<Object> interfaceC2014e) {
        super(interfaceC2014e);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC15517n
    public int getArity() {
        return this.arity;
    }

    @Override // p314eo.AbstractC13430a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM79899h = C15512k0.m79899h(this);
        strM79899h.getClass();
        return strM79899h;
    }

    public AbstractC13442m(int i10) {
        this(i10, null);
    }
}
