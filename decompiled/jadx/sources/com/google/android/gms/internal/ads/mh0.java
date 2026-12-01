package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p049ce.AbstractC2173a;
import p049ce.AbstractC2191s;
import p049ce.C2179g;
import p049ce.C2180h;
import p049ce.C2182j;
import p049ce.C2183k;
import p049ce.C2185m;
import p049ce.C2187o;
import p049ce.InterfaceC2178f;
import p049ce.InterfaceC2189q;
import p049ce.InterfaceC2190r;
import p049ce.InterfaceC2192t;
import p515od.C16746b;
import p515od.C16756i;
import p515od.C16772y;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class mh0 extends og0 {

    /* JADX INFO: renamed from: a */
    public final Object f52610a;

    /* JADX INFO: renamed from: b */
    public nh0 f52611b;

    /* JADX INFO: renamed from: c */
    public xm0 f52612c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19071a f52613d;

    /* JADX INFO: renamed from: e */
    public View f52614e;

    /* JADX INFO: renamed from: f */
    public AbstractC2191s f52615f;

    /* JADX INFO: renamed from: g */
    public final String f52616g = "";

    public mh0(AbstractC2173a abstractC2173a) {
        this.f52610a = abstractC2173a;
    }

    /* JADX INFO: renamed from: c6 */
    public static final boolean m52789c6(zzm zzmVar) {
        if (zzmVar.zzf) {
            return true;
        }
        C19466x.m93622a();
        return C0186f.m848C();
    }

    /* JADX INFO: renamed from: d6 */
    public static final String m52790d6(String str, zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.zzu;
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: A */
    public final ah0 mo52791A() {
        AbstractC2191s abstractC2191s;
        AbstractC2191s abstractC2191sM53472t;
        Object obj = this.f52610a;
        if (!(obj instanceof MediationNativeAdapter)) {
            if (!(obj instanceof AbstractC2173a) || (abstractC2191s = this.f52615f) == null) {
                return null;
            }
            return new qh0(abstractC2191s);
        }
        nh0 nh0Var = this.f52611b;
        if (nh0Var == null || (abstractC2191sM53472t = nh0Var.m53472t()) == null) {
            return null;
        }
        return new qh0(abstractC2191sM53472t);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: A5 */
    public final void mo52792A5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        Object obj = this.f52610a;
        boolean z10 = obj instanceof MediationInterstitialAdapter;
        if (!z10 && !(obj instanceof AbstractC2173a)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = AbstractC2173a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb2.append(canonicalName);
            sb2.append(" or ");
            sb2.append(canonicalName2);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName3);
            C0195o.m907f(sb2.toString());
            hg0.m50331a();
            return;
        }
        C0195o.m902a("Requesting interstitial ad from adapter.");
        if (!z10) {
            Object obj2 = this.f52610a;
            if (obj2 instanceof AbstractC2173a) {
                try {
                    ((AbstractC2173a) obj2).loadInterstitialAd(new C2183k((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, str2), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), this.f52616g), new hh0(this, sg0Var));
                    return;
                } catch (Throwable th2) {
                    C0195o.m905d("", th2);
                    jg0.m51342a(interfaceC19071a, th2, "adapter.loadInterstitialAd");
                    hg0.m50331a();
                    return;
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
            List list = zzmVar.zze;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j10 = zzmVar.zzb;
            ch0 ch0Var = new ch0(j10 == -1 ? null : new Date(j10), zzmVar.zzd, hashSet, zzmVar.zzk, m52789c6(zzmVar), zzmVar.zzg, zzmVar.zzr, zzmVar.zzt, m52790d6(str, zzmVar));
            Bundle bundle = zzmVar.zzm;
            mediationInterstitialAdapter.requestInterstitialAd((Context) BinderC19072b.m92463z0(interfaceC19071a), new nh0(sg0Var), m52812a6(str, zzmVar, str2), ch0Var, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th3) {
            C0195o.m905d("", th3);
            jg0.m51342a(interfaceC19071a, th3, "adapter.requestInterstitialAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: C */
    public final zzbyu mo52793C() {
        Object obj = this.f52610a;
        if (!(obj instanceof AbstractC2173a)) {
            return null;
        }
        ((AbstractC2173a) obj).getVersionInfo();
        return zzbyu.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: D */
    public final zzbyu mo52794D() {
        Object obj = this.f52610a;
        if (!(obj instanceof AbstractC2173a)) {
            return null;
        }
        ((AbstractC2173a) obj).getSDKVersionInfo();
        return zzbyu.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: F5 */
    public final void mo52795F5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m902a("Requesting rewarded interstitial ad from adapter.");
            try {
                ((AbstractC2173a) obj).loadRewardedInterstitialAd(new C2187o((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, null), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), ""), new kh0(this, sg0Var));
                return;
            } catch (Exception e10) {
                jg0.m51342a(interfaceC19071a, e10, "adapter.loadRewardedInterstitialAd");
                hg0.m50331a();
                return;
            }
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: G0 */
    public final InterfaceC19071a mo52796G0() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return BinderC19072b.m92462n1(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                hg0.m50331a();
                return null;
            }
        }
        if (obj instanceof AbstractC2173a) {
            return BinderC19072b.m92462n1(this.f52614e);
        }
        String canonicalName = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName2 = AbstractC2173a.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        sb2.append(canonicalName);
        sb2.append(" or ");
        sb2.append(canonicalName2);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName3);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: H0 */
    public final void mo52797H0() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof MediationInterstitialAdapter) {
            C0195o.m902a("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                hg0.m50331a();
                return;
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: I */
    public final InterfaceC19475y2 mo52798I() {
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2192t) {
            try {
                return ((InterfaceC2192t) obj).getVideoController();
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: J3 */
    public final void mo52799J3(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m902a("Requesting app open ad from adapter.");
            try {
                ((AbstractC2173a) obj).loadAppOpenAd(new C2179g((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, null), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), ""), new lh0(this, sg0Var));
                return;
            } catch (Exception e10) {
                C0195o.m905d("", e10);
                jg0.m51342a(interfaceC19071a, e10, "adapter.loadAppOpenAd");
                hg0.m50331a();
                return;
            }
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: K0 */
    public final void mo52800K0() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2178f) {
            try {
                ((InterfaceC2178f) obj).onPause();
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                hg0.m50331a();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: L0 */
    public final void mo52801L0() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2178f) {
            try {
                ((InterfaceC2178f) obj).onDestroy();
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                hg0.m50331a();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: M0 */
    public final void mo52802M0() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2178f) {
            try {
                ((InterfaceC2178f) obj).onResume();
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                hg0.m50331a();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: N0 */
    public final boolean mo52803N0() throws RemoteException {
        Object obj = this.f52610a;
        if ((obj instanceof AbstractC2173a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.f52612c != null;
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: P1 */
    public final void mo52804P1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m902a("Show app open ad from adapter.");
            C0195o.m904c("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: Q0 */
    public final Bundle mo52805Q0() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: R0 */
    public final boolean mo52806R0() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: U1 */
    public final void mo52807U1(InterfaceC19071a interfaceC19071a, zzr zzrVar, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        mo52825q2(interfaceC19071a, zzrVar, zzmVar, str, null, sg0Var);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: V1 */
    public final void mo52808V1(boolean z10) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2190r) {
            try {
                ((InterfaceC2190r) obj).onImmersiveModeUpdated(z10);
                return;
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                return;
            }
        }
        String canonicalName = InterfaceC2190r.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m902a(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: V3 */
    public final void mo52809V3(zzm zzmVar, String str) throws RemoteException {
        mo52816c1(zzmVar, str, null);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: a2 */
    public final void mo52810a2(InterfaceC19071a interfaceC19071a, zzr zzrVar, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        Object obj = this.f52610a;
        if (!(obj instanceof AbstractC2173a)) {
            String canonicalName = AbstractC2173a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            C0195o.m907f(sb2.toString());
            hg0.m50331a();
            return;
        }
        C0195o.m902a("Requesting interscroller ad from adapter.");
        try {
            AbstractC2173a abstractC2173a = (AbstractC2173a) obj;
            dh0 dh0Var = new dh0(this, sg0Var, abstractC2173a);
            m52812a6(str, zzmVar, str2);
            m52815b6(zzmVar);
            m52789c6(zzmVar);
            Location location = zzmVar.zzk;
            m52790d6(str, zzmVar);
            C16772y.m83953c(zzrVar.zze, zzrVar.zzb);
            dh0Var.mo9227a(new C16746b(7, abstractC2173a.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
        } catch (Exception e10) {
            C0195o.m905d("", e10);
            jg0.m51342a(interfaceC19071a, e10, "adapter.loadInterscrollerAd");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: a5 */
    public final void mo52811a5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, String str2, sg0 sg0Var, zzbmv zzbmvVar, List list) throws RemoteException {
        Object obj = this.f52610a;
        boolean z10 = obj instanceof MediationNativeAdapter;
        if (!z10 && !(obj instanceof AbstractC2173a)) {
            String canonicalName = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName2 = AbstractC2173a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb2.append(canonicalName);
            sb2.append(" or ");
            sb2.append(canonicalName2);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName3);
            C0195o.m907f(sb2.toString());
            hg0.m50331a();
            return;
        }
        C0195o.m902a("Requesting native ad from adapter.");
        if (z10) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list2 = zzmVar.zze;
                HashSet hashSet = list2 != null ? new HashSet(list2) : null;
                long j10 = zzmVar.zzb;
                ph0 ph0Var = new ph0(j10 == -1 ? null : new Date(j10), zzmVar.zzd, hashSet, zzmVar.zzk, m52789c6(zzmVar), zzmVar.zzg, zzbmvVar, list, zzmVar.zzr, zzmVar.zzt, m52790d6(str, zzmVar));
                Bundle bundle = zzmVar.zzm;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.f52611b = new nh0(sg0Var);
                mediationNativeAdapter.requestNativeAd((Context) BinderC19072b.m92463z0(interfaceC19071a), this.f52611b, m52812a6(str, zzmVar, str2), ph0Var, bundle2);
                return;
            } catch (Throwable th2) {
                C0195o.m905d("", th2);
                jg0.m51342a(interfaceC19071a, th2, "adapter.requestNativeAd");
                hg0.m50331a();
                return;
            }
        }
        Object obj2 = this.f52610a;
        if (obj2 instanceof AbstractC2173a) {
            try {
                ((AbstractC2173a) obj2).loadNativeAdMapper(new C2185m((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, str2), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), this.f52616g, zzbmvVar), new jh0(this, sg0Var));
            } catch (Throwable th3) {
                C0195o.m905d("", th3);
                jg0.m51342a(interfaceC19071a, th3, "adapter.loadNativeAdMapper");
                String message = th3.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                    hg0.m50331a();
                    return;
                }
                try {
                    ((AbstractC2173a) this.f52610a).loadNativeAd(new C2185m((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, str2), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), this.f52616g, zzbmvVar), new ih0(this, sg0Var));
                } catch (Throwable th4) {
                    C0195o.m905d("", th4);
                    jg0.m51342a(interfaceC19071a, th4, "adapter.loadNativeAd");
                    hg0.m50331a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a6 */
    public final Bundle m52812a6(String str, zzm zzmVar, String str2) throws RemoteException {
        C0195o.m902a("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f52610a instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzmVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzmVar.zzg);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th2) {
            C0195o.m905d("", th2);
            hg0.m50331a();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: b0 */
    public final xg0 mo52813b0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: b1 */
    public final void mo52814b1(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        mo52792A5(interfaceC19071a, zzmVar, str, null, sg0Var);
    }

    /* JADX INFO: renamed from: b6 */
    public final Bundle m52815b6(zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.zzm;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f52610a.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: c1 */
    public final void mo52816c1(zzm zzmVar, String str, String str2) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            mo52817c2(this.f52613d, zzmVar, str, new oh0((AbstractC2173a) obj, this.f52612c));
            return;
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: c2 */
    public final void mo52817c2(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m902a("Requesting rewarded ad from adapter.");
            try {
                ((AbstractC2173a) obj).loadRewardedAd(new C2187o((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, null), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), ""), new kh0(this, sg0Var));
                return;
            } catch (Exception e10) {
                C0195o.m905d("", e10);
                jg0.m51342a(interfaceC19071a, e10, "adapter.loadRewardedAd");
                hg0.m50331a();
                return;
            }
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: d1 */
    public final void mo52818d1(InterfaceC19071a interfaceC19071a, xm0 xm0Var, List list) throws RemoteException {
        C0195o.m907f("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ Object m52819e6() {
        return this.f52610a;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: f */
    public final Bundle mo52820f() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: g */
    public final void mo52821g() throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m904c("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: i1 */
    public final void mo52822i1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Object obj = this.f52610a;
        if ((obj instanceof AbstractC2173a) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                mo52797H0();
                return;
            }
            C0195o.m902a("Show interstitial ad from adapter.");
            C0195o.m904c("Can not show null mediation interstitial ad.");
            hg0.m50331a();
            return;
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = AbstractC2173a.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        sb2.append(canonicalName);
        sb2.append(" or ");
        sb2.append(canonicalName2);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName3);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: m */
    public final Bundle mo52823m() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: q */
    public final k80 mo52824q() {
        l80 l80VarM53473u;
        nh0 nh0Var = this.f52611b;
        if (nh0Var == null || (l80VarM53473u = nh0Var.m53473u()) == null) {
            return null;
        }
        return l80VarM53473u.m52161a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: q2 */
    public final void mo52825q2(InterfaceC19071a interfaceC19071a, zzr zzrVar, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        String str3;
        Object obj = this.f52610a;
        boolean z10 = obj instanceof MediationBannerAdapter;
        if (!z10 && !(obj instanceof AbstractC2173a)) {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = AbstractC2173a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb2.append(canonicalName);
            sb2.append(" or ");
            sb2.append(canonicalName2);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName3);
            C0195o.m907f(sb2.toString());
            hg0.m50331a();
            return;
        }
        C0195o.m902a("Requesting banner ad from adapter.");
        boolean z11 = zzrVar.zzn;
        int i10 = zzrVar.zze;
        C16756i c16756iM83952b = z11 ? C16772y.m83952b(i10, zzrVar.zzb) : C16772y.m83951a(i10, zzrVar.zzb, zzrVar.zza);
        if (!z10) {
            Object obj2 = this.f52610a;
            if (obj2 instanceof AbstractC2173a) {
                try {
                    ((AbstractC2173a) obj2).loadBannerAd(new C2180h((Context) BinderC19072b.m92463z0(interfaceC19071a), "", m52812a6(str, zzmVar, str2), m52815b6(zzmVar), m52789c6(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, m52790d6(str, zzmVar), c16756iM83952b, this.f52616g), new gh0(this, sg0Var));
                    return;
                } catch (Throwable th2) {
                    C0195o.m905d("", th2);
                    jg0.m51342a(interfaceC19071a, th2, "adapter.loadBannerAd");
                    hg0.m50331a();
                    return;
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
            List list = zzmVar.zze;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j10 = zzmVar.zzb;
            ch0 ch0Var = new ch0(j10 == -1 ? null : new Date(j10), zzmVar.zzd, hashSet, zzmVar.zzk, m52789c6(zzmVar), zzmVar.zzg, zzmVar.zzr, zzmVar.zzt, m52790d6(str, zzmVar));
            Bundle bundle = zzmVar.zzm;
            Bundle bundle2 = bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null;
            str3 = "";
            try {
                mediationBannerAdapter.requestBannerAd((Context) BinderC19072b.m92463z0(interfaceC19071a), new nh0(sg0Var), m52812a6(str, zzmVar, str2), c16756iM83952b, ch0Var, bundle2);
            } catch (Throwable th3) {
                th = th3;
                C0195o.m905d(str3, th);
                jg0.m51342a(interfaceC19071a, th, "adapter.requestBannerAd");
                hg0.m50331a();
            }
        } catch (Throwable th4) {
            th = th4;
            str3 = "";
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: q5 */
    public final void mo52826q5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, xm0 xm0Var, String str2) throws RemoteException {
        Object obj = this.f52610a;
        if ((obj instanceof AbstractC2173a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.f52613d = interfaceC19071a;
            this.f52612c = xm0Var;
            xm0Var.mo46299G(BinderC19072b.m92462n1(obj));
            return;
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        hg0.m50331a();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: r */
    public final vg0 mo52827r() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: t4 */
    public final void mo52828t4(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Object obj = this.f52610a;
        if (obj instanceof AbstractC2173a) {
            C0195o.m902a("Show rewarded ad from adapter.");
            C0195o.m904c("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = AbstractC2173a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        C0195o.m907f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: u0 */
    public final wg0 mo52829u0() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: u2 */
    public final void mo52830u2(InterfaceC19071a interfaceC19071a, ad0 ad0Var, List list) throws RemoteException {
        Object obj = this.f52610a;
        if (!(obj instanceof AbstractC2173a)) {
            hg0.m50331a();
            return;
        }
        try {
            fh0 fh0Var = new fh0(this, ad0Var);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzbtd zzbtdVar = (zzbtd) it.next();
                String str = zzbtdVar.zza;
                EnumC16748c enumC16748c = null;
                switch (str.hashCode()) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            enumC16748c = EnumC16748c.BANNER;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            enumC16748c = EnumC16748c.NATIVE;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            enumC16748c = EnumC16748c.REWARDED;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            enumC16748c = EnumC16748c.INTERSTITIAL;
                        }
                        break;
                    case 1167692200:
                        if (str.equals("app_open")) {
                            enumC16748c = EnumC16748c.APP_OPEN_AD;
                        }
                        break;
                    case 1778294298:
                        if (str.equals("app_open_ad")) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43534Kd)).booleanValue()) {
                                enumC16748c = EnumC16748c.APP_OPEN_AD;
                            }
                        }
                        break;
                    case 1911491517:
                        if (str.equals("rewarded_interstitial")) {
                            enumC16748c = EnumC16748c.REWARDED_INTERSTITIAL;
                        }
                        break;
                }
                if (enumC16748c != null) {
                    arrayList.add(new C2182j(enumC16748c, zzbtdVar.zzb));
                }
            }
            ((AbstractC2173a) obj).initialize((Context) BinderC19072b.m92463z0(interfaceC19071a), fh0Var, arrayList);
        } catch (Throwable th2) {
            jg0.m51342a(interfaceC19071a, th2, "adapter.initialize");
            hg0.m50331a();
        }
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: v0 */
    public final void mo52831v0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        Object obj = this.f52610a;
        if (obj instanceof InterfaceC2189q) {
            ((InterfaceC2189q) obj).m9256a(context);
        }
    }

    public mh0(InterfaceC2178f interfaceC2178f) {
        this.f52610a = interfaceC2178f;
    }
}
