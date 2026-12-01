package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfw;
import com.umeng.ccg.C11902a;
import java.util.HashMap;
import java.util.Map;
import p680vd.AbstractBinderC19469x2;
import p680vd.C19327a0;
import p680vd.InterfaceC19337b3;
import se.C18467f;

/* JADX INFO: loaded from: classes4.dex */
public final class bx0 extends AbstractBinderC19469x2 {

    /* JADX INFO: renamed from: a */
    public final is0 f44765a;

    /* JADX INFO: renamed from: c */
    public final boolean f44767c;

    /* JADX INFO: renamed from: d */
    public final boolean f44768d;

    /* JADX INFO: renamed from: e */
    public int f44769e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19337b3 f44770f;

    /* JADX INFO: renamed from: g */
    public boolean f44771g;

    /* JADX INFO: renamed from: i */
    public float f44773i;

    /* JADX INFO: renamed from: j */
    public float f44774j;

    /* JADX INFO: renamed from: k */
    public float f44775k;

    /* JADX INFO: renamed from: l */
    public boolean f44776l;

    /* JADX INFO: renamed from: m */
    public boolean f44777m;

    /* JADX INFO: renamed from: n */
    public y80 f44778n;

    /* JADX INFO: renamed from: b */
    public final Object f44766b = new Object();

    /* JADX INFO: renamed from: h */
    public boolean f44772h = true;

    public bx0(is0 is0Var, float f10, boolean z10, boolean z11) {
        this.f44765a = is0Var;
        this.f44773i = f10;
        this.f44767c = z10;
        this.f44768d = z11;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: G0 */
    public final void mo46973G0() {
        m47383h6("pause", null);
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: H0 */
    public final boolean mo46974H0() {
        boolean z10;
        synchronized (this.f44766b) {
            z10 = this.f44772h;
        }
        return z10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: I0 */
    public final float mo46975I0() {
        float f10;
        synchronized (this.f44766b) {
            f10 = this.f44773i;
        }
        return f10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: J0 */
    public final float mo46976J0() {
        float f10;
        synchronized (this.f44766b) {
            f10 = this.f44774j;
        }
        return f10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: L0 */
    public final int mo46977L0() {
        int i10;
        synchronized (this.f44766b) {
            i10 = this.f44769e;
        }
        return i10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: M0 */
    public final float mo46978M0() {
        float f10;
        synchronized (this.f44766b) {
            f10 = this.f44775k;
        }
        return f10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: N0 */
    public final void mo46979N0() {
        m47383h6("stop", null);
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: O0 */
    public final boolean mo46980O0() {
        boolean z10;
        synchronized (this.f44766b) {
            try {
                z10 = false;
                if (this.f44767c && this.f44776l) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: P0 */
    public final InterfaceC19337b3 mo46981P0() throws RemoteException {
        InterfaceC19337b3 interfaceC19337b3;
        synchronized (this.f44766b) {
            interfaceC19337b3 = this.f44770f;
        }
        return interfaceC19337b3;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: U0 */
    public final void mo46982U0(boolean z10) {
        m47383h6(true != z10 ? "unmute" : "mute", null);
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: W2 */
    public final void mo46983W2(InterfaceC19337b3 interfaceC19337b3) {
        synchronized (this.f44766b) {
            this.f44770f = interfaceC19337b3;
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final void m47377b6(zzfw zzfwVar) {
        Object obj = this.f44766b;
        boolean z10 = zzfwVar.zzb;
        boolean z11 = zzfwVar.zzc;
        synchronized (obj) {
            this.f44776l = z10;
            this.f44777m = z11;
        }
        boolean z12 = zzfwVar.zza;
        m47383h6("initialState", C18467f.m89629a("muteStart", true != z12 ? "0" : "1", "customControlsRequested", true != z10 ? "0" : "1", "clickToExpandRequested", true != z11 ? "0" : "1"));
    }

    /* JADX INFO: renamed from: c6 */
    public final void m47378c6(float f10) {
        synchronized (this.f44766b) {
            this.f44774j = f10;
        }
    }

    /* JADX INFO: renamed from: d6 */
    public final void m47379d6(float f10, float f11, int i10, boolean z10, float f12) {
        boolean z11;
        boolean z12;
        int i11;
        synchronized (this.f44766b) {
            try {
                z11 = true;
                if (f11 == this.f44773i && f12 == this.f44775k) {
                    z11 = false;
                }
                this.f44773i = f11;
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43501Ie)).booleanValue()) {
                    this.f44774j = f10;
                }
                z12 = this.f44772h;
                this.f44772h = z10;
                i11 = this.f44769e;
                this.f44769e = i10;
                float f13 = this.f44775k;
                this.f44775k = f12;
                if (Math.abs(f12 - f13) > 1.0E-4f) {
                    this.f44765a.mo54455y().invalidate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            try {
                y80 y80Var = this.f44778n;
                if (y80Var != null) {
                    y80Var.m58156i();
                }
            } catch (RemoteException e10) {
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
        m47384i6(i11, i10, z12, z10);
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ void m47380e6(Map map) {
        this.f44765a.mo54430i("pubVideoCmd", map);
    }

    /* JADX INFO: renamed from: f6 */
    public final /* synthetic */ void m47381f6(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        boolean z12;
        boolean z13;
        InterfaceC19337b3 interfaceC19337b3;
        InterfaceC19337b3 interfaceC19337b4;
        InterfaceC19337b3 interfaceC19337b5;
        synchronized (this.f44766b) {
            try {
                boolean z14 = this.f44771g;
                if (z14 || i11 != 1) {
                    i12 = i11;
                    z12 = false;
                } else {
                    i11 = 1;
                    i12 = 1;
                    z12 = true;
                }
                boolean z15 = i10 != i11;
                if (z15 && i12 == 1) {
                    z13 = true;
                    i12 = 1;
                } else {
                    z13 = false;
                }
                boolean z16 = z15 && i12 == 2;
                boolean z17 = z15 && i12 == 3;
                this.f44771g = z14 || z12;
                if (z12) {
                    try {
                        InterfaceC19337b3 interfaceC19337b6 = this.f44770f;
                        if (interfaceC19337b6 != null) {
                            interfaceC19337b6.mo93471i();
                        }
                    } catch (RemoteException e10) {
                        C0195o.m910i("#007 Could not call remote method.", e10);
                    }
                }
                if (z13 && (interfaceC19337b5 = this.f44770f) != null) {
                    interfaceC19337b5.mo93467G0();
                }
                if (z16 && (interfaceC19337b4 = this.f44770f) != null) {
                    interfaceC19337b4.mo93470e();
                }
                if (z17) {
                    InterfaceC19337b3 interfaceC19337b7 = this.f44770f;
                    if (interfaceC19337b7 != null) {
                        interfaceC19337b7.mo93469H0();
                    }
                    this.f44765a.mo50864q();
                }
                if (z10 != z11 && (interfaceC19337b3 = this.f44770f) != null) {
                    interfaceC19337b3.mo93468G2(z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: g */
    public final boolean mo46984g() {
        boolean z10;
        Object obj = this.f44766b;
        boolean zMo46980O0 = mo46980O0();
        synchronized (obj) {
            z10 = false;
            if (!zMo46980O0) {
                try {
                    if (this.f44777m && this.f44768d) {
                        z10 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: g6 */
    public final void m47382g6(y80 y80Var) {
        synchronized (this.f44766b) {
            this.f44778n = y80Var;
        }
    }

    /* JADX INFO: renamed from: h6 */
    public final void m47383h6(String str, Map map) {
        final HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put(C11902a.f67838w, str);
        kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ax0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43085a.m47380e6(map2);
            }
        });
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: i */
    public final void mo46985i() {
        m47383h6("play", null);
    }

    /* JADX INFO: renamed from: i6 */
    public final void m47384i6(final int i10, final int i11, final boolean z10, final boolean z11) {
        kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zw0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f61326a.m47381f6(i10, i11, z10, z11);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m47385j() {
        boolean z10;
        int i10;
        synchronized (this.f44766b) {
            z10 = this.f44772h;
            i10 = this.f44769e;
            this.f44769e = 3;
        }
        m47384i6(i10, 3, z10, z10);
    }
}
