package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class y32 {

    /* JADX INFO: renamed from: a */
    public final hc0 f60074a;

    public y32(hc0 hc0Var) {
        this.f60074a = hc0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m58101a() throws RemoteException {
        m58119s(new x32("initialize", null));
    }

    /* JADX INFO: renamed from: b */
    public final void m58102b(long j10) throws RemoteException {
        x32 x32Var = new x32("creation", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("nativeObjectCreated");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m58103c(long j10) throws RemoteException {
        x32 x32Var = new x32("creation", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("nativeObjectNotCreated");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m58104d(long j10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onNativeAdObjectNotAvailable");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m58105e(long j10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdLoaded");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m58106f(long j10, int i10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdFailedToLoad");
        x32Var.m57696d(Integer.valueOf(i10));
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m58107g(long j10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdOpened");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m58108h(long j10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdClicked");
        this.f60074a.mo49176h(x32Var.m57693a());
    }

    /* JADX INFO: renamed from: i */
    public final void m58109i(long j10) throws RemoteException {
        x32 x32Var = new x32("interstitial", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdClosed");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m58110j(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onNativeAdObjectNotAvailable");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m58111k(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onRewardedAdLoaded");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: l */
    public final void m58112l(long j10, int i10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onRewardedAdFailedToLoad");
        x32Var.m57696d(Integer.valueOf(i10));
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: m */
    public final void m58113m(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onRewardedAdOpened");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: n */
    public final void m58114n(long j10, int i10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onRewardedAdFailedToShow");
        x32Var.m57696d(Integer.valueOf(i10));
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: o */
    public final void m58115o(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onRewardedAdClosed");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: p */
    public final void m58116p(long j10, bn0 bn0Var) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onUserEarnedReward");
        x32Var.m57697e(bn0Var.mo47160i());
        x32Var.m57698f(Integer.valueOf(bn0Var.mo47159G0()));
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: q */
    public final void m58117q(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdImpression");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: r */
    public final void m58118r(long j10) throws RemoteException {
        x32 x32Var = new x32("rewarded", null);
        x32Var.m57694b(Long.valueOf(j10));
        x32Var.m57695c("onAdClicked");
        m58119s(x32Var);
    }

    /* JADX INFO: renamed from: s */
    public final void m58119s(x32 x32Var) throws RemoteException {
        String strM57693a = x32Var.m57693a();
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strM57693a);
        int i10 = C21183m1.f102850b;
        C0195o.m906e(strConcat);
        this.f60074a.mo49176h(strM57693a);
    }
}
