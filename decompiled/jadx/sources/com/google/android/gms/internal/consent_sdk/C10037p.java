package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C10037p implements InterfaceC10219y1 {

    /* JADX INFO: renamed from: a */
    public final Application f61993a;

    /* JADX INFO: renamed from: b */
    public final C10077r f61994b;

    /* JADX INFO: renamed from: c */
    public final C9827ea f61995c;

    /* JADX INFO: renamed from: d */
    public final Executor f61996d;

    public C10037p(Application application, C10077r c10077r, C9827ea c9827ea, Executor executor) {
        this.f61993a = application;
        this.f61994b = c10077r;
        this.f61996d = executor;
        this.f61995c = c9827ea;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10219y1
    /* JADX INFO: renamed from: e */
    public final boolean mo58887e(String str, JSONObject jSONObject) {
        int iHashCode = str.hashCode();
        if (iHashCode != 94746189) {
            if (iHashCode == 113399775 && str.equals("write")) {
                C10119t1 c10119t1 = new C10119t1(this.f61993a);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    Log.d("UserMessagingPlatform", "Writing to storage: [" + next + "] " + String.valueOf(objOpt));
                    if (c10119t1.m59353e(next, objOpt)) {
                        this.f61994b.m59302c().add(next);
                    } else {
                        Log.d("UserMessagingPlatform", "Failed writing key: ".concat(String.valueOf(next)));
                    }
                }
                this.f61994b.m59303d();
                c10119t1.m59351c();
                Map mapM59350b = c10119t1.m59350b();
                if (mapM59350b.size() > 1) {
                    this.f61995c.m58983a(mapM59350b);
                    c10119t1.m59352d();
                }
                return true;
            }
        } else if (str.equals("clear")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                Log.d("UserMessagingPlatform", "Action[clear]: wrong args.".concat(String.valueOf(jSONObject.toString())));
            } else {
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i10);
                    if (TextUtils.isEmpty(strOptString)) {
                        Log.d("UserMessagingPlatform", "Action[clear]: empty key at index: " + i10);
                    } else {
                        hashSet.add(strOptString);
                    }
                }
                C10139u1.m59368b(this.f61993a, hashSet);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10219y1
    /* JADX INFO: renamed from: k */
    public final Executor mo58889k() {
        return this.f61996d;
    }
}
