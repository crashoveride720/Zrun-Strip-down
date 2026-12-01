package com.baidu.navisdk.yellowtipdata.model.data;

import com.baidu.entity.p068pb.cloud_yellow_tips_t;
import com.baidu.entity.p068pb.yellow_tips_t;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C7499h {

    /* JADX INFO: renamed from: e */
    public static final a f36037e = new a(null);

    /* JADX INFO: renamed from: a */
    private String f36038a;

    /* JADX INFO: renamed from: b */
    private HashMap<Integer, b> f36039b;

    /* JADX INFO: renamed from: c */
    private ArrayList<b> f36040c;

    /* JADX INFO: renamed from: d */
    private final LinkedHashMap<Integer, C7500i> f36041d;

    private C7499h() {
        this.f36039b = new HashMap<>();
        this.f36040c = new ArrayList<>();
        this.f36041d = new LinkedHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C7495d> m39767a() {
        ArrayList<C7495d> arrayList = new ArrayList<>();
        C7500i c7500i = this.f36041d.get(11);
        if (c7500i != null) {
            Iterator<T> it = c7500i.m39779a().iterator();
            while (it.hasNext()) {
                arrayList.addAll(((C7497f) it.next()).m39693e());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C7500i> m39768b() {
        ArrayList<C7500i> arrayList = new ArrayList<>();
        for (Map.Entry<Integer, C7500i> entry : this.f36041d.entrySet()) {
            if (!entry.getValue().m39787e()) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C7495d> m39769c() {
        ArrayList<C7495d> arrayList = new ArrayList<>();
        C7500i c7500i = this.f36041d.get(10);
        if (c7500i != null) {
            Iterator<T> it = c7500i.m39779a().iterator();
            while (it.hasNext()) {
                arrayList.addAll(((C7497f) it.next()).m39693e());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<C7495d> m39770d() {
        ArrayList<C7495d> arrayList = new ArrayList<>();
        C7500i c7500i = this.f36041d.get(0);
        if (c7500i != null) {
            Iterator<T> it = c7500i.m39779a().iterator();
            while (it.hasNext()) {
                arrayList.addAll(((C7497f) it.next()).m39693e());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f36042a;

        /* JADX INFO: renamed from: b */
        private yellow_tips_t f36043b;

        /* JADX INFO: renamed from: c */
        private yellow_tips_t f36044c;

        public b(int i10) {
            this.f36042a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final yellow_tips_t m39774a() {
            return this.f36043b;
        }

        /* JADX INFO: renamed from: b */
        public final yellow_tips_t m39776b() {
            return this.f36044c;
        }

        /* JADX INFO: renamed from: c */
        public final int m39778c() {
            return this.f36042a;
        }

        /* JADX INFO: renamed from: a */
        public final void m39775a(yellow_tips_t yellow_tips_tVar) {
            this.f36043b = yellow_tips_tVar;
        }

        /* JADX INFO: renamed from: b */
        public final void m39777b(yellow_tips_t yellow_tips_tVar) {
            this.f36044c = yellow_tips_tVar;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7499h m39773a(String str, cloud_yellow_tips_t cloud_yellow_tips_tVar, cloud_yellow_tips_t cloud_yellow_tips_tVar2) {
            List<yellow_tips_t> cloudYellowTipsList;
            List<yellow_tips_t> cloudYellowTipsList2;
            C7499h c7499h = new C7499h(null);
            c7499h.f36038a = str;
            if (cloud_yellow_tips_tVar != null && (cloudYellowTipsList2 = cloud_yellow_tips_tVar.getCloudYellowTipsList()) != null) {
                for (yellow_tips_t yellow_tips_tVar : cloudYellowTipsList2) {
                    c7499h.m39761a(yellow_tips_tVar.getTipsType()).m39775a(yellow_tips_tVar);
                }
            }
            if (cloud_yellow_tips_tVar2 != null && (cloudYellowTipsList = cloud_yellow_tips_tVar2.getCloudYellowTipsList()) != null) {
                for (yellow_tips_t yellow_tips_tVar2 : cloudYellowTipsList) {
                    c7499h.m39761a(yellow_tips_tVar2.getTipsType()).m39777b(yellow_tips_tVar2);
                }
            }
            C20807v.m97739z(c7499h.f36040c, new Comparator() { // from class: com.baidu.navisdk.yellowtipdata.model.data.j
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C7499h.a.m39771a((C7499h.b) obj, (C7499h.b) obj2);
                }
            });
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("YellowTipDataParse", "parseYellowRouteData --> routeMd5 = " + c7499h.f36038a + ", onRouteYellowData = " + cloud_yellow_tips_tVar + ", outRouteYellowData = " + cloud_yellow_tips_tVar2);
            }
            for (b bVar : c7499h.f36040c) {
                C7500i c7500iM39790a = C7500i.f36045f.m39790a(c7499h.f36038a, bVar.m39774a(), bVar.m39776b());
                if (c7500iM39790a.m39779a().size() > 0) {
                    c7499h.f36041d.put(Integer.valueOf(c7500iM39790a.m39786d()), c7500iM39790a);
                }
            }
            return c7499h;
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final int m39771a(b bVar, b bVar2) {
            return bVar.m39778c() - bVar2.m39778c();
        }
    }

    public /* synthetic */ C7499h(C15509j c15509j) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final b m39761a(int i10) {
        b bVar = this.f36039b.get(Integer.valueOf(i10));
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(i10);
        this.f36039b.put(Integer.valueOf(i10), bVar2);
        this.f36040c.add(bVar2);
        return bVar2;
    }
}
