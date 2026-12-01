package com.baidu.navisdk.ugc.report.data.datarepository;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6564f {

    /* JADX INFO: renamed from: a */
    private C6566h f30878a;

    /* JADX INFO: renamed from: b */
    private HashMap<Integer, String> f30879b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C6560b> f30880c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C6560b> f30881d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C6560b> f30882e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6564f f30883a = new C6564f();
    }

    private C6564f() {
        this.f30878a = null;
        this.f30879b = null;
        this.f30880c = null;
        this.f30881d = null;
        this.f30882e = null;
        this.f30878a = C6566h.m32784o();
        m32768f();
    }

    /* JADX INFO: renamed from: e */
    public static C6564f m32767e() {
        return b.f30883a;
    }

    /* JADX INFO: renamed from: f */
    private void m32768f() {
        if (this.f30879b == null) {
            HashMap<Integer, String> map = new HashMap<>(32, 1.0f);
            this.f30879b = map;
            map.put(13, "道路不通");
            this.f30879b.put(40, "道路不存在");
            this.f30879b.put(2, "禁止转向");
            this.f30879b.put(3, "电子眼");
            this.f30879b.put(4, "拥堵");
            this.f30879b.put(5, "事故");
            this.f30879b.put(6, "施工");
            this.f30879b.put(7, "封路");
            this.f30879b.put(8, "管制");
            this.f30879b.put(9, "警察");
            this.f30879b.put(10, "危险");
            this.f30879b.put(15, "限速");
            this.f30879b.put(47, "导向箭头");
            this.f30879b.put(12, "播报错误");
            this.f30879b.put(48, "路口放大图");
            this.f30879b.put(45, "其他");
            this.f30879b.put(51, "积水");
            this.f30879b.put(53, "积雪");
            this.f30879b.put(54, "结冰");
            this.f30879b.put(55, "团雾");
            this.f30879b.put(3104, "偷油高发");
            this.f30879b.put(3105, "违章高发");
            this.f30879b.put(3106, "打折加油");
            this.f30879b.put(3108, "补胎维修");
            this.f30879b.put(3110, "加水加气");
            this.f30879b.put(3113, "办通行证");
            this.f30879b.put(3114, "餐饮美食");
            this.f30879b.put(3115, "休闲娱乐");
        }
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32770a() {
        if (this.f30880c == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(6);
            this.f30880c = arrayList;
            arrayList.add(m32766b(5, 1));
            this.f30880c.add(m32766b(4, 1));
            this.f30880c.add(m32766b(10, 1));
            this.f30880c.add(m32766b(6, 1));
            this.f30880c.add(m32766b(7, 1));
            this.f30880c.add(m32766b(51, 1));
            this.f30880c.add(m32766b(53, 1));
            this.f30880c.add(m32766b(54, 1));
            this.f30880c.add(m32766b(55, 1));
        }
        return this.f30880c;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C6560b> m32774b(int i10) {
        if (i10 == 4) {
            return this.f30878a.m32788b();
        }
        if (i10 == 5) {
            return this.f30878a.m32789c();
        }
        if (i10 == 6) {
            return this.f30878a.m32790d();
        }
        if (i10 == 7) {
            return this.f30878a.m32791e();
        }
        if (i10 == 9) {
            return this.f30878a.m32793g();
        }
        if (i10 == 10) {
            return this.f30878a.m32792f();
        }
        if (i10 != 51) {
            if (i10 == 3108) {
                return this.f30878a.m32795i();
            }
            if (i10 == 3110) {
                return this.f30878a.m32785a();
            }
            switch (i10) {
                case 53:
                case 54:
                case 55:
                    break;
                default:
                    return null;
            }
        }
        return this.f30878a.m32790d();
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6560b> m32775c() {
        if (this.f30881d == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(6);
            this.f30881d = arrayList;
            arrayList.add(m32766b(5, 2));
            this.f30881d.add(m32766b(4, 2));
            this.f30881d.add(m32766b(10, 2));
            this.f30881d.add(m32766b(6, 2));
            this.f30881d.add(m32766b(7, 2));
            this.f30881d.add(m32766b(51, 2));
        }
        return this.f30881d;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C6560b> m32777d() {
        ArrayList<C6560b> arrayList = new ArrayList<>(8);
        arrayList.add(m32766b(3104, 2));
        arrayList.add(m32766b(3105, 2));
        arrayList.add(m32766b(3108, 2));
        arrayList.add(m32766b(3113, 2));
        arrayList.add(m32766b(3110, 2));
        arrayList.add(m32766b(3106, 2));
        arrayList.add(m32766b(3114, 2));
        arrayList.add(m32766b(3115, 2));
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6560b> m32776c(int i10) {
        if (i10 == 2) {
            return this.f30878a.m32799m();
        }
        if (i10 == 3) {
            return this.f30878a.m32794h();
        }
        if (i10 == 12) {
            return this.f30878a.m32800n();
        }
        if (i10 == 13) {
            return this.f30878a.m32796j();
        }
        if (i10 == 15) {
            return this.f30878a.m32798l();
        }
        if (i10 != 46) {
            return null;
        }
        return this.f30878a.m32797k();
    }

    /* JADX INFO: renamed from: d */
    public boolean m32778d(int i10) {
        HashMap<Integer, String> map = this.f30879b;
        return map != null && map.containsKey(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    private C6560b m32766b(int i10, int i11) {
        m32768f();
        if (!this.f30879b.containsKey(Integer.valueOf(i10))) {
            return null;
        }
        C6560b c6560b = new C6560b(this.f30879b.get(Integer.valueOf(i10)), i10, null);
        m32772a(c6560b, i11);
        return c6560b;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C6560b> m32773b() {
        if (this.f30882e == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(8);
            this.f30882e = arrayList;
            arrayList.add(m32766b(13, 6));
            this.f30882e.add(m32766b(2, 6));
            this.f30882e.add(m32766b(15, 6));
            this.f30882e.add(m32766b(47, 6));
            this.f30882e.add(m32766b(12, 6));
            this.f30882e.add(m32766b(48, 6));
            this.f30882e.add(m32766b(45, 6));
        }
        return this.f30882e;
    }

    /* JADX INFO: renamed from: a */
    public void m32772a(C6560b c6560b, int i10) {
        if (c6560b == null) {
            return;
        }
        c6560b.f30842j = m32771a(c6560b.f30834b, i10);
        c6560b.f30843k = m32774b(c6560b.f30834b);
        c6560b.f30841i = m32776c(c6560b.f30834b);
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32771a(int i10, int i11) {
        if (i10 == 9) {
            return this.f30878a.m32786a(i11);
        }
        if (i10 == 10) {
            return this.f30878a.m32787a(i10, i11);
        }
        if (i10 != 51) {
            if (i10 == 4) {
                return this.f30878a.m32786a(i11);
            }
            if (i10 == 5) {
                return this.f30878a.m32787a(i10, i11);
            }
            if (i10 == 6) {
                return this.f30878a.m32787a(i10, i11);
            }
            if (i10 == 7) {
                return this.f30878a.m32786a(i11);
            }
            switch (i10) {
                case 53:
                case 54:
                case 55:
                    break;
                default:
                    return null;
            }
        }
        if (i11 == 2) {
            return this.f30878a.m32787a(i10, i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m32769a(int i10) {
        m32768f();
        return this.f30879b.get(Integer.valueOf(i10));
    }
}
