package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Objects;
import ke.AbstractC15331b;
import ke.C15330a;
import org.json.JSONException;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class f50 extends AbstractC15331b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f47349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h50 f47350b;

    public f50(h50 h50Var, String str) {
        this.f47349a = str;
        Objects.requireNonNull(h50Var);
        this.f47350b = h50Var;
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: a */
    public final void mo49056a(String str) {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
        try {
            h50 h50Var = this.f47350b;
            h50Var.m50175i().m83301g(h50Var.m50171e(this.f47349a, str).toString(), null);
        } catch (JSONException e10) {
            C0195o.m905d("Error creating PACT Error Response JSON: ", e10);
        }
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: b */
    public final void mo49057b(C15330a c15330a) {
        String strM79279b = c15330a.m79279b();
        try {
            h50 h50Var = this.f47350b;
            h50Var.m50175i().m83301g(h50Var.m50172f(this.f47349a, strM79279b).toString(), null);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error creating PACT Signal Response JSON: ", e10);
        }
    }
}
