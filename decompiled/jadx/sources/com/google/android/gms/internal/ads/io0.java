package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21145d;
import p781zd.C21183m1;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class io0 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public final Context f49979a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f49980b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21190o1 f49981c;

    /* JADX INFO: renamed from: d */
    public String f49982d = "-1";

    /* JADX INFO: renamed from: e */
    public int f49983e = -1;

    public io0(Context context, InterfaceC21190o1 interfaceC21190o1) {
        this.f49980b = PreferenceManager.getDefaultSharedPreferences(context);
        this.f49981c = interfaceC21190o1;
        this.f49979a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m50795a() {
        SharedPreferences sharedPreferences = this.f49980b;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44117s1)).booleanValue()) {
            onSharedPreferenceChanged(sharedPreferences, "IABTCF_TCString");
        } else {
            onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m50796b(String str, int i10) {
        Context context;
        boolean z10 = true;
        boolean z11 = (((Boolean) C19327a0.m93451c().m58502d(b40.f44135t1)).booleanValue() && this.f49980b.getInt("IABTCF_gdprApplies", -1) == 0) ? false : true;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44081q1)).booleanValue() ? !((str.isEmpty() || str.charAt(0) != '1') && z11) : !(i10 == 0 || ((str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1"))) && z11))) {
            z10 = false;
        }
        this.f49981c.mo98919V0(z10);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue() && z10 && (context = this.f49979a) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m50797c() {
        this.f49981c.mo98919V0(true);
        C21145d.m98793a(this.f49979a);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        try {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44117s1)).booleanValue()) {
                if (Objects.equals(str, "gad_has_consent_for_cookies")) {
                    int i10 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                    InterfaceC21190o1 interfaceC21190o1 = this.f49981c;
                    if (i10 != interfaceC21190o1.mo98948x()) {
                        m50797c();
                    }
                    interfaceC21190o1.mo98931j(i10);
                    return;
                }
                if (Objects.equals(str, "IABTCF_TCString")) {
                    String string = sharedPreferences.getString(str, "-1");
                    InterfaceC21190o1 interfaceC21190o2 = this.f49981c;
                    String strMo98909I = interfaceC21190o2.mo98909I();
                    interfaceC21190o2.mo98944u(string);
                    if ((((Boolean) C19327a0.m93451c().m58502d(b40.f44135t1)).booleanValue() && sharedPreferences.getInt("IABTCF_gdprApplies", -1) == 0) || Objects.equals(string, strMo98909I)) {
                        return;
                    }
                    m50797c();
                    return;
                }
                return;
            }
            String string2 = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
            int i11 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
            String strValueOf = String.valueOf(str);
            int iHashCode = strValueOf.hashCode();
            if (iHashCode == -2004976699) {
                if (!strValueOf.equals("IABTCF_PurposeConsents") || string2.equals("-1") || this.f49982d.equals(string2)) {
                    return;
                }
                this.f49982d = string2;
                m50796b(string2, i11);
                return;
            }
            if (iHashCode == -527267622 && strValueOf.equals("gad_has_consent_for_cookies")) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44081q1)).booleanValue() || i11 == -1 || this.f49983e == i11) {
                    return;
                }
                this.f49983e = i11;
                m50796b(string2, i11);
            }
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "AdMobPlusIdlessListener.onSharedPreferenceChanged");
            C21183m1.m98903l("onSharedPreferenceChanged, errorMessage = ", th2);
        }
    }
}
