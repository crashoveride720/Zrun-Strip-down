package p756yd;

import ae.C0195o;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.internal.ads.InterfaceC9169kx;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ck0;
import com.google.android.gms.internal.ads.gn1;
import p657ud.C19070s;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: yd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC20627d extends ck0 implements InterfaceC9169kx {

    /* JADX INFO: renamed from: a */
    public final AdOverlayInfoParcel f101465a;

    /* JADX INFO: renamed from: b */
    public final Activity f101466b;

    /* JADX INFO: renamed from: f */
    public final boolean f101470f;

    /* JADX INFO: renamed from: c */
    public boolean f101467c = false;

    /* JADX INFO: renamed from: d */
    public boolean f101468d = false;

    /* JADX INFO: renamed from: e */
    public boolean f101469e = false;

    /* JADX INFO: renamed from: g */
    public boolean f101471g = false;

    /* JADX INFO: renamed from: h */
    public boolean f101472h = false;

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:8:0x0048  */
    public BinderC20627d(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        zzc zzcVar;
        boolean z10 = false;
        this.f101465a = adOverlayInfoParcel;
        this.f101466b = activity;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43747X5)).booleanValue()) {
            zzcVar = adOverlayInfoParcel.zza;
            if (zzcVar != null) {
                if (Build.MANUFACTURER.matches((String) C19327a0.m93451c().m58502d(b40.f43799a6))) {
                    if (Build.MODEL.matches((String) C19327a0.m93451c().m58502d(b40.f43817b6))) {
                        z10 = true;
                    }
                }
            }
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43764Y5)).booleanValue()) {
                zzcVar = adOverlayInfoParcel.zza;
                if (zzcVar != null) {
                    if (Build.MANUFACTURER.matches((String) C19327a0.m93451c().m58502d(b40.f43799a6))) {
                        if (Build.MODEL.matches((String) C19327a0.m93451c().m58502d(b40.f43817b6))) {
                            z10 = true;
                        }
                    }
                }
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43835c6)).booleanValue()) {
                    zzcVar = adOverlayInfoParcel.zza;
                    if (zzcVar != null && zzcVar.zzj) {
                        if (Build.MANUFACTURER.matches((String) C19327a0.m93451c().m58502d(b40.f43799a6))) {
                            if (Build.MODEL.matches((String) C19327a0.m93451c().m58502d(b40.f43817b6))) {
                                z10 = true;
                            }
                        }
                    }
                }
            }
        }
        this.f101470f = z10;
    }

    private final synchronized void zzc() {
        try {
            if (!this.f101468d) {
                InterfaceC20626c0 interfaceC20626c0 = this.f101465a.zzc;
                if (interfaceC20626c0 != null) {
                    interfaceC20626c0.mo46415Z4(4);
                }
                this.f101468d = true;
                if (this.f101470f) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43835c6)).booleanValue()) {
                        C19070s.m92445k().m52518c(this);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: A0 */
    public final void mo47013A0(InterfaceC19071a interfaceC19071a) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: G0 */
    public final boolean mo47014G0() throws RemoteException {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43764Y5)).booleanValue() && this.f101470f && this.f101471g;
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: H0 */
    public final void mo47015H0() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: I0 */
    public final void mo47016I0() throws RemoteException {
        if (this.f101467c) {
            C21183m1.m98902k("LauncherOverlay finishing activity");
            this.f101466b.finish();
            return;
        }
        this.f101467c = true;
        this.f101471g = true;
        InterfaceC20626c0 interfaceC20626c0 = this.f101465a.zzc;
        if (interfaceC20626c0 != null) {
            interfaceC20626c0.mo46414U3();
        }
        if (this.f101470f) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43747X5)).booleanValue()) {
                C21148d2.f102776l.postDelayed(new Runnable() { // from class: yd.c
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f101464a.m97217p();
                    }
                }, ((Integer) C19327a0.m93451c().m58502d(b40.f43781Z5)).intValue());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: J0 */
    public final void mo47017J0() throws RemoteException {
        this.f101471g = false;
        InterfaceC20626c0 interfaceC20626c0 = this.f101465a.zzc;
        if (interfaceC20626c0 != null) {
            interfaceC20626c0.mo46411K4();
        }
        if (this.f101466b.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: L0 */
    public final void mo47018L0() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: O3 */
    public final void mo47019O3(Bundle bundle) {
        InterfaceC20626c0 interfaceC20626c0;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43377Ba)).booleanValue() && !this.f101469e) {
            this.f101466b.requestWindowFeature(1);
        }
        boolean z10 = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z10 = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f101465a;
        if (adOverlayInfoParcel == null) {
            this.f101466b.finish();
            return;
        }
        if (z10) {
            this.f101466b.finish();
            return;
        }
        if (bundle == null) {
            InterfaceC19326a interfaceC19326a = adOverlayInfoParcel.zzb;
            if (interfaceC19326a != null) {
                interfaceC19326a.mo45060B();
            }
            gn1 gn1Var = adOverlayInfoParcel.zzu;
            if (gn1Var != null) {
                gn1Var.mo47612E();
            }
            Activity activity = this.f101466b;
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (interfaceC20626c0 = adOverlayInfoParcel.zzc) != null) {
                interfaceC20626c0.mo46410H0();
            }
        }
        if (this.f101470f) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43835c6)).booleanValue()) {
                C19070s.m92445k().m52517b(this);
            }
        }
        Activity activity2 = this.f101466b;
        zzc zzcVar = adOverlayInfoParcel.zza;
        InterfaceC20629e interfaceC20629e = adOverlayInfoParcel.zzi;
        C19070s.m92439e();
        if (C20621a.m97205b(activity2, zzcVar, interfaceC20629e, zzcVar.zzi, null, "")) {
            return;
        }
        activity2.finish();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: P0 */
    public final void mo47020P0() throws RemoteException {
        if (this.f101466b.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9169kx
    /* JADX INFO: renamed from: X */
    public final void mo46843X(boolean z10) {
        if (!z10) {
            this.f101472h = true;
        } else if (this.f101472h) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Foregrounded: finishing activity from LauncherOverlay");
            this.f101466b.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: g */
    public final void mo47021g() throws RemoteException {
        if (this.f101466b.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i */
    public final void mo47022i() throws RemoteException {
        InterfaceC20626c0 interfaceC20626c0 = this.f101465a.zzc;
        if (interfaceC20626c0 != null) {
            interfaceC20626c0.mo46420v4();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i0 */
    public final void mo47023i0(Bundle bundle) throws RemoteException {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f101467c);
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: j */
    public final void mo47024j() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: l */
    public final void mo47025l() throws RemoteException {
        this.f101469e = true;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m97217p() {
        if (this.f101471g) {
            this.f101466b.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: q3 */
    public final void mo47026q3(int i10, int i11, Intent intent) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: u4 */
    public final void mo47027u4(int i10, String[] strArr, int[] iArr) {
    }
}
