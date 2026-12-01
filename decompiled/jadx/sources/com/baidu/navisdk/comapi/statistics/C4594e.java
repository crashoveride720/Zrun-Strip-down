package com.baidu.navisdk.comapi.statistics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4594e {

    /* JADX INFO: renamed from: a */
    private List<C4596g> f21953a = null;

    public C4594e() {
        m20578e();
    }

    /* JADX INFO: renamed from: e */
    private void m20578e() {
        this.f21953a = Collections.synchronizedList(new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    public void m20579a() {
        if (this.f21953a == null) {
            this.f21953a = new ArrayList();
        }
        this.f21953a.clear();
    }

    /* JADX INFO: renamed from: b */
    public C4594e m20582b() {
        C4594e c4594e = new C4594e();
        Iterator<C4596g> it = this.f21953a.iterator();
        while (it.hasNext()) {
            c4594e.m20580a(it.next());
        }
        return c4594e;
    }

    /* JADX INFO: renamed from: c */
    public List<C4596g> m20583c() {
        return this.f21953a;
    }

    /* JADX INFO: renamed from: d */
    public int m20584d() {
        List<C4596g> list = this.f21953a;
        if (list != null) {
            return list.size();
        }
        m20578e();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m20581a(List<C4596g> list) {
        this.f21953a.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public void m20580a(C4596g c4596g) {
        if (this.f21953a == null) {
            this.f21953a = new ArrayList();
        }
        this.f21953a.add(c4596g);
    }
}
