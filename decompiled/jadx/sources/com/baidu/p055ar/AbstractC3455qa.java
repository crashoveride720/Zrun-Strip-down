package com.baidu.p055ar;

import java.io.Serializable;

/* JADX INFO: renamed from: com.baidu.ar.qa */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3455qa implements InterfaceC3444pq, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    @Override // com.baidu.p055ar.InterfaceC3444pq
    public String getName() {
        return this.name;
    }

    public Object readResolve() {
        return C3445pr.m15037cO(getName());
    }
}
