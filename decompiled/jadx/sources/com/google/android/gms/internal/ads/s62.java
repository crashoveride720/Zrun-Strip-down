package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import p332fe.C13666c;
import p515od.C16754g;
import p515od.C16756i;
import p515od.C16769v;

/* JADX INFO: loaded from: classes4.dex */
public final class s62 {

    /* JADX INFO: renamed from: a */
    public C16754g f56257a;

    /* JADX INFO: renamed from: b */
    public C13666c f56258b;

    /* JADX INFO: renamed from: c */
    public C16769v f56259c;

    /* JADX INFO: renamed from: d */
    public C16756i f56260d = C16756i.f87008j;

    /* JADX INFO: renamed from: e */
    public String f56261e = "";

    /* JADX INFO: renamed from: f */
    public String f56262f = "";

    /* JADX INFO: renamed from: g */
    public boolean f56263g = false;

    public s62() {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        this.f56257a = new C16754g.a().m83858c(AdMobAdapter.class, bundle).m83885k();
    }

    /* JADX INFO: renamed from: a */
    public final String m55507a() {
        return this.f56261e;
    }

    /* JADX INFO: renamed from: b */
    public final String m55508b() {
        return this.f56262f;
    }

    /* JADX INFO: renamed from: c */
    public final C16754g m55509c() {
        return this.f56257a;
    }

    /* JADX INFO: renamed from: d */
    public final C16756i m55510d() {
        return this.f56260d;
    }

    /* JADX INFO: renamed from: e */
    public final C13666c m55511e() {
        return this.f56258b;
    }

    /* JADX INFO: renamed from: f */
    public final C16769v m55512f() {
        return this.f56259c;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m55513g() {
        return this.f56263g;
    }

    /* JADX INFO: renamed from: h */
    public final void m55514h(String str) {
        this.f56261e = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m55515i(String str) {
        this.f56262f = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m55516j(C16754g c16754g) {
        this.f56257a = c16754g;
    }

    /* JADX INFO: renamed from: k */
    public final void m55517k(C16756i c16756i) {
        this.f56260d = c16756i;
    }

    /* JADX INFO: renamed from: l */
    public final void m55518l(C13666c c13666c) {
        this.f56258b = c13666c;
    }

    /* JADX INFO: renamed from: m */
    public final void m55519m(C16769v c16769v) {
        this.f56259c = c16769v;
    }

    /* JADX INFO: renamed from: n */
    public final void m55520n(boolean z10) {
        this.f56263g = z10;
    }
}
