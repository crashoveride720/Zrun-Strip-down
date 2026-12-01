package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.tg */
/* JADX INFO: loaded from: classes4.dex */
public final class C10134tg implements InterfaceC10035oh {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC9750ah f62125b = new C10094rg();

    /* JADX INFO: renamed from: a */
    public final InterfaceC9750ah f62126a;

    public C10134tg() {
        C10153uf c10153ufM59380c = C10153uf.m59380c();
        int i10 = C9992me.f61934a;
        C10114sg c10114sg = new C10114sg(c10153ufM59380c, f62125b);
        Charset charset = C9833eg.f61743a;
        this.f62126a = c10114sg;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10035oh
    /* JADX INFO: renamed from: a */
    public final InterfaceC10015nh mo59230a(Class cls) {
        AbstractC9793ci abstractC9793ci = C10055ph.f62020a;
        if (!AbstractC10233yf.class.isAssignableFrom(cls)) {
            int i10 = C9992me.f61934a;
        }
        InterfaceC10254zg interfaceC10254zgMo58880a = this.f62126a.mo58880a(cls);
        if (interfaceC10254zgMo58880a.mo59191p()) {
            int i11 = C9992me.f61934a;
            return C9876gh.m59099h(C10055ph.m59276s(), C10053pf.m59251a(), interfaceC10254zgMo58880a.mo59190k());
        }
        int i12 = C9992me.f61934a;
        return C9855fh.m59009m(cls, interfaceC10254zgMo58880a, C9915ih.m59129a(), C10054pg.m59252a(), C10055ph.m59276s(), interfaceC10254zgMo58880a.zzc() + (-1) != 1 ? C10053pf.m59251a() : null, C10234yg.m59488a());
    }
}
