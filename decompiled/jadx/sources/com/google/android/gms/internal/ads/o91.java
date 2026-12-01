package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class o91 implements ti2 {

    /* JADX INFO: renamed from: a */
    public final List f53739a;

    public o91(f91 f91Var) {
        this.f53739a = Collections.singletonList(jf4.m51318a(f91Var));
    }

    /* JADX INFO: renamed from: a */
    public static ef2 m53763a(mh2 mh2Var) {
        return new ff2(mh2Var, new x54() { // from class: com.google.android.gms.internal.ads.n91
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new o91((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static ef2 m53764b(ef2 ef2Var) {
        return new ff2(ef2Var, new x54() { // from class: com.google.android.gms.internal.ads.m91
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new o91((f91) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ti2
    /* JADX INFO: renamed from: M0 */
    public final void mo49144M0() {
        Iterator it = this.f53739a.iterator();
        while (it.hasNext()) {
            jf4.m51336s((InterfaceFutureC16850n) it.next(), new l91(this), ag4.m46226a());
        }
    }

    public o91(List list) {
        this.f53739a = list;
    }
}
