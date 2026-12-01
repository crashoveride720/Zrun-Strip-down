package com.baidu.navisdk.module.dynamicui.talos;

import com.baidu.navisdk.behavrules.action.C4463a;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.dynamicui.dialog.DialogC5065e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.talos.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5076a implements InterfaceC4464b<C5077b> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C5077b mo19391a(InterfaceC4501c interfaceC4501c) {
        C4463a c4463aMo19835i;
        return C5077b.f24524e.m23368a((interfaceC4501c == null || (c4463aMo19835i = interfaceC4501c.mo19835i()) == null) ? null : c4463aMo19835i.m19765b());
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C5077b c5077b, List list) {
        return a2(c5077b, (List<InterfaceC4485c>) list);
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("showTalosDialog");
        return arrayList;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C5077b c5077b) {
        new DialogC5065e(C4665a.m20958c().m20961b(), c5077b).show();
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C5077b c5077b, List<InterfaceC4485c> list) {
        return true;
    }
}
