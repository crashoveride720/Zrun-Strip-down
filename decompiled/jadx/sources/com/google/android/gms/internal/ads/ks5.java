package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ks5 {

    /* JADX INFO: renamed from: a */
    public final lv5 f51597a;

    /* JADX INFO: renamed from: b */
    public bd4 f51598b = null;

    /* JADX INFO: renamed from: c */
    public AbstractC9653xv f51599c = AbstractC9653xv.f59903a;

    /* JADX INFO: renamed from: d */
    public iy5 f51600d = null;

    public ks5(lv5 lv5Var) {
        this.f51597a = lv5Var;
    }

    /* JADX INFO: renamed from: a */
    public final ks5 m51941a(bd4 bd4Var) {
        this.f51598b = bd4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final ks5 m51942b(AbstractC9653xv abstractC9653xv) {
        this.f51599c = abstractC9653xv;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final ks5 m51943c(iy5 iy5Var) {
        this.f51600d = iy5Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final ls5 m51944d() {
        iy5 iy5Var;
        if (!this.f51599c.m57992g() && (iy5Var = this.f51600d) != null) {
            g64.m49630a(this.f51599c.mo47405e(iy5Var.f50140a) != -1);
        }
        return new ls5(this, null);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ lv5 m51945e() {
        return this.f51597a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ bd4 m51946f() {
        return this.f51598b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC9653xv m51947g() {
        return this.f51599c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ iy5 m51948h() {
        return this.f51600d;
    }
}
