package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15542h;
import kotlin.reflect.InterfaceC15544j;

/* JADX INFO: renamed from: kotlin.jvm.internal.x */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15531x extends AbstractC15533z implements InterfaceC15542h {
    public AbstractC15531x(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.reflect.InterfaceC15544j
    /* JADX INFO: renamed from: c */
    public InterfaceC15544j.a mo79952c() {
        ((InterfaceC15542h) getReflected()).mo79952c();
        return null;
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15537c computeReflected() {
        return C15512k0.m79895d(this);
    }

    @Override // no.InterfaceC16567l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
