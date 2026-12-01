package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15541g;

/* JADX INFO: renamed from: kotlin.jvm.internal.o */
/* JADX INFO: loaded from: classes5.dex */
public class C15519o extends AbstractC15499e implements InterfaceC15517n, InterfaceC15541g {
    private final int arity;
    private final int flags;

    public C15519o(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15537c computeReflected() {
        return C15512k0.m79892a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15519o) {
            C15519o c15519o = (C15519o) obj;
            return getName().equals(c15519o.getName()) && getSignature().equals(c15519o.getSignature()) && this.flags == c15519o.flags && this.arity == c15519o.arity && C15526s.m79938b(getBoundReceiver(), c15519o.getBoundReceiver()) && C15526s.m79938b(getOwner(), c15519o.getOwner());
        }
        if (obj instanceof InterfaceC15541g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC15517n
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15541g getReflected() {
        return (InterfaceC15541g) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC15541g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC15541g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC15541g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.InterfaceC15541g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC15499e, kotlin.reflect.InterfaceC15537c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC15537c interfaceC15537cCompute = compute();
        if (interfaceC15537cCompute != this) {
            return interfaceC15537cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C15519o(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    public C15519o(int i10) {
        this(i10, AbstractC15499e.NO_RECEIVER, null, null, null, 0);
    }
}
