package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15544j;

/* JADX INFO: renamed from: kotlin.jvm.internal.d0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15498d0 extends AbstractC15502f0 implements InterfaceC15544j {
    public AbstractC15498d0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15537c computeReflected() {
        return C15512k0.m79898g(this);
    }

    @Override // no.InterfaceC16567l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
