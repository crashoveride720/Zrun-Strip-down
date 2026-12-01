package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15543i;

/* JADX INFO: renamed from: kotlin.jvm.internal.b0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15494b0 extends AbstractC15502f0 implements InterfaceC15543i {
    public AbstractC15494b0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15537c computeReflected() {
        return C15512k0.m79897f(this);
    }

    @Override // no.InterfaceC16556a
    public Object invoke() {
        return get();
    }
}
