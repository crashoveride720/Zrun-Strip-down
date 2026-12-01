package p471m2;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import kotlin.reflect.InterfaceC15538d;
import p448l2.AbstractC15623a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: m2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C15857g {

    /* JADX INFO: renamed from: a */
    public static final C15857g f84134a = new C15857g();

    /* JADX INFO: renamed from: m2.g$a */
    public static final class a implements AbstractC15623a.b<String> {

        /* JADX INFO: renamed from: a */
        public static final a f84135a = new a();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC15623a m81095a(InterfaceC1018b1 interfaceC1018b1) {
        interfaceC1018b1.getClass();
        return interfaceC1018b1 instanceof InterfaceC1031h ? ((InterfaceC1031h) interfaceC1018b1).getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
    }

    /* JADX INFO: renamed from: b */
    public final C1068z0.c m81096b(InterfaceC1018b1 interfaceC1018b1) {
        interfaceC1018b1.getClass();
        return interfaceC1018b1 instanceof InterfaceC1031h ? ((InterfaceC1031h) interfaceC1018b1).getDefaultViewModelProviderFactory() : C15853c.f84128a;
    }

    /* JADX INFO: renamed from: c */
    public final <T extends AbstractC1062w0> String m81097c(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        String strM81099a = C15858h.m81099a(interfaceC15538d);
        if (strM81099a != null) {
            return "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM81099a);
        }
        C16412h0.m82600a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final <VM extends AbstractC1062w0> VM m81098d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
