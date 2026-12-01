package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yz0 implements xy0 {

    /* JADX INFO: renamed from: b */
    public tu0 f60611b;

    /* JADX INFO: renamed from: c */
    public tu0 f60612c;

    /* JADX INFO: renamed from: d */
    public tu0 f60613d;

    /* JADX INFO: renamed from: e */
    public tu0 f60614e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f60615f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f60616g;

    /* JADX INFO: renamed from: h */
    public boolean f60617h;

    public yz0() {
        ByteBuffer byteBuffer = xy0.f59964a;
        this.f60615f = byteBuffer;
        this.f60616g = byteBuffer;
        tu0 tu0Var = tu0.f57386e;
        this.f60613d = tu0Var;
        this.f60614e = tu0Var;
        this.f60611b = tu0Var;
        this.f60612c = tu0Var;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: G0 */
    public ByteBuffer mo48069G0() {
        ByteBuffer byteBuffer = this.f60616g;
        this.f60616g = xy0.f59964a;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    @Deprecated
    /* JADX INFO: renamed from: H0 */
    public final void mo58018H0() {
        vw0 vw0Var = vw0.f58787d;
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: I0 */
    public final void mo48070I0() {
        ByteBuffer byteBuffer = xy0.f59964a;
        this.f60616g = byteBuffer;
        this.f60617h = false;
        this.f60615f = byteBuffer;
        tu0 tu0Var = tu0.f57386e;
        this.f60613d = tu0Var;
        this.f60614e = tu0Var;
        this.f60611b = tu0Var;
        this.f60612c = tu0Var;
        mo55854l();
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: c */
    public final void mo48073c(vw0 vw0Var) {
        this.f60616g = xy0.f59964a;
        this.f60617h = false;
        this.f60611b = this.f60613d;
        this.f60612c = this.f60614e;
        mo55853k(vw0Var);
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: d */
    public final tu0 mo48074d(tu0 tu0Var) throws wx0 {
        this.f60613d = tu0Var;
        this.f60614e = mo48562h(tu0Var);
        return zzc() ? this.f60614e : tu0.f57386e;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: e */
    public boolean mo48075e() {
        return this.f60617h && this.f60616g == xy0.f59964a;
    }

    /* JADX INFO: renamed from: f */
    public final ByteBuffer m58441f(int i10) {
        if (this.f60615f.capacity() < i10) {
            this.f60615f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f60615f.clear();
        }
        ByteBuffer byteBuffer = this.f60615f;
        this.f60616g = byteBuffer;
        return byteBuffer;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m58442g() {
        return this.f60616g.hasRemaining();
    }

    /* JADX INFO: renamed from: h */
    public abstract tu0 mo48562h(tu0 tu0Var) throws wx0;

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: i */
    public final void mo48079i() {
        this.f60617h = true;
        mo55852j();
    }

    /* JADX INFO: renamed from: j */
    public void mo55852j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo55853k(vw0 vw0Var) {
    }

    /* JADX INFO: renamed from: l */
    public void mo55854l() {
    }

    @Override // com.google.android.gms.internal.ads.xy0
    public boolean zzc() {
        return this.f60614e != tu0.f57386e;
    }
}
