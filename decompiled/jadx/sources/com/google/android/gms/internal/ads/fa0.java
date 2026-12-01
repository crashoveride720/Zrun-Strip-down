package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class fa0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        try {
            so3.m55756i(sv0Var.getContext()).m55759l();
            to3.m56307i(sv0Var.getContext()).m56309k();
            uo3.m56660a(sv0Var.getContext()).m56661b(null);
        } catch (IOException e10) {
            C19070s.m92446l().m57511l(e10, "DefaultGmsgHandlers.ResetPaid");
        }
    }
}
