package com.google.android.gms.internal.consent_sdk;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.z2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10240z2 {

    /* JADX INFO: renamed from: a */
    public final Executor f62198a;

    public C10240z2(Executor executor) {
        this.f62198a = executor;
    }

    /* JADX INFO: renamed from: a */
    public final Executor m59490a() {
        return this.f62198a;
    }

    /* JADX INFO: renamed from: b */
    public final void m59491b(final String str, final String str2, final InterfaceC10219y1... interfaceC10219y1Arr) {
        this.f62198a.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.x0
            @Override // java.lang.Runnable
            public final void run() {
                final JSONObject jSONObject;
                String str3 = str;
                if (TextUtils.isEmpty(str3)) {
                    Log.d("UserMessagingPlatform", "Error on action: empty action name");
                    return;
                }
                String str4 = str2;
                final String lowerCase = str3.toLowerCase();
                if (TextUtils.isEmpty(str4)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(str4);
                    } catch (JSONException unused) {
                        Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: failed to parse args: " + str4);
                        return;
                    }
                }
                InterfaceC10219y1[] interfaceC10219y1Arr2 = interfaceC10219y1Arr;
                Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: " + jSONObject.toString());
                for (final InterfaceC10219y1 interfaceC10219y1 : interfaceC10219y1Arr2) {
                    FutureTask futureTask = new FutureTask(new Callable() { // from class: com.google.android.gms.internal.consent_sdk.b0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return Boolean.valueOf(interfaceC10219y1.mo58887e(lowerCase, jSONObject));
                        }
                    });
                    interfaceC10219y1.mo58889k().execute(futureTask);
                    try {
                        if (((Boolean) futureTask.get()).booleanValue()) {
                            return;
                        }
                    } catch (InterruptedException e10) {
                        Log.d("UserMessagingPlatform", "Thread interrupted for Action[" + lowerCase + "]: ", e10);
                    } catch (ExecutionException e11) {
                        Log.d("UserMessagingPlatform", "Failed to run Action[" + lowerCase + "]: ", e11.getCause());
                    }
                }
            }
        });
    }
}
