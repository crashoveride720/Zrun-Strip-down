package com.baidu.navisdk.util.p167db.model;

import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.p167db.object.C7308b;
import com.baidu.navisdk.util.p167db.table.C7311b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.model.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7306b {

    /* JADX INFO: renamed from: a */
    private List<C7308b> f34862a;

    /* JADX INFO: renamed from: b */
    private C7311b f34863b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.db.model.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static C7306b f34864a = new C7306b();
    }

    private C7306b() {
        this.f34863b = new C7311b();
    }

    /* JADX INFO: renamed from: d */
    public static C7306b m38361d() {
        return b.f34864a;
    }

    /* JADX INFO: renamed from: a */
    public void m38364a(ArrayList<RoutePlanNode> arrayList) {
        RoutePlanNode routePlanNode;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        m38366c();
        m38362a();
        this.f34863b.m38384a();
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            try {
                routePlanNode = arrayList.get(i10);
            } catch (Exception unused) {
                routePlanNode = null;
            }
            if (routePlanNode == null || routePlanNode.getLatitudeE6() == 0 || routePlanNode.getLongitudeE6() == 0) {
                break;
            }
            C7308b c7308b = new C7308b();
            c7308b.copy(routePlanNode);
            c7308b.m38371a(5);
            this.f34863b.m38388b(c7308b);
            this.f34862a.add(c7308b);
        }
        this.f34863b.m38391b();
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<RoutePlanNode> m38365b() {
        return C7308b.m38368a(this.f34862a);
    }

    /* JADX INFO: renamed from: c */
    public void m38366c() {
        if (this.f34862a == null) {
            ArrayList<C7308b> arrayListM38383a = this.f34863b.m38383a("arg1=?", new String[]{"5"}, "routeplan_id", "ASC");
            this.f34862a = arrayListM38383a;
            if (arrayListM38383a == null) {
                this.f34862a = new ArrayList(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38363a(RoutePlanNode routePlanNode) {
        if (routePlanNode == null) {
            return;
        }
        m38366c();
        for (int i10 = 0; i10 < this.f34862a.size(); i10++) {
            C7308b c7308b = this.f34862a.get(i10);
            if (C7308b.m38369a(c7308b, routePlanNode)) {
                this.f34863b.m38386a(c7308b.getId());
                this.f34862a.remove(i10);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38362a() {
        m38366c();
        this.f34863b.m38387a("arg1=?", new String[]{"5"});
        this.f34862a.clear();
    }
}
