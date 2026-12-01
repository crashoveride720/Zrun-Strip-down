package p756yd;

import ae.C0195o;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import androidx.core.view.C0808n1;
import com.google.android.gms.ads.impl.R$drawable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.internal.ads.C9396qz;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ck0;
import com.google.android.gms.internal.ads.de2;
import com.google.android.gms.internal.ads.ee2;
import com.google.android.gms.internal.ads.ef1;
import com.google.android.gms.internal.ads.gn1;
import com.google.android.gms.internal.ads.gy0;
import com.google.android.gms.internal.ads.i22;
import com.google.android.gms.internal.ads.j22;
import com.google.android.gms.internal.ads.jw0;
import com.google.android.gms.internal.ads.mj0;
import com.google.android.gms.internal.ads.rx0;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.sv0;
import com.google.android.gms.internal.ads.t90;
import com.google.android.gms.internal.ads.tm3;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.we2;
import com.google.android.gms.internal.ads.y64;
import com.google.android.gms.internal.ads.ye2;
import com.umeng.ccg.C11902a;
import java.util.Collections;
import okhttp3.internal.http2.Http2Connection;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: yd.x */
/* JADX INFO: loaded from: classes3.dex */
public class BinderC20655x extends ck0 implements InterfaceC20637i {

    /* JADX INFO: renamed from: x */
    public static final int f101503x = Color.argb(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final Activity f101504a;

    /* JADX INFO: renamed from: b */
    public AdOverlayInfoParcel f101505b;

    /* JADX INFO: renamed from: c */
    public sv0 f101506c;

    /* JADX INFO: renamed from: d */
    public C20650s f101507d;

    /* JADX INFO: renamed from: e */
    public ViewOnClickListenerC20632f0 f101508e;

    /* JADX INFO: renamed from: g */
    public FrameLayout f101510g;

    /* JADX INFO: renamed from: h */
    public WebChromeClient.CustomViewCallback f101511h;

    /* JADX INFO: renamed from: k */
    public C20649r f101514k;

    /* JADX INFO: renamed from: p */
    public Runnable f101519p;

    /* JADX INFO: renamed from: q */
    public boolean f101520q;

    /* JADX INFO: renamed from: r */
    public boolean f101521r;

    /* JADX INFO: renamed from: v */
    public Toolbar f101525v;

    /* JADX INFO: renamed from: f */
    public boolean f101509f = false;

    /* JADX INFO: renamed from: i */
    public boolean f101512i = false;

    /* JADX INFO: renamed from: j */
    public boolean f101513j = false;

    /* JADX INFO: renamed from: l */
    public boolean f101515l = false;

    /* JADX INFO: renamed from: w */
    public int f101526w = 1;

    /* JADX INFO: renamed from: m */
    public int f101516m = 0;

    /* JADX INFO: renamed from: n */
    public final Object f101517n = new Object();

    /* JADX INFO: renamed from: o */
    public final View.OnClickListener f101518o = new ViewOnClickListenerC20644m(this);

    /* JADX INFO: renamed from: s */
    public boolean f101522s = false;

    /* JADX INFO: renamed from: t */
    public boolean f101523t = false;

    /* JADX INFO: renamed from: u */
    public boolean f101524u = true;

    public BinderC20655x(Activity activity) {
        this.f101504a = activity;
    }

    /* JADX INFO: renamed from: f6 */
    public static final void m97237f6(ye2 ye2Var, View view) {
        if (ye2Var == null || view == null) {
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44248z6)).booleanValue() && ye2Var.m58209b()) {
            return;
        }
        C19070s.m92459y().mo55639j(ye2Var.m58208a(), view);
    }

    /* JADX INFO: renamed from: A */
    public final void m97238A() {
        this.f101506c.mo54402D();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: A0 */
    public final void mo47013A0(InterfaceC19071a interfaceC19071a) {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: G0 */
    public final boolean mo47014G0() {
        this.f101526w = 1;
        if (this.f101506c == null) {
            return true;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && this.f101506c.canGoBack()) {
            this.f101506c.goBack();
            return false;
        }
        boolean zMo54427g0 = this.f101506c.mo54427g0();
        if (!zMo54427g0) {
            this.f101506c.mo54430i("onbackblocked", Collections.EMPTY_MAP);
        }
        return zMo54427g0;
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: H0 */
    public final void mo47015H0() {
        InterfaceC20626c0 interfaceC20626c0;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel == null || (interfaceC20626c0 = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        interfaceC20626c0.mo46418n1();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: I0 */
    public final void mo47016I0() {
        int i10;
        zzl zzlVar;
        InterfaceC20626c0 interfaceC20626c0;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
            interfaceC20626c0.mo46414U3();
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f101505b;
        boolean z10 = (adOverlayInfoParcel2 == null || (zzlVar = adOverlayInfoParcel2.zzo) == null || !zzlVar.zzg) ? false : true;
        Window window = this.f101504a.getWindow();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43760Y1)).booleanValue()) {
            window.getDecorView().setSystemUiVisibility(true != z10 ? 5380 : 5894);
        } else {
            window.addFlags(1024);
            window.clearFlags(2048);
            if (z10) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44239yf)).booleanValue() && (i10 = Build.VERSION.SDK_INT) <= 34 && i10 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
            C0808n1.m4223b(window, false);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44050o6)).booleanValue()) {
            return;
        }
        sv0 sv0Var = this.f101506c;
        if (sv0Var != null && !sv0Var.mo54439o0()) {
            this.f101506c.onResume();
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("The webview does not exist. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: J0 */
    public final void mo47017J0() {
        InterfaceC20626c0 interfaceC20626c0;
        m97251p();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
            interfaceC20626c0.mo46411K4();
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44050o6)).booleanValue() && this.f101506c != null && (!this.f101504a.isFinishing() || this.f101507d == null)) {
            this.f101506c.onPause();
        }
        m97252q();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: L0 */
    public final void mo47018L0() {
        InterfaceC20626c0 interfaceC20626c0;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44050o6)).booleanValue()) {
            sv0 sv0Var = this.f101506c;
            if (sv0Var == null || sv0Var.mo54439o0()) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("The webview does not exist. Ignoring action.");
            } else {
                this.f101506c.onResume();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel == null || (interfaceC20626c0 = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        interfaceC20626c0.mo46421z0();
    }

    /* JADX INFO: renamed from: O3 */
    public void mo47019O3(Bundle bundle) {
        InterfaceC20626c0 interfaceC20626c0;
        if (!this.f101521r) {
            this.f101504a.requestWindowFeature(1);
        }
        this.f101512i = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
        try {
            Activity activity = this.f101504a;
            AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
            this.f101505b = adOverlayInfoParcelZza;
            if (adOverlayInfoParcelZza == null) {
                throw new C20648q("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcelZza.zzw) {
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.setShowWhenLocked(true);
                } else {
                    activity.getWindow().addFlags(524288);
                }
            }
            if (this.f101505b.zzm.clientJarVersion > 7500000) {
                this.f101526w = 4;
            }
            if (activity.getIntent() != null) {
                this.f101524u = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
            zzl zzlVar = adOverlayInfoParcel.zzo;
            if (zzlVar != null) {
                boolean z10 = zzlVar.zza;
                this.f101513j = z10;
                this.f101516m = (int) zzlVar.zze;
                if (z10) {
                    if (adOverlayInfoParcel.zzk != 5 && zzlVar.zzf != -1) {
                        new C20652u(this, null).mo54002b();
                    }
                }
            } else if (adOverlayInfoParcel.zzk == 5) {
                this.f101513j = true;
                if (adOverlayInfoParcel.zzk != 5) {
                    new C20652u(this, null).mo54002b();
                }
            } else {
                this.f101513j = false;
            }
            if (bundle == null) {
                if (this.f101524u) {
                    ef1 ef1Var = this.f101505b.zzt;
                    if (ef1Var != null) {
                        ef1Var.m48722k();
                    }
                    InterfaceC20626c0 interfaceC20626c1 = this.f101505b.zzc;
                    if (interfaceC20626c1 != null) {
                        interfaceC20626c1.mo46410H0();
                    }
                }
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f101505b;
                if (adOverlayInfoParcel2.zzk != 1) {
                    InterfaceC19326a interfaceC19326a = adOverlayInfoParcel2.zzb;
                    if (interfaceC19326a != null) {
                        interfaceC19326a.mo45060B();
                    }
                    gn1 gn1Var = this.f101505b.zzu;
                    if (gn1Var != null) {
                        gn1Var.mo47612E();
                    }
                }
            }
            AdOverlayInfoParcel adOverlayInfoParcel3 = this.f101505b;
            if (adOverlayInfoParcel3 != null && (interfaceC20626c0 = adOverlayInfoParcel3.zzc) != null) {
                interfaceC20626c0.mo46413R1();
            }
            AdOverlayInfoParcel adOverlayInfoParcel4 = this.f101505b;
            C20649r c20649r = new C20649r(activity, adOverlayInfoParcel4.zzn, adOverlayInfoParcel4.zzm.afmaVersion, adOverlayInfoParcel4.zzs);
            this.f101514k = c20649r;
            c20649r.setId(1000);
            C19070s.m92444j().mo98896h(activity);
            AdOverlayInfoParcel adOverlayInfoParcel5 = this.f101505b;
            int i10 = adOverlayInfoParcel5.zzk;
            if (i10 == 1) {
                m97247j6(false);
                return;
            }
            if (i10 == 2) {
                this.f101507d = new C20650s(adOverlayInfoParcel5.zzd);
                m97247j6(false);
            } else if (i10 == 3) {
                m97247j6(true);
            } else {
                if (i10 != 5) {
                    throw new C20648q("Could not determine ad overlay type.");
                }
                m97247j6(false);
            }
        } catch (C20648q e10) {
            String message = e10.getMessage();
            int i11 = C21183m1.f102850b;
            C0195o.m907f(message);
            this.f101526w = 4;
            this.f101504a.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: P0 */
    public final void mo47020P0() {
        InterfaceC20626c0 interfaceC20626c0;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
            interfaceC20626c0.mo46417i4();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44050o6)).booleanValue() && this.f101506c != null && (!this.f101504a.isFinishing() || this.f101507d == null)) {
            this.f101506c.onPause();
        }
        m97252q();
    }

    /* JADX INFO: renamed from: b6 */
    public final void m97239b6() {
        sv0 sv0Var;
        InterfaceC20626c0 interfaceC20626c0;
        if (this.f101523t) {
            return;
        }
        this.f101523t = true;
        sv0 sv0Var2 = this.f101506c;
        if (sv0Var2 != null) {
            this.f101514k.removeView(sv0Var2.mo54455y());
            C20650s c20650s = this.f101507d;
            if (c20650s != null) {
                this.f101506c.mo54449t0(c20650s.f101499d);
                this.f101506c.mo54407T0(false);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43399Ce)).booleanValue() && this.f101506c.getParent() != null) {
                    ((ViewGroup) this.f101506c.getParent()).removeView(this.f101506c.mo54455y());
                }
                ViewGroup viewGroup = this.f101507d.f101498c;
                View viewMo54455y = this.f101506c.mo54455y();
                C20650s c20650s2 = this.f101507d;
                viewGroup.addView(viewMo54455y, c20650s2.f101496a, c20650s2.f101497b);
                this.f101507d = null;
            } else {
                Activity activity = this.f101504a;
                if (activity.getApplicationContext() != null) {
                    this.f101506c.mo54449t0(activity.getApplicationContext());
                }
            }
            this.f101506c = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
            interfaceC20626c0.mo46415Z4(this.f101526w);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f101505b;
        if (adOverlayInfoParcel2 == null || (sv0Var = adOverlayInfoParcel2.zzd) == null) {
            return;
        }
        m97237f6(sv0Var.mo54447s0(), this.f101505b.zzd.mo54455y());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m97240c0(int i10) {
        Activity activity = this.f101504a;
        if (activity.getApplicationInfo().targetSdkVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f43944i7)).intValue()) {
            if (activity.getApplicationInfo().targetSdkVersion <= ((Integer) C19327a0.m93451c().m58502d(b40.f43961j7)).intValue()) {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= ((Integer) C19327a0.m93451c().m58502d(b40.f43979k7)).intValue()) {
                    if (i11 <= ((Integer) C19327a0.m93451c().m58502d(b40.f43997l7)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            activity.setRequestedOrientation(i10);
        } catch (Throwable th2) {
            C19070s.m92446l().m57512m(th2, "AdOverlay.setRequestedOrientation");
        }
    }

    /* JADX INFO: renamed from: c6 */
    public final void m97241c6() {
        if (this.f101515l) {
            this.f101515l = false;
            m97238A();
        }
    }

    /* JADX INFO: renamed from: d6 */
    public final void m97242d6(ee2 ee2Var) throws C20648q, RemoteException {
        uj0 uj0Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel == null || (uj0Var = adOverlayInfoParcel.zzv) == null) {
            throw new C20648q("noioou");
        }
        uj0Var.mo47747T(BinderC19072b.m92462n1(ee2Var));
    }

    /* JADX INFO: renamed from: e6 */
    public final void m97243e6(View view) {
        ye2 ye2VarMo54447s0;
        we2 we2VarMo54420c;
        sv0 sv0Var = this.f101506c;
        if (sv0Var == null) {
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && (we2VarMo54420c = sv0Var.mo54420c()) != null) {
            we2VarMo54420c.m57373f(view);
        } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f44248z6)).booleanValue() && (ye2VarMo54447s0 = sv0Var.mo54447s0()) != null && ye2VarMo54447s0.m58209b()) {
            C19070s.m92459y().mo55638i(ye2VarMo54447s0.m58208a(), view);
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: g */
    public final void mo47021g() {
        InterfaceC20626c0 interfaceC20626c0;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
            interfaceC20626c0.mo46419v3();
        }
        sv0 sv0Var = this.f101506c;
        if (sv0Var != null) {
            try {
                this.f101514k.removeView(sv0Var.mo54455y());
            } catch (NullPointerException unused) {
            }
        }
        m97252q();
    }

    /* JADX INFO: renamed from: g6 */
    public final void m97244g6(boolean z10, boolean z11) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzl zzlVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        zzl zzlVar2;
        boolean z12 = true;
        boolean z13 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43658S1)).booleanValue() && (adOverlayInfoParcel2 = this.f101505b) != null && (zzlVar2 = adOverlayInfoParcel2.zzo) != null && zzlVar2.zzh;
        boolean z14 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43675T1)).booleanValue() && (adOverlayInfoParcel = this.f101505b) != null && (zzlVar = adOverlayInfoParcel.zzo) != null && zzlVar.zzi;
        if (z10 && z11 && z13 && !z14) {
            new mj0(this.f101506c, "useCustomClose").m52843b("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        ViewOnClickListenerC20632f0 viewOnClickListenerC20632f0 = this.f101508e;
        if (viewOnClickListenerC20632f0 != null) {
            if (!z14 && (!z11 || z13)) {
                z12 = false;
            }
            viewOnClickListenerC20632f0.m97219a(z12);
        }
    }

    /* JADX INFO: renamed from: h6 */
    public final void m97245h6(boolean z10, int i10) {
        C20649r c20649r = this.f101514k;
        if (!z10) {
            c20649r.setBackgroundColor(-16777216);
            return;
        }
        c20649r.setBackgroundColor(0);
        this.f101516m = i10;
        Window window = this.f101504a.getWindow();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43386C1)).booleanValue() || Build.VERSION.SDK_INT < 31 || window == null) {
            return;
        }
        window.setBackgroundBlurRadius(i10);
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i */
    public final void mo47022i() {
        InterfaceC20626c0 interfaceC20626c0;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel == null || (interfaceC20626c0 = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        interfaceC20626c0.mo46420v4();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i0 */
    public final void mo47023i0(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f101512i);
    }

    /* JADX INFO: renamed from: i6 */
    public final void m97246i6(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity = this.f101504a;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f101510g = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.f101510g.addView(view, -1, -1);
        activity.setContentView(this.f101510g);
        this.f101521r = true;
        this.f101511h = customViewCallback;
        this.f101509f = true;
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: j */
    public final void mo47024j() {
        this.f101526w = 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX INFO: renamed from: j6 */
    public final void m97247j6(boolean z10) throws C20648q {
        boolean z11;
        ?? r10;
        if (!this.f101521r) {
            this.f101504a.requestWindowFeature(1);
        }
        Activity activity = this.f101504a;
        Window window = activity.getWindow();
        if (window == null) {
            throw new C20648q("Invalid activity, no window available.");
        }
        sv0 sv0Var = this.f101505b.zzd;
        tx0 tx0VarMo54418b0 = sv0Var != null ? sv0Var.mo54418b0() : null;
        boolean z12 = tx0VarMo54418b0 != null && tx0VarMo54418b0.mo48895J0();
        this.f101515l = false;
        if (z12) {
            int i10 = this.f101505b.zzj;
            if (i10 == 6) {
                z11 = activity.getResources().getConfiguration().orientation == 1;
                this.f101515l = z11;
            } else if (i10 == 7) {
                z11 = activity.getResources().getConfiguration().orientation == 2;
                this.f101515l = z11;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(z11).length() + 41);
        sb2.append("Delay onShow to next orientation change: ");
        sb2.append(z11);
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m902a(string);
        m97240c0(this.f101505b.zzj);
        window.setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        C0195o.m902a("Hardware acceleration on the AdActivity window enabled.");
        activity.setContentView(this.f101514k);
        this.f101521r = true;
        boolean z13 = this.f101513j;
        C20649r c20649r = this.f101514k;
        if (z13) {
            c20649r.setBackgroundColor(f101503x);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43386C1)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                window.setBackgroundBlurRadius(this.f101516m);
            }
        } else {
            c20649r.setBackgroundColor(-16777216);
        }
        if (z10) {
            try {
                C19070s.m92442h();
                sv0 sv0Var2 = this.f101505b.zzd;
                gy0 gy0VarMo53638b = sv0Var2 != null ? sv0Var2.mo53638b() : null;
                sv0 sv0Var3 = this.f101505b.zzd;
                String strMo54450u0 = sv0Var3 != null ? sv0Var3.mo54450u0() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
                VersionInfoParcel versionInfoParcel = adOverlayInfoParcel.zzm;
                sv0 sv0Var4 = adOverlayInfoParcel.zzd;
                boolean z14 = false;
                sv0 sv0VarM51503a = jw0.m51503a(activity, gy0VarMo53638b, strMo54450u0, true, z12, null, null, versionInfoParcel, null, null, sv0Var4 != null ? sv0Var4.mo50850J0() : null, C9396qz.m54890a(), null, null, null, null, null);
                this.f101506c = sv0VarM51503a;
                tx0 tx0VarMo54418b1 = sv0VarM51503a.mo54418b0();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f101505b;
                t90 t90Var = adOverlayInfoParcel2.zzp;
                v90 v90Var = adOverlayInfoParcel2.zze;
                InterfaceC20629e interfaceC20629e = adOverlayInfoParcel2.zzi;
                sv0 sv0Var5 = adOverlayInfoParcel2.zzd;
                tx0VarMo54418b1.mo48893I(null, t90Var, null, v90Var, interfaceC20629e, true, null, sv0Var5 != null ? sv0Var5.mo54418b0().mo48892H0() : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                this.f101506c.mo54418b0().mo48907R(new rx0() { // from class: yd.p
                    @Override // com.google.android.gms.internal.ads.rx0
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46580a(boolean z15, int i12, String str, String str2) {
                        sv0 sv0Var6 = this.f101493a.f101506c;
                        if (sv0Var6 != null) {
                            sv0Var6.mo54402D();
                        }
                    }
                });
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f101505b;
                String str = adOverlayInfoParcel3.zzl;
                if (str != null) {
                    this.f101506c.loadUrl(str);
                } else {
                    String str2 = adOverlayInfoParcel3.zzh;
                    if (str2 == null) {
                        throw new C20648q("No URL or HTML to display in ad overlay.");
                    }
                    this.f101506c.loadDataWithBaseURL(adOverlayInfoParcel3.zzf, str2, "text/html", "UTF-8", null);
                }
                sv0 sv0Var6 = this.f101505b.zzd;
                r10 = z14;
                if (sv0Var6 != null) {
                    sv0Var6.mo54426f1(this);
                    r10 = z14;
                }
            } catch (Exception e10) {
                C0195o.m905d("Error obtaining webview.", e10);
                throw new C20648q("Could not obtain webview for the overlay.", e10);
            }
        } else {
            r10 = 0;
            sv0 sv0Var7 = this.f101505b.zzd;
            this.f101506c = sv0Var7;
            sv0Var7.mo54449t0(this.f101504a);
        }
        if (this.f101505b.zzw) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.f101506c.mo54453x(), r10);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43505J1)).booleanValue() && Build.VERSION.SDK_INT >= 27) {
                this.f101506c.mo54453x().setTextClassifier(TextClassifier.NO_OP);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43522K1)).booleanValue()) {
                this.f101506c.mo54453x().setDownloadListener(new DownloadListener() { // from class: yd.n
                    @Override // android.webkit.DownloadListener
                    public final /* synthetic */ void onDownloadStart(String str3, String str4, String str5, String str6, long j10) {
                        int i12 = BinderC20655x.f101503x;
                    }
                });
            }
        }
        this.f101506c.mo54454x0(this);
        sv0 sv0Var8 = this.f101505b.zzd;
        if (sv0Var8 != null) {
            m97237f6(sv0Var8.mo54447s0(), this.f101514k);
        }
        if (this.f101505b.zzk != 5) {
            ViewParent parent = this.f101506c.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f101506c.mo54455y());
            }
            if (this.f101513j) {
                this.f101506c.mo54434j1();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43386C1)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                    window.setBackgroundBlurRadius(this.f101516m);
                }
            }
            if (this.f101505b.zzw) {
                Toolbar toolbar = new Toolbar(this.f101504a);
                this.f101525v = toolbar;
                toolbar.setId(View.generateViewId());
                this.f101506c.mo54455y().setId(View.generateViewId());
                this.f101525v.setBackgroundColor(-12303292);
                this.f101525v.setVisibility(r10);
                try {
                    this.f101525v.setNavigationIcon(C19070s.m92446l().m57510k().getDrawable(R$drawable.admob_close_button_white_cross, null));
                } catch (Resources.NotFoundException | NullPointerException e11) {
                    C21183m1.m98903l("Error obtaining close icon.", e11);
                }
                this.f101525v.setNavigationOnClickListener(this.f101518o);
                this.f101525v.setTitleMarginStart(r10);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(10);
                this.f101514k.addView(this.f101525v, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(3, this.f101525v.getId());
                layoutParams2.addRule(12);
                this.f101514k.addView(this.f101506c.mo54455y(), layoutParams2);
                m97243e6(this.f101525v);
            } else {
                this.f101514k.addView(this.f101506c.mo54455y(), -1, -1);
            }
        }
        if (!z10 && !this.f101515l) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43365Ag)).booleanValue()) {
                m97238A();
            }
        }
        if (this.f101505b.zzk != 5) {
            m97255y0(z12);
            if (this.f101506c.mo54433j0()) {
                m97244g6(z12, true);
                return;
            }
            return;
        }
        Activity activity2 = this.f101504a;
        de2 de2VarM48696e = ee2.m48696e();
        de2VarM48696e.mo48191a(activity2);
        de2VarM48696e.mo48192b(this);
        de2VarM48696e.mo48193c(this.f101505b.zzq);
        de2VarM48696e.mo48194d(this.f101505b.zzr);
        try {
            m97242d6(de2VarM48696e.mo48195e());
        } catch (RemoteException | C20648q e12) {
            throw new C20648q(e12.getMessage(), e12);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m97248k() {
        this.f101526w = 3;
        Activity activity = this.f101504a;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.zzk != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        sv0 sv0Var = this.f101506c;
        if (sv0Var != null) {
            sv0Var.mo54454x0(null);
        }
    }

    /* JADX INFO: renamed from: k6 */
    public final void m97249k6(String str) {
        Toolbar toolbar = this.f101525v;
        if (toolbar != null) {
            toolbar.setSubtitle(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: l */
    public final void mo47025l() {
        this.f101521r = true;
    }

    /* JADX INFO: renamed from: m */
    public final void m97250m() {
        this.f101514k.removeView(this.f101508e);
        m97255y0(true);
    }

    /* JADX INFO: renamed from: p */
    public final void m97251p() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101505b;
        if (adOverlayInfoParcel != null && this.f101509f) {
            m97240c0(adOverlayInfoParcel.zzj);
        }
        if (this.f101510g != null) {
            this.f101504a.setContentView(this.f101514k);
            this.f101521r = true;
            this.f101510g.removeAllViews();
            this.f101510g = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f101511h;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f101511h = null;
        }
        this.f101509f = false;
    }

    /* JADX INFO: renamed from: q */
    public final void m97252q() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        InterfaceC20626c0 interfaceC20626c0;
        if (!this.f101504a.isFinishing() || this.f101522s) {
            return;
        }
        this.f101522s = true;
        sv0 sv0Var = this.f101506c;
        if (sv0Var != null) {
            sv0Var.mo54400B0(this.f101526w - 1);
            synchronized (this.f101517n) {
                try {
                    if (!this.f101520q && this.f101506c.mo54440o1()) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44032n6)).booleanValue() && !this.f101523t && (adOverlayInfoParcel = this.f101505b) != null && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
                            interfaceC20626c0.mo46412Q3();
                        }
                        Runnable runnable = new Runnable() { // from class: yd.o
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f101492a.m97239b6();
                            }
                        };
                        this.f101519p = runnable;
                        C21148d2.f102776l.postDelayed(runnable, ((Long) C19327a0.m93451c().m58502d(b40.f43641R1)).longValue());
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        m97239b6();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: q3 */
    public final void mo47026q3(int i10, int i11, Intent intent) {
        j22 j22VarMo48885D;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i10 == 236) {
            s30 s30Var = b40.f43987kf;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 66);
                sb2.append("Callback from intent launch with requestCode: 236 and resultCode: ");
                sb2.append(i11);
                C21183m1.m98902k(sb2.toString());
                sv0 sv0Var = this.f101506c;
                if (sv0Var == null || sv0Var.mo54418b0() == null || (j22VarMo48885D = sv0Var.mo54418b0().mo48885D()) == null || (adOverlayInfoParcel = this.f101505b) == null || !((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                    return;
                }
                i22 i22VarM51083a = j22VarMo48885D.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "hilca");
                i22VarM51083a.m50570c("gqi", y64.m58145a(adOverlayInfoParcel.zzq));
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length());
                sb3.append(i11);
                i22VarM51083a.m50570c("hilr", sb3.toString());
                if (i11 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        i22VarM51083a.m50570c("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        i22VarM51083a.m50570c("hills", stringExtra2);
                    }
                }
                i22VarM51083a.m50573f();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: u4 */
    public final void mo47027u4(int i10, String[] strArr, int[] iArr) {
        if (i10 == 12345) {
            Activity activity = this.f101504a;
            de2 de2VarM48696e = ee2.m48696e();
            de2VarM48696e.mo48191a(activity);
            de2VarM48696e.mo48192b(this.f101505b.zzk == 5 ? this : null);
            try {
                this.f101505b.zzv.mo47748T2(strArr, iArr, BinderC19072b.m92462n1(de2VarM48696e.mo48195e()));
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m97253x() {
        this.f101514k.f101495b = true;
    }

    /* JADX INFO: renamed from: y */
    public final void m97254y() {
        synchronized (this.f101517n) {
            try {
                this.f101520q = true;
                Runnable runnable = this.f101519p;
                if (runnable != null) {
                    tm3 tm3Var = C21148d2.f102776l;
                    tm3Var.removeCallbacks(runnable);
                    tm3Var.post(this.f101519p);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m97255y0(boolean z10) {
        if (this.f101505b.zzw) {
            return;
        }
        int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f44086q6)).intValue();
        boolean z11 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43692U1)).booleanValue() || z10;
        C20630e0 c20630e0 = new C20630e0();
        c20630e0.f101477d = 50;
        c20630e0.f101474a = true != z11 ? 0 : iIntValue;
        c20630e0.f101475b = true != z11 ? iIntValue : 0;
        c20630e0.f101476c = iIntValue;
        this.f101508e = new ViewOnClickListenerC20632f0(this.f101504a, c20630e0, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z11 ? 9 : 11);
        m97244g6(z10, this.f101505b.zzg);
        this.f101514k.addView(this.f101508e, layoutParams);
        m97243e6(this.f101508e);
    }

    @Override // p756yd.InterfaceC20637i
    public final void zzc() {
        this.f101526w = 2;
        this.f101504a.finish();
    }
}
