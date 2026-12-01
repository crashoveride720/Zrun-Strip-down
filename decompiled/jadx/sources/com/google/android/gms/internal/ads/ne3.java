package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzfp;
import java.util.List;
import java.util.Map;
import p515od.EnumC16748c;
import p680vd.AbstractBinderC19354e1;
import p680vd.InterfaceC19328a1;
import p680vd.InterfaceC19342c1;
import p680vd.InterfaceC19449u0;
import pe.C17457c;

/* JADX INFO: loaded from: classes4.dex */
public final class ne3 extends AbstractBinderC19354e1 {

    /* JADX INFO: renamed from: a */
    public final ue3 f53288a;

    /* JADX INFO: renamed from: b */
    public final ee3 f53289b;

    public ne3(ue3 ue3Var, ee3 ee3Var) {
        this.f53288a = ue3Var;
        this.f53289b = ee3Var;
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: B5 */
    public final boolean mo53406B5(String str) {
        return this.f53288a.m56555f(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: H */
    public final boolean mo53407H(String str) {
        return this.f53288a.m56553d(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: J */
    public final en0 mo53408J(String str) {
        return this.f53288a.m56552c(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: K */
    public final InterfaceC9208ly mo53409K(String str) {
        return this.f53288a.m56554e(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: L */
    public final InterfaceC19449u0 mo53410L(String str) {
        return this.f53288a.m56556g(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: M */
    public final Bundle mo53411M(int i10) {
        Map mapM48708h = this.f53289b.m48708h(i10);
        Bundle bundle = new Bundle();
        for (Map.Entry entry : mapM48708h.entrySet()) {
            bundle.putByteArray((String) entry.getKey(), C17457c.m85404a((zzfp) entry.getValue()));
        }
        return bundle;
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: O4 */
    public final void mo53412O4(List list, InterfaceC19328a1 interfaceC19328a1) {
        this.f53288a.m56550a(list, interfaceC19328a1);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: R3 */
    public final zzfp mo53413R3(int i10, String str) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        if (enumC16748cM83871a == null) {
            return null;
        }
        return this.f53289b.m48706f(enumC16748cM83871a, str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: W0 */
    public final boolean mo53414W0(String str, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1) {
        return this.f53289b.m48701a(str, zzfpVar, interfaceC19342c1);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: c0 */
    public final void mo53415c0(int i10) {
        this.f53289b.m48710j(i10);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: i3 */
    public final void mo53416i3(mg0 mg0Var) {
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: l0 */
    public final InterfaceC9208ly mo53417l0(String str) {
        return this.f53289b.m48704d(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: n */
    public final boolean mo53418n(String str) {
        return this.f53288a.m56551b(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: o0 */
    public final InterfaceC19449u0 mo53419o0(String str) {
        return this.f53289b.m48705e(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: o5 */
    public final boolean mo53420o5(int i10, String str) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        if (enumC16748cM83871a == null) {
            return false;
        }
        return this.f53289b.m48709i(enumC16748cM83871a, str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: s0 */
    public final en0 mo53421s0(String str) {
        return this.f53289b.m48703c(str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: w3 */
    public final boolean mo53422w3(int i10, String str) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        if (enumC16748cM83871a == null) {
            return false;
        }
        return this.f53289b.m48702b(enumC16748cM83871a, str);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: x4 */
    public final int mo53423x4(int i10, String str) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(i10);
        if (enumC16748cM83871a == null) {
            return 0;
        }
        return this.f53289b.m48707g(enumC16748cM83871a, str);
    }
}
