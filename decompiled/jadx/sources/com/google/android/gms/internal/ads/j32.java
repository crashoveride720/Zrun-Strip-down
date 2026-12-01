package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Collections;
import java.util.List;
import p559pd.InterfaceC17454d;
import p657ud.C19070s;
import p680vd.InterfaceC19326a;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class j32 implements InterfaceC17454d, ai1, InterfaceC19326a, re1, lf1, mf1, gg1, ue1, ja3 {

    /* JADX INFO: renamed from: a */
    public final List f50608a;

    /* JADX INFO: renamed from: b */
    public final x22 f50609b;

    /* JADX INFO: renamed from: c */
    public long f50610c;

    public j32(x22 x22Var, ly0 ly0Var) {
        this.f50609b = x22Var;
        this.f50608a = Collections.singletonList(ly0Var);
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        m51095O(InterfaceC19326a.class, "onAdClicked", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: E */
    public final void mo51092E(ca3 ca3Var, String str) {
        m51095O(ba3.class, "onTaskCreated", str);
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        m51095O(lf1.class, "onAdImpression", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
        m51095O(re1.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(mm0 mm0Var, String str, String str2) {
        m51095O(re1.class, "onRewarded", mm0Var, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: J */
    public final void mo51093J(ca3 ca3Var, String str) {
        m51095O(ba3.class, "onTaskSucceeded", str);
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: K */
    public final void mo51094K(ca3 ca3Var, String str, Throwable th2) {
        m51095O(ba3.class, "onTaskFailed", str, th2.getClass().getSimpleName());
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        this.f50610c = C19070s.m92449o().mo89627a();
        m51095O(ai1.class, "onAdRequest", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
    }

    /* JADX INFO: renamed from: O */
    public final void m51095O(Class cls, String str, Object... objArr) {
        this.f50609b.m57689a(this.f50608a, "Event-".concat(cls.getSimpleName()), str, objArr);
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: a */
    public final void mo50160a(Context context) {
        m51095O(mf1.class, "onDestroy", context);
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        long jMo89627a = C19070s.m92449o().mo89627a() - this.f50610c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89627a).length() + 21);
        sb2.append("Ad Request Latency : ");
        sb2.append(jMo89627a);
        C21183m1.m98902k(sb2.toString());
        m51095O(gg1.class, "onAdLoaded", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: g */
    public final void mo50161g(Context context) {
        m51095O(mf1.class, "onPause", context);
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: h */
    public final void mo50162h(Context context) {
        m51095O(mf1.class, "onResume", context);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
        m51095O(re1.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // p559pd.InterfaceC17454d
    /* JADX INFO: renamed from: j */
    public final void mo45063j(String str, String str2) {
        m51095O(InterfaceC17454d.class, "onAppEvent", str, str2);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
        m51095O(re1.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: n */
    public final void mo51096n(ca3 ca3Var, String str) {
        m51095O(ba3.class, "onTaskStarted", str);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
        m51095O(re1.class, "onAdOpened", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(zze zzeVar) {
        m51095O(ue1.class, "onAdFailedToLoad", Integer.valueOf(zzeVar.zza), zzeVar.zzb, zzeVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
        m51095O(re1.class, "onAdClosed", new Object[0]);
    }
}
