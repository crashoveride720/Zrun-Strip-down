package com.baidu.navisdk.util.p167db.object;

import android.text.TextUtils;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.object.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7308b extends RoutePlanNode implements InterfaceC7307a {

    /* JADX INFO: renamed from: a */
    private String f34865a;

    /* JADX INFO: renamed from: b */
    private int f34866b;

    /* JADX INFO: renamed from: c */
    private int f34867c;

    public C7308b() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38369a(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2) {
        if (routePlanNode == null || routePlanNode2 == null) {
            return false;
        }
        String name = routePlanNode.getName();
        String name2 = routePlanNode2.getName();
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(name2)) {
            return Math.abs(routePlanNode.getLatitudeE6() - routePlanNode2.getLatitudeE6()) <= 3 && Math.abs(routePlanNode.getLongitudeE6() - routePlanNode2.getLongitudeE6()) <= 3;
        }
        if (!name.equals(name2)) {
            return false;
        }
        if (TextUtils.isEmpty(routePlanNode.getDescription()) || TextUtils.isEmpty(routePlanNode2.getDescription())) {
            return Math.abs(routePlanNode.getLatitudeE6() - routePlanNode2.getLatitudeE6()) <= 3 && Math.abs(routePlanNode.getLongitudeE6() - routePlanNode2.getLongitudeE6()) <= 3;
        }
        return routePlanNode.getDescription().equals(routePlanNode2.getDescription());
    }

    /* JADX INFO: renamed from: b */
    public int m38372b() {
        return this.f34867c;
    }

    @Override // com.baidu.navisdk.model.datastruct.RoutePlanNode
    public String getId() {
        return this.f34865a;
    }

    /* JADX INFO: renamed from: b */
    public void m38373b(int i10) {
        this.f34867c = i10;
    }

    public C7308b(int i10, int i11, int i12, String str, String str2, String str3) {
        super(i10, i11, i12, str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public int m38370a() {
        return this.f34866b;
    }

    /* JADX INFO: renamed from: a */
    public void m38371a(int i10) {
        this.f34866b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<RoutePlanNode> m38368a(List<C7308b> list) {
        ArrayList<RoutePlanNode> arrayList;
        if (list != null) {
            arrayList = new ArrayList<>(list.size());
            for (int i10 = 0; i10 < list.size(); i10++) {
                arrayList.add(list.get(i10));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? new ArrayList<>(0) : arrayList;
    }

    @Override // com.baidu.navisdk.util.p167db.object.InterfaceC7307a
    /* JADX INFO: renamed from: a */
    public void mo38367a(String str) {
        this.f34865a = str;
    }
}
