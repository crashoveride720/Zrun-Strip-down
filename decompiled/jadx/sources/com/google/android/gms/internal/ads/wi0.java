package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import ee.C13336a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p049ce.C2179g;
import p049ce.C2180h;
import p049ce.C2182j;
import p049ce.C2183k;
import p049ce.C2185m;
import p049ce.C2187o;
import p049ce.InterfaceC2192t;
import p515od.C16746b;
import p515od.C16772y;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class wi0 extends ii0 {

    /* JADX INFO: renamed from: a */
    public final RtbAdapter f59095a;

    /* JADX INFO: renamed from: b */
    public String f59096b = "";

    public wi0(RtbAdapter rtbAdapter) {
        this.f59095a = rtbAdapter;
    }

    /* JADX INFO: renamed from: c6 */
    public static final Bundle m57415c6(String str) throws RemoteException {
        C0195o.m907f("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e10) {
            C0195o.m905d("", e10);
            hg0.m50331a();
            return null;
        }
    }

    /* JADX INFO: renamed from: d6 */
    public static final boolean m57416d6(zzm zzmVar) {
        if (zzmVar.zzf) {
            return true;
        }
        C19466x.m93622a();
        return C0186f.m848C();
    }

    /* JADX INFO: renamed from: e6 */
    public static final String m57417e6(String str, zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.zzu;
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: A0 */
    public final boolean mo50348A0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: D3 */
    public final void mo50349D3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, wh0 wh0Var, sg0 sg0Var, zzr zzrVar) throws RemoteException {
        try {
            this.f59095a.loadRtbBannerAd(new C2180h((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza), this.f59096b), new oi0(this, wh0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render banner ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbBannerAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: G0 */
    public final zzbyu mo50350G0() throws RemoteException {
        this.f59095a.getVersionInfo();
        return zzbyu.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: H0 */
    public final InterfaceC19475y2 mo50351H0() {
        Object obj = this.f59095a;
        if (obj instanceof InterfaceC2192t) {
            try {
                return ((InterfaceC2192t) obj).getVideoController();
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: I1 */
    public final void mo50352I1(InterfaceC19071a interfaceC19071a, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, mi0 mi0Var) throws RemoteException {
        EnumC16748c enumC16748c;
        try {
            ui0 ui0Var = new ui0(this, mi0Var);
            RtbAdapter rtbAdapter = this.f59095a;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        enumC16748c = EnumC16748c.BANNER;
                        C2182j c2182j = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c2182j);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -1052618729:
                    if (str.equals("native")) {
                        enumC16748c = EnumC16748c.NATIVE;
                        C2182j c2182j2 = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c2182j2);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList2, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -239580146:
                    if (str.equals("rewarded")) {
                        enumC16748c = EnumC16748c.REWARDED;
                        C2182j c2182j3 = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(c2182j3);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList3, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 604727084:
                    if (str.equals("interstitial")) {
                        enumC16748c = EnumC16748c.INTERSTITIAL;
                        C2182j c2182j4 = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(c2182j4);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList4, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1167692200:
                    if (str.equals("app_open")) {
                        enumC16748c = EnumC16748c.APP_OPEN_AD;
                        C2182j c2182j5 = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(c2182j5);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList5, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43534Kd)).booleanValue()) {
                            enumC16748c = EnumC16748c.APP_OPEN_AD;
                            C2182j c2182j6 = new C2182j(enumC16748c, bundle2);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(c2182j6);
                            rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList6, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        enumC16748c = EnumC16748c.REWARDED_INTERSTITIAL;
                        C2182j c2182j7 = new C2182j(enumC16748c, bundle2);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(c2182j7);
                        rtbAdapter.collectSignals(new C13336a((Context) BinderC19072b.m92463z0(interfaceC19071a), arrayList7, bundle, C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), ui0Var);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th2) {
            C0195o.m905d("Error generating signals for RTB", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.collectSignals");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: M4 */
    public final void mo50353M4(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, gi0 gi0Var, sg0 sg0Var) throws RemoteException {
        try {
            this.f59095a.loadRtbRewardedInterstitialAd(new C2187o((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b), new vi0(this, gi0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render rewarded interstitial ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbRewardedInterstitialAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: M5 */
    public final void mo50354M5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, wh0 wh0Var, sg0 sg0Var, zzr zzrVar) throws RemoteException {
        try {
            pi0 pi0Var = new pi0(this, wh0Var, sg0Var);
            RtbAdapter rtbAdapter = this.f59095a;
            m57415c6(str2);
            m57418b6(zzmVar);
            m57416d6(zzmVar);
            Location location = zzmVar.zzk;
            m57417e6(str2, zzmVar);
            C16772y.m83951a(zzrVar.zze, zzrVar.zzb, zzrVar.zza);
            pi0Var.mo9227a(new C16746b(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render interscroller ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbInterscrollerAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: O5 */
    public final void mo50355O5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, th0 th0Var, sg0 sg0Var) throws RemoteException {
        try {
            this.f59095a.loadRtbAppOpenAd(new C2179g((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b), new ti0(this, th0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render app open ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbAppOpenAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: P3 */
    public final void mo50356P3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, ci0 ci0Var, sg0 sg0Var, zzbmv zzbmvVar) throws RemoteException {
        try {
            this.f59095a.loadRtbNativeAdMapper(new C2185m((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b, zzbmvVar), new ri0(this, ci0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render native ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbNativeAdMapper");
            String message = th2.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                hg0.m50331a();
                return;
            }
            try {
                this.f59095a.loadRtbNativeAd(new C2185m((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b, zzbmvVar), new si0(this, ci0Var, sg0Var));
            } catch (Throwable th3) {
                C0195o.m905d("Adapter failed to render native ad.", th3);
                jg0.m51342a(interfaceC19071a, th3, "adapter.loadRtbNativeAd");
                hg0.m50331a();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: S2 */
    public final void mo50357S2(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, zh0 zh0Var, sg0 sg0Var) throws RemoteException {
        try {
            this.f59095a.loadRtbInterstitialAd(new C2183k((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b), new qi0(this, zh0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render interstitial ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbInterstitialAd");
            hg0.m50331a();
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final Bundle m57418b6(zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.zzm;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f59095a.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: e */
    public final zzbyu mo50358e() throws RemoteException {
        this.f59095a.getSDKVersionInfo();
        return zzbyu.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: o0 */
    public final void mo50359o0(String str) {
        this.f59096b = str;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: q0 */
    public final boolean mo50360q0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: s5 */
    public final boolean mo50361s5(InterfaceC19071a interfaceC19071a) throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: z3 */
    public final void mo50362z3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, gi0 gi0Var, sg0 sg0Var) throws RemoteException {
        try {
            this.f59095a.loadRtbRewardedAd(new C2187o((Context) BinderC19072b.m92463z0(interfaceC19071a), str, m57415c6(str2), m57418b6(zzmVar), m57416d6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m57417e6(str2, zzmVar), this.f59096b), new vi0(this, gi0Var, sg0Var));
        } catch (Throwable th2) {
            C0195o.m905d("Adapter failed to render rewarded ad.", th2);
            jg0.m51342a(interfaceC19071a, th2, "adapter.loadRtbRewardedAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: z5 */
    public final void mo50363z5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, ci0 ci0Var, sg0 sg0Var) throws RemoteException {
        mo50356P3(str, str2, zzmVar, interfaceC19071a, ci0Var, sg0Var, null);
    }
}
