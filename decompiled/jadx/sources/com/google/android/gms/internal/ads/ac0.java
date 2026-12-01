package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ac0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final zb0 f42684a;

    public ac0(zb0 zb0Var) {
        this.f42684a = zb0Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m46162b(sv0 sv0Var, zb0 zb0Var) {
        sv0Var.mo54429h1("/reward", new ac0(zb0Var));
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        String str = (String) map.get(C11902a.f67838w);
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.f42684a.mo47390k();
                return;
            } else {
                if ("video_complete".equals(str)) {
                    this.f42684a.zzc();
                    return;
                }
                return;
            }
        }
        zzcdf zzcdfVar = null;
        try {
            int i10 = Integer.parseInt((String) map.get("amount"));
            String str2 = (String) map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                zzcdfVar = new zzcdf(str2, i10);
            }
        } catch (NumberFormatException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m908g("Unable to parse reward amount.", e10);
        }
        this.f42684a.mo47391t(zzcdfVar);
    }
}
