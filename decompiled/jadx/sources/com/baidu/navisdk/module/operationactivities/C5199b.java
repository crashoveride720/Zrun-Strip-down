package com.baidu.navisdk.module.operationactivities;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4756d;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.operationactivities.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5199b implements InterfaceC5198a, C4751a.a {

    /* JADX INFO: renamed from: a */
    private SparseArray<C5200c> f25333a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f25334b;

    /* JADX INFO: renamed from: c */
    private final int[] f25335c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.operationactivities.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5199b f25338a = new C5199b(null);
    }

    private C5199b() {
        this.f25334b = false;
        this.f25335c = new int[]{1, 2, 3, 4};
        m24600c();
        if (!C5032a.m23099b().m23105a("bn_is_finish_haoqiye_2020", false)) {
            m24602d();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "OperationActivitiesController init isFinishHaoQiYe2020");
        }
        m24605f();
    }

    /* JADX INFO: renamed from: b */
    private String m24597b(int i10, String str) {
        if (i10 == 1) {
            return str + "bn_operation_fast_navi";
        }
        if (i10 == 2) {
            return str + "bn_operation_commute";
        }
        if (i10 == 3) {
            return str + "bn_operation_new_route_result";
        }
        if (i10 == 4) {
            return str + "bn_operation_record_voice";
        }
        return str + "bn_operation_activities_" + i10;
    }

    /* JADX INFO: renamed from: c */
    private void m24600c() {
        if (TextUtils.equals("", "v1")) {
            return;
        }
        m24606g();
    }

    /* JADX INFO: renamed from: d */
    private void m24602d() {
        if (this.f25334b) {
            return;
        }
        this.f25334b = true;
        if (this.f25333a == null) {
            this.f25333a = new SparseArray<>(4);
        }
        m24603e();
        C4751a.m21395a().m21400a(this, C4756d.class, new Class[0]);
    }

    /* JADX INFO: renamed from: e */
    private void m24603e() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "loadTaskDataFromLocal: ");
        }
        int[] iArr = this.f25335c;
        if (iArr == null || iArr.length <= 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "loadTaskDataFromLocal: mAllTaskType == null || mAllTaskType.length <= 0");
                return;
            }
            return;
        }
        for (int i10 : iArr) {
            String strM24596b = m24596b(i10);
            if (BNSettingManager.containsKey(strM24596b)) {
                m24594a(i10, BNSettingManager.getString(strM24596b, null));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24605f() {
        int[] iArr = this.f25335c;
        if (iArr == null || iArr.length <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "removeAllTaskDataFromLocal: mAllTaskType == null || mAllTaskType.length <= 0");
                return;
            }
            return;
        }
        for (int i10 : iArr) {
            String strM24596b = m24596b(i10);
            if (BNSettingManager.containsKey(strM24596b)) {
                BNSettingManager.removeKey(strM24596b);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m24606g() {
        int[] iArr = this.f25335c;
        if (iArr == null || iArr.length <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "removeOldVersionLocalData: mAllTaskType == null || mAllTaskType.length <= 0");
                return;
            }
            return;
        }
        for (int i10 : iArr) {
            String strM24599c = m24599c(i10);
            if (BNSettingManager.containsKey(strM24599c)) {
                BNSettingManager.removeKey(strM24599c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC7339m> m24607a(C5200c c5200c, int i10) {
        String str = "";
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("activity_id", c5200c.f25341c + ""));
            arrayList.add(new C7336j("tkid", c5200c.f25340b));
            arrayList.add(new C7336j("source", c5200c.f25343e));
            String strM20973K = C4666b.m20973K();
            if (!TextUtils.isEmpty(strM20973K)) {
                arrayList.add(new C7336j("bduid", strM20973K));
            }
            Bundle bundleM20969G = C4666b.m20969G();
            if (bundleM20969G != null) {
                String string = bundleM20969G.getString(C11807bt.f67054al);
                if (!TextUtils.isEmpty(string)) {
                    arrayList.add(new C7336j(C11807bt.f67054al, string));
                }
                String string2 = bundleM20969G.getString(C11807bt.f67116x);
                if (!TextUtils.isEmpty(string2)) {
                    arrayList.add(new C7336j(C11807bt.f67116x, string2));
                }
                String string3 = bundleM20969G.getString("sv");
                if (!TextUtils.isEmpty(string3)) {
                    arrayList.add(new C7336j("sv", string3));
                }
            }
            String strM38054e = C7261e0.m38054e();
            if (!TextUtils.isEmpty(strM38054e)) {
                arrayList.add(new C7336j("cuid", strM38054e));
            }
            C7325a.m38526a(arrayList);
            String str2 = C5042d.m23170a(arrayList) + "cebdde3a9bdab3eb91bbec98058cb3bf";
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "getRequestParams --> sortString = ".concat(str2));
            }
            String strM38335a = C7302z.m38335a(str2);
            if (!TextUtils.isEmpty(strM38335a)) {
                str = strM38335a;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "getRequestParams --> sign = " + str);
            }
            arrayList.add(new C7336j(HttpConstants.SIGN, str));
            return arrayList;
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("OperationActivitiesCont", "getRequestParams --> e = " + e10);
            }
            return new ArrayList();
        }
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4756d) {
            m24608a(((C4756d) obj).f22417a);
        }
    }

    /* JADX INFO: renamed from: c */
    private String m24599c(int i10) {
        return m24597b(i10, "");
    }

    /* JADX INFO: renamed from: d */
    private String m24601d(int i10) {
        if (i10 == 1) {
            return "quick_navi";
        }
        if (i10 == 2) {
            return "moss_navi";
        }
        if (i10 == 3) {
            return "view_smart_navi";
        }
        if (i10 != 4) {
            return i10 != 5 ? "" : "newenergy_calculation_road";
        }
        return "record_voice";
    }

    public /* synthetic */ C5199b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m24604e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "removeTask: " + i10);
        }
        SparseArray<C5200c> sparseArray = this.f25333a;
        if (sparseArray != null) {
            sparseArray.delete(i10);
        }
        m24593a(m24596b(i10));
    }

    /* JADX INFO: renamed from: b */
    private String m24595b() {
        String strM38534b = C7326b.m38528d().m38534b("HaoQiYe2020Operation");
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "getUrl --> url = " + strM38534b);
        }
        return strM38534b;
    }

    /* JADX INFO: renamed from: b */
    private String m24596b(int i10) {
        return m24597b(i10, "v1");
    }

    /* JADX INFO: renamed from: b */
    private void m24598b(C5200c c5200c, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "postDoneTaskToServer: " + c5200c + ",taskType:" + i10);
        }
        c5200c.f25344f = true;
        C7331e c7331e = new C7331e();
        c7331e.f35023a = true;
        C7328b.m38537a().mo18694b(m24595b(), C7329c.m38542a(m24607a(c5200c, i10)), new a(i10), c7331e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.operationactivities.b$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25336a;

        public a(int i10) {
            this.f25336a = i10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "report-onSuccess --> statusCode = " + i10 + ", responseString = " + str);
            }
            try {
                int iOptInt = new JSONObject(str).optInt("code");
                if (iOptInt == 2000) {
                    C5199b.this.m24604e(this.f25336a);
                    if (enumC7268i.m38114b()) {
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "好奇夜2020：成功");
                    }
                } else if (enumC7268i.m38114b()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "好奇夜2020：上传失败 code:" + iOptInt);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                if (EnumC7268i.COMMON.m38114b()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "好奇夜2020：上传失败 statusCode:" + i10);
                }
            }
            C5199b.this.m24590a(this.f25336a, false);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C5199b.this.m24590a(this.f25336a, false);
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "report-onFailure --> statusCode = " + i10 + ", responseString = " + str);
            }
            if (enumC7268i.m38114b()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "好奇夜2020：上传失败 statusCode:" + i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5198a m24589a() {
        return b.f25338a;
    }

    /* JADX INFO: renamed from: a */
    private void m24593a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "removeTaskDataFromLocal: " + str);
        }
        BNSettingManager.removeKey(str);
    }

    /* JADX INFO: renamed from: a */
    private boolean m24594a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "addTask: " + i10 + ", jsonStr:" + str);
        }
        if (!TextUtils.isEmpty(str) && this.f25333a != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C5200c c5200c = new C5200c();
                c5200c.f25339a = jSONObject.optInt("taskid", -1);
                c5200c.f25340b = jSONObject.optString("token", null);
                c5200c.f25342d = jSONObject.optString("src", null);
                c5200c.f25341c = jSONObject.optInt("activity_id", -1);
                c5200c.f25343e = jSONObject.optString("source", m24601d(i10));
                c5200c.f25344f = false;
                if (!c5200c.m24610a()) {
                    return true;
                }
                this.f25333a.put(i10, c5200c);
                return true;
            } catch (Exception e10) {
                EnumC7268i.COMMON.m38108a("operationAddTask", e10);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24590a(int i10, boolean z10) {
        C5200c c5200c;
        SparseArray<C5200c> sparseArray = this.f25333a;
        if (sparseArray == null || (c5200c = sparseArray.get(i10)) == null) {
            return;
        }
        c5200c.f25344f = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m24608a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "handleDoneTask taskType:" + i10);
        }
        if (C5032a.m23099b().m23105a("bn_is_finish_haoqiye_2020", false)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("OperationActivitiesCont", "handleDoneTask isFinishHaoQiYe2020:");
                return;
            }
            return;
        }
        SparseArray<C5200c> sparseArray = this.f25333a;
        C5200c c5200c = sparseArray != null ? sparseArray.get(i10) : null;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("OperationActivitiesCont", "handleDoneTask:" + c5200c);
        }
        if (c5200c == null || c5200c.f25344f) {
            return;
        }
        if (C7257c0.f34678b == 0) {
            enumC7268i.m38122e("OperationActivitiesCont", "handleDoneTask isNetworkAvailable = false!");
        } else {
            m24598b(c5200c, i10);
        }
    }
}
