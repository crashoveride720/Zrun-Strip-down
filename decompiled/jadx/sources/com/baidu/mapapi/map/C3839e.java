package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.map.C3839e.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapapi.map.e */
/* JADX INFO: loaded from: classes2.dex */
class C3839e<T extends a> {

    /* JADX INFO: renamed from: a */
    private final C3837c f19193a;

    /* JADX INFO: renamed from: b */
    private final int f19194b;

    /* JADX INFO: renamed from: c */
    private List<T> f19195c;

    /* JADX INFO: renamed from: d */
    private List<C3839e<T>> f19196d;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.e$a */
    public static abstract class a {
        public abstract Point getPoint();
    }

    private C3839e(double d10, double d11, double d12, double d13, int i10) {
        this(new C3837c(d10, d11, d12, d13), i10);
    }

    /* JADX INFO: renamed from: a */
    private void m16960a() {
        ArrayList arrayList = new ArrayList(4);
        this.f19196d = arrayList;
        C3837c c3837c = this.f19193a;
        arrayList.add(new C3839e(c3837c.f19187a, c3837c.f19191e, c3837c.f19188b, c3837c.f19192f, this.f19194b + 1));
        List<C3839e<T>> list = this.f19196d;
        C3837c c3837c2 = this.f19193a;
        list.add(new C3839e<>(c3837c2.f19191e, c3837c2.f19189c, c3837c2.f19188b, c3837c2.f19192f, this.f19194b + 1));
        List<C3839e<T>> list2 = this.f19196d;
        C3837c c3837c3 = this.f19193a;
        list2.add(new C3839e<>(c3837c3.f19187a, c3837c3.f19191e, c3837c3.f19192f, c3837c3.f19190d, this.f19194b + 1));
        List<C3839e<T>> list3 = this.f19196d;
        C3837c c3837c4 = this.f19193a;
        list3.add(new C3839e<>(c3837c4.f19191e, c3837c4.f19189c, c3837c4.f19192f, c3837c4.f19190d, this.f19194b + 1));
        List<T> list4 = this.f19195c;
        this.f19195c = null;
        for (T t10 : list4) {
            m16961a(t10.getPoint().x, t10.getPoint().y, t10);
        }
    }

    public C3839e(C3837c c3837c) {
        this(c3837c, 0);
    }

    private C3839e(C3837c c3837c, int i10) {
        this.f19196d = null;
        this.f19193a = c3837c;
        this.f19194b = i10;
    }

    /* JADX INFO: renamed from: a */
    private void m16961a(double d10, double d11, T t10) {
        List<C3839e<T>> list = this.f19196d;
        if (list != null) {
            C3837c c3837c = this.f19193a;
            double d12 = c3837c.f19192f;
            double d13 = c3837c.f19191e;
            if (d11 < d12) {
                if (d10 < d13) {
                    list.get(0).m16961a(d10, d11, t10);
                    return;
                } else {
                    list.get(1).m16961a(d10, d11, t10);
                    return;
                }
            }
            if (d10 < d13) {
                list.get(2).m16961a(d10, d11, t10);
                return;
            } else {
                list.get(3).m16961a(d10, d11, t10);
                return;
            }
        }
        if (this.f19195c == null) {
            this.f19195c = new ArrayList();
        }
        this.f19195c.add(t10);
        if (this.f19195c.size() <= 40 || this.f19194b >= 40) {
            return;
        }
        m16960a();
    }

    /* JADX INFO: renamed from: a */
    public void m16962a(T t10) {
        Point point = t10.getPoint();
        if (this.f19193a.m16959a(point.x, point.y)) {
            m16961a(point.x, point.y, t10);
        }
    }
}
