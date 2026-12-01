package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.ar.dd */
/* JADX INFO: loaded from: classes.dex */
public class C3059dd extends AbstractC3058dc {

    /* JADX INFO: renamed from: oA */
    private ArrayList<AbstractC3058dc> f14613oA;

    public C3059dd() {
        m13429Z("DetectorGroup");
    }

    /* JADX INFO: renamed from: aa */
    public boolean m13432aa(String str) {
        Iterator<AbstractC3058dc> it = this.f14613oA.iterator();
        while (it.hasNext()) {
            if (it.next().m13430cN().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m13433b(AbstractC3058dc abstractC3058dc) {
        if (this.f14613oA == null) {
            this.f14613oA = new ArrayList<>();
        }
        this.f14613oA.add(abstractC3058dc);
    }

    /* JADX INFO: renamed from: cP */
    public ArrayList<AbstractC3058dc> m13434cP() {
        return this.f14613oA;
    }
}
