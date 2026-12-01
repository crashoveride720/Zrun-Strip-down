package com.baidu.navisdk.model.datastruct;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4900f<T> {

    /* JADX INFO: renamed from: a */
    protected final List<T> f23328a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public T m22356a(int i10) {
        if (i10 < 0 || i10 >= this.f23328a.size()) {
            return null;
        }
        return this.f23328a.get(i10);
    }

    /* JADX INFO: renamed from: a */
    public List<T> m22357a() {
        return this.f23328a;
    }

    /* JADX INFO: renamed from: a */
    public void m22358a(T t10) {
        this.f23328a.add(t10);
    }
}
