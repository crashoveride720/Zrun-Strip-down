package com.baidu.navisdk.pronavi.p154ui.park.bottom;

import android.text.TextUtils;
import android.util.Base64;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.nplatform.comapi.MapItem;
import java.util.HashMap;
import org.json.JSONObject;
import p687vo.C19605c;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.bottom.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6326a {

    /* JADX INFO: renamed from: a */
    public static final C6326a f29227a = new C6326a();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.bottom.a$a */
    public interface a {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.bottom.a$a$a, reason: collision with other inner class name */
        public static final class C21527a {
            /* JADX INFO: renamed from: a */
            public static void m30807a(a aVar, int i10, String str, Throwable th2) {
            }
        }

        /* JADX INFO: renamed from: a */
        void mo30806a(int i10, String str, Throwable th2);

        void onStart();

        void onSuccess();
    }

    private C6326a() {
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String> m30802a(C5203a c5203a) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        if (c5203a != null) {
            mapM38524a.getClass();
            mapM38524a.put("park_lng", String.valueOf(c5203a.m24630k()));
            mapM38524a.put("park_lat", String.valueOf(c5203a.m24628i()));
            mapM38524a.put("park_name", c5203a.m24617a());
            mapM38524a.put("park_uid", c5203a.m24620b());
            mapM38524a.put("park_lot", c5203a.m24622c());
            mapM38524a.put("carport_uid", c5203a.m24623d());
            if (!TextUtils.isEmpty(c5203a.m24627h())) {
                mapM38524a.put("floor", c5203a.m24627h());
            }
            if (!TextUtils.isEmpty(c5203a.m24626g())) {
                mapM38524a.put("building_id", c5203a.m24626g());
            }
        }
        String strM21683a = C4814h.m21683a(false);
        if (!TextUtils.isEmpty(strM21683a)) {
            strM21683a.getClass();
            byte[] bytes = strM21683a.getBytes(C19605c.f98122b);
            bytes.getClass();
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            mapM38524a.getClass();
            mapM38524a.put("car_no", strEncodeToString);
        }
        mapM38524a.getClass();
        mapM38524a.put("cuid", C7261e0.m38054e());
        mapM38524a.put("from", MapItem.KEY_IS_MAP_ITEM);
        return mapM38524a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.bottom.a$b */
    public static final class b extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ a f29228a;

        public b(a aVar) {
            this.f29228a = aVar;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSaveParkRequestService", "addUserParkRecord->onFailure ,statusCode = " + i10 + ", responseString = " + str + ", throwable = " + th2);
            }
            a aVar = this.f29228a;
            if (aVar != null) {
                aVar.mo30806a(i10, str, th2);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSaveParkRequestService", "addUserParkRecord-> onSuccess! responseString = " + str);
            }
            C6326a.f29227a.m30803a(i10, str, this.f29228a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30805a(C5203a c5203a, a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSaveParkRequestService", "addUserParkRecord->data:" + c5203a);
        }
        if (c5203a == null) {
            return;
        }
        if (aVar != null) {
            aVar.onStart();
        }
        HashMap<String, String> mapM30802a = m30802a(c5203a);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSaveParkRequestService", "addUserParkRecord->params:" + mapM30802a);
        }
        String strM38534b = C7326b.m38528d().m38534b("AddParkRecord");
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSaveParkRequestService", "addUserParkRecord->url:" + strM38534b);
        }
        C7328b.m38537a().mo18692a(strM38534b, mapM30802a, new b(aVar), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30803a(int i10, String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.mo30806a(i10, str, null);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("errno") != 0) {
                if (aVar != null) {
                    aVar.mo30806a(i10, str, null);
                }
            } else if (jSONObject.getBoolean("data")) {
                if (aVar != null) {
                    aVar.onSuccess();
                }
            } else if (aVar != null) {
                aVar.mo30806a(i10, str, null);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                e10.printStackTrace();
                enumC7268i.m38116c("BNSaveParkRequestService", "handleAddParkRecordResponse-> exception! e = " + e10);
            }
        }
    }
}
