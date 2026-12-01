package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class tz1 {

    /* JADX INFO: renamed from: a */
    public final Map f57468a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final synchronized void m56376a(String str, s63 s63Var) {
        zzbyu zzbyuVarM55527b;
        if (this.f57468a.containsKey(str)) {
            return;
        }
        zzbyu zzbyuVarM55528c = null;
        if (s63Var == null) {
            zzbyuVarM55527b = null;
        } else {
            try {
                zzbyuVarM55527b = s63Var.m55527b();
            } catch (a63 unused) {
                zzbyuVarM55527b = null;
            }
        }
        if (s63Var != null) {
            try {
                zzbyuVarM55528c = s63Var.m55528c();
            } catch (a63 unused2) {
            }
        }
        boolean z10 = true;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43804ab)).booleanValue()) {
            if (s63Var == null) {
                z10 = false;
            } else {
                try {
                    s63Var.m55544s();
                } catch (a63 unused3) {
                    z10 = false;
                }
            }
        }
        this.f57468a.put(str, new sz1(str, zzbyuVarM55527b, zzbyuVarM55528c, z10));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m56377b(String str, ji0 ji0Var) {
        if (this.f57468a.containsKey(str)) {
            return;
        }
        try {
            this.f57468a.put(str, new sz1(str, ji0Var.mo50350G0(), ji0Var.mo50358e(), true));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized sz1 m56378c(String str) {
        return (sz1) this.f57468a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public final String m56379d(String str) {
        zzbyu zzbyuVar;
        sz1 sz1VarM56378c = m56378c(str);
        return (sz1VarM56378c == null || (zzbyuVar = sz1VarM56378c.f56710b) == null) ? "" : zzbyuVar.toString();
    }
}
