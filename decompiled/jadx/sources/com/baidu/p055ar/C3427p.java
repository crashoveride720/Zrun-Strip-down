package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.callback.ICallbackWith;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.p */
/* JADX INFO: loaded from: classes.dex */
public class C3427p {
    private static final String TAG = "p";

    /* JADX INFO: renamed from: eI */
    private JSONObject f15935eI;

    /* JADX INFO: renamed from: eJ */
    private JSONObject f15936eJ;

    /* JADX INFO: renamed from: eK */
    private C3483t f15937eK;

    /* JADX INFO: renamed from: eL */
    private String f15938eL;

    /* JADX INFO: renamed from: eM */
    private ICallbackWith<String> f15939eM;
    private Context mContext;

    public C3427p(Context context) {
        this.f15938eL = "default";
        if (context != null) {
            this.mContext = context.getApplicationContext();
            C3400o c3400oM15148a = C3481s.m15148a(context);
            if (c3400oM15148a != null) {
                this.f15935eI = c3400oM15148a.f15899eH;
                this.f15938eL = c3400oM15148a.f15898eG;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14979a(C3400o c3400o) {
        Context context;
        if (c3400o == null || (context = this.mContext) == null) {
            return;
        }
        this.f15938eL = c3400o.f15898eG;
        this.f15935eI = c3400o.f15899eH;
        C3481s.m15149a(context, c3400o);
    }

    /* JADX INFO: renamed from: as */
    private int m14981as() {
        int iM15058ar = C3454q.m15058ar();
        if (iM15058ar != 1) {
            return iM15058ar != 2 ? 4999 : 8001;
        }
        return 5001;
    }

    /* JADX INFO: renamed from: aq */
    public JSONObject m14984aq() {
        if (this.f15936eJ == null) {
            C3264kf.m14459c(TAG, "use inner config: " + this.f15935eI);
            return this.f15935eI;
        }
        C3264kf.m14459c(TAG, "use outter config: " + this.f15936eJ);
        return this.f15936eJ;
    }

    /* JADX INFO: renamed from: ar */
    public int m14985ar() {
        return C3454q.m15058ar();
    }

    /* JADX INFO: renamed from: b */
    public void m14986b(final ICallbackWith<JSONObject> iCallbackWith) {
        C3483t c3483t = new C3483t();
        this.f15937eK = c3483t;
        c3483t.m15162c(new ICallbackWith<String>() { // from class: com.baidu.ar.p.1
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public void run(String str) {
                if (C3427p.this.f15939eM != null) {
                    C3427p.this.f15939eM.run(str);
                }
            }
        });
        this.f15937eK.m15161a(this.mContext, this.f15938eL, new ICallbackWith<C3400o>() { // from class: com.baidu.ar.p.2
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void run(C3400o c3400o) {
                C3427p.this.f15937eK = null;
                C3427p.this.m14979a(c3400o);
                ICallbackWith iCallbackWith2 = iCallbackWith;
                if (iCallbackWith2 == null || c3400o == null) {
                    return;
                }
                iCallbackWith2.run(c3400o.f15899eH);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m14987c(JSONObject jSONObject) {
        this.f15936eJ = jSONObject;
    }

    public Map<String, Object> getGradingInfo() {
        JSONObject jSONObjectM14984aq;
        HashMap map = new HashMap();
        if (m14984aq() != null && (jSONObjectM14984aq = m14984aq()) != null && jSONObjectM14984aq.has("common")) {
            try {
                JSONObject jSONObject = jSONObjectM14984aq.getJSONObject("common");
                map.put("cpu_score", Integer.valueOf(jSONObject.has("cpu_score") ? jSONObject.getInt("cpu_score") : m14981as()));
                return map;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        map.put("cpu_score", Integer.valueOf(m14981as()));
        return map;
    }

    public void release() {
        this.f15939eM = null;
        C3483t c3483t = this.f15937eK;
        if (c3483t != null) {
            c3483t.cancel();
            this.f15937eK = null;
        }
        this.mContext = null;
    }

    /* JADX INFO: renamed from: a */
    public void m14983a(ICallbackWith<String> iCallbackWith) {
        this.f15939eM = iCallbackWith;
    }
}
