package gh;

import java.util.Map;
import p490n6.C16412h0;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p732xg.C20165b;

/* JADX INFO: renamed from: gh.u */
/* JADX INFO: loaded from: classes4.dex */
public final class C13985u implements InterfaceC17687v {

    /* JADX INFO: renamed from: a */
    public final C13974j f77440a = new C13974j();

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) {
        if (enumC17666a == EnumC17666a.UPC_A) {
            return this.f77440a.mo1153a("0".concat(String.valueOf(str)), EnumC17666a.EAN_13, i10, i11, map);
        }
        C16412h0.m82600a("Can only encode UPC-A, but got ".concat(String.valueOf(enumC17666a)));
        return null;
    }
}
