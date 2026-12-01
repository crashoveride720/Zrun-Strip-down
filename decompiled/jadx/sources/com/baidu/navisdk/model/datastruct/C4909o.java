package com.baidu.navisdk.model.datastruct;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.o */
/* JADX INFO: loaded from: classes2.dex */
public class C4909o {

    /* JADX INFO: renamed from: a */
    private String f23408a;

    /* JADX INFO: renamed from: b */
    private int f23409b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C4907m> f23410c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C4907m> f23411d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C4907m> f23412e;

    /* JADX INFO: renamed from: a */
    public void m22411a(ArrayList<C4907m> arrayList) {
        if (arrayList == null) {
            return;
        }
        this.f23410c = new ArrayList<>(arrayList);
        this.f23411d = new ArrayList<>();
        this.f23412e = new ArrayList<>();
        for (C4907m c4907m : this.f23410c) {
            if (c4907m.m22389e()) {
                this.f23411d.add(c4907m);
            }
            if (c4907m.m22390f()) {
                this.f23412e.add(c4907m);
            }
        }
        if (this.f23411d.isEmpty()) {
            return;
        }
        this.f23411d.get(0).f23378c.f23391f = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: b */
    public int m22412b() {
        return this.f23409b;
    }

    /* JADX INFO: renamed from: c */
    public String m22413c() {
        return this.f23408a;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4909o m99650clone() {
        C4909o c4909o = new C4909o();
        c4909o.f23408a = this.f23408a;
        c4909o.f23409b = this.f23409b;
        c4909o.f23411d = new ArrayList<>(this.f23411d);
        c4909o.f23412e = new ArrayList<>(this.f23412e);
        c4909o.f23410c = new ArrayList<>(this.f23410c);
        return c4909o;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C4907m> m22414d() {
        if (this.f23411d == null) {
            return null;
        }
        return new ArrayList<>(this.f23411d);
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C4907m> m22415e() {
        if (this.f23412e == null) {
            return null;
        }
        return new ArrayList<>(this.f23412e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4909o.class == obj.getClass()) {
            C4909o c4909o = (C4909o) obj;
            if (this.f23409b != c4909o.f23409b) {
                return false;
            }
            String str = this.f23408a;
            String str2 = c4909o.f23408a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            ArrayList<C4907m> arrayList = this.f23410c;
            ArrayList<C4907m> arrayList2 = c4909o.f23410c;
            if (arrayList == null ? arrayList2 != null : !arrayList.equals(arrayList2)) {
                return false;
            }
            ArrayList<C4907m> arrayList3 = this.f23412e;
            ArrayList<C4907m> arrayList4 = c4909o.f23412e;
            if (arrayList3 == null ? arrayList4 != null : !arrayList3.equals(arrayList4)) {
                return false;
            }
            ArrayList<C4907m> arrayList5 = this.f23411d;
            ArrayList<C4907m> arrayList6 = c4909o.f23411d;
            if (arrayList5 != null) {
                return arrayList5.equals(arrayList6);
            }
            if (arrayList6 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m22416f() {
        ArrayList<C4907m> arrayList = this.f23410c;
        return arrayList == null || arrayList.isEmpty();
    }

    public int hashCode() {
        String str = this.f23408a;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f23409b) * 31;
        ArrayList<C4907m> arrayList = this.f23410c;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        ArrayList<C4907m> arrayList2 = this.f23412e;
        int iHashCode3 = (iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        ArrayList<C4907m> arrayList3 = this.f23411d;
        return iHashCode3 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public String toString() {
        return "MeteorsSingleRoute{routeMrsl='" + this.f23408a + ", routeLen=" + this.f23409b + ", allMeteorList=" + this.f23410c + ", seriousPavementMeteorList=" + this.f23412e + ", seriousMeteorList=" + this.f23411d + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m22409a(int i10) {
        this.f23409b = i10;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C4907m> m22408a() {
        if (this.f23410c == null) {
            return null;
        }
        return new ArrayList<>(this.f23410c);
    }

    /* JADX INFO: renamed from: a */
    public void m22410a(String str) {
        this.f23408a = str;
    }
}
