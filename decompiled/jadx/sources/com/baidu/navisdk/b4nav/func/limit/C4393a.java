package com.baidu.navisdk.b4nav.func.limit;

import android.text.TextUtils;
import android.util.Base64;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.limit.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4393a extends C4370a {

    /* JADX INFO: renamed from: c */
    private int f21442c;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.limit.a$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21443a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i10) {
            super(str);
            this.f21443a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4393a.this.m19547a(this.f21443a, (c) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.limit.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m19556a(boolean z10, List<d> list);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.limit.a$d */
    public static class d {
        public d(String str, int i10, int i11, int i12) {
        }

        /* JADX INFO: renamed from: a */
        public static d m19557a(String str, int i10, int i11, int i12) {
            return new d(str, i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: b */
    private List<InterfaceC7339m> m19551b(int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("m", "get"));
        arrayList.add(new C7336j("maptoken", "552dc39c7d7eca972455060daa3f4634"));
        arrayList.add(new C7336j("vehicle_type", Integer.toString(i10)));
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private String m19552c() {
        int i10 = this.f21442c;
        if (i10 != 2) {
            return i10 != 3 ? "car_default" : "truck_default";
        }
        return "motor_default";
    }

    /* JADX INFO: renamed from: d */
    private String m19553d() {
        int i10 = this.f21442c;
        if (i10 != 2) {
            return i10 != 3 ? "cars" : "trucks";
        }
        return "motors";
    }

    /* JADX INFO: renamed from: a */
    public void m19555a(boolean z10, String str, c cVar) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = null;
        if (z10 && !TextUtils.isEmpty(str)) {
            try {
                String strOptString = new JSONObject(str).optString("data");
                if (!TextUtils.isEmpty(strOptString)) {
                    String strM19550b = m19550b(strOptString);
                    EnumC7268i enumC7268i = EnumC7268i.B4NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("LimitRepository", "parseJson --> carPlateJsonStr = " + strM19550b);
                    }
                    if (!TextUtils.isEmpty(strM19550b) && (jSONArrayOptJSONArray = new JSONObject(strM19550b).optJSONArray(m19553d())) != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList2.add(d.m19557a(jSONObjectOptJSONObject.optString("plate"), jSONObjectOptJSONObject.optInt(m19552c()), jSONObjectOptJSONObject.optInt("is_limit"), jSONObjectOptJSONObject.optInt(MapItem.KEY_CLICK_TAG)));
                                }
                            } catch (Exception e10) {
                                e = e10;
                                arrayList = arrayList2;
                                EnumC7268i enumC7268i2 = EnumC7268i.B4NAV;
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("LimitRepository", "parseJson --> e = " + e);
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        if (cVar != null) {
            cVar.m19556a(true, arrayList);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.limit.a$b */
    public class b extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f21445a;

        public b(c cVar) {
            this.f21445a = cVar;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LimitRepository", "requestMultiPlateInner::onFailure --> statusCode = " + i10 + ", responseString = " + str);
            }
            C4393a.this.m19555a(false, str, this.f21445a);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LimitRepository", "requestMultiPlateInner::onSuccess --> statusCode = " + i10 + ", responseString = " + str);
            }
            C4393a.this.m19555a(true, str, this.f21445a);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m19549b() {
        return C7326b.m38528d().m38531a("getCarPlateCount");
    }

    /* JADX INFO: renamed from: b */
    private String m19550b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19554a(int i10) {
        C7424a.m39131a((AbstractRunnableC7425b) new a("requestMultiPlate", i10), 10001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19547a(int i10, c cVar) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LimitRepository", "requestMultiPlateInner --> vehicle = " + i10);
        }
        this.f21442c = i10;
        if (!C7259d0.m38034b(this.f21399a)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LimitRepository", "requestMultiPlateInner --> network is not available");
            }
        } else {
            C7331e c7331e = new C7331e();
            c7331e.f35023a = true;
            C7328b.m38537a().mo18692a(m19549b(), C7329c.m38542a(m19551b(i10)), new b(cVar), c7331e);
        }
    }
}
