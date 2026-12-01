package p711wm;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1068z0;
import kotlin.reflect.InterfaceC15538d;
import p448l2.AbstractC15623a;

/* JADX INFO: renamed from: wm.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C19766o implements C1068z0.c {

    /* JADX INFO: renamed from: a */
    public final C19764m f98506a;

    public C19766o(C19764m c19764m) {
        c19764m.getClass();
        this.f98506a = c19764m;
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls) {
        cls.getClass();
        return new C19765n(this.f98506a);
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(InterfaceC15538d<T> interfaceC15538d, AbstractC15623a abstractC15623a) {
        return (T) super.create(interfaceC15538d, abstractC15623a);
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
        return (T) super.create(cls, abstractC15623a);
    }
}
