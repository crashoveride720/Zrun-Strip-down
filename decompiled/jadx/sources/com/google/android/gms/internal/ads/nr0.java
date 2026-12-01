package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class nr0 extends TextureView implements ls0 {

    /* JADX INFO: renamed from: a */
    public final cs0 f53471a;

    /* JADX INFO: renamed from: b */
    public final ms0 f53472b;

    public nr0(Context context) {
        super(context);
        this.f53471a = new cs0();
        this.f53472b = new ms0(context, this);
    }

    /* JADX INFO: renamed from: A */
    public void mo47279A(int i10) {
    }

    /* JADX INFO: renamed from: B */
    public void mo47280B(int i10) {
    }

    /* JADX INFO: renamed from: N0 */
    public abstract void mo47293N0();

    /* JADX INFO: renamed from: d */
    public void mo47311d(int i10) {
    }

    /* JADX INFO: renamed from: e */
    public void mo47312e(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public void mo47313f(int i10) {
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo47314g();

    /* JADX INFO: renamed from: h */
    public abstract void mo47315h(mr0 mr0Var);

    /* JADX INFO: renamed from: i */
    public abstract void mo47316i(String str);

    /* JADX INFO: renamed from: j */
    public abstract void mo47317j();

    /* JADX INFO: renamed from: k */
    public abstract void mo47318k();

    /* JADX INFO: renamed from: l */
    public abstract void mo47319l();

    /* JADX INFO: renamed from: m */
    public abstract int mo47320m();

    /* JADX INFO: renamed from: n */
    public abstract int mo47321n();

    /* JADX INFO: renamed from: o */
    public abstract void mo47322o(int i10);

    /* JADX INFO: renamed from: p */
    public abstract void mo47323p(float f10, float f11);

    /* JADX INFO: renamed from: q */
    public abstract int mo47324q();

    /* JADX INFO: renamed from: r */
    public abstract int mo47325r();

    /* JADX INFO: renamed from: s */
    public abstract long mo47326s();

    /* JADX INFO: renamed from: t */
    public abstract long mo47327t();

    /* JADX INFO: renamed from: u */
    public abstract long mo47328u();

    /* JADX INFO: renamed from: v */
    public abstract int mo47329v();

    /* JADX INFO: renamed from: w */
    public Integer mo47330w() {
        return null;
    }

    /* JADX INFO: renamed from: z */
    public void mo47333z(String str, String[] strArr, Integer num) {
        mo47316i(str);
    }
}
