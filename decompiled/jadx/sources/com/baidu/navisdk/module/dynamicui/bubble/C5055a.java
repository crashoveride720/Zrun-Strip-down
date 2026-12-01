package com.baidu.navisdk.module.dynamicui.bubble;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.dynamicui.C5053a;
import com.baidu.navisdk.module.dynamicui.C5067e;
import com.baidu.navisdk.module.dynamicui.C5068f;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.bubble.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5055a implements InterfaceC4464b<C5056b> {
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C5056b c5056b, List<InterfaceC4485c> list) {
        if (TextUtils.isEmpty(C5067e.m23329b().m23332a(c5056b.m23353b(), c5056b.m23355c()))) {
            return false;
        }
        if (!c5056b.m23352a().m23313a()) {
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BRuleDynaUIBubbleAction", "fixData(), 参数检查失败 model = " + c5056b);
            }
            return false;
        }
        if (C5068f.m23334a().m23349a(c5056b.m23353b()) && C5068f.m23334a().m23349a(c5056b.m23355c())) {
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.BRULE;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BRuleDynaUIBubbleAction", "fixData(), 预加载还没完成 model = " + c5056b);
        }
        return false;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("showBubble");
        return arrayList;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C5056b c5056b) {
        C5053a.f24456f.m23303a().m23297a(C4665a.m20958c().m20961b(), c5056b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C5056b mo19391a(InterfaceC4501c interfaceC4501c) {
        return C5056b.m23308c(interfaceC4501c.mo19835i().m19765b());
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C5056b c5056b, List list) {
        return a2(c5056b, (List<InterfaceC4485c>) list);
    }
}
