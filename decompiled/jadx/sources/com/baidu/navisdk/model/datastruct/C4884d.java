package com.baidu.navisdk.model.datastruct;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4884d {

    /* JADX INFO: renamed from: a */
    private RoutePlanNode f23196a;

    /* JADX INFO: renamed from: b */
    private RoutePlanNode f23197b;

    /* JADX INFO: renamed from: e */
    private RoutePlanTime f23200e;

    /* JADX INFO: renamed from: h */
    private int f23203h;

    /* JADX INFO: renamed from: i */
    private String f23204i;

    /* JADX INFO: renamed from: j */
    private String f23205j;

    /* JADX INFO: renamed from: k */
    private Bundle f23206k;

    /* JADX INFO: renamed from: c */
    private ArrayList<RoutePlanNode> f23198c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private ArrayList<RoutePlanNode> f23199d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private int f23201f = 4;

    /* JADX INFO: renamed from: g */
    private int f23202g = 0;

    /* JADX INFO: renamed from: a */
    public void m22216a(int i10, RoutePlanNode routePlanNode) {
        if (this.f23198c == null) {
            this.f23198c = new ArrayList<>();
        }
        this.f23198c.add(i10, routePlanNode);
        this.f23199d.clear();
        this.f23199d.addAll(this.f23198c);
        this.f23199d.add(this.f23197b);
    }

    /* JADX INFO: renamed from: b */
    public void m22221b(RoutePlanNode routePlanNode) {
        this.f23196a = routePlanNode;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<RoutePlanNode> m22222c() {
        return this.f23199d;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4884d m99642clone() {
        C4884d c4884d = new C4884d();
        RoutePlanNode routePlanNode = this.f23196a;
        if (routePlanNode != null) {
            c4884d.f23196a = routePlanNode.mo99640clone();
        }
        RoutePlanNode routePlanNode2 = this.f23197b;
        if (routePlanNode2 != null) {
            c4884d.f23197b = routePlanNode2.mo99640clone();
        }
        if (this.f23197b != null) {
            c4884d.f23199d = new ArrayList<>();
        }
        if (this.f23198c != null) {
            ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
            Iterator<RoutePlanNode> it = this.f23198c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().mo99640clone());
            }
            c4884d.f23198c = arrayList;
            c4884d.f23199d.addAll(arrayList);
        }
        RoutePlanNode routePlanNode3 = this.f23197b;
        if (routePlanNode3 != null) {
            c4884d.f23199d.add(routePlanNode3);
        }
        RoutePlanTime routePlanTime = this.f23200e;
        if (routePlanTime != null) {
            c4884d.f23200e = routePlanTime.m99641clone();
        }
        c4884d.f23201f = this.f23201f;
        c4884d.f23202g = this.f23202g;
        if (!TextUtils.isEmpty(this.f23204i)) {
            c4884d.f23204i = this.f23204i;
        }
        if (!TextUtils.isEmpty(this.f23205j)) {
            c4884d.f23205j = this.f23205j;
        }
        Bundle bundle = this.f23206k;
        if (bundle != null) {
            c4884d.f23206k = (Bundle) bundle.clone();
        }
        return c4884d;
    }

    /* JADX INFO: renamed from: d */
    public int m22223d() {
        return this.f23201f;
    }

    /* JADX INFO: renamed from: e */
    public Bundle m22224e() {
        return this.f23206k;
    }

    /* JADX INFO: renamed from: f */
    public int m22225f() {
        return this.f23202g;
    }

    /* JADX INFO: renamed from: g */
    public RoutePlanNode m22226g() {
        return this.f23196a;
    }

    /* JADX INFO: renamed from: h */
    public int m22227h() {
        return this.f23203h;
    }

    public String toString() {
        return "BNRouteSearchParam{\n           mStartNode=" + this.f23196a + "\n           mEndNode=" + this.f23197b + "\n           mApproachNodeList=" + this.f23198c + "\n           mEndNodeList=" + this.f23199d + "\n           mEntry=" + this.f23201f + "\n           mPrefer=" + this.f23202g + "\n           mCarPlate=" + this.f23204i + "\n           mMrsl=" + this.f23205j + "\n           mExtraData=" + this.f23206k + "\n           }";
    }

    /* JADX INFO: renamed from: b */
    public RoutePlanNode m22220b() {
        return this.f23197b;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<RoutePlanNode> m22214a() {
        return this.f23198c;
    }

    /* JADX INFO: renamed from: a */
    public void m22219a(ArrayList<RoutePlanNode> arrayList) {
        this.f23198c = arrayList;
        this.f23199d.clear();
        this.f23199d.addAll(this.f23198c);
        this.f23199d.add(this.f23197b);
    }

    /* JADX INFO: renamed from: a */
    public void m22218a(RoutePlanNode routePlanNode) {
        this.f23197b = routePlanNode;
        this.f23199d.clear();
        this.f23199d.addAll(this.f23198c);
        this.f23199d.add(this.f23197b);
    }

    /* JADX INFO: renamed from: a */
    public void m22215a(int i10) {
        this.f23201f = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m22217a(Bundle bundle) {
        this.f23206k = bundle;
    }
}
