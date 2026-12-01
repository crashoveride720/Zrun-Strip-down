package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Objects;
import p756yd.InterfaceC20626c0;

/* JADX INFO: loaded from: classes4.dex */
public final class yi0 implements InterfaceC20626c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzbyy f60265a;

    public yi0(zzbyy zzbyyVar) {
        Objects.requireNonNull(zzbyyVar);
        this.f60265a = zzbyyVar;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
        C0195o.m902a("Opening AdMobCustomTabsAdapter overlay.");
        zzbyy zzbyyVar = this.f60265a;
        zzbyyVar.m58854b().mo9242s(zzbyyVar);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
        C0195o.m902a("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is created.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is closed.");
        zzbyy zzbyyVar = this.f60265a;
        zzbyyVar.m58854b().mo9241q(zzbyyVar);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is stopped.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is restarted.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is destroyed.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
        C0195o.m902a("AdMobCustomTabsAdapter overlay is started.");
    }
}
