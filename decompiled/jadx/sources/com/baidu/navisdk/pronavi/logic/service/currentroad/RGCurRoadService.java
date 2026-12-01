package com.baidu.navisdk.pronavi.logic.service.currentroad;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGCurRoadService extends RGBaseLogicService {

    /* JADX INFO: renamed from: r */
    public static final String f27835r = "RGCurRoadService";

    /* JADX INFO: renamed from: q */
    private final C5461d f27836q;

    static {
        new C5808a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGCurRoadService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f27836q = (C5461d) ((C5758a) this.f22320i).m25951b(C5461d.class);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f27835r, "execute api " + c4323a.m19143f());
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 11111) {
            this.f27836q.m26425a(true);
            return null;
        }
        if (iM19143f != 22222) {
            return null;
        }
        this.f27836q.m26425a(false);
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        String string;
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        String str = "";
        if (i10 == 4100) {
            Bundle bundleM28066c = m28066c(message);
            if (bundleM28066c == null || !bundleM28066c.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName)) {
                return;
            }
            C5461d c5461d = this.f27836q;
            String string2 = bundleM28066c.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName);
            c5461d.m26424a(string2 != null ? string2 : "");
            return;
        }
        if (i10 == 4108) {
            C5461d c5461d2 = this.f27836q;
            Bundle bundleM28066c2 = m28066c(message);
            if (bundleM28066c2 != null && (string = bundleM28066c2.getString("road_name")) != null) {
                str = string;
            }
            c5461d2.m26424a(str);
            return;
        }
        if (i10 == 4431) {
            this.f27836q.m26422a(message.arg1);
            return;
        }
        if (i10 == 4445) {
            this.f27836q.m26423a(message.arg1, 0);
            C5809a.m28339a();
            LogUtil.out(null, "vdr state change LostGps:" + message.arg1);
            return;
        }
        if (i10 == 4485) {
            this.f27836q.m26428b(message.arg1);
            return;
        }
        if (i10 != 4498) {
            if (i10 != 4538) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f27835r, "NL_UI_Message_Type_Tunnel_Distance msg: " + message);
            }
            this.f27836q.m26426a(message.arg1 == 1, message.arg2);
            return;
        }
        int i11 = message.arg1;
        C5461d c5461d3 = this.f27836q;
        if (i11 >= 2) {
            c5461d3.m26423a(100, i11);
        } else {
            c5461d3.m26423a(-1, -1);
        }
        C5809a.m28339a();
        LogUtil.out(null, "vdr state change LOC_QUALITY:" + message.arg1);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return f27835r;
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4100, 4485, 4431, 4108, 4498, 4445, 4538};
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.currentroad.RGCurRoadService$a */
    public static final class C5808a {
        public /* synthetic */ C5808a(C15509j c15509j) {
            this();
        }

        private C5808a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f27836q.m26425a(BNCommSettingManager.getInstance().isShowCurrentRoad());
    }
}
