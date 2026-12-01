package p499nm;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1068z0;
import com.zijun.zrun.p266ui.device.contacts.C12446a;
import kotlin.reflect.InterfaceC15538d;
import p448l2.AbstractC15623a;

/* JADX INFO: renamed from: nm.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C16544q implements C1068z0.c {

    /* JADX INFO: renamed from: a */
    public final C16545r f86231a;

    public C16544q(C16545r c16545r) {
        c16545r.getClass();
        this.f86231a = c16545r;
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls) {
        cls.getClass();
        return new C12446a(this.f86231a);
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
