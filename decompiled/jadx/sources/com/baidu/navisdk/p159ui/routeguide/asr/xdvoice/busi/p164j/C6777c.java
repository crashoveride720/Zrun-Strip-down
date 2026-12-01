package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.entity.pb.FullViewAction;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.model.datastruct.C4884d;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.C6744c;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6783c;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6777c {

    /* JADX INFO: renamed from: a */
    private final C6783c f32093a;

    /* JADX INFO: renamed from: b */
    private final RoutePlanNode f32094b;

    /* JADX INFO: renamed from: c */
    private final AbstractHandlerC4544d f32095c = new a("JAsrServerCalRoute");

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.c$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
            observe(4175);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            EnumC7268i.ASR.m38122e("JAsrServerCalRoute", "PRoute message's what is" + message.what);
            if (message.what == 4099 && message.arg1 == 0) {
                if (C6777c.this.f32093a == null || C6777c.this.f32093a.f32143f == null) {
                    return;
                }
                if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                }
                FullViewAction fullView = C6777c.this.f32093a.f32143f.getFullView();
                if (fullView != null && fullView.getOpen()) {
                    C6784b.m34169g0().m34244u().m37272a(((long) fullView.getDuration()) * 1000);
                }
            }
            C7439b.m39159b(C6777c.this.f32095c);
        }
    }

    public C6777c(C6783c c6783c, JSONObject jSONObject) {
        this.f32093a = c6783c;
        this.f32094b = m34139a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m34143a(byte[] bArr) {
        C4884d c4884dM28225B;
        if (C6744c.m33943c()) {
            return;
        }
        C7439b.m39156a(this.f32095c);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        RGRoutePlanFunc rGRoutePlanFunc = rGBaseLogicFrameM34234k != null ? (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc") : null;
        if (rGRoutePlanFunc == null || (c4884dM28225B = rGRoutePlanFunc.m28225B()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("pb_data_route_data_mode", 1);
        bundle.putInt("pb_data_type", 4);
        bundle.putByteArray("pb_data", bArr);
        bundle.putBoolean("isJAsrServer", true);
        bundle.putInt("rp_intent", 1);
        c4884dM28225B.m22215a(2);
        c4884dM28225B.m22217a(bundle);
        C6929b0.f33537E = 15;
        RoutePlanNode routePlanNode = this.f32094b;
        if (routePlanNode == null) {
            rGRoutePlanFunc.m28237a(c4884dM28225B, -1);
        } else {
            c4884dM28225B.m22218a(routePlanNode);
            rGRoutePlanFunc.m28237a(c4884dM28225B, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34142a() {
        m34143a(this.f32093a.f32144g);
    }

    /* JADX INFO: renamed from: a */
    private RoutePlanNode m34139a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has("destination") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("destination")) == null || jSONArrayOptJSONArray.length() == 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(jSONArrayOptJSONArray.length() - 1)) == null) {
                return null;
            }
            String strOptString = jSONObjectOptJSONObject.optString("name");
            String strOptString2 = jSONObjectOptJSONObject.optString("uid");
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                return null;
            }
            int i10 = TextUtils.isEmpty(strOptString2) ? 2 : 0;
            RoutePlanNode routePlanNode = new RoutePlanNode();
            routePlanNode.setName(strOptString);
            routePlanNode.setUID(strOptString2);
            routePlanNode.setFrom(i10);
            return routePlanNode;
        } catch (Exception unused) {
        }
        return null;
    }
}
