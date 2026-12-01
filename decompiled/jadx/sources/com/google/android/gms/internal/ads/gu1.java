package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gu1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iu1 f48624a;

    public gu1(iu1 iu1Var) {
        Objects.requireNonNull(iu1Var);
        this.f48624a = iu1Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43442F6)).booleanValue()) {
            C19070s.m92446l().m57511l(th2, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void mo46077b(List list) {
        try {
            sv0 sv0Var = (sv0) list.get(0);
            if (sv0Var != null) {
                this.f48624a.m50902a(sv0Var);
            }
        } catch (ClassCastException | IndexOutOfBoundsException e10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43442F6)).booleanValue()) {
                C19070s.m92446l().m57511l(e10, "omid native display exp");
            }
        }
    }
}
