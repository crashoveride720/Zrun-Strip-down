package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class uv0 {

    /* JADX INFO: renamed from: a */
    public long f58124a;

    /* JADX INFO: renamed from: b */
    public AbstractC9653xv f58125b;

    /* JADX INFO: renamed from: c */
    public Object f58126c;

    public /* synthetic */ uv0(vw0 vw0Var, byte[] bArr) {
        this.f58124a = vw0Var.f58788a;
        this.f58125b = vw0Var.f58789b;
        this.f58126c = vw0Var.f58790c;
    }

    /* JADX INFO: renamed from: a */
    public final uv0 m56723a(long j10) {
        this.f58124a = j10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final uv0 m56724b(AbstractC9653xv abstractC9653xv) {
        this.f58125b = abstractC9653xv;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final uv0 m56725c(Object obj) {
        this.f58126c = obj;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final vw0 m56726d() {
        Object obj;
        if (!this.f58125b.m57992g() && (obj = this.f58126c) != null) {
            g64.m49630a(this.f58125b.mo47405e(obj) != -1);
        }
        return new vw0(this, null);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m56727e() {
        return this.f58124a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC9653xv m56728f() {
        return this.f58125b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object m56729g() {
        return this.f58126c;
    }

    public uv0() {
        this.f58124a = 0L;
        this.f58125b = AbstractC9653xv.f59903a;
        this.f58126c = null;
    }
}
