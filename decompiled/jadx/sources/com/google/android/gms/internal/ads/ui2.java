package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ui2 {

    /* JADX INFO: renamed from: a */
    public final n63 f57956a;

    /* JADX INFO: renamed from: b */
    public final tz1 f57957b;

    /* JADX INFO: renamed from: c */
    public final j22 f57958c;

    public ui2(n63 n63Var, tz1 tz1Var, j22 j22Var) {
        this.f57956a = n63Var;
        this.f57957b = tz1Var;
        this.f57958c = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m56600a(c53 c53Var, z43 z43Var, int i10, if2 if2Var, long j10) {
        sz1 sz1VarM56378c;
        i22 i22VarM51083a = this.f57958c.m51083a();
        i22VarM51083a.m50568a(c53Var);
        i22VarM51083a.m50569b(z43Var);
        i22VarM51083a.m50570c(C11902a.f67838w, "adapter_status");
        i22VarM51083a.m50570c("adapter_l", String.valueOf(j10));
        i22VarM51083a.m50570c("sc", Integer.toString(i10));
        if (if2Var != null) {
            i22VarM51083a.m50570c("arec", Integer.toString(if2Var.m50707b().zza));
            String strM53290a = this.f57956a.m53290a(if2Var.getMessage());
            if (strM53290a != null) {
                i22VarM51083a.m50570c("areec", strM53290a);
            }
        }
        tz1 tz1Var = this.f57957b;
        Iterator it = z43Var.f60779t.iterator();
        do {
            if (!it.hasNext()) {
                sz1VarM56378c = null;
                break;
            }
            sz1VarM56378c = tz1Var.m56378c((String) it.next());
        } while (sz1VarM56378c == null);
        if (sz1VarM56378c != null) {
            i22VarM51083a.m50570c("ancn", sz1VarM56378c.f56709a);
            zzbyu zzbyuVar = sz1VarM56378c.f56710b;
            if (zzbyuVar != null) {
                i22VarM51083a.m50570c("adapter_v", zzbyuVar.toString());
            }
            zzbyu zzbyuVar2 = sz1VarM56378c.f56711c;
            if (zzbyuVar2 != null) {
                i22VarM51083a.m50570c("adapter_sv", zzbyuVar2.toString());
            }
        }
        i22VarM51083a.m50571d();
    }
}
