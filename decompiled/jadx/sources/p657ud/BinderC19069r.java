package p657ud;

import ae.C0186f;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.InterfaceC9320oy;
import com.google.android.gms.internal.ads.mk0;
import com.google.android.gms.internal.ads.pk0;
import com.google.android.gms.internal.ads.q50;
import com.google.android.gms.internal.ads.sm0;
import com.google.android.gms.internal.ads.x40;
import java.util.Map;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19443t0;
import p680vd.C19408n1;
import p680vd.C19466x;
import p680vd.InterfaceC19353e0;
import p680vd.InterfaceC19371h0;
import p680vd.InterfaceC19384j1;
import p680vd.InterfaceC19389k0;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19426q1;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19473y0;
import p680vd.InterfaceC19475y2;

/* JADX INFO: renamed from: ud.r */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19069r extends AbstractBinderC19443t0 {

    /* JADX INFO: renamed from: a */
    public final VersionInfoParcel f96692a;

    /* JADX INFO: renamed from: b */
    public final zzr f96693b;

    /* JADX INFO: renamed from: c */
    public final Context f96694c;

    /* JADX INFO: renamed from: d */
    public final C19068q f96695d;

    /* JADX INFO: renamed from: e */
    public WebView f96696e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19371h0 f96697f;

    /* JADX INFO: renamed from: g */
    public AsyncTask f96698g;

    public BinderC19069r(Context context, zzr zzrVar, String str, VersionInfoParcel versionInfoParcel) {
        this.f96694c = context;
        this.f96692a = versionInfoParcel;
        this.f96693b = zzrVar;
        this.f96696e = new WebView(context);
        this.f96695d = new C19068q(context, str);
        m92425b6(0);
        this.f96696e.setVerticalScrollBarEnabled(false);
        this.f96696e.getSettings().setJavaScriptEnabled(true);
        this.f96696e.setWebViewClient(new C19065n(this));
        this.f96696e.setOnTouchListener(new ViewOnTouchListenerC19066o(this));
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: B4 */
    public final void mo47505B4(sm0 sm0Var) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final boolean mo47507E2(zzm zzmVar) throws RemoteException {
        C8690k.m45798j(this.f96696e, "This Search Ad has already been torn down");
        this.f96695d.m92423f(zzmVar, this.f96692a);
        this.f96698g = new AsyncTaskC19067p(this, null).execute(new Void[0]);
        return true;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final void mo47508G0() throws RemoteException {
        C8690k.m45793e("resume must be called on the main UI thread.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I0 */
    public final Bundle mo47509I0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I3 */
    public final void mo47510I3(boolean z10) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I4 */
    public final void mo47511I4(InterfaceC19473y0 interfaceC19473y0) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: J0 */
    public final void mo47512J0() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K0 */
    public final void mo47513K0() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K2 */
    public final void mo47514K2(zzx zzxVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final zzr mo47515M0() throws RemoteException {
        return this.f96693b;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M2 */
    public final void mo47516M2(mk0 mk0Var) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: N0 */
    public final String mo47517N0() throws RemoteException {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final String mo47518Q0() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final void mo47519R2(InterfaceC19071a interfaceC19071a) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: V0 */
    public final void mo47520V0(pk0 pk0Var, String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final void mo47521X0(long j10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final long mo47523a0() {
        return 0L;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a3 */
    public final void mo47524a3(C19408n1 c19408n1) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    /* JADX INFO: renamed from: a6 */
    public final int m92424a6(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("height");
        if (TextUtils.isEmpty(queryParameter)) {
            return 0;
        }
        try {
            C19466x.m93622a();
            return C0186f.m854e(this.f96694c, Integer.parseInt(queryParameter));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final void m92425b6(int i10) {
        if (this.f96696e == null) {
            return;
        }
        this.f96696e.setLayoutParams(new ViewGroup.LayoutParams(-1, i10));
    }

    /* JADX INFO: renamed from: c6 */
    public final String m92426c6() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(BNWebViewClient.URL_HTTPS_PREFIX).appendEncodedPath((String) q50.f54815d.m53280e());
        C19068q c19068q = this.f96695d;
        if (c19068q.m92419b() != null) {
            builder.appendQueryParameter("query", c19068q.m92419b());
        }
        builder.appendQueryParameter("pubId", c19068q.m92420c());
        builder.appendQueryParameter("mappver", c19068q.m92421d());
        Map mapM92422e = c19068q.m92422e();
        for (String str : mapM92422e.keySet()) {
            builder.appendQueryParameter(str, (String) mapM92422e.get(str));
        }
        Uri uriBuild = builder.build();
        String strM92427d6 = m92427d6();
        String encodedQuery = uriBuild.getEncodedQuery();
        StringBuilder sb2 = new StringBuilder(strM92427d6.length() + 1 + String.valueOf(encodedQuery).length());
        sb2.append(strM92427d6);
        sb2.append("#");
        sb2.append(encodedQuery);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d6 */
    public final String m92427d6() {
        String strM92418a = this.f96695d.m92418a();
        if (true == TextUtils.isEmpty(strM92418a)) {
            strM92418a = "www.google.com";
        }
        String str = (String) q50.f54815d.m53280e();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM92418a).length() + 8 + String.valueOf(str).length());
        sb2.append(BNWebViewClient.URL_HTTPS_PREFIX);
        sb2.append(strM92418a);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ void m92428e6(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        this.f96694c.startActivity(intent);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final InterfaceC19457v2 mo47530f() {
        return null;
    }

    /* JADX INFO: renamed from: f6 */
    public final /* synthetic */ WebView m92429f6() {
        return this.f96696e;
    }

    /* JADX INFO: renamed from: g6 */
    public final /* synthetic */ InterfaceC19371h0 m92430g6() {
        return this.f96697f;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h2 */
    public final void mo47533h2(x40 x40Var) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final void mo47534i() throws RemoteException {
        C8690k.m45793e("pause must be called on the main UI thread.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final void mo47535j4(zzfw zzfwVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() throws RemoteException {
        C8690k.m45793e("getAdFrame must be called on the main UI thread.");
        return BinderC19072b.m92462n1(this.f96696e);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: l */
    public final String mo47538l() throws RemoteException {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m */
    public final InterfaceC19384j1 mo47539m() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final void mo47540m0(boolean z10) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m5 */
    public final void mo47541m5(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) throws RemoteException {
        this.f96697f = interfaceC19371h0;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final void mo47543p() throws RemoteException {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        this.f96698g.cancel(true);
        this.f96696e.destroy();
        this.f96696e = null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p4 */
    public final void mo47544p4(String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: q */
    public final boolean mo47545q() throws RemoteException {
        return false;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final void mo47547s3(zzr zzrVar) throws RemoteException {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: u */
    public final boolean mo47548u() throws RemoteException {
        return false;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final InterfaceC19475y2 mo47551y() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z */
    public final InterfaceC19371h0 mo47552z() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z2 */
    public final void mo47553z2(zzee zzeeVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // p680vd.InterfaceC19449u0
    public final boolean zzc() throws RemoteException {
        return false;
    }
}
