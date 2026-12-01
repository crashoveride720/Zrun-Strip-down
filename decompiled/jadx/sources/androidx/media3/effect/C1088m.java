package androidx.media3.effect;

import android.content.Context;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p718x2.C19868j1;
import p718x2.C19933z2;

/* JADX INFO: renamed from: androidx.media3.effect.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1088m extends C19868j1 {

    /* JADX INFO: renamed from: i */
    public final C19933z2[] f4996i;

    /* JADX INFO: renamed from: j */
    public int f4997j;

    public C1088m(Context context, boolean z10) throws C17581q0 {
        super(context, 2, z10);
        this.f4996i = new C19933z2[2];
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    public void flush() {
        this.f4997j = 0;
        super.flush();
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: g */
    public void mo5578g() {
        for (int i10 = 0; i10 < this.f4997j; i10++) {
            super.mo5579h(this.f4996i[i10].f98832a);
        }
        this.f4997j = 0;
        super.mo5578g();
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: h */
    public void mo5579h(C17586t c17586t) {
    }

    @Override // androidx.media3.effect.AbstractC1076a, androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: j */
    public void mo5581j(InterfaceC17584s interfaceC17584s, C17586t c17586t, long j10) {
        C18598a.m90018g(this.f4997j < 2);
        super.mo5581j(interfaceC17584s, c17586t, j10);
        C19933z2[] c19933z2Arr = this.f4996i;
        int i10 = this.f4997j;
        this.f4997j = i10 + 1;
        c19933z2Arr[i10] = new C19933z2((C17586t) C18598a.m90016e(this.f4824a.m94554j()), j10);
    }

    /* JADX INFO: renamed from: p */
    public long m5740p() {
        if (m5741q()) {
            return -9223372036854775807L;
        }
        return this.f4996i[0].f98833b;
    }

    /* JADX INFO: renamed from: q */
    public boolean m5741q() {
        return this.f4997j == 0;
    }

    /* JADX INFO: renamed from: r */
    public void m5742r(long j10) {
        int i10 = this.f4997j;
        if (i10 >= 2) {
            C19933z2[] c19933z2Arr = this.f4996i;
            C19933z2 c19933z2 = c19933z2Arr[1];
            if (j10 < c19933z2.f98833b) {
                return;
            }
            C19933z2 c19933z3 = c19933z2Arr[0];
            c19933z2Arr[0] = c19933z2;
            this.f4997j = i10 - 1;
            super.mo5579h(c19933z3.f98832a);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m5743s() {
        if (m5741q()) {
            return;
        }
        C19933z2 c19933z2 = this.f4996i[0];
        m5584m().mo5607d(c19933z2.f98832a, c19933z2.f98833b);
        if (this.f4997j > 1) {
            C19933z2 c19933z3 = this.f4996i[1];
            m5584m().mo5607d(c19933z3.f98832a, c19933z3.f98833b);
        }
    }
}
