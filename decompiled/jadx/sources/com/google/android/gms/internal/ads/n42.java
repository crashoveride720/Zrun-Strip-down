package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11869f;
import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class n42 extends zc0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f53108a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f53109b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f53110c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ xa3 f53111d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ qq0 f53112e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ x42 f53113f;

    public n42(x42 x42Var, Object obj, String str, long j10, xa3 xa3Var, qq0 qq0Var) {
        this.f53108a = obj;
        this.f53109b = str;
        this.f53110c = j10;
        this.f53111d = xa3Var;
        this.f53112e = qq0Var;
        Objects.requireNonNull(x42Var);
        this.f53113f = x42Var;
    }

    @Override // com.google.android.gms.internal.ads.ad0
    /* JADX INFO: renamed from: i */
    public final void mo46196i() {
        synchronized (this.f53108a) {
            x42 x42Var = this.f53113f;
            String str = this.f53109b;
            x42Var.m57711m(str, true, "", (int) (C19070s.m92449o().mo89627a() - this.f53110c));
            x42Var.m57716r().m56824b(str);
            x42Var.m57717s().mo48773o(str);
            kb3 kb3VarM57718t = x42Var.m57718t();
            xa3 xa3Var = this.f53111d;
            xa3Var.mo48168a(true);
            kb3VarM57718t.m51761b(xa3Var.mo48167M0());
            this.f53112e.m54791c(Boolean.TRUE);
        }
    }

    @Override // com.google.android.gms.internal.ads.ad0
    /* JADX INFO: renamed from: n */
    public final void mo46197n(String str) {
        synchronized (this.f53108a) {
            x42 x42Var = this.f53113f;
            String str2 = this.f53109b;
            x42Var.m57711m(str2, false, str, (int) (C19070s.m92449o().mo89627a() - this.f53110c));
            x42Var.m57716r().m56825c(str2, C11869f.f67394U);
            x42Var.m57717s().mo48770a(str2, C11869f.f67394U);
            kb3 kb3VarM57718t = x42Var.m57718t();
            xa3 xa3Var = this.f53111d;
            xa3Var.mo48166L(str);
            xa3Var.mo48168a(false);
            kb3VarM57718t.m51761b(xa3Var.mo48167M0());
            this.f53112e.m54791c(Boolean.FALSE);
        }
    }
}
