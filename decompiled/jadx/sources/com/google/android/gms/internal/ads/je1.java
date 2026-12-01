package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.List;
import org.json.JSONException;
import p657ud.C19070s;
import p680vd.AbstractBinderC19451u2;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class je1 extends AbstractBinderC19451u2 {

    /* JADX INFO: renamed from: a */
    public final String f50744a;

    /* JADX INFO: renamed from: b */
    public final String f50745b;

    /* JADX INFO: renamed from: c */
    public final String f50746c;

    /* JADX INFO: renamed from: d */
    public final String f50747d;

    /* JADX INFO: renamed from: e */
    public final List f50748e;

    /* JADX INFO: renamed from: f */
    public final long f50749f;

    /* JADX INFO: renamed from: g */
    public final String f50750g;

    /* JADX INFO: renamed from: h */
    public final jf2 f50751h;

    /* JADX INFO: renamed from: i */
    public final Bundle f50752i;

    /* JADX INFO: renamed from: j */
    public final double f50753j;

    /* JADX INFO: renamed from: k */
    public final int f50754k;

    public je1(z43 z43Var, String str, jf2 jf2Var, c53 c53Var, String str2) {
        String string = null;
        this.f50745b = z43Var == null ? null : z43Var.f60744b0;
        this.f50746c = str2;
        this.f50747d = c53Var == null ? null : c53Var.f45117b;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && z43Var != null) {
            try {
                string = z43Var.f60783v.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.f50744a = string != null ? string : str;
        this.f50748e = jf2Var.m51314h();
        this.f50751h = jf2Var;
        this.f50753j = z43Var == null ? 0.0d : z43Var.f60792z0;
        this.f50754k = z43Var == null ? 2 : z43Var.f60726L0;
        this.f50749f = C19070s.m92449o().mo89628b() / 1000;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44187w)).booleanValue()) {
            Bundle bundle = new Bundle();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43749X7)).booleanValue() && c53Var != null) {
                bundle.putAll(c53Var.f45126k);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43766Y7)).booleanValue() && z43Var != null) {
                bundle.putAll(z43Var.f60718H0);
            }
            this.f50752i = bundle;
        } else {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43749X7)).booleanValue() || c53Var == null) {
                this.f50752i = new Bundle();
            } else {
                this.f50752i = c53Var.f45126k;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43766Y7)).booleanValue() && z43Var != null) {
                Bundle bundle2 = z43Var.f60718H0;
                Bundle bundle3 = this.f50752i;
                if (bundle3 != null) {
                    bundle3.putAll(bundle2);
                }
            }
        }
        this.f50750g = (!((Boolean) C19327a0.m93451c().m58502d(b40.f43701Ua)).booleanValue() || c53Var == null || TextUtils.isEmpty(c53Var.f45124i)) ? "" : c53Var.f45124i;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: G0 */
    public final String mo51273G0() {
        return this.f50745b;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: H0 */
    public final zzv mo51274H0() {
        jf2 jf2Var = this.f50751h;
        if (jf2Var != null) {
            return jf2Var.m51313g();
        }
        return null;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: I0 */
    public final String mo51275I0() {
        return this.f50746c;
    }

    /* JADX INFO: renamed from: J0 */
    public final double m51276J0() {
        return this.f50753j;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: L0 */
    public final Bundle mo51277L0() {
        return this.f50752i;
    }

    /* JADX INFO: renamed from: b6 */
    public final long m51278b6() {
        return this.f50749f;
    }

    /* JADX INFO: renamed from: c6 */
    public final int m51279c6() {
        return this.f50754k;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: e */
    public final List mo51280e() {
        return this.f50748e;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: i */
    public final String mo51281i() {
        return this.f50744a;
    }

    /* JADX INFO: renamed from: j */
    public final String m51282j() {
        return this.f50747d;
    }

    public final String zzc() {
        return this.f50750g;
    }
}
