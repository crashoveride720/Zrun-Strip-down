package com.google.android.gms.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.dk0;
import p658ue.BinderC19072b;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes3.dex */
public final class AdActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public dk0 f42157a;

    /* JADX INFO: renamed from: a */
    public final void m45541a() {
        dk0 dk0Var = this.f42157a;
        if (dk0Var != null) {
            try {
                dk0Var.mo47025l();
            } catch (RemoteException e10) {
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47026q3(i10, i11, intent);
            }
        } catch (Exception e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null && !dk0Var.mo47014G0()) {
                return;
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        super.onBackPressed();
        try {
            dk0 dk0Var2 = this.f42157a;
            if (dk0Var2 != null) {
                dk0Var2.mo47024j();
            }
        } catch (RemoteException e11) {
            C0195o.m910i("#007 Could not call remote method.", e11);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47013A0(BinderC19072b.m92462n1(configuration));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0195o.m902a("AdActivity onCreate");
        dk0 dk0VarM93602g = C19466x.m93623b().m93602g(this);
        this.f42157a = dk0VarM93602g;
        if (dk0VarM93602g == null) {
            C0195o.m910i("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            dk0VarM93602g.mo47019O3(bundle);
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0195o.m902a("AdActivity onDestroy");
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47021g();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        C0195o.m902a("AdActivity onPause");
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47017J0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47027u4(i10, strArr, iArr);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        C0195o.m902a("AdActivity onRestart");
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47015H0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        C0195o.m902a("AdActivity onResume");
        super.onResume();
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47016I0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47023i0(bundle);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        C0195o.m902a("AdActivity onStart");
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47018L0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        C0195o.m902a("AdActivity onStop");
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47020P0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            dk0 dk0Var = this.f42157a;
            if (dk0Var != null) {
                dk0Var.mo47022i();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i10) {
        super.setContentView(i10);
        m45541a();
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        m45541a();
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        m45541a();
    }
}
