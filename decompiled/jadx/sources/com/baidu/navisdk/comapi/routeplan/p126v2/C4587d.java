package com.baidu.navisdk.comapi.routeplan.p126v2;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4587d {

    /* JADX INFO: renamed from: a */
    int f21890a = -1;

    /* JADX INFO: renamed from: b */
    boolean f21891b = false;

    /* JADX INFO: renamed from: c */
    List<RoutePlanNode> f21892c = null;

    /* JADX INFO: renamed from: d */
    int f21893d = -1;

    /* JADX INFO: renamed from: e */
    int f21894e = -1;

    /* JADX INFO: renamed from: f */
    public int f21895f = -1;

    /* JADX INFO: renamed from: g */
    public int f21896g = 0;

    /* JADX INFO: renamed from: h */
    private int f21897h = 0;

    /* JADX INFO: renamed from: i */
    private C4585b f21898i;

    /* JADX INFO: renamed from: j */
    private C4586c f21899j;

    /* JADX INFO: renamed from: k */
    private int[] f21900k;

    public C4587d(C4585b c4585b) {
        this.f21898i = c4585b;
    }

    /* JADX INFO: renamed from: b */
    private static int m20440b(List<RoutePlanNode> list, int i10) {
        InterfaceC4704l interfaceC4704lM21161k;
        return (list == null || list.size() < 2 || list.size() > ((C4820j.m21710e() || (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) == null) ? 17 : interfaceC4704lM21161k.mo19952F() + 2)) ? 5000 : -1;
    }

    /* JADX INFO: renamed from: j */
    private void m20441j() {
        this.f21893d = -1;
        if (this.f21891b) {
            this.f21893d = m20440b(this.f21892c, this.f21898i.m20435m());
            return;
        }
        C4585b c4585b = this.f21898i;
        if (c4585b.f21873f == 8 && c4585b.m20430h() == 1) {
            return;
        }
        this.f21893d = m20439a(this.f21892c, this.f21898i.m20435m());
    }

    /* JADX INFO: renamed from: a */
    public void m20442a() {
        int i10;
        if (this.f21892c == null) {
            this.f21892c = new ArrayList();
        }
        this.f21892c.clear();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("calcParams --> start = " + this.f21898i.f21868a);
            enumC7268i.m38121e("calcParams --> end = " + this.f21898i.f21869b);
            enumC7268i.m38106a("BNRoutePlanSessionV2", "calcParams", "viaNodes", this.f21898i.f21870c);
        }
        this.f21892c.add(this.f21898i.f21868a);
        List<RoutePlanNode> list = this.f21898i.f21870c;
        if (list != null && list.size() > 0) {
            this.f21892c.addAll(this.f21898i.f21870c);
        }
        this.f21892c.add(this.f21898i.f21869b);
        Iterator<RoutePlanNode> it = this.f21892c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            RoutePlanNode next = it.next();
            if (next != null && ((i10 = next.mFrom) == 2 || i10 == 0)) {
                this.f21891b = true;
                break;
            }
        }
        C4585b c4585b = this.f21898i;
        RoutePlanNode routePlanNode = c4585b.f21868a;
        boolean z10 = routePlanNode == null;
        RoutePlanNode routePlanNode2 = c4585b.f21869b;
        boolean z11 = routePlanNode2 == null;
        if (routePlanNode != null && routePlanNode2 != null) {
            m20441j();
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
        enumC7268i2.m38104a("calcParams --> isStartNull = " + z10 + ", isEndNull = " + z11);
        if (enumC7268i2.m38114b()) {
            enumC7268i2.m38108a("start or end is null!", new Exception());
        }
        this.f21893d = 5000;
    }

    /* JADX INFO: renamed from: c */
    public int m20447c() {
        return this.f21897h;
    }

    /* JADX INFO: renamed from: d */
    public int m20448d() {
        return this.f21895f;
    }

    /* JADX INFO: renamed from: e */
    public C4585b m20449e() {
        return this.f21898i;
    }

    /* JADX INFO: renamed from: f */
    public C4586c m20450f() {
        if (this.f21899j == null) {
            this.f21899j = new C4586c();
        }
        return this.f21899j;
    }

    /* JADX INFO: renamed from: g */
    public int m20451g() {
        return this.f21890a;
    }

    /* JADX INFO: renamed from: h */
    public int[] m20452h() {
        return this.f21900k;
    }

    /* JADX INFO: renamed from: i */
    public boolean m20453i() {
        return this.f21893d == 3;
    }

    /* JADX INFO: renamed from: b */
    public int m20445b() {
        return this.f21894e;
    }

    /* JADX INFO: renamed from: b */
    public void m20446b(int i10) {
        this.f21897h = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m20444a(int[] iArr) {
        this.f21900k = iArr;
    }

    /* JADX INFO: renamed from: a */
    public void m20443a(int i10) {
        this.f21890a = i10;
    }

    /* JADX INFO: renamed from: a */
    private static int m20439a(List<RoutePlanNode> list, int i10) {
        InterfaceC4704l interfaceC4704lM21161k;
        int iMo19952F = (C4820j.m21710e() || (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) == null) ? 17 : interfaceC4704lM21161k.mo19952F() + 2;
        if (list == null || list.size() < 2 || list.size() > iMo19952F) {
            return 5000;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            RoutePlanNode routePlanNode = list.get(i11);
            if (routePlanNode == null || !routePlanNode.isNodeSettedData()) {
                return 5001;
            }
        }
        return -1;
    }
}
