package com.google.android.gms.internal.ads;

import android.view.View;
import com.umeng.ccg.C11902a;
import p680vd.C19327a0;
import p781zd.C21141c;

/* JADX INFO: loaded from: classes4.dex */
public final class it1 {

    /* JADX INFO: renamed from: a */
    public final j22 f50055a;

    public it1(j22 j22Var) {
        this.f50055a = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m50897a(View view, z43 z43Var) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43773Ye)).booleanValue() || view == null) {
            return;
        }
        String str = true != C21141c.m98790a(view) ? "0" : "1";
        i22 i22VarM51083a = this.f50055a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "hcp");
        i22VarM51083a.m50570c("hcp", str);
        i22VarM51083a.m50569b(z43Var);
        i22VarM51083a.m50571d();
    }
}
