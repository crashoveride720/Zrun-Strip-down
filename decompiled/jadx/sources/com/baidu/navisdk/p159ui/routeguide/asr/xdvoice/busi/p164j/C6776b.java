package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import android.os.Bundle;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIIdssControl;
import com.baidu.navisdk.jni.nativeif.JNIIdssInterface;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6783c;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.NumberFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6776b {

    /* JADX INFO: renamed from: a */
    private final C6778d f32087a = new C6778d();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.b$a */
    public class a implements JNIIdssInterface.IdssResponseCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4866b f32088a;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.b$a$a, reason: collision with other inner class name */
        public class C21535a extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ byte[] f32090a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21535a(String str, byte[] bArr) {
                super(str);
                this.f32090a = bArr;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                JNIIdssControl.getInstance().unRegisterCallback(1);
                a aVar = a.this;
                C6776b.this.m34135a(this.f32090a, aVar.f32088a);
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.b$a$b */
        public class b extends AbstractRunnableC7425b {
            public b(String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                JNIIdssControl.getInstance().unRegisterCallback(1);
                C4338e.m19198E().m19229a(a.this.f32088a.f22949G0);
            }
        }

        public a(C4866b c4866b) {
            this.f32088a = c4866b;
        }

        @Override // com.baidu.navisdk.jni.nativeif.JNIIdssInterface.IdssResponseCallback
        public void onFail(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("JAsrServer", "onFail(), type = " + i10);
            }
            C7424a.m39137c(new b(""));
        }

        @Override // com.baidu.navisdk.jni.nativeif.JNIIdssInterface.IdssResponseCallback
        public void onSuccess(int i10, byte[] bArr) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("JAsrServer", "onSuccess(), type = " + i10);
            }
            C7424a.m39137c(new C21535a("", bArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m34133a() {
        JSONArray jSONArray = new JSONArray();
        C4906l c4906lM38691a = C7369k.m38753r().m38691a();
        if (c4906lM38691a == null || !c4906lM38691a.m22381b()) {
            c4906lM38691a = C7365g.m38703j().m38704a();
        }
        GeoPoint geoPointM22382c = c4906lM38691a != null ? c4906lM38691a.m22382c() : null;
        try {
            RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "我的位置");
            if (geoPointM22382c != null) {
                String[] strArrM34136a = m34136a(geoPointM22382c.getLongitudeE6(), geoPointM22382c.getLatitudeE6());
                jSONObject.put("xy", strArrM34136a[1] + SystemInfoUtil.COMMA + strArrM34136a[0]);
            }
            jSONArray.put(jSONObject);
            ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
            if (arrayListM23679e != null) {
                for (C5119a c5119a : arrayListM23679e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", c5119a.getName());
                    jSONObject2.put("uid", c5119a.getUID());
                    String[] strArrM34136a2 = m34136a(c5119a.getGeoPoint().getLongitudeE6(), c5119a.getGeoPoint().getLatitudeE6());
                    jSONObject2.put("xy", strArrM34136a2[1] + SystemInfoUtil.COMMA + strArrM34136a2[0]);
                    jSONArray.put(jSONObject2);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", routePlanNodeM22508g.getName());
            jSONObject3.put("uid", routePlanNodeM22508g.getUID());
            String[] strArrM34136a3 = m34136a(routePlanNodeM22508g.getGeoPoint().getLongitudeE6(), routePlanNodeM22508g.getGeoPoint().getLatitudeE6());
            jSONObject3.put("xy", strArrM34136a3[1] + SystemInfoUtil.COMMA + strArrM34136a3[0]);
            jSONArray.put(jSONObject3);
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    private String m34137b(C4866b c4866b) {
        String str = "(" + BNMapController.getInstance().getMapStatus().f36063h.f36072a + SystemInfoUtil.COMMA + BNMapController.getInstance().getMapStatus().f36063h.f36074c + ";" + BNMapController.getInstance().getMapStatus().f36063h.f36073b + SystemInfoUtil.COMMA + BNMapController.getInstance().getMapStatus().f36063h.f36075d + ")";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("map_bounds", str);
            jSONObject.put("route_nodes", m34133a());
            jSONObject.put("server_upload", c4866b.f22951H0);
            jSONObject.put("city_id", C4666b.m21085p());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m34138a(C4866b c4866b) {
        String strM34137b = m34137b(c4866b);
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServer", "request(), uploadStr = " + strM34137b);
        }
        Bundle bundle = new Bundle();
        try {
            bundle.putString("payload", URLEncoder.encode(strM34137b, DataUtil.UTF8));
            bundle.putString("data_monitor_sub_key", "7bd4bf6b142a4494");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        JNIIdssControl.getInstance().registerCallback(1, new a(c4866b));
        JNIIdssControl.getInstance().request(1, 0, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34135a(byte[] bArr, C4866b c4866b) {
        C6783c c6783cM34146a = this.f32087a.m34146a(bArr);
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServer", "sucessAction(), model = " + c6783cM34146a);
        }
        if (!C4338e.m19198E().m19259t() && !C4338e.m19198E().m19253n()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("JAsrServer", "sucessAction(), asr no wakeup , return");
                return;
            }
            return;
        }
        if (c6783cM34146a.f32139b.getErrorNo() != 0) {
            TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "服务返回失败");
            C4338e.m19198E().m19229a(c4866b.f22949G0);
            return;
        }
        int i10 = c6783cM34146a.f32138a;
        if (i10 == 0) {
            if (c6783cM34146a.f32141d.f32134b.intValue() == 0 && c6783cM34146a.f32141d.f32137e.size() != 0) {
                new C6779e(c6783cM34146a.f32139b, c6783cM34146a.f32140c, c6783cM34146a.f32141d, c6783cM34146a.f32142e).m34159c();
                return;
            } else {
                TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "poi数据有问题");
                new C6780f(c6783cM34146a).m34162a();
                return;
            }
        }
        if (i10 == 1) {
            new C6777c(c6783cM34146a, c4866b.f22951H0).m34142a();
        } else if (i10 == 2) {
            new C6780f(c6783cM34146a).m34162a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m34136a(int i10, int i11) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMinimumFractionDigits(6);
        Bundle bundleM38265d = C7286r.m38265d(i10, i11);
        return new String[]{numberInstance.format(bundleM38265d.getDouble("x")), numberInstance.format(bundleM38265d.getDouble("y"))};
    }
}
