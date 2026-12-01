package com.google.android.gms.internal.ads;

import java.util.Objects;
import p515od.AbstractC16750d;
import p515od.AbstractC16759l;
import p515od.C16761n;

/* JADX INFO: loaded from: classes4.dex */
public final class g62 extends AbstractC16750d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f48163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC16759l f48164b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ q62 f48165c;

    public g62(q62 q62Var, String str, AbstractC16759l abstractC16759l) {
        this.f48163a = str;
        this.f48164b = abstractC16759l;
        Objects.requireNonNull(q62Var);
        this.f48165c = q62Var;
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: i */
    public final void mo45062i(C16761n c16761n) {
        this.f48165c.m54608n(q62.m54600i6(c16761n));
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: n */
    public final void mo45064n() {
        this.f48165c.m54604d6(this.f48163a, this.f48164b);
    }
}
