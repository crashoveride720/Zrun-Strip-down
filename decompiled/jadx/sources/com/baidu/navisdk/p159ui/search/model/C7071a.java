package com.baidu.navisdk.p159ui.search.model;

import android.text.TextUtils;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.search.model.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7071a {

    /* JADX INFO: renamed from: a */
    public String f34450a;

    /* JADX INFO: renamed from: b */
    public String f34451b;

    /* JADX INFO: renamed from: c */
    public String f34452c;

    /* JADX INFO: renamed from: d */
    public String f34453d;

    /* JADX INFO: renamed from: e */
    public String f34454e;

    /* JADX INFO: renamed from: f */
    public String f34455f;

    /* JADX INFO: renamed from: g */
    public String f34456g;

    /* JADX INFO: renamed from: h */
    public String f34457h;

    /* JADX INFO: renamed from: i */
    public String f34458i;

    /* JADX INFO: renamed from: j */
    public String f34459j;

    /* JADX INFO: renamed from: k */
    public int f34460k;

    /* JADX INFO: renamed from: l */
    public GeoPoint f34461l;

    /* JADX INFO: renamed from: m */
    public int f34462m;

    /* JADX INFO: renamed from: n */
    public String f34463n;

    /* JADX INFO: renamed from: o */
    public double f34464o;

    /* JADX INFO: renamed from: a */
    public static C4918x m37753a(C7071a c7071a) {
        if (c7071a == null) {
            return null;
        }
        C4918x c4918x = new C4918x();
        c4918x.f23491k = c7071a.f34461l;
        c4918x.f23485e = c7071a.f34451b;
        c4918x.f23487g = c7071a.f34452c;
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a((int) c7071a.f34464o, C7283p0.a.ZH, sb2);
        c4918x.f23501u = "距离" + m37754a(sb2.toString());
        c4918x.f23496p = c7071a.f34450a;
        return c4918x;
    }

    public String toString() {
        return "NavPoiResult{\n\t name='" + this.f34451b + "'\n\t addr='" + this.f34452c + "'\n\t stdTag='" + this.f34453d + "'\n\t distance='" + this.f34454e + "'\n\t line1Column1='" + this.f34455f + "'\n\t line1Column2='" + this.f34456g + "'\n\t line2Column1='" + this.f34457h + "'\n\t line2Column2='" + this.f34458i + "'\n\t subTitle='" + this.f34459j + "'\n\t accFlag=" + this.f34460k + "\n\t cityId=" + this.f34462m + "\n\t cityName='" + this.f34463n + "'\n\t distanceValue=" + this.f34464o + "\n\t geoPoint=" + this.f34461l + '}';
    }

    /* JADX INFO: renamed from: a */
    public static List<C4918x> m37755a(List<C7071a> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C7071a> it = list.iterator();
        while (it.hasNext()) {
            C4918x c4918xM37753a = m37753a(it.next());
            if (c4918xM37753a != null) {
                arrayList.add(c4918xM37753a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static String m37754a(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(".0")) ? str.replace(".0", "") : str;
    }
}
