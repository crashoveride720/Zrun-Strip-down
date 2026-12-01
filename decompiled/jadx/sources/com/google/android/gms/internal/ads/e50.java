package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14272g1;
import p501o.C16617b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class e50 extends C16617b {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f46733a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final List f46734b = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f43481Hb)).split(SystemInfoUtil.COMMA));

    /* JADX INFO: renamed from: c */
    public final h50 f46735c;

    /* JADX INFO: renamed from: d */
    public final C16617b f46736d;

    /* JADX INFO: renamed from: e */
    public final p22 f46737e;

    public e50(h50 h50Var, C16617b c16617b, p22 p22Var) {
        this.f46736d = c16617b;
        this.f46735c = h50Var;
        this.f46737e = p22Var;
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: a */
    public final void mo48526a(String str, Bundle bundle) {
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48526a(str, bundle);
        }
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: b */
    public final Bundle mo48527b(String str, Bundle bundle) {
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            return c16617b.mo48527b(str, bundle);
        }
        return null;
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: d */
    public final void mo48528d(int i10, int i11, Bundle bundle) {
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48528d(i10, i11, bundle);
        }
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: e */
    public final void mo48529e(Bundle bundle) {
        this.f46733a.set(false);
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48529e(bundle);
        }
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: g */
    public final void mo48530g(int i10, Bundle bundle) {
        this.f46733a.set(false);
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48530g(i10, bundle);
        }
        h50 h50Var = this.f46735c;
        h50Var.m50173g(C19070s.m92449o().mo89628b());
        List list = this.f46734b;
        if (list == null || !list.contains(String.valueOf(i10))) {
            return;
        }
        h50Var.m50169c();
        m48534m("pact_reqpmc");
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: h */
    public final void mo48531h(String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.f46733a.set(true);
                m48534m("pact_con");
                this.f46735c.m50170d(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e10) {
            C21183m1.m98903l("Message is not in JSON format: ", e10);
        }
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48531h(str, bundle);
        }
    }

    @Override // p501o.C16617b
    /* JADX INFO: renamed from: i */
    public final void mo48532i(int i10, Uri uri, boolean z10, Bundle bundle) {
        C16617b c16617b = this.f46736d;
        if (c16617b != null) {
            c16617b.mo48532i(i10, uri, z10, bundle);
        }
    }

    /* JADX INFO: renamed from: l */
    public final Boolean m48533l() {
        return Boolean.valueOf(this.f46733a.get());
    }

    /* JADX INFO: renamed from: m */
    public final void m48534m(String str) {
        C14272g1.m75000e(this.f46737e, null, "pact_action", new Pair("pe", str));
    }
}
