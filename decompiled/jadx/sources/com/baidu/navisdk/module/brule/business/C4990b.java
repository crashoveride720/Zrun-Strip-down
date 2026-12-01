package com.baidu.navisdk.module.brule.business;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.brule.C4987a;
import com.baidu.navisdk.module.brule.business.util.C4992b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11869f;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4990b {

    /* JADX INFO: renamed from: a */
    private static C4990b f23855a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.b$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f23856a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Map map) {
            super(str, str2);
            this.f23856a = map;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4338e.m19198E().m19232a(C4990b.this.m22840a((Map<String, Object>) this.f23856a));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.b$b */
    public interface b {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m22840a(Map<String, Object> map) {
        HashMap<String, String> map2 = new HashMap<>();
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", routePlanNodeM22523o.getName());
            jSONObject2.put("lat", ((double) routePlanNodeM22523o.getLatitudeE6()) / 100000.0d);
            jSONObject2.put(C11869f.f67377D, ((double) routePlanNodeM22523o.getLongitudeE6()) / 100000.0d);
            jSONObject2.put("uid", routePlanNodeM22523o.getUID());
            jSONObject.put("startnode", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", routePlanNodeM22508g.getName());
            jSONObject3.put("uid", routePlanNodeM22508g.getUID());
            jSONObject3.put("lat", ((double) routePlanNodeM22508g.getLatitudeE6()) / 100000.0d);
            jSONObject3.put(C11869f.f67377D, ((double) routePlanNodeM22508g.getLongitudeE6()) / 100000.0d);
            jSONObject.put("endnode", jSONObject3);
            jSONObject.put("longdistance", C4987a.m22820l().m22832j());
            jSONObject.put("iselectric", C4987a.m22820l().m22831i());
            jSONObject.put("eta", C4987a.m22820l().m22824b());
            jSONObject.put("carplate", C4987a.m22820l().m22825c());
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            map2.put("navinfo", URLEncoder.encode(jSONObject.toString(), DataUtil.UTF8));
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            map2.put("voice_pkgid", voiceInterfaceImplProxyM21165o == null ? "" : voiceInterfaceImplProxyM21165o.getCurrentVoice());
        } catch (Exception unused) {
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static C4990b m22838a() {
        if (f23855a == null) {
            f23855a = new C4990b();
        }
        return f23855a;
    }

    /* JADX INFO: renamed from: a */
    public void m22841a(C4462a c4462a, Map<String, Object> map) {
        if (!C4992b.f23862a && EnumC4802b.FUNC_XIAODU_SCENEAID.m21675b()) {
            C7418c.m39119a().mo39126c(new a("behavRulesBNBRuleConfigRequest", null, map), new C7420e(100, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22842a(b bVar) {
    }
}
