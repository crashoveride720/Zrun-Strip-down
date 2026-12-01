package com.baidu.navisdk.module.trucknavi;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.TipTool;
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

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5346b {

    /* JADX INFO: renamed from: a */
    private boolean f26143a;

    /* JADX INFO: renamed from: b */
    private boolean f26144b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5346b f26147a = new C5346b(null);
    }

    private C5346b() {
        this.f26144b = false;
    }

    /* JADX INFO: renamed from: b */
    private void m25513b(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckOperationActivitie", "postToService: " + str);
        }
        C7331e c7331e = new C7331e();
        c7331e.f35023a = true;
        C7328b.m38537a().mo18694b(m25515c(), C7329c.m38542a(m25516a(str)), new a(str), c7331e);
    }

    /* JADX INFO: renamed from: c */
    private String m25515c() {
        String strM38534b = C7326b.m38528d().m38534b("truckOperationActivity");
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckOperationActivitie", "getUrl --> url = " + strM38534b);
        }
        return strM38534b;
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC7339m> m25516a(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("type", "trucknavi"));
            arrayList.add(new C7336j("taskType", str));
            String strM20973K = C4666b.m20973K();
            if (!TextUtils.isEmpty(strM20973K)) {
                arrayList.add(new C7336j("bduid", strM20973K));
            }
            Bundle bundleM20969G = C4666b.m20969G();
            if (bundleM20969G != null) {
                String string = bundleM20969G.getString(C11807bt.f67116x);
                if (!TextUtils.isEmpty(string)) {
                    arrayList.add(new C7336j(C11807bt.f67116x, string));
                }
                String string2 = bundleM20969G.getString("sv");
                if (!TextUtils.isEmpty(string2)) {
                    arrayList.add(new C7336j("sv", string2));
                }
            }
            String strM38054e = C7261e0.m38054e();
            if (!TextUtils.isEmpty(strM38054e)) {
                arrayList.add(new C7336j("cuid", strM38054e));
            }
            String strM21059g = C4666b.m21059g();
            if (!TextUtils.isEmpty(strM21059g)) {
                arrayList.add(new C7336j("bduss", strM21059g));
            }
            C7325a.m38526a(arrayList);
            String str2 = C5042d.m23170a(arrayList) + "924a8ceeac17f54d3be3f8cdf1c04eb2";
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckOperationActivitie", "getRequestParams --> sortString = ".concat(str2));
            }
            String strM38335a = C7302z.m38335a(str2);
            if (TextUtils.isEmpty(strM38335a)) {
                strM38335a = "";
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckOperationActivitie", "getRequestParams --> sign = " + strM38335a);
            }
            arrayList.add(new C7336j(HttpConstants.SIGN, strM38335a));
            return arrayList;
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("TruckOperationActivitie", "getRequestParams --> e = " + e10);
            }
            return new ArrayList();
        }
    }

    public /* synthetic */ C5346b(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static C5346b m25512b() {
        return b.f26147a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.b$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26145a;

        public a(String str) {
            this.f26145a = str;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckOperationActivitie", "report-onSuccess --> statusCode = " + i10 + ", responseString = " + str);
            }
            if (enumC7268i.m38114b()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "货车运营：成功");
            }
            boolean zEquals = "findroute".equals(this.f26145a);
            C5346b c5346b = C5346b.this;
            if (zEquals) {
                c5346b.f26143a = true;
            } else {
                c5346b.f26144b = true;
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckOperationActivitie", "report-onFailure --> statusCode = " + i10 + ", responseString = " + str);
            }
            if (enumC7268i.m38114b()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "货车运营：上传失败 statusCode:" + i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25517a() {
        this.f26144b = false;
    }

    /* JADX INFO: renamed from: a */
    public void m25518a(long j10, InterfaceC4728m interfaceC4728m) {
        boolean zMo21333a;
        int iMo21334b;
        String str;
        if (C5044f.m23195c().f24119c.f24296i0) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckOperationActivitie", "naviMileageTask: " + j10 + ",isPostNaviMileageTask: " + this.f26144b);
        }
        if (!this.f26144b && j10 >= 10000) {
            if (interfaceC4728m != null) {
                zMo21333a = interfaceC4728m.mo21333a();
                iMo21334b = interfaceC4728m.mo21334b();
            } else {
                zMo21333a = false;
                iMo21334b = 0;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckOperationActivitie", "naviMileageTask: " + zMo21333a + ",trajectoryType: " + iMo21334b);
            }
            if (!zMo21333a) {
                str = "trucknavi";
            } else if (iMo21334b != 2) {
                return;
            } else {
                str = "trajnavi";
            }
            m25513b(str);
        }
    }
}
