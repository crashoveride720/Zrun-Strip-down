package com.baidu.navisdk.module.navisafeguard;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.navisafeguard.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5118a {

    /* JADX INFO: renamed from: a */
    private boolean f24662a = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.navisafeguard.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo23643a(boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.navisafeguard.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C5118a f24665a = new C5118a();
    }

    /* JADX INFO: renamed from: c */
    public static C5118a m23639c() {
        return c.f24665a;
    }

    /* JADX INFO: renamed from: a */
    public void m23640a(Context context, int i10, String str, b bVar) {
        if (!C7259d0.m38033a(context)) {
            LogUtil.m37974e("BNSafeguardController", "requestSafeguard--> isNetworkAvailable = false!");
            return;
        }
        if (TextUtils.isEmpty(str) || !C4666b.m21082m0() || i10 != 1) {
            LogUtil.m37974e("BNSafeguardController", "requestSafeguard--> plate=" + str + ", userIsLogin=" + C4666b.m21082m0() + ", vehicle=" + i10);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNSafeguardController", "requestSafeguard--> plate=" + str + ", userIsLogin=" + C4666b.m21082m0() + ", vehicle=" + i10);
        }
        this.f24662a = false;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("token", "43704ecb98e2b6d4ed45586d7edb211a"));
            arrayList.add(new C7336j("source", "violation"));
            arrayList.add(new C7336j("vehicle_type", String.valueOf(i10)));
            arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
            arrayList.add(new C7336j("plate", str));
            C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("naviSafeActivity"), C7329c.m38542a(arrayList), new a(bVar), null);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNSafeguardController", e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23642b() {
        this.f24662a = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.navisafeguard.a$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f24663a;

        public a(b bVar) {
            this.f24663a = bVar;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("BNSafeguardController", "requestSafeguard().ok statusCode=" + i10 + ", s=" + str);
            if (i10 == 200) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.getInt(C11869f.f67394U) == 0) {
                        C5118a.this.f24662a = jSONObject.getBoolean("data");
                        b bVar = this.f24663a;
                        if (bVar != null) {
                            bVar.mo23643a(C5118a.this.f24662a);
                        }
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("BNSafeguardController", "requestSafeguard().err statusCode=" + i10 + ", s=" + str);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m23641a() {
        return C5369b.m25766i().mo21370c() == 1 && this.f24662a;
    }
}
