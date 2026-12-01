package com.baidu.navisdk.comapi;

import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4711b;
import com.baidu.navisdk.util.common.LogUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4540a {
    /* JADX INFO: renamed from: a */
    public static void m20101a(C4710a c4710a) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNEventDispatchControl", "sendLocMatchResultForVDR result:" + c4710a.toString());
        }
        C4666b.m21010a(c4710a);
    }

    /* JADX INFO: renamed from: a */
    public static void m20102a(C4711b c4711b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNEventDispatchControl", "sendVmsrResult result:" + c4711b.f22386a);
        }
        C4666b.m21010a(c4711b);
    }

    /* JADX INFO: renamed from: a */
    public static void m20103a(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNEventDispatchControl", "sendNaviExtraInfoToLocSDK: " + jSONObject);
        }
        C4666b.m21013a(jSONObject);
    }
}
