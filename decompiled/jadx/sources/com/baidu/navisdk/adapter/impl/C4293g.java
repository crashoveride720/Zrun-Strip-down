package com.baidu.navisdk.adapter.impl;

import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4738t;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4711b;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4293g {

    /* JADX INFO: renamed from: a */
    private C4710a f21142a;

    /* JADX INFO: renamed from: b */
    private JSONObject f21143b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7421f f21144c;

    /* JADX INFO: renamed from: d */
    private final AbstractC7421f f21145d;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.g$a */
    public class a extends AbstractC7421f {
        public a(String str, Object obj) {
            super(str, obj);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Object execute() {
            JSONObject jSONObject = C4293g.this.f21143b;
            if (jSONObject == null) {
                return null;
            }
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(jSONObject.toString());
                InterfaceC4738t interfaceC4738tM21162l = C4678c.m21147p().m21162l();
                if (interfaceC4738tM21162l == null) {
                    return null;
                }
                interfaceC4738tM21162l.mo18825d(arrayList);
                return null;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.g$b */
    public class b extends AbstractC7421f {
        public b(String str, Object obj) {
            super(str, obj);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Object execute() {
            C4710a c4710a = C4293g.this.f21142a;
            if (c4710a == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("gpsType", c4710a.f22366a);
                jSONObject.put("lat", c4710a.f22378m);
                jSONObject.put(JNISearchConst.JNI_LON, c4710a.f22377l);
                jSONObject.put("lat_mm", c4710a.f22380o);
                jSONObject.put("lon_mm", c4710a.f22379n);
                jSONObject.put("matchAreaType", c4710a.f22371f);
                jSONObject.put("isViaduct", c4710a.f22369d);
                jSONObject.put("isTunnel", c4710a.f22370e);
                jSONObject.put("isFree", c4710a.f22382q);
                jSONObject.put("dis_cross", c4710a.f22367b);
                jSONObject.put("is_yaw_state", c4710a.f22383r);
                jSONObject.put("cur_viaduct_state", c4710a.f22376k);
                jSONObject.put("is_ori_in_poi", c4710a.f22373h);
                jSONObject.put("is_match_in_poi", c4710a.f22374i);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("navi_mm_result", jSONObject);
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(jSONObject2.toString());
                InterfaceC4738t interfaceC4738tM21162l = C4678c.m21147p().m21162l();
                if (interfaceC4738tM21162l == null) {
                    return null;
                }
                interfaceC4738tM21162l.mo18825d(arrayList);
                return null;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.g$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static final C4293g f21148a = new C4293g(null);
    }

    private C4293g() {
        this.f21144c = new a("sendNaviExtraInfoToLoc", null);
        this.f21145d = new b("sendNaviMMResultToLoc", null);
    }

    /* JADX INFO: renamed from: a */
    public void m19017a(C4711b c4711b) {
        if (c4711b == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37973d("BNTransferNaviInfoToLoc", "received motion state = " + c4711b.f22386a);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("navi_motion_state", c4711b.f22386a);
            this.f21143b = jSONObject;
        } catch (Exception unused) {
            this.f21143b = null;
        }
        if (this.f21143b != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21144c, true);
            C7418c.m39119a().mo39126c(this.f21144c, new C7420e(200, 0));
        }
    }

    public /* synthetic */ C4293g(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C4293g m19013a() {
        return c.f21148a;
    }

    /* JADX INFO: renamed from: a */
    public void m19018a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37973d("BNTransferNaviInfoToLoc", "received navi extrainfo  = " + jSONObject.toString());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("navi_extra_info", jSONObject);
            this.f21143b = jSONObject2;
        } catch (Exception unused) {
            this.f21143b = null;
        }
        if (this.f21143b != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21144c, true);
            C7418c.m39119a().mo39126c(this.f21144c, new C7420e(200, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19016a(C4710a c4710a) {
        if (c4710a == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37973d("BNTransferNaviInfoToLoc", "received mmresult , type = " + c4710a.f22366a);
        }
        this.f21142a = c4710a;
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21145d, true);
        C7418c.m39119a().mo39126c(this.f21145d, new C7420e(200, 0));
    }
}
