package p781zd;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.s52;
import com.google.android.gms.internal.ads.t52;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import se.C18472k;

/* JADX INFO: renamed from: zd.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C21218y {

    /* JADX INFO: renamed from: a */
    public final Object f102943a = new Object();

    /* JADX INFO: renamed from: b */
    public String f102944b = "";

    /* JADX INFO: renamed from: c */
    public String f102945c = "";

    /* JADX INFO: renamed from: d */
    public boolean f102946d = false;

    /* JADX INFO: renamed from: e */
    public boolean f102947e = false;

    /* JADX INFO: renamed from: f */
    public String f102948f = "";

    /* JADX INFO: renamed from: g */
    public t52 f102949g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final String m99011o(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("User-Agent", C19070s.m92441g().m98852P(context, str2));
        InterfaceFutureC16850n interfaceFutureC16850nM98901b = new C21182m0(context).m98901b(0, str, map, null);
        try {
            return (String) interfaceFutureC16850nM98901b.get(((Integer) C19327a0.m93451c().m58502d(b40.f44014m6)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            String strValueOf = String.valueOf(str);
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Interrupted while retrieving a response from: ".concat(strValueOf), e10);
            interfaceFutureC16850nM98901b.cancel(true);
            return null;
        } catch (TimeoutException e11) {
            String strValueOf2 = String.valueOf(str);
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Timeout while retrieving a response from: ".concat(strValueOf2), e11);
            interfaceFutureC16850nM98901b.cancel(true);
            return null;
        } catch (Exception e12) {
            String strValueOf3 = String.valueOf(str);
            int i12 = C21183m1.f102850b;
            C0195o.m905d("Error retrieving a response from: ".concat(strValueOf3), e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m99012a(t52 t52Var) {
        this.f102949g = t52Var;
    }

    /* JADX INFO: renamed from: b */
    public final t52 m99013b() {
        return this.f102949g;
    }

    /* JADX INFO: renamed from: c */
    public final void m99014c(Context context) {
        t52 t52Var;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue() || (t52Var = this.f102949g) == null) {
            return;
        }
        t52Var.m56005p(new BinderC21209v(this, context), s52.DEBUG_MENU);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m99015d(Context context, String str, String str2) {
        String strM99011o = m99011o(context, m99026p(context, (String) C19327a0.m93451c().m58502d(b40.f43960j6), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strM99011o)) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Not linked for in app preview.");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM99011o.trim());
            String strOptString = jSONObject.optString("gct");
            this.f102948f = jSONObject.optString("status");
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
                String str3 = this.f102948f;
                boolean z10 = "0".equals(str3) || SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str3);
                m99021j(z10);
                InterfaceC21190o1 interfaceC21190o1M57519t = C19070s.m92446l().m57519t();
                if (!z10) {
                    str = "";
                }
                interfaceC21190o1M57519t.mo98941r(str);
            }
            synchronized (this.f102943a) {
                this.f102945c = strOptString;
            }
            return true;
        } catch (JSONException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m908g("Fail to get in app preview response json.", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m99016e(Context context, String str, String str2) {
        String strM99011o = m99011o(context, m99026p(context, (String) C19327a0.m93451c().m58502d(b40.f43978k6), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strM99011o)) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strM99011o.trim()).optString("debug_mode"));
            m99021j(zEquals);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
                InterfaceC21190o1 interfaceC21190o1M57519t = C19070s.m92446l().m57519t();
                if (true != zEquals) {
                    str = "";
                }
                interfaceC21190o1M57519t.mo98941r(str);
            }
            return zEquals;
        } catch (JSONException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m908g("Fail to get debug mode response json.", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m99017f(Context context, String str, String str2) {
        C19070s.m92441g();
        C21148d2.m98848z(context, m99026p(context, (String) C19327a0.m93451c().m58502d(b40.f43943i6), str, str2));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m99018g(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !m99024m()) {
            return false;
        }
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Sending troubleshooting signals to the server.");
        m99019h(context, str, str2, str3);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m99019h(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = m99026p(context, (String) C19327a0.m93451c().m58502d(b40.f43996l6), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        C19070s.m92441g();
        C21148d2.m98837o(context, str, builderBuildUpon.build().toString());
    }

    /* JADX INFO: renamed from: i */
    public final String m99020i() {
        String str;
        synchronized (this.f102943a) {
            str = this.f102945c;
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public final void m99021j(boolean z10) {
        synchronized (this.f102943a) {
            try {
                this.f102947e = z10;
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
                    C19070s.m92446l().m57519t().mo98946w(z10);
                    t52 t52Var = this.f102949g;
                    if (t52Var != null) {
                        t52Var.m55992c(z10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m99022k() {
        boolean z10;
        synchronized (this.f102943a) {
            z10 = this.f102947e;
        }
        return z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m99023l(boolean z10) {
        synchronized (this.f102943a) {
            this.f102946d = z10;
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m99024m() {
        boolean z10;
        synchronized (this.f102943a) {
            z10 = this.f102946d;
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m99025n(Context context, String str, boolean z10, boolean z11) {
        if (context instanceof Activity) {
            C21148d2.f102776l.post(new RunnableC21215x(this, context, str, z10, z11));
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m906e("Can not create dialog without Activity Context");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a A[Catch: all -> 0x0029, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0013, B:7:0x0018, B:12:0x0034, B:14:0x003c, B:16:0x0051, B:19:0x0063, B:11:0x002b, B:20:0x006a, B:21:0x006c), top: B:26:0x000b, inners: #1, #2 }] */
    /* JADX INFO: renamed from: p */
    public final Uri m99026p(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f102943a) {
            if (TextUtils.isEmpty(this.f102944b)) {
                C19070s.m92441g();
                try {
                    str5 = new String(C18472k.m89652d(context.openFileInput("debug_signals_id.txt"), true), StandardCharsets.UTF_8);
                } catch (IOException unused) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m902a("Error reading from internal storage.");
                    str5 = "";
                }
                this.f102944b = str5;
                if (TextUtils.isEmpty(str5)) {
                    C19070s.m92441g();
                    this.f102944b = UUID.randomUUID().toString();
                    C19070s.m92441g();
                    String str6 = this.f102944b;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(str6.getBytes(StandardCharsets.UTF_8));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e10) {
                        int i11 = C21183m1.f102850b;
                        C0195o.m905d("Error writing to file in internal storage.", e10);
                    }
                    str4 = this.f102944b;
                } else {
                    str4 = this.f102944b;
                }
            } else {
                str4 = this.f102944b;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }
}
