package com.baidu.navisdk.module.dynamicui.dialog;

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

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5061a implements InterfaceC4464b<C5062b> {
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C5062b c5062b, List<InterfaceC4485c> list) {
        if (TextUtils.isEmpty(C5067e.m23329b().m23332a(c5062b.m23353b(), c5062b.m23355c()))) {
            return false;
        }
        if (C5068f.m23334a().m23349a(c5062b.m23353b()) && C5068f.m23334a().m23349a(c5062b.m23355c())) {
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.BRULE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BRuleDynaUIDialogAction", "fixData(), 预加载还没完成 model = " + c5062b);
        }
        return false;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("showDialog");
        return arrayList;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C5062b c5062b) {
        C5053a.f24456f.m23303a().m23298a(C4665a.m20958c().m20961b(), c5062b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C5062b mo19391a(InterfaceC4501c interfaceC4501c) {
        return C5062b.m23316c(interfaceC4501c.mo19835i().m19765b());
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C5062b c5062b, List list) {
        return a2(c5062b, (List<InterfaceC4485c>) list);
    }
}
