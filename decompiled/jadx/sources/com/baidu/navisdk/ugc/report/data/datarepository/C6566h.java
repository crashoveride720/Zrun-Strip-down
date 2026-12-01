package com.baidu.navisdk.ugc.report.data.datarepository;

import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6566h {

    /* JADX INFO: renamed from: a */
    private ArrayList<C6560b> f30887a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C6560b> f30888b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C6560b> f30889c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C6560b> f30890d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C6560b> f30891e;

    /* JADX INFO: renamed from: f */
    private ArrayList<C6560b> f30892f;

    /* JADX INFO: renamed from: g */
    private ArrayList<C6560b> f30893g;

    /* JADX INFO: renamed from: h */
    private ArrayList<C6560b> f30894h;

    /* JADX INFO: renamed from: i */
    private ArrayList<C6560b> f30895i;

    /* JADX INFO: renamed from: j */
    private ArrayList<C6560b> f30896j;

    /* JADX INFO: renamed from: k */
    private ArrayList<C6560b> f30897k;

    /* JADX INFO: renamed from: l */
    private ArrayList<C6560b> f30898l;

    /* JADX INFO: renamed from: m */
    private ArrayList<C6560b> f30899m;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.h$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6566h f30900a = new C6566h();
    }

    /* JADX INFO: renamed from: b */
    public static int m32783b(int i10) {
        if (i10 == 106) {
            return 9;
        }
        if (i10 == 107) {
            return 10;
        }
        if (i10 == 110) {
            return 6;
        }
        if (i10 == 401) {
            return 55;
        }
        switch (i10) {
            case 101:
                return 4;
            case 102:
                return 5;
            case 103:
                return 8;
            case 104:
                return 7;
            default:
                switch (i10) {
                    case 403:
                        return 54;
                    case 404:
                        return 53;
                    case 405:
                        return 51;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: o */
    public static C6566h m32784o() {
        return b.f30900a;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32787a(int i10, int i11) {
        if (i10 == 6) {
            ArrayList<C6560b> arrayList = new ArrayList<>(3);
            arrayList.add(new C6560b("左侧车道", 32, null));
            arrayList.add(new C6560b("中间车道", 31, null));
            arrayList.add(new C6560b("右侧车道", 30, null));
            if (i11 == 2) {
                arrayList.add(new C6560b("应急车道", 72, null));
            }
            return arrayList;
        }
        if (i10 == 51 || i10 == 54 || i10 == 53 || i10 == 401) {
            ArrayList<C6560b> arrayList2 = new ArrayList<>(4);
            arrayList2.add(new C6560b("左侧车道", 32, null));
            arrayList2.add(new C6560b("中间车道", 31, null));
            arrayList2.add(new C6560b("右侧车道", 30, null));
            arrayList2.add(new C6560b("对向车道", 27, null));
            return arrayList2;
        }
        ArrayList<C6560b> arrayList3 = new ArrayList<>(4);
        arrayList3.add(new C6560b("左侧车道", 32, null));
        arrayList3.add(new C6560b("中间车道", 31, null));
        arrayList3.add(new C6560b("右侧车道", 30, null));
        arrayList3.add(new C6560b("应急车道", 72, null));
        return arrayList3;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6560b> m32789c() {
        if (this.f30895i == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(4);
            this.f30895i = arrayList;
            arrayList.add(new C6560b("追尾", 44, null));
            this.f30895i.add(new C6560b("剐蹭", 45, null));
            this.f30895i.add(new C6560b("故障", 46, null));
            this.f30895i.add(new C6560b("严重事故", 47, null));
        }
        return this.f30895i;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C6560b> m32790d() {
        if (this.f30896j == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(2);
            this.f30896j = arrayList;
            arrayList.add(new C6560b("可以通行", 48, null));
            this.f30896j.add(new C6560b("不能通行", 49, null));
        }
        return this.f30896j;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C6560b> m32791e() {
        if (this.f30897k == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(3);
            this.f30897k = arrayList;
            arrayList.add(new C6560b("临时封路", 56, null));
            this.f30897k.add(new C6560b("长期封路", 57, null));
            this.f30897k.add(new C6560b("分时段封路", 58, null));
        }
        return this.f30897k;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<C6560b> m32792f() {
        if (this.f30898l == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(3);
            this.f30898l = arrayList;
            arrayList.add(new C6560b("积水", 53, null));
            this.f30898l.add(new C6560b("路上有坑", 54, null));
            this.f30898l.add(new C6560b("障碍物", 55, null));
        }
        return this.f30898l;
    }

    /* JADX INFO: renamed from: g */
    public ArrayList<C6560b> m32793g() {
        if (this.f30899m == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(3);
            this.f30899m = arrayList;
            arrayList.add(new C6560b("临时管制", 59, null));
            this.f30899m.add(new C6560b("处理事故", 60, null));
            this.f30899m.add(new C6560b("指挥交通", 61, null));
        }
        return this.f30899m;
    }

    /* JADX INFO: renamed from: h */
    public ArrayList<C6560b> m32794h() {
        if (this.f30890d == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30890d = arrayList;
            arrayList.add(new C6560b("缺失", 37, null));
            this.f30890d.add(new C6560b("多报", 38, null));
            this.f30890d.add(new C6560b("错误", 39, null));
        }
        return this.f30890d;
    }

    /* JADX INFO: renamed from: i */
    public ArrayList<C6560b> m32795i() {
        ArrayList<C6560b> arrayList = new ArrayList<>(3);
        arrayList.add(new C6560b("补胎维修", 3109, null));
        arrayList.add(new C6560b("补胎", 3107, null));
        arrayList.add(new C6560b("维修", 3108, null));
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public ArrayList<C6560b> m32796j() {
        if (this.f30888b == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30888b = arrayList;
            arrayList.add(new C6560b("封路", 131, null));
            this.f30888b.add(new C6560b("单向通行", 132, null));
            this.f30888b.add(new C6560b("路不存在", 134, null));
            this.f30888b.add(new C6560b("路障", 135, null));
        }
        return this.f30888b;
    }

    /* JADX INFO: renamed from: k */
    public ArrayList<C6560b> m32797k() {
        if (this.f30889c == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30889c = arrayList;
            arrayList.add(new C6560b("坡度反了", 461, null));
            this.f30889c.add(new C6560b("无坡度", 462, null));
        }
        return this.f30889c;
    }

    /* JADX INFO: renamed from: l */
    public ArrayList<C6560b> m32798l() {
        if (this.f30891e == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30891e = arrayList;
            arrayList.add(new C6560b("60", 60, null));
            this.f30891e.add(new C6560b("70", 70, null));
            this.f30891e.add(new C6560b("80", 80, null));
            this.f30891e.add(new C6560b("100", 100, null));
        }
        return this.f30891e;
    }

    /* JADX INFO: renamed from: m */
    public ArrayList<C6560b> m32799m() {
        if (this.f30887a == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30887a = arrayList;
            arrayList.add(new C6560b("有禁左", 21, null));
            this.f30887a.add(new C6560b("有禁右", 23, null));
            this.f30887a.add(new C6560b("有禁掉", 22, null));
        }
        return this.f30887a;
    }

    /* JADX INFO: renamed from: n */
    public ArrayList<C6560b> m32800n() {
        if (this.f30893g == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>();
            this.f30893g = arrayList;
            arrayList.add(new C6560b("播报延迟错过路口", UMErrorCode.E_UM_BE_EMPTY_URL_PATH, null));
            this.f30893g.add(new C6560b("播报内容错误", UMErrorCode.E_UM_BE_ERROR_WORK_MODE, null));
        }
        return this.f30893g;
    }

    private C6566h() {
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C6560b> m32788b() {
        if (this.f30894h == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(3);
            this.f30894h = arrayList;
            arrayList.add(new C6560b("缓慢行驶", 42, null));
            this.f30894h.add(new C6560b("轻微拥堵", 41, null));
            this.f30894h.add(new C6560b("堵住不动", 43, null));
        }
        return this.f30894h;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32786a(int i10) {
        if (i10 == 1) {
            return null;
        }
        if (this.f30892f == null) {
            ArrayList<C6560b> arrayList = new ArrayList<>(2);
            this.f30892f = arrayList;
            arrayList.add(new C6560b("同向车道", 28, null));
            this.f30892f.add(new C6560b("对向车道", 27, null));
        }
        return this.f30892f;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C6560b> m32785a() {
        ArrayList<C6560b> arrayList = new ArrayList<>(3);
        arrayList.add(new C6560b("加水加气", 3112, null));
        arrayList.add(new C6560b("加水", 3110, null));
        arrayList.add(new C6560b("加气", 3111, null));
        return arrayList;
    }
}
