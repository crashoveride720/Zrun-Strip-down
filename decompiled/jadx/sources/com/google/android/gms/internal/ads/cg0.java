package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class cg0 implements pe4 {

    /* JADX INFO: renamed from: a */
    public final String f45302a = "google.afma.activeView.handleUpdate";

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n f45303b;

    public cg0(InterfaceFutureC16850n interfaceFutureC16850n, String str, jf0 jf0Var, if0 if0Var) {
        this.f45303b = interfaceFutureC16850n;
    }

    @Override // com.google.android.gms.internal.ads.pe4
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46697a(Object obj) throws Exception {
        return m47775b(obj);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m47775b(final Object obj) {
        return jf4.m51327j(this.f45303b, new pe4() { // from class: com.google.android.gms.internal.ads.bg0
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj2) {
                return this.f44444a.m47776c(obj, (cf0) obj2);
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m47776c(Object obj, cf0 cf0Var) throws JSONException {
        qq0 qq0Var = new qq0();
        C19070s.m92441g();
        String string = UUID.randomUUID().toString();
        db0.f45818o.m58181b(string, new ag0(this, qq0Var));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        cf0Var.mo49204e(this.f45302a, jSONObject);
        return qq0Var;
    }
}
