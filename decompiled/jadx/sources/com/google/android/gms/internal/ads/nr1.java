package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.zijun.voicelib.llm.LlmConfig;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class nr1 extends p70 {

    /* JADX INFO: renamed from: a */
    public final gs1 f53473a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19071a f53474b;

    public nr1(gs1 gs1Var) {
        this.f53473a = gs1Var;
    }

    /* JADX INFO: renamed from: a6 */
    public static float m53604a6(InterfaceC19071a interfaceC19071a) {
        Drawable drawable;
        return (interfaceC19071a == null || (drawable = (Drawable) BinderC19072b.m92463z0(interfaceC19071a)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) ? LlmConfig.TEMPERATURE_MIN : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: H0 */
    public final float mo53605H0() throws RemoteException {
        gs1 gs1Var = this.f53473a;
        return gs1Var.m49917l0() != null ? gs1Var.m49917l0().mo46975I0() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: I0 */
    public final InterfaceC19475y2 mo53606I0() throws RemoteException {
        return this.f53473a.m49917l0();
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: J0 */
    public final boolean mo53607J0() throws RemoteException {
        return this.f53473a.m49917l0() != null;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: K0 */
    public final boolean mo53608K0() throws RemoteException {
        return this.f53473a.m49928v();
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: L0 */
    public final float mo53609L0() throws RemoteException {
        gs1 gs1Var = this.f53473a;
        return gs1Var.m49917l0() != null ? gs1Var.m49917l0().mo46976J0() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: e */
    public final InterfaceC19071a mo53610e() throws RemoteException {
        InterfaceC19071a interfaceC19071a = this.f53474b;
        if (interfaceC19071a != null) {
            return interfaceC19071a;
        }
        t70 t70VarM49900d = this.f53473a.m49900d();
        if (t70VarM49900d == null) {
            return null;
        }
        return t70VarM49900d.mo48579k();
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: i */
    public final float mo53611i() throws RemoteException {
        gy0 gy0VarMo53638b;
        int i10;
        int i11;
        gs1 gs1Var = this.f53473a;
        if (gs1Var.m49878C() != LlmConfig.TEMPERATURE_MIN) {
            return gs1Var.m49878C();
        }
        if (gs1Var.m49917l0() != null) {
            try {
                return gs1Var.m49917l0().mo46978M0();
            } catch (RemoteException e10) {
                int i12 = C21183m1.f102850b;
                C0195o.m905d("Remote exception getting video controller aspect ratio.", e10);
                return LlmConfig.TEMPERATURE_MIN;
            }
        }
        InterfaceC19071a interfaceC19071a = this.f53474b;
        if (interfaceC19071a != null) {
            return m53604a6(interfaceC19071a);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44004le)).booleanValue() && gs1Var.m49927u() != null && (gy0VarMo53638b = gs1Var.m49927u().mo53638b()) != null && (i10 = gy0VarMo53638b.f48885c) >= 0 && (i11 = gy0VarMo53638b.f48884b) > 0) {
            return i10 / i11;
        }
        t70 t70VarM49900d = gs1Var.m49900d();
        if (t70VarM49900d == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float fMo48578j = (t70VarM49900d.mo48578j() == -1 || t70VarM49900d.mo48577i() == -1) ? 0.0f : t70VarM49900d.mo48578j() / t70VarM49900d.mo48577i();
        return fMo48578j == LlmConfig.TEMPERATURE_MIN ? m53604a6(t70VarM49900d.mo48579k()) : fMo48578j;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: k4 */
    public final void mo53612k4(y80 y80Var) {
        gs1 gs1Var = this.f53473a;
        if (gs1Var.m49917l0() instanceof bx0) {
            ((bx0) gs1Var.m49917l0()).m47382g6(y80Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.q70
    public final void zzf(InterfaceC19071a interfaceC19071a) {
        this.f53474b = interfaceC19071a;
    }
}
