package com.baidu.navisdk.module.brule.matchpage;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.navisdk.module.dynamicui.C5053a;
import com.baidu.navisdk.module.dynamicui.dialog.DialogC5065e;
import com.baidu.navisdk.util.common.C7274l;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5001e implements InterfaceC4480n {
    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: a */
    public EnumC4482d mo19800a(List<String> list) {
        if (C4338e.m19198E().m19259t()) {
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNBRuleMatchPageTalosDialog", "isAllMatched(), 小度唤醒中");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
        if (C7274l.f34791a.m38166a()) {
            EnumC7268i enumC7268i2 = EnumC7268i.BRULE;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNBRuleMatchPageTalosDialog", "isAllMatched(), 宽屏暂时不支持");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
        if (C5053a.f24456f.m23303a().m23301d()) {
            EnumC7268i enumC7268i3 = EnumC7268i.BRULE;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNBRuleMatchPageTalosDialog", "isAllMatched(),Mystique dialog 开启中");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
        if (!DialogC5065e.f24479g) {
            return EnumC4482d.SUCCESS;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.BRULE;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("BNBRuleMatchPageTalosDialog", "isAllMatched(),Talos dialog 开启中");
        }
        return EnumC4482d.ERROR_RESETVALUE;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: e */
    public String mo19801e() {
        return "talosDialog";
    }
}
