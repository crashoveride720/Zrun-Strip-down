package com.baidu.navisdk.ugc.report.data.datarepository;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6560b {

    /* JADX INFO: renamed from: a */
    public String f30833a;

    /* JADX INFO: renamed from: b */
    public int f30834b;

    /* JADX INFO: renamed from: c */
    public String f30835c;

    /* JADX INFO: renamed from: d */
    public String f30836d = "";

    /* JADX INFO: renamed from: e */
    public String f30837e = "";

    /* JADX INFO: renamed from: f */
    public String f30838f = "";

    /* JADX INFO: renamed from: g */
    public String f30839g = "";

    /* JADX INFO: renamed from: h */
    public boolean f30840h = false;

    /* JADX INFO: renamed from: i */
    public ArrayList<C6560b> f30841i = null;

    /* JADX INFO: renamed from: j */
    public ArrayList<C6560b> f30842j = null;

    /* JADX INFO: renamed from: k */
    public ArrayList<C6560b> f30843k = null;

    public C6560b(String str, int i10, String str2) {
        this.f30833a = str;
        this.f30834b = i10;
        this.f30835c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C6560b.class == obj.getClass() && this.f30834b == ((C6560b) obj).f30834b;
    }

    public int hashCode() {
        return this.f30834b;
    }

    public String toString() {
        return "UgcBaseDataModel{title='" + this.f30833a + "', type=" + this.f30834b + ", iconUrl='" + this.f30835c + "', link='" + this.f30836d + "', markerTxt= " + this.f30838f + "', markerColor= " + this.f30839g + "', description= " + this.f30837e + "'}";
    }

    public C6560b() {
    }
}
