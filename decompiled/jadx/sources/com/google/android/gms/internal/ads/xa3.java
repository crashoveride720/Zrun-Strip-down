package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import p370he.C14272g1;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public interface xa3 {
    /* JADX INFO: renamed from: d */
    static xa3 m57781d(Context context, int i10, int i11, zzm zzmVar) {
        xa3 xa3VarM57782f = m57782f(context, i10);
        if (xa3VarM57782f instanceof za3) {
            xa3VarM57782f.mo48174k();
            xa3VarM57782f.mo48173h(i11);
            xa3VarM57782f.mo48171e(C14272g1.m74999d(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (gb3.m49672a(str)) {
                xa3VarM57782f.mo48176s(str);
            }
        }
        return xa3VarM57782f;
    }

    /* JADX INFO: renamed from: f */
    static xa3 m57782f(Context context, int i10) {
        boolean zBooleanValue;
        if (kb3.m51760a()) {
            int i11 = i10 - 2;
            if (i11 == 20 || i11 == 21) {
                zBooleanValue = ((Boolean) x50.f59554e.m53280e()).booleanValue();
            } else if (i11 != 110) {
                switch (i11) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) x50.f59552c.m53280e()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) x50.f59553d.m53280e()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) x50.f59551b.m53280e()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44234ya)).booleanValue();
            }
            if (zBooleanValue) {
                return new za3(context, i10);
            }
        }
        return new dc3();
    }

    /* JADX INFO: renamed from: K */
    xa3 mo48164K(String str);

    /* JADX INFO: renamed from: K0 */
    boolean mo48165K0();

    /* JADX INFO: renamed from: L */
    xa3 mo48166L(String str);

    /* JADX INFO: renamed from: M0 */
    ab3 mo48167M0();

    /* JADX INFO: renamed from: a */
    xa3 mo48168a(boolean z10);

    /* JADX INFO: renamed from: b */
    xa3 mo48169b(Throwable th2);

    /* JADX INFO: renamed from: c */
    xa3 mo48170c(zze zzeVar);

    /* JADX INFO: renamed from: e */
    xa3 mo48171e(mb3 mb3Var);

    /* JADX INFO: renamed from: g */
    xa3 mo48172g(k53 k53Var);

    /* JADX INFO: renamed from: h */
    xa3 mo48173h(int i10);

    /* JADX INFO: renamed from: k */
    xa3 mo48174k();

    /* JADX INFO: renamed from: p */
    boolean mo48175p();

    /* JADX INFO: renamed from: s */
    xa3 mo48176s(String str);

    xa3 zzc();
}
