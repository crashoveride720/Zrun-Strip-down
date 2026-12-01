package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.ccg.C11902a;
import java.io.ByteArrayOutputStream;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.b1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9755b1 implements InterfaceC10219y1 {

    /* JADX INFO: renamed from: a */
    public final Application f61646a;

    /* JADX INFO: renamed from: b */
    public final C10178w0 f61647b;

    /* JADX INFO: renamed from: c */
    public final Handler f61648c;

    /* JADX INFO: renamed from: d */
    public final Executor f61649d;

    /* JADX INFO: renamed from: e */
    public final C10240z2 f61650e;

    /* JADX INFO: renamed from: f */
    public final C10037p f61651f;

    /* JADX INFO: renamed from: g */
    public final C9859g0 f61652g;

    /* JADX INFO: renamed from: h */
    public final C10077r f61653h;

    public C9755b1(Application application, C10178w0 c10178w0, Handler handler, Executor executor, C10240z2 c10240z2, C10037p c10037p, C9859g0 c9859g0, C10077r c10077r) {
        this.f61646a = application;
        this.f61647b = c10178w0;
        this.f61648c = handler;
        this.f61649d = executor;
        this.f61650e = c10240z2;
        this.f61651f = c10037p;
        this.f61652g = c9859g0;
        this.f61653h = c10077r;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m58883a(C9755b1 c9755b1) {
        JSONObject jSONObject = new JSONObject();
        Application application = c9755b1.f61646a;
        try {
            jSONObject.put("app_name", application.getPackageManager().getApplicationLabel(application.getApplicationInfo()).toString());
            Drawable applicationIcon = application.getPackageManager().getApplicationIcon(application.getApplicationInfo());
            String strConcat = null;
            if (applicationIcon != null && applicationIcon.getIntrinsicWidth() > 0 && applicationIcon.getIntrinsicHeight() > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strConcat = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2)));
            }
            jSONObject.put("app_icon", strConcat);
            JSONObject jSONObject2 = new JSONObject();
            C10077r c10077r = c9755b1.f61653h;
            for (String str : c10077r.m59301b().keySet()) {
                jSONObject2.put(str, c10077r.m59301b().get(str));
            }
            jSONObject.put("stored_infos_map", jSONObject2);
        } catch (JSONException unused) {
        }
        c9755b1.f61652g.m59044d().m59366d("UMP_configureFormWithAppAssets", jSONObject.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m58884b() {
        this.f61649d.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.a1
            @Override // java.lang.Runnable
            public final void run() {
                C9755b1.m58883a(this.f61633a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m58885c(String str) {
        Log.d("UserMessagingPlatform", "Receive consent action: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        this.f61650e.m59491b(uri.getQueryParameter(C11902a.f67838w), uri.getQueryParameter("args"), this, this.f61651f);
    }

    /* JADX INFO: renamed from: d */
    public final void m58886d(int i10, String str, String str2) {
        this.f61652g.m59049k(new C9759b5(2, String.format(Locale.US, "WebResourceError(%d, %s): %s", Integer.valueOf(i10), str2, str)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10219y1
    /* JADX INFO: renamed from: e */
    public final boolean mo58887e(String str, JSONObject jSONObject) {
        int i10;
        switch (str) {
            case "load_complete":
                this.f61652g.m59048j();
                return true;
            case "configure_app_assets":
                m58884b();
                return true;
            case "browser":
                m58888f(jSONObject);
                return true;
            case "dismiss":
                switch (jSONObject.optString("status")) {
                    case "CONSENT_SIGNAL_NON_PERSONALIZED_ADS":
                    case "personalized":
                    case "CONSENT_SIGNAL_SUFFICIENT":
                    case "CONSENT_SIGNAL_PERSONALIZED_ADS":
                    case "non_personalized":
                        i10 = 3;
                        this.f61652g.m59046h(i10);
                    case "CONSENT_SIGNAL_NOT_REQUIRED":
                        i10 = 1;
                        this.f61652g.m59046h(i10);
                    default:
                        this.f61652g.m59047i(new C9759b5(1, "We are getting something wrong with the webview."));
                }
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m58888f(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            Log.d("UserMessagingPlatform", "Action[browser]: empty url.");
        }
        Uri uri = Uri.parse(strOptString);
        if (uri.getScheme() == null) {
            Log.d("UserMessagingPlatform", "Action[browser]: empty scheme: ".concat(String.valueOf(strOptString)));
        }
        try {
            this.f61647b.startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException e10) {
            Log.d("UserMessagingPlatform", "Action[browser]: can not open url: ".concat(String.valueOf(strOptString)), e10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10219y1
    /* JADX INFO: renamed from: k */
    public final Executor mo58889k() {
        final Handler handler = this.f61648c;
        Objects.requireNonNull(handler);
        return new Executor() { // from class: com.google.android.gms.internal.consent_sdk.z0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }
}
