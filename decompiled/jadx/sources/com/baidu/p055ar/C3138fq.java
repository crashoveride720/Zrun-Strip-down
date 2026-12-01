package com.baidu.p055ar;

import com.baidu.p055ar.libloader.ILibLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.fq */
/* JADX INFO: loaded from: classes.dex */
public class C3138fq {

    /* JADX INFO: renamed from: tF */
    private final Map<String, List<ILibLoader.InterfaceC3297c>> f14921tF = new HashMap();

    /* JADX INFO: renamed from: g */
    private void m13735g(List<ILibLoader.InterfaceC3297c> list) {
        if (list != null) {
            int size = list.size();
            ILibLoader.InterfaceC3297c[] interfaceC3297cArr = new ILibLoader.InterfaceC3297c[size];
            list.toArray(interfaceC3297cArr);
            for (int i10 = 0; i10 < size; i10++) {
                interfaceC3297cArr[i10].onReady();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13736a(String str, ILibLoader.InterfaceC3297c interfaceC3297c) {
        List<ILibLoader.InterfaceC3297c> list = this.f14921tF.get(str);
        if (list != null) {
            list.add(interfaceC3297c);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(interfaceC3297c);
        this.f14921tF.put(str, arrayList);
    }

    /* JADX INFO: renamed from: aI */
    public void m13737aI(String str) {
        if (this.f14921tF.containsKey(str)) {
            this.f14921tF.remove(str);
        }
    }

    /* JADX INFO: renamed from: aJ */
    public void m13738aJ(String str) {
        m13735g(this.f14921tF.get(str));
    }

    public void clearAll() {
        this.f14921tF.clear();
    }

    /* JADX INFO: renamed from: eh */
    public void m13739eh() {
        Iterator<Map.Entry<String, List<ILibLoader.InterfaceC3297c>>> it = this.f14921tF.entrySet().iterator();
        while (it.hasNext()) {
            m13735g(it.next().getValue());
        }
    }
}
