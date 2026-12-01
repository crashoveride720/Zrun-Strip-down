package gm;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1068z0;
import kotlin.reflect.InterfaceC15538d;
import p448l2.AbstractC15623a;

/* JADX INFO: renamed from: gm.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C14055t implements C1068z0.c {

    /* JADX INFO: renamed from: a */
    public final C14053r f77643a;

    public C14055t(C14053r c14053r) {
        c14053r.getClass();
        this.f77643a = c14053r;
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls) {
        cls.getClass();
        return new C14054s(this.f77643a);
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
