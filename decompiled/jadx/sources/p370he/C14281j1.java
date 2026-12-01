package p370he;

import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.dp0;
import com.google.android.gms.internal.ads.ff4;
import com.google.android.gms.internal.ads.hb3;
import com.google.android.gms.internal.ads.x50;
import com.google.android.gms.internal.ads.xa3;
import com.google.android.gms.internal.ads.zzcfu;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: he.j1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14281j1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n f78839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zzcfu f78840b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ dp0 f78841c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ xa3 f78842d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC14297r f78843e;

    public C14281j1(BinderC14297r binderC14297r, InterfaceFutureC16850n interfaceFutureC16850n, zzcfu zzcfuVar, dp0 dp0Var, xa3 xa3Var) {
        this.f78839a = interfaceFutureC16850n;
        this.f78840b = zzcfuVar;
        this.f78841c = dp0Var;
        this.f78842d = xa3Var;
        Objects.requireNonNull(binderC14297r);
        this.f78843e = binderC14297r;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        String message = th2.getMessage();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43682T8)).booleanValue()) {
            C19070s.m92446l().m57512m(th2, "SignalGeneratorImpl.generateSignals");
        } else {
            C19070s.m92446l().m57511l(th2, "SignalGeneratorImpl.generateSignals");
        }
        hb3 hb3VarM75010N6 = BinderC14297r.m75010N6(this.f78839a, this.f78840b);
        if (((Boolean) x50.f59554e.m53280e()).booleanValue() && hb3VarM75010N6 != null) {
            xa3 xa3Var = this.f78842d;
            xa3Var.mo48169b(th2);
            xa3Var.mo48168a(false);
            hb3VarM75010N6.m50289a(xa3Var);
            hb3VarM75010N6.m50296h();
        }
        dp0 dp0Var = this.f78841c;
        if (dp0Var == null) {
            return;
        }
        try {
            if (!"Unknown format is no longer supported.".equals(message)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 16);
                sb2.append("Internal error. ");
                sb2.append(message);
                message = sb2.toString();
            }
            dp0Var.mo47185h(message);
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f78839a;
        AtomicBoolean atomicBooleanM75042n6 = this.f78843e.m75042n6();
        C14268f0 c14268f0 = (C14268f0) obj;
        hb3 hb3VarM75010N6 = BinderC14297r.m75010N6(interfaceFutureC16850n, this.f78840b);
        atomicBooleanM75042n6.set(true);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43580N8)).booleanValue()) {
            try {
                dp0 dp0Var = this.f78841c;
                if (dp0Var != null) {
                    dp0Var.mo47185h("QueryInfo generation has been disabled.");
                }
            } catch (RemoteException e10) {
                String strConcat = "QueryInfo generation has been disabled.".concat(e10.toString());
                int i10 = C21183m1.f102850b;
                C0195o.m904c(strConcat);
            }
            if (!((Boolean) x50.f59554e.m53280e()).booleanValue() || hb3VarM75010N6 == null) {
                return;
            }
            xa3 xa3Var = this.f78842d;
            xa3Var.mo48166L("QueryInfo generation has been disabled.");
            xa3Var.mo48168a(false);
            hb3VarM75010N6.m50289a(xa3Var);
            hb3VarM75010N6.m50296h();
            return;
        }
        try {
            if (c14268f0 == null) {
                dp0 dp0Var2 = this.f78841c;
                if (dp0Var2 != null) {
                    dp0Var2.mo47184K1(null, null, null);
                }
                xa3 xa3Var2 = this.f78842d;
                xa3Var2.mo48168a(true);
                if (!((Boolean) x50.f59554e.m53280e()).booleanValue() || hb3VarM75010N6 == null) {
                    return;
                }
                hb3VarM75010N6.m50289a(xa3Var2);
                hb3VarM75010N6.m50296h();
                return;
            }
            try {
                if (TextUtils.isEmpty(new JSONObject(c14268f0.f78817b).optString("request_id", ""))) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m907f("The request ID is empty in request JSON.");
                    dp0 dp0Var3 = this.f78841c;
                    if (dp0Var3 != null) {
                        dp0Var3.mo47185h("Internal error: request ID is empty in request JSON.");
                    }
                    xa3 xa3Var3 = this.f78842d;
                    xa3Var3.mo48166L("Request ID empty");
                    xa3Var3.mo48168a(false);
                    if (!((Boolean) x50.f59554e.m53280e()).booleanValue() || hb3VarM75010N6 == null) {
                        return;
                    }
                    hb3VarM75010N6.m50289a(xa3Var3);
                    hb3VarM75010N6.m50296h();
                    return;
                }
                Bundle bundle = c14268f0.f78819d;
                BinderC14297r binderC14297r = this.f78843e;
                if (binderC14297r.m75034f6() && bundle != null && bundle.getInt(binderC14297r.m75036h6(), -1) == -1) {
                    bundle.putInt(binderC14297r.m75036h6(), binderC14297r.m75037i6().get());
                }
                if (binderC14297r.m75033e6() && bundle != null && TextUtils.isEmpty(bundle.getString(binderC14297r.m75035g6()))) {
                    if (TextUtils.isEmpty(binderC14297r.m75039k6())) {
                        binderC14297r.m75040l6(C19070s.m92441g().m98852P(binderC14297r.m75028O6(), binderC14297r.m75038j6().afmaVersion));
                    }
                    bundle.putString(binderC14297r.m75035g6(), binderC14297r.m75039k6());
                }
                dp0 dp0Var4 = this.f78841c;
                if (dp0Var4 != null) {
                    dp0Var4.mo47184K1(c14268f0.f78816a, c14268f0.f78817b, bundle);
                }
                this.f78842d.mo48168a(true);
                if (!((Boolean) x50.f59554e.m53280e()).booleanValue() || hb3VarM75010N6 == null) {
                    return;
                }
                hb3VarM75010N6.m50289a(this.f78842d);
                hb3VarM75010N6.m50296h();
            } catch (JSONException e11) {
                int i12 = C21183m1.f102850b;
                C0195o.m907f("Failed to create JSON object from the request string.");
                dp0 dp0Var5 = this.f78841c;
                if (dp0Var5 != null) {
                    String string = e11.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 33);
                    sb2.append("Internal error for request JSON: ");
                    sb2.append(string);
                    dp0Var5.mo47185h(sb2.toString());
                }
                xa3 xa3Var4 = this.f78842d;
                xa3Var4.mo48169b(e11);
                xa3Var4.mo48168a(false);
                C19070s.m92446l().m57511l(e11, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (!((Boolean) x50.f59554e.m53280e()).booleanValue() || hb3VarM75010N6 == null) {
                    return;
                }
                hb3VarM75010N6.m50289a(xa3Var4);
                hb3VarM75010N6.m50296h();
            }
        } catch (RemoteException e12) {
            xa3 xa3Var5 = this.f78842d;
            xa3Var5.mo48169b(e12);
            xa3Var5.mo48168a(false);
            int i13 = C21183m1.f102850b;
            C0195o.m905d("", e12);
            C19070s.m92446l().m57511l(e12, "SignalGeneratorImpl.generateSignals.onSuccess");
        } finally {
            if (((Boolean) x50.f59554e.m53280e()).booleanValue() && hb3VarM75010N6 != null) {
                hb3VarM75010N6.m50289a(this.f78842d);
                hb3VarM75010N6.m50296h();
            }
        }
    }
}
