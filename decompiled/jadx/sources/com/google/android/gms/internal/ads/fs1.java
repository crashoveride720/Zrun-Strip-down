package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.zijun.voicelib.llm.LlmConfig;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19337b3;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class fs1 extends AbstractBinderC19469x2 {

    /* JADX INFO: renamed from: a */
    public final Object f47725a = new Object();

    /* JADX INFO: renamed from: b */
    public final InterfaceC19475y2 f47726b;

    /* JADX INFO: renamed from: c */
    public final ah0 f47727c;

    public fs1(InterfaceC19475y2 interfaceC19475y2, ah0 ah0Var) {
        this.f47726b = interfaceC19475y2;
        this.f47727c = ah0Var;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: G0 */
    public final void mo46973G0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: H0 */
    public final boolean mo46974H0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: I0 */
    public final float mo46975I0() throws RemoteException {
        ah0 ah0Var = this.f47727c;
        return ah0Var != null ? ah0Var.mo46261u() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: J0 */
    public final float mo46976J0() throws RemoteException {
        ah0 ah0Var = this.f47727c;
        return ah0Var != null ? ah0Var.mo46244I() : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: L0 */
    public final int mo46977L0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: M0 */
    public final float mo46978M0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: N0 */
    public final void mo46979N0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: O0 */
    public final boolean mo46980O0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: P0 */
    public final InterfaceC19337b3 mo46981P0() throws RemoteException {
        synchronized (this.f47725a) {
            try {
                InterfaceC19475y2 interfaceC19475y2 = this.f47726b;
                if (interfaceC19475y2 == null) {
                    return null;
                }
                return interfaceC19475y2.mo46981P0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: U0 */
    public final void mo46982U0(boolean z10) throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: W2 */
    public final void mo46983W2(InterfaceC19337b3 interfaceC19337b3) throws RemoteException {
        synchronized (this.f47725a) {
            try {
                InterfaceC19475y2 interfaceC19475y2 = this.f47726b;
                if (interfaceC19475y2 != null) {
                    interfaceC19475y2.mo46983W2(interfaceC19337b3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: g */
    public final boolean mo46984g() throws RemoteException {
        throw new RemoteException();
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: i */
    public final void mo46985i() throws RemoteException {
        throw new RemoteException();
    }
}
