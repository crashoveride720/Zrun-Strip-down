package com.baidu.navisdk.p159ui.routeguide.brule.matchpage;

import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6796c implements InterfaceC4480n {

    /* JADX INFO: renamed from: a */
    private final C6798e f32170a = new C6798e.f().m34295a();

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: a */
    public EnumC4482d mo19800a(List<String> list) {
        C4330h c4330hM19126a;
        if (list.contains("dialog") || list.contains("bubble")) {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null && (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10014).m19126a()) != null && c4330hM19126a.m19165b("resultA")) {
                EnumC7268i enumC7268i = EnumC7268i.BRULE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("behavRulesBNRGAsrSceneOccurMatch", "isAllMatched(), 行中dialog展示中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (C6823s.m34780f0().m34933o() || C6823s.m34780f0().m34929m()) {
                EnumC7268i enumC7268i2 = EnumC7268i.BRULE;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("behavRulesBNRGAsrSceneOccurMatch", "isAllMatched(), 行中通知消息展示中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
        }
        return this.f32170a.m34292a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: e */
    public String mo19801e() {
        return "routeGuide";
    }
}
