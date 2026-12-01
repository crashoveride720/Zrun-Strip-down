package com.baidu.navisdk.asr.sceneguide;

import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.C4483a;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.model.asr.C4866b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.sceneguide.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4361b implements InterfaceC4464b<C4360a> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C4360a mo19391a(InterfaceC4501c interfaceC4501c) {
        return C4360a.m19386a(interfaceC4501c.mo19835i().m19765b(), interfaceC4501c.mo19835i().m19764a(), interfaceC4501c.mo19839m(), interfaceC4501c.mo19834h());
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        HashMap<String, AbstractC4334a> mapM19246g = C4338e.m19198E().m19246g();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mapM19246g.keySet());
        return arrayList;
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C4360a c4360a) {
        if (c4360a == null) {
            return;
        }
        C4866b c4866bM19388a = c4360a.m19388a();
        C4362c.m19395a().m19397a(c4360a.f21356b, c4360a);
        C4338e.m19198E().m19228a(c4866bM19388a);
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C4360a c4360a, List list) {
        return a2(c4360a, (List<InterfaceC4485c>) list);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C4360a c4360a, List<InterfaceC4485c> list) {
        if (c4360a == null) {
            return false;
        }
        return c4360a.m19389a(new C4483a(list));
    }
}
