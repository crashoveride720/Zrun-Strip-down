package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.content.Context;
import com.google.android.gms.common.api.InterfaceC8630h;
import java.lang.ref.WeakReference;
import java.util.Map;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public abstract class xt0 implements InterfaceC8630h {

    /* JADX INFO: renamed from: a */
    public final Context f59879a;

    /* JADX INFO: renamed from: b */
    public final String f59880b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f59881c;

    public xt0(is0 is0Var) {
        Context context = is0Var.getContext();
        this.f59879a = context;
        this.f59880b = C19070s.m92441g().m98852P(context, is0Var.mo50860f().afmaVersion);
        this.f59881c = new WeakReference(is0Var);
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo46577d(String str);

    /* JADX INFO: renamed from: e */
    public boolean mo50036e(String str, String[] strArr) {
        return mo46577d(str);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo50037f(String str, String[] strArr, ot0 ot0Var) {
        return mo46577d(str);
    }

    /* JADX INFO: renamed from: g */
    public void mo50038g(int i10) {
    }

    /* JADX INFO: renamed from: i */
    public void mo50039i(int i10) {
    }

    /* JADX INFO: renamed from: j */
    public void mo50040j(int i10) {
    }

    /* JADX INFO: renamed from: k */
    public void mo50041k(int i10) {
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo46578l();

    /* JADX INFO: renamed from: n */
    public final void m57967n(String str, String str2, long j10, long j11, boolean z10, long j12, long j13, long j14, int i10, int i11) {
        C0186f.f763b.post(new rt0(this, str, str2, j10, j11, j12, j13, j14, z10, i10, i11));
    }

    /* JADX INFO: renamed from: q */
    public final void m57968q(String str, String str2, int i10, int i11, long j10, long j11, boolean z10, int i12, int i13) {
        C0186f.f763b.post(new tt0(this, str, str2, i10, i11, j10, j11, z10, i12, i13));
    }

    /* JADX INFO: renamed from: r */
    public final void m57969r(String str, String str2, int i10) {
        C0186f.f763b.post(new ut0(this, str, str2, i10));
    }

    @Override // com.google.android.gms.common.api.InterfaceC8630h
    public void release() {
    }

    /* JADX INFO: renamed from: s */
    public final void m57970s(String str, String str2, long j10) {
        C0186f.f763b.post(new vt0(this, str, str2, j10));
    }

    /* JADX INFO: renamed from: t */
    public final void m57971t(String str, String str2, String str3, String str4) {
        C0186f.f763b.post(new wt0(this, str, str2, str3, str4));
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m57972u(String str, Map map) {
        is0 is0Var = (is0) this.f59881c.get();
        if (is0Var != null) {
            is0Var.mo54430i("onPrecacheEvent", map);
        }
    }
}
