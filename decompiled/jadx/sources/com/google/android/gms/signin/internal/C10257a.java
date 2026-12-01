package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.C8617b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8628f;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.google.android.gms.common.internal.AbstractC8675e;
import com.google.android.gms.common.internal.C8672d;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.zat;
import p284df.InterfaceC13076f;

/* JADX INFO: renamed from: com.google.android.gms.signin.internal.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10257a extends AbstractC8675e<C10262f> implements InterfaceC13076f {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f62207M = 0;

    /* JADX INFO: renamed from: I */
    public final boolean f62208I;

    /* JADX INFO: renamed from: J */
    public final C8672d f62209J;

    /* JADX INFO: renamed from: K */
    public final Bundle f62210K;

    /* JADX INFO: renamed from: L */
    public final Integer f62211L;

    public C10257a(Context context, Looper looper, boolean z10, C8672d c8672d, Bundle bundle, AbstractC8628f.a aVar, AbstractC8628f.b bVar) {
        super(context, looper, 44, c8672d, aVar, bVar);
        this.f62208I = true;
        this.f62209J = c8672d;
        this.f62210K = bundle;
        this.f62211L = c8672d.m45756g();
    }

    /* JADX INFO: renamed from: g0 */
    public static Bundle m59504g0(C8672d c8672d) {
        c8672d.m45755f();
        Integer numM45756g = c8672d.m45756g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c8672d.m45750a());
        if (numM45756g != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numM45756g.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c, com.google.android.gms.common.api.C8623a.f
    /* JADX INFO: renamed from: d */
    public final boolean mo45609d() {
        return this.f62208I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p284df.InterfaceC13076f
    /* JADX INFO: renamed from: h */
    public final void mo59505h(InterfaceC10261e interfaceC10261e) {
        C8690k.m45798j(interfaceC10261e, "Expecting a valid ISignInCallbacks");
        try {
            Account accountM45751b = this.f62209J.m45751b();
            ((C10262f) m45742y()).m59508n1(new zai(1, new zat(accountM45751b, ((Integer) C8690k.m45797i(this.f62211L)).intValue(), "<<default account>>".equals(accountM45751b.name) ? C8617b.m45585a(m45737t()).m45587b() : null)), interfaceC10261e);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                interfaceC10261e.mo59507r1(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: i */
    public final int mo45726i() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C10262f ? (C10262f) iInterfaceQueryLocalInterface : new C10262f(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: v */
    public final Bundle mo45739v() {
        if (!m45737t().getPackageName().equals(this.f62209J.m45753d())) {
            this.f62210K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f62209J.m45753d());
        }
        return this.f62210K;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p284df.InterfaceC13076f
    public final void zab() {
        m45719b(new AbstractC8669c.d(this));
    }
}
