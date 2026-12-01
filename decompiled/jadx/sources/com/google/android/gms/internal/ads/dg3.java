package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class dg3 extends zf3 {

    /* JADX INFO: renamed from: a */
    public final bg3 f45939a;

    /* JADX INFO: renamed from: c */
    public kj3 f45941c;

    /* JADX INFO: renamed from: d */
    public fi3 f45942d;

    /* JADX INFO: renamed from: g */
    public final String f45945g;

    /* JADX INFO: renamed from: b */
    public final ph3 f45940b = new ph3();

    /* JADX INFO: renamed from: e */
    public boolean f45943e = false;

    /* JADX INFO: renamed from: f */
    public boolean f45944f = false;

    /* JADX INFO: renamed from: h */
    public final gg3 f45946h = new gg3();

    public dg3(ag3 ag3Var, bg3 bg3Var, String str) {
        this.f45939a = bg3Var;
        this.f45945g = str;
        m48212k(null);
        if (bg3Var.m46969i() == cg3.HTML || bg3Var.m46969i() == cg3.JAVASCRIPT) {
            this.f45942d = new gi3(str, bg3Var.m46966f());
        } else {
            this.f45942d = new ki3(str, bg3Var.m46965e(), null);
        }
        this.f45942d.mo49269a();
        lh3.m52285a().m52286b(this);
        this.f45942d.m49278j(ag3Var);
    }

    @Override // com.google.android.gms.internal.ads.zf3
    /* JADX INFO: renamed from: a */
    public final void mo48203a() {
        if (this.f45943e || this.f45942d == null) {
            return;
        }
        this.f45943e = true;
        lh3.m52285a().m52287c(this);
        this.f45942d.m49283o(th3.m56143b().m56148g());
        this.f45942d.m49282n(jh3.m51359b().m51361c());
        fi3 fi3Var = this.f45942d;
        List<ug3> listM56969d = vg3.m56966a(qh3.m54701a().m54702b()).m56969d();
        try {
            JSONArray jSONArray = new JSONArray();
            for (ug3 ug3Var : listM56969d) {
                for (String str : ug3Var.mo46991j()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mechanism", ug3Var.mo46992k());
                    jSONObject.put("executionEnvironment", ug3Var.mo46993p().toString());
                    jSONObject.put("version", str);
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            oi3.m53893c(jSONObject2, "supportedAttestationMechanisms", jSONArray);
            sh3.m55669a().m55679j(fi3Var.m49272d(), jSONObject2);
        } catch (JSONException e10) {
            pi3.m54286a("Error creating JSON object publishSupportedAttestationMechanisms", e10);
        }
        this.f45942d.mo49279k(this, this.f45939a);
    }

    @Override // com.google.android.gms.internal.ads.zf3
    /* JADX INFO: renamed from: b */
    public final void mo48204b(View view) {
        if (this.f45944f || m48210i() == view) {
            return;
        }
        this.f45946h.m49712a(view);
        m48212k(view);
        this.f45942d.m49284p();
        Collection<dg3> collectionM52289e = lh3.m52285a().m52289e();
        if (collectionM52289e == null || collectionM52289e.isEmpty()) {
            return;
        }
        for (dg3 dg3Var : collectionM52289e) {
            if (dg3Var != this && dg3Var.m48210i() == view) {
                dg3Var.f45941c.clear();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zf3
    /* JADX INFO: renamed from: c */
    public final void mo48205c() {
        if (this.f45944f) {
            return;
        }
        this.f45946h.m49713b();
        this.f45941c.clear();
        if (!this.f45944f) {
            this.f45940b.m54269c();
        }
        this.f45944f = true;
        this.f45942d.m49281m();
        lh3.m52285a().m52288d(this);
        this.f45942d.mo49270b();
        this.f45942d = null;
    }

    @Override // com.google.android.gms.internal.ads.zf3
    /* JADX INFO: renamed from: d */
    public final void mo48206d(View view, jg3 jg3Var, String str) {
        if (this.f45944f) {
            return;
        }
        this.f45940b.m54268b(view, jg3Var, "Ad overlay");
    }

    /* JADX INFO: renamed from: f */
    public final List m48207f() {
        return this.f45940b.m54267a();
    }

    /* JADX INFO: renamed from: g */
    public final fi3 m48208g() {
        return this.f45942d;
    }

    /* JADX INFO: renamed from: h */
    public final String m48209h() {
        return this.f45945g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final View m48210i() {
        return (View) this.f45941c.get();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m48211j() {
        return this.f45943e && !this.f45944f;
    }

    /* JADX INFO: renamed from: k */
    public final void m48212k(View view) {
        this.f45941c = new kj3(view);
    }
}
