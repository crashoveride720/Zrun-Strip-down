package com.baidu.navisdk.ugc.report.data.datarepository;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6563e {

    /* JADX INFO: renamed from: a */
    private ArrayList<C6560b> f30875a;

    /* JADX INFO: renamed from: b */
    private C6560b f30876b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C6560b> f30877c;

    public C6563e(ArrayList<C6560b> arrayList, ArrayList<C6560b> arrayList2, C6560b c6560b, int i10) {
        this.f30875a = arrayList;
        this.f30876b = c6560b;
        this.f30877c = arrayList2;
    }

    /* JADX INFO: renamed from: g */
    private C6560b m32748g(int i10) {
        for (int i11 = 0; i11 < this.f30877c.size(); i11++) {
            C6560b c6560b = this.f30877c.get(i11);
            if (c6560b != null && c6560b.f30834b == i10) {
                return c6560b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private C6560b m32749h(int i10) {
        for (int i11 = 0; i11 < this.f30875a.size(); i11++) {
            C6560b c6560b = this.f30875a.get(i11);
            if (c6560b != null && c6560b.f30834b == i10) {
                return c6560b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C6560b m32750a(int i10) {
        if (i10 < 0 || i10 >= m32752b()) {
            return null;
        }
        return this.f30876b.f30843k.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public C6560b m32753b(int i10) {
        if (i10 < 0 || i10 >= m32756d()) {
            return null;
        }
        return this.f30876b.f30842j.get(i10);
    }

    /* JADX INFO: renamed from: c */
    public String m32754c(int i10) {
        C6560b c6560bM32749h = m32749h(i10);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getMainItemsTitleByType: ");
            sb2.append(i10);
            sb2.append(",dataModel:");
            sb2.append(c6560bM32749h == null ? "null" : c6560bM32749h.toString());
            enumC7268i.m38122e("UgcLayout", sb2.toString());
        }
        return c6560bM32749h != null ? c6560bM32749h.f30833a : "";
    }

    /* JADX INFO: renamed from: d */
    public int m32756d() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30842j) == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: e */
    public int m32758e(int i10) {
        if (i10 < 0 || i10 >= m32763h() || this.f30876b.f30841i.get(i10) == null) {
            return -1;
        }
        return this.f30876b.f30841i.get(i10).f30834b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m32761f(int i10) {
        ArrayList<C6560b> arrayList = this.f30877c;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f30877c.size(); i11++) {
                if (this.f30877c.get(i11).f30834b == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public String m32764i() {
        C6560b c6560b = this.f30876b;
        if (c6560b != null) {
            return c6560b.f30833a;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int m32765j() {
        C6560b c6560b = this.f30876b;
        if (c6560b != null) {
            return c6560b.f30834b;
        }
        return -1;
    }

    public C6563e(ArrayList<C6560b> arrayList, C6560b c6560b, int i10) {
        this(arrayList, null, c6560b, i10);
    }

    /* JADX INFO: renamed from: d */
    public String m32757d(int i10) {
        C6560b c6560bM32748g = m32748g(i10);
        if (c6560bM32748g != null) {
            return c6560bM32748g.f30833a;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32751a() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30843k) == null) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public int m32752b() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30843k) == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: g */
    public ArrayList<C6560b> m32762g() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30841i) == null) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public int m32763h() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30841i) == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C6560b> m32759e() {
        ArrayList<C6560b> arrayList = this.f30875a;
        return arrayList == null ? new ArrayList<>(0) : arrayList;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<C6560b> m32760f() {
        ArrayList<C6560b> arrayList = this.f30877c;
        if (arrayList != null && arrayList.size() != 0) {
            return this.f30877c;
        }
        return new ArrayList<>(0);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6560b> m32755c() {
        ArrayList<C6560b> arrayList;
        C6560b c6560b = this.f30876b;
        if (c6560b == null || (arrayList = c6560b.f30842j) == null) {
            return null;
        }
        return arrayList;
    }
}
