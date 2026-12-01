package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.u */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15528u<R> implements InterfaceC15517n<R>, Serializable {
    private final int arity;

    public AbstractC15528u(int i10) {
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC15517n
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strM79900i = C15512k0.m79900i(this);
        strM79900i.getClass();
        return strM79900i;
    }
}
