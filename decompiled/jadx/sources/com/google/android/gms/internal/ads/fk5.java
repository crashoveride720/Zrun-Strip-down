package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fk5 implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, InterfaceC9402r4, js5, InterfaceC8838c, hx5, di0, vt2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ml5 f47642a;

    public /* synthetic */ fk5(ml5 ml5Var, byte[] bArr) {
        Objects.requireNonNull(ml5Var);
        this.f47642a = ml5Var;
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: A0 */
    public final void mo49335A0(Exception exc) {
        this.f47642a.m52878L().mo46453a(exc);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: B0 */
    public final void mo49336B0(Exception exc) {
        this.f47642a.m52878L().mo46457c(exc);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: C */
    public final void mo49337C(final boolean z10) {
        ml5 ml5Var = this.f47642a;
        if (ml5Var.m52892S() == z10) {
            return;
        }
        ml5Var.m52893T(z10);
        s72 s72VarM52876K = ml5Var.m52876K();
        s72VarM52876K.m55558e(23, new n22() { // from class: com.google.android.gms.internal.ads.ak5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((InterfaceC9161kp) obj).mo46428C(z10);
            }
        });
        s72VarM52876K.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: C0 */
    public final void mo49338C0(ms5 ms5Var) {
        this.f47642a.m52878L().mo46471j(ms5Var);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: D0 */
    public final void mo49339D0(cj5 cj5Var) {
        this.f47642a.m52878L().mo46459d(cj5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: H */
    public final void mo49340H(String str) {
        this.f47642a.m52878L().mo46486v(str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: I */
    public final void mo49341I(aj5 aj5Var) {
        this.f47642a.m52888Q().m58718a(aj5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: J */
    public final void mo49342J(Exception exc) {
        this.f47642a.m52878L().mo46477m(exc);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: K */
    public final void mo49343K(Object obj, long j10) {
        ml5 ml5Var = this.f47642a;
        ml5Var.m52878L().mo46473k(obj, j10);
        if (ml5Var.m52890R() == obj) {
            s72 s72VarM52876K = ml5Var.m52876K();
            s72VarM52876K.m55558e(26, new n22() { // from class: com.google.android.gms.internal.ads.ek5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj2) {
                }
            });
            s72VarM52876K.m55559f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: L */
    public final void mo49344L(cj5 cj5Var) {
        this.f47642a.m52878L().mo46479o(cj5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: M */
    public final void mo49345M(cj5 cj5Var) {
        this.f47642a.m52878L().mo46489y(cj5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: N */
    public final void mo49346N(int i10, long j10) {
        this.f47642a.m52878L().mo46455b(i10, j10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: O */
    public final void mo49347O(lv5 lv5Var, dj5 dj5Var) {
        this.f47642a.m52878L().mo46480p(lv5Var, dj5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: P */
    public final void mo49348P(long j10, int i10) {
        this.f47642a.m52878L().mo46478n(j10, i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: Q */
    public final void mo49349Q(String str, long j10, long j11) {
        this.f47642a.m52878L().mo46451Y(str, j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9402r4
    /* JADX INFO: renamed from: R */
    public final void mo49350R(final df0 df0Var) {
        n22 n22Var = new n22() { // from class: com.google.android.gms.internal.ads.dk5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((InterfaceC9161kp) obj).mo46430E(df0Var);
            }
        };
        s72 s72VarM52876K = this.f47642a.m52876K();
        s72VarM52876K.m55558e(25, n22Var);
        s72VarM52876K.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: X0 */
    public final void mo49351X0(long j10) {
        this.f47642a.m52878L().mo46482r(j10);
    }

    @Override // com.google.android.gms.internal.ads.vt2
    /* JADX INFO: renamed from: a */
    public final void mo49352a(f13 f13Var) {
        this.f47642a.m52931y(lj5.m52323c(f13Var, 1003));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        ml5 ml5Var = this.f47642a;
        ml5Var.m52870G(surfaceTexture);
        ml5Var.m52873I(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ml5 ml5Var = this.f47642a;
        ml5Var.m52871H(null);
        ml5Var.m52873I(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f47642a.m52873I(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: s0 */
    public final void mo49353s0(String str) {
        this.f47642a.m52878L().mo46454a0(str);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f47642a.m52873I(i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f47642a.m52873I(0, 0);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: t0 */
    public final void mo49354t0(String str, long j10, long j11) {
        this.f47642a.m52878L().mo46481q(str, j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: u0 */
    public final void mo49355u0(aj5 aj5Var) {
        this.f47642a.m52886P().m58718a(aj5Var);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: v0 */
    public final void mo49356v0(lv5 lv5Var, dj5 dj5Var) {
        this.f47642a.m52878L().mo46447U(lv5Var, dj5Var);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: w0 */
    public final void mo49357w0(ms5 ms5Var) {
        this.f47642a.m52878L().mo46475l(ms5Var);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: x0 */
    public final void mo49358x0(cj5 cj5Var) {
        this.f47642a.m52878L().mo46446T(cj5Var);
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: y0 */
    public final void mo49359y0(final int i10) {
        this.f47642a.m52884O().m57911b(new x54() { // from class: com.google.android.gms.internal.ads.bk5
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return Integer.valueOf(i10);
            }
        }, new x54() { // from class: com.google.android.gms.internal.ads.ck5
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return Integer.valueOf(i10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.js5
    /* JADX INFO: renamed from: z0 */
    public final void mo49360z0(int i10, long j10, long j11) {
        this.f47642a.m52878L().mo46449W(i10, j10, j11);
    }
}
