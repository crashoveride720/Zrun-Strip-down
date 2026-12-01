package p370he;

import ae.C0195o;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.n50;
import java.util.Locale;
import java.util.Objects;
import ke.AbstractC15331b;
import ke.C15330a;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: renamed from: he.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14277i0 extends AbstractC15331b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78835a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C14252a f78836b;

    public C14277i0(C14252a c14252a, String str) {
        this.f78835a = str;
        Objects.requireNonNull(c14252a);
        this.f78836b = c14252a;
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: a */
    public final void mo49056a(String str) {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
        String strConcat = ((Boolean) j60.f50652c.m53280e()).booleanValue() ? ",\"as\":".concat(this.f78836b.m74974e().m74978b().toString()) : "";
        String str2 = this.f78835a;
        Locale locale = Locale.getDefault();
        n50 n50Var = j60.f50654e;
        final String str3 = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str, Long.valueOf(((Boolean) n50Var.m53280e()).booleanValue() ? ((Long) j60.f50657h.m53280e()).longValue() : 0L), strConcat);
        boolean zBooleanValue = ((Boolean) n50Var.m53280e()).booleanValue();
        C14252a c14252a = this.f78836b;
        if (zBooleanValue) {
            try {
                c14252a.m74973d().execute(new Runnable() { // from class: he.g0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f78827a.f78836b.m74972c().evaluateJavascript(str3, null);
                    }
                });
            } catch (RuntimeException e10) {
                C19070s.m92446l().m57512m(e10, "TaggingLibraryJsInterface.getQueryInfo.onFailure");
            }
        } else {
            c14252a.m74972c().evaluateJavascript(str3, null);
        }
        if (((Boolean) j60.f50652c.m53280e()).booleanValue() && ((Boolean) j60.f50653d.m53280e()).booleanValue()) {
            this.f78836b.m74975f().m75005c();
        }
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: b */
    public final void mo49057b(C15330a c15330a) {
        final String str;
        String strM79279b = c15330a.m79279b();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("paw_id", this.f78835a);
            if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
                jSONObject.put("as", this.f78836b.m74974e().m74978b());
            }
            jSONObject.put("sdk_ttl_ms", ((Boolean) j60.f50654e.m53280e()).booleanValue() ? ((Long) j60.f50657h.m53280e()).longValue() : 0L);
            jSONObject.put("signal", strM79279b);
            str = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
        } catch (JSONException unused) {
            String strConcat = ((Boolean) j60.f50652c.m53280e()).booleanValue() ? ",\"as\":".concat(this.f78836b.m74974e().m74978b().toString()) : "";
            str = String.format(Locale.getDefault(), "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", this.f78835a, c15330a.m79279b(), Long.valueOf(((Boolean) j60.f50654e.m53280e()).booleanValue() ? ((Long) j60.f50657h.m53280e()).longValue() : 0L), strConcat);
        }
        boolean zBooleanValue = ((Boolean) j60.f50654e.m53280e()).booleanValue();
        C14252a c14252a = this.f78836b;
        if (zBooleanValue) {
            try {
                c14252a.m74973d().execute(new Runnable() { // from class: he.h0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f78830a.f78836b.m74972c().evaluateJavascript(str, null);
                    }
                });
            } catch (RuntimeException e10) {
                C19070s.m92446l().m57512m(e10, "TaggingLibraryJsInterface.getQueryInfo.onSuccess");
            }
        } else {
            c14252a.m74972c().evaluateJavascript(str, null);
        }
        if (((Boolean) j60.f50652c.m53280e()).booleanValue() && ((Boolean) j60.f50653d.m53280e()).booleanValue()) {
            this.f78836b.m74975f().m75005c();
        }
    }
}
