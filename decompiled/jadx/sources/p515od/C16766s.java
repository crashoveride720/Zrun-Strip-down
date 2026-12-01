package p515od;

import ae.C0195o;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.b40;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19457v2;

/* JADX INFO: renamed from: od.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C16766s {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19457v2 f87054a;

    /* JADX INFO: renamed from: b */
    public final List f87055b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public C16757j f87056c;

    public C16766s(InterfaceC19457v2 interfaceC19457v2) {
        this.f87054a = interfaceC19457v2;
        if (interfaceC19457v2 != null) {
            try {
                List listMo51280e = interfaceC19457v2.mo51280e();
                if (listMo51280e != null) {
                    Iterator it = listMo51280e.iterator();
                    while (it.hasNext()) {
                        C16757j c16757jM83903e = C16757j.m83903e((zzv) it.next());
                        if (c16757jM83903e != null) {
                            this.f87055b.add(c16757jM83903e);
                        }
                    }
                }
            } catch (RemoteException e10) {
                C0195o.m905d("Could not forward getAdapterResponseInfo to ResponseInfo.", e10);
            }
        }
        InterfaceC19457v2 interfaceC19457v3 = this.f87054a;
        if (interfaceC19457v3 == null) {
            return;
        }
        try {
            zzv zzvVarMo51274H0 = interfaceC19457v3.mo51274H0();
            if (zzvVarMo51274H0 != null) {
                this.f87056c = C16757j.m83903e(zzvVarMo51274H0);
            }
        } catch (RemoteException e11) {
            C0195o.m905d("Could not forward getLoadedAdapterResponse to ResponseInfo.", e11);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C16766s m83928e(InterfaceC19457v2 interfaceC19457v2) {
        if (interfaceC19457v2 != null) {
            return new C16766s(interfaceC19457v2);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C16766s m83929f(InterfaceC19457v2 interfaceC19457v2) {
        return new C16766s(interfaceC19457v2);
    }

    /* JADX INFO: renamed from: a */
    public String m83930a() {
        try {
            InterfaceC19457v2 interfaceC19457v2 = this.f87054a;
            if (interfaceC19457v2 != null) {
                return interfaceC19457v2.mo51281i();
            }
            return null;
        } catch (RemoteException e10) {
            C0195o.m905d("Could not forward getMediationAdapterClassName to ResponseInfo.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public Bundle m83931b() {
        try {
            InterfaceC19457v2 interfaceC19457v2 = this.f87054a;
            if (interfaceC19457v2 != null) {
                Bundle bundleMo51277L0 = interfaceC19457v2.mo51277L0();
                if (bundleMo51277L0 != null) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44169v)).booleanValue()) {
                        bundleMo51277L0.keySet();
                        return bundleMo51277L0;
                    }
                }
                return bundleMo51277L0;
            }
        } catch (BadParcelableException | RemoteException | IllegalArgumentException e10) {
            C0195o.m905d("Could not forward getResponseExtras to ResponseInfo.", e10);
        }
        return new Bundle();
    }

    /* JADX INFO: renamed from: c */
    public String m83932c() {
        try {
            InterfaceC19457v2 interfaceC19457v2 = this.f87054a;
            if (interfaceC19457v2 != null) {
                return interfaceC19457v2.mo51273G0();
            }
            return null;
        } catch (RemoteException e10) {
            C0195o.m905d("Could not forward getResponseId to ResponseInfo.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m83933d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strM83932c = m83932c();
        if (strM83932c == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strM83932c);
        }
        String strM83930a = m83930a();
        if (strM83930a == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strM83930a);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f87055b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C16757j) it.next()).m83908f());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        C16757j c16757j = this.f87056c;
        if (c16757j != null) {
            jSONObject.put("Loaded Adapter Response", c16757j.m83908f());
        }
        Bundle bundleM83931b = m83931b();
        if (bundleM83931b != null) {
            jSONObject.put("Response Extras", C19466x.m93622a().m874x(bundleM83931b));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC19457v2 m83934g() {
        return this.f87054a;
    }

    public String toString() {
        try {
            return m83933d().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
