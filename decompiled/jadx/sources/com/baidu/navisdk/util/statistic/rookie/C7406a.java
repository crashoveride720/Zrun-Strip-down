package com.baidu.navisdk.util.statistic.rookie;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.rookie.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7406a {

    /* JADX INFO: renamed from: b */
    private static C7406a f35484b;

    /* JADX INFO: renamed from: a */
    private AbstractHandlerC4544d f35485a = new a("RookieEventOpStat");

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.rookie.a$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message.what == 4099 && message.arg1 == 0 && C5369b.m25766i().mo21373f() && BNSettingManager.isNoviceMode()) {
                C7406a.this.m39034e();
            }
        }
    }

    private C7406a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m39032c() {
        BNSettingManager.putRookieEventOpStartTime(0L);
    }

    /* JADX INFO: renamed from: d */
    public static C7406a m39033d() {
        if (f35484b == null) {
            f35484b = new C7406a();
        }
        return f35484b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m39034e() {
        String strM38534b = C7326b.m38528d().m38534b("RookieEventOp");
        ArrayList arrayList = new ArrayList();
        String strM20973K = C4666b.m20973K();
        try {
            if (strM20973K == null) {
                strM20973K = "";
            }
            arrayList.add(new C7336j("bduid", URLEncoder.encode(strM20973K, DataUtil.UTF8)));
            arrayList.add(new C7336j("cuid", URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8)));
            arrayList.add(new C7336j("type", URLEncoder.encode("new_driver", DataUtil.UTF8)));
            arrayList.add(new C7336j("finishtime", URLEncoder.encode(String.valueOf((int) (System.currentTimeMillis() / 1000)), DataUtil.UTF8)));
            arrayList.add(new C7336j(HttpConstants.SIGN, C7302z.m38345b(C5042d.m23170a(arrayList) + "MI49ZDyZ6EqHmwvSpjRzXFMJpDhKz4Ge").toLowerCase()));
            C7328b.m38537a().mo18694b(strM38534b, C7329c.m38542a(arrayList), new b(), null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39035a() {
        if (System.currentTimeMillis() / 86400000 == BNSettingManager.getRookieEventOpStartTime() / 86400000) {
            C7439b.m39156a(this.f35485a);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39036b() {
        C7439b.m39159b(this.f35485a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.rookie.a$b */
    public class b extends AbstractC7333g {
        public b() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RookieEventOpStat", "onSuccess(), statusCode = " + i10 + " responseString = " + str);
            }
            try {
                if (new JSONObject(str).getInt("errno") == 0) {
                    C7406a.this.m39032c();
                    C7406a.this.m39036b();
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RookieEventOpStat", "onFailure(), statusCode = " + i10 + " responseString = " + str + " throwable = " + th2);
            }
        }
    }
}
