package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.UUID;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class uf0 implements gf0 {

    /* JADX INFO: renamed from: a */
    public final if0 f57924a;

    /* JADX INFO: renamed from: b */
    public final jf0 f57925b;

    /* JADX INFO: renamed from: c */
    public final bf0 f57926c;

    /* JADX INFO: renamed from: d */
    public final String f57927d;

    public uf0(bf0 bf0Var, String str, jf0 jf0Var, if0 if0Var) {
        this.f57926c = bf0Var;
        this.f57927d = str;
        this.f57925b = jf0Var;
        this.f57924a = if0Var;
    }

    @Override // com.google.android.gms.internal.ads.pe4
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46697a(Object obj) throws Exception {
        return mo49707b(obj);
    }

    @Override // com.google.android.gms.internal.ads.gf0
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo49707b(Object obj) {
        qq0 qq0Var = new qq0();
        ve0 ve0VarM46941b = this.f57926c.m46941b(null);
        C21183m1.m98902k("callJs > getEngine: Promise created");
        ve0VarM46941b.m57934a(new rf0(this, ve0VarM46941b, obj, qq0Var), new sf0(this, qq0Var, ve0VarM46941b));
        return qq0Var;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m56578c(ve0 ve0Var, cf0 cf0Var, Object obj, qq0 qq0Var) {
        try {
            C19070s.m92441g();
            String string = UUID.randomUUID().toString();
            db0.f45818o.m58181b(string, new tf0(this, ve0Var, qq0Var));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", this.f57925b.mo51304b(obj));
            cf0Var.mo49204e(this.f57927d, jSONObject);
        } catch (Exception e10) {
            try {
                qq0Var.m54792d(e10);
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unable to invokeJavascript", e10);
            } finally {
                ve0Var.m56951g();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ if0 m56579d() {
        return this.f57924a;
    }
}
