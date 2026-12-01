package com.baidu.navisdk.p159ui.chargelist.model;

import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.chargestation.C4877a;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.chargestation.C4879c;
import com.baidu.navisdk.model.datastruct.chargestation.C4881e;
import com.baidu.navisdk.model.datastruct.chargestation.C4882f;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6659a;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6661c;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.model.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6674a {

    /* JADX INFO: renamed from: b */
    private boolean f31569b;

    /* JADX INFO: renamed from: d */
    private int f31571d;

    /* JADX INFO: renamed from: e */
    private int f31572e;

    /* JADX INFO: renamed from: f */
    private ArrayList<AbstractC4903i> f31573f;

    /* JADX INFO: renamed from: g */
    private boolean f31574g;

    /* JADX INFO: renamed from: h */
    private Set<Integer> f31575h;

    /* JADX INFO: renamed from: i */
    private AbstractC4903i f31576i;

    /* JADX INFO: renamed from: j */
    private b f31577j;

    /* JADX INFO: renamed from: k */
    private C4881e f31578k;

    /* JADX INFO: renamed from: l */
    private C4881e f31579l;

    /* JADX INFO: renamed from: v */
    private final C1014a0<Boolean> f31589v;

    /* JADX INFO: renamed from: w */
    private final C1014a0<Boolean> f31590w;

    /* JADX INFO: renamed from: a */
    private int f31568a = 1;

    /* JADX INFO: renamed from: c */
    private int f31570c = 15;

    /* JADX INFO: renamed from: m */
    private final LinkedHashMap<Integer, b> f31580m = new LinkedHashMap<>();

    /* JADX INFO: renamed from: n */
    private final HashMap<String, AbstractC4903i> f31581n = new HashMap<>();

    /* JADX INFO: renamed from: o */
    private final ArrayList<String> f31582o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    private Set<AbstractC4903i> f31583p = new HashSet();

    /* JADX INFO: renamed from: q */
    private Set<AbstractC4903i> f31584q = new HashSet();

    /* JADX INFO: renamed from: r */
    private final C1014a0<C4881e> f31585r = new C1014a0<>();

    /* JADX INFO: renamed from: s */
    private final C1014a0<c> f31586s = new C1014a0<>();

    /* JADX INFO: renamed from: t */
    private final C1014a0<ArrayList<AbstractC4903i>> f31587t = new C1014a0<>();

    /* JADX INFO: renamed from: u */
    private final C1014a0<Integer> f31588u = new C1014a0<>(0);

    static {
        new a(null);
    }

    public C6674a() {
        Boolean bool = Boolean.FALSE;
        this.f31589v = new C1014a0<>(bool);
        this.f31590w = new C1014a0<>(bool);
    }

    /* JADX INFO: renamed from: a */
    private final void m33648a(C4882f c4882f, int i10) {
        int i11;
        int i12;
        C6661c c6661c;
        int iM33649d;
        int i13;
        this.f31572e = this.f31571d;
        int i14 = 0;
        int i15 = 0;
        for (Object obj : c4882f.m22208e()) {
            int i16 = i14 + 1;
            if (i14 < 0) {
                C20803r.m97734u();
            }
            int i17 = 1;
            if (obj instanceof C4878b) {
                if (i10 < 0 || i10 <= ((C4878b) obj).m22069a()) {
                    C4878b c4878b = (C4878b) obj;
                    C4879c c4879cM22200a = c4882f.m22200a(c4878b.m22104r());
                    ArrayList<C4878b> arrayListM22186c = c4879cM22200a != null ? c4879cM22200a.m22186c() : null;
                    int size = arrayListM22186c != null ? arrayListM22186c.size() : 0;
                    ArrayList arrayList = new ArrayList();
                    int iM33647a = m33647a(c4878b);
                    if (arrayListM22186c != null) {
                        int i18 = 0;
                        for (Object obj2 : arrayListM22186c) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                C20803r.m97734u();
                            }
                            C4878b c4878b2 = (C4878b) obj2;
                            if (c4878b2.m22105s()) {
                                i13 = -1;
                                this.f31572e--;
                                String strM22104r = c4878b2.m22104r();
                                if (strM22104r != null && strM22104r.length() != 0) {
                                    ArrayList<String> arrayList2 = this.f31582o;
                                    String strM22104r2 = c4878b2.m22104r();
                                    strM22104r2.getClass();
                                    arrayList2.add(strM22104r2);
                                }
                            } else {
                                i13 = -1;
                            }
                            C4878b c4878b3 = c4878b;
                            ArrayList arrayList3 = arrayList;
                            C6662d c6662d = new C6662d(i14, (c4878b2.m22108v() ? 1 : 0) ^ i17, size > i17 ? i18 == 0 ? i17 : 2 : 0, iM33647a, c4878b2.m22069a() - i10, c4878b.m22108v() ? i15 : i13, c4878b2);
                            arrayList3.add(c6662d);
                            this.f31581n.put(c6662d.m22366f(), c6662d);
                            size = size;
                            arrayList = arrayList3;
                            i18 = i19;
                            c4878b = c4878b3;
                            i17 = i17;
                        }
                    }
                    C4878b c4878b4 = c4878b;
                    int i20 = size;
                    ArrayList arrayList4 = arrayList;
                    if (i20 > i17) {
                        C6661c c6661c2 = new C6661c(i14, iM33647a, i20 - 1);
                        this.f31581n.put(c6661c2.m22366f(), c6661c2);
                        c6661c = c6661c2;
                    } else {
                        c6661c = null;
                    }
                    if (arrayList4.size() > 0 && (iM33649d = m33649d(((AbstractC4903i) arrayList4.get(0)).mo22364d())) > -1) {
                        this.f31580m.put(Integer.valueOf(i14), new b(iM33649d, i14, arrayList4, c6661c));
                    }
                    if (c4878b4.m22108v()) {
                        i15++;
                    }
                }
            } else if ((obj instanceof C4877a) && this.f31568a != 2 && (i10 < 0 || i10 <= ((C4877a) obj).m22058b())) {
                ArrayList arrayList5 = new ArrayList();
                C4877a c4877a = (C4877a) obj;
                if (c4877a.m22066f() == 1) {
                    i12 = 3;
                    i11 = 1;
                } else if (c4877a.m22066f() == 2) {
                    i11 = 2;
                    i12 = 2;
                } else {
                    i11 = 1;
                    i12 = -1;
                }
                int iM33649d2 = m33649d(i12);
                if (iM33649d2 > -1) {
                    C6659a c6659a = new C6659a(i14, i12, i11, c4877a.m22058b() - i10, c4877a);
                    arrayList5.add(c6659a);
                    this.f31581n.put(c6659a.m22366f(), c6659a);
                    this.f31580m.put(Integer.valueOf(i14), new b(iM33649d2, i14, arrayList5, null));
                }
            }
            i14 = i16;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38107a("ChargeListModel", "convertListData", "groupMap", this.f31580m);
        }
    }

    /* JADX INFO: renamed from: d */
    private final int m33649d(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    return -1;
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    private final void m33650l() {
        Iterator<Map.Entry<Integer, b>> it = this.f31580m.entrySet().iterator();
        ArrayList<AbstractC4903i> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        int size = 0;
        while (it.hasNext()) {
            b value = it.next().getValue();
            ArrayList<String> arrayListM33678d = value.m33678d();
            arrayList2.addAll(arrayListM33678d);
            size += arrayListM33678d.size();
            arrayList.addAll(value.m33674a(this.f31574g, this.f31575h));
        }
        this.f31573f = arrayList;
        this.f31587t.postValue(arrayList);
        this.f31588u.postValue(Integer.valueOf(size));
        this.f31589v.postValue(Boolean.valueOf(!C15526s.m79938b(arrayList2.toString(), this.f31582o.toString())));
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19985b(this.f31573f);
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38106a("ChargeListModel", "updateListData", "chargeList", arrayList);
            enumC7268i.m38122e("ChargeListModel", "updateListData ");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33662b(boolean z10) {
        this.f31569b = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m33664c(int i10) {
        this.f31568a = i10;
    }

    /* JADX INFO: renamed from: e */
    public final Set<Integer> m33666e() {
        return this.f31575h;
    }

    /* JADX INFO: renamed from: f */
    public final C1014a0<Integer> m33667f() {
        return this.f31588u;
    }

    /* JADX INFO: renamed from: g */
    public final C1014a0<c> m33668g() {
        return this.f31586s;
    }

    /* JADX INFO: renamed from: h */
    public final int m33669h() {
        return this.f31568a;
    }

    /* JADX INFO: renamed from: i */
    public final C1014a0<C4881e> m33670i() {
        return this.f31585r;
    }

    /* JADX INFO: renamed from: j */
    public final C1014a0<Boolean> m33671j() {
        return this.f31590w;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m33672k() {
        return this.f31569b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.model.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33661b(int i10) {
        this.f31570c = i10;
    }

    /* JADX INFO: renamed from: c */
    public final C1014a0<ArrayList<AbstractC4903i>> m33663c() {
        return this.f31587t;
    }

    /* JADX INFO: renamed from: b */
    public final Set<AbstractC4903i> m33660b() {
        return this.f31584q;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.model.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final int f31596a;

        /* JADX INFO: renamed from: b */
        private boolean f31597b;

        public c(int i10) {
            this.f31596a = i10;
            this.f31597b = true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m33681a() {
            return this.f31597b;
        }

        /* JADX INFO: renamed from: b */
        public final int m33682b() {
            return this.f31596a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f31596a == ((c) obj).f31596a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f31596a);
        }

        public String toString() {
            return "SelectInfo(position=" + this.f31596a + ')';
        }

        public c(int i10, boolean z10) {
            this(i10);
            this.f31597b = z10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<Boolean> m33665d() {
        return this.f31589v;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.model.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f31591a;

        /* JADX INFO: renamed from: b */
        private int f31592b;

        /* JADX INFO: renamed from: c */
        private final ArrayList<AbstractC4903i> f31593c;

        /* JADX INFO: renamed from: d */
        private final C6661c f31594d;

        /* JADX INFO: renamed from: e */
        private boolean f31595e;

        public b(int i10, int i11, ArrayList<AbstractC4903i> arrayList, C6661c c6661c) {
            arrayList.getClass();
            this.f31591a = i10;
            this.f31592b = i11;
            this.f31593c = arrayList;
            this.f31594d = c6661c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final ArrayList<AbstractC4903i> m33674a(boolean z10, Set<Integer> set) {
            C4878b c4878bM33557j;
            if (this.f31593c.size() <= 0) {
                return new ArrayList<>();
            }
            if (!z10 && this.f31591a == 1) {
                return new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = set != null ? new HashSet(set) : null;
            if (hashSet == null || hashSet.isEmpty()) {
                arrayList.addAll(this.f31593c);
            } else if (hashSet.size() == 1 && hashSet.contains(0)) {
                arrayList.addAll(this.f31593c);
            } else {
                int i10 = this.f31591a;
                if (i10 == 1 || i10 == 0) {
                    hashSet.remove(0);
                    boolean zContains = hashSet.contains(1);
                    hashSet.remove(1);
                    boolean zIsEmpty = hashSet.isEmpty();
                    for (AbstractC4903i abstractC4903i : this.f31593c) {
                        if (abstractC4903i instanceof C6662d) {
                            if (zContains && (c4878bM33557j = ((C6662d) abstractC4903i).m33557j()) != null && !c4878bM33557j.m22109w()) {
                                abstractC4903i = null;
                            }
                            if (!zIsEmpty && abstractC4903i != null && !hashSet.contains(Integer.valueOf(((C6662d) abstractC4903i).m33557j().m22080c()))) {
                                abstractC4903i = null;
                            }
                            if (((C6662d) abstractC4903i) != null) {
                                arrayList.add(abstractC4903i);
                            }
                        }
                    }
                }
            }
            if (arrayList.size() <= 0) {
                return new ArrayList<>();
            }
            ArrayList<AbstractC4903i> arrayList2 = new ArrayList<>();
            int i11 = this.f31591a;
            if (i11 != 0 && i11 != 1) {
                arrayList2.addAll(arrayList);
                return arrayList2;
            }
            if (m33679e()) {
                arrayList2.addAll(arrayList);
            } else {
                arrayList2.add(arrayList.get(0));
            }
            C6661c c6661c = this.f31594d;
            if (c6661c != null) {
                arrayList2.add(c6661c);
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: b */
        public final int m33676b() {
            return this.f31592b;
        }

        /* JADX INFO: renamed from: c */
        public final C6661c m33677c() {
            return this.f31594d;
        }

        /* JADX INFO: renamed from: d */
        public final ArrayList<String> m33678d() {
            String strM22366f;
            ArrayList<AbstractC4903i> arrayList = this.f31593c;
            ArrayList<String> arrayList2 = new ArrayList<>();
            for (AbstractC4903i abstractC4903i : arrayList) {
                if ((abstractC4903i instanceof C6662d) && ((C6662d) abstractC4903i).m33568u() && (strM22366f = abstractC4903i.m22366f()) != null && strM22366f.length() != 0) {
                    String strM22366f2 = abstractC4903i.m22366f();
                    strM22366f2.getClass();
                    arrayList2.add(strM22366f2);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m33679e() {
            C6661c c6661c = this.f31594d;
            if (c6661c != null) {
                return c6661c.m33553i();
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m33680f() {
            return this.f31595e;
        }

        public String toString() {
            return "Group(groupType=" + this.f31591a + ", groupIndex=" + this.f31592b + ", isSelected=" + this.f31595e + "dataList=" + this.f31593c + ", more=" + this.f31594d + ", )";
        }

        /* JADX INFO: renamed from: a */
        public final void m33675a(boolean z10) {
            this.f31595e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList<AbstractC4903i> m33673a() {
            return this.f31593c;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Set<AbstractC4903i> m33652a() {
        return this.f31583p;
    }

    /* JADX INFO: renamed from: a */
    public final void m33654a(C4881e c4881e, C4881e c4881e2, String str, C4882f c4882f, int i10, boolean z10) {
        AbstractC4903i abstractC4903i;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "updateRouteCsData --> recData = " + c4881e + ", allData = " + c4881e2 + ", selectedUid = " + str + ", carAddDist = " + i10 + ", all = " + z10 + ", singleRouteCsData = " + c4882f);
        }
        this.f31578k = c4881e;
        this.f31579l = c4881e2;
        this.f31574g = z10;
        if (c4882f != null) {
            m33648a(c4882f, i10);
            if (str != null && (abstractC4903i = this.f31581n.get(str)) != null) {
                if (abstractC4903i.mo22364d() == 1 && !z10) {
                    this.f31574g = true;
                }
                m33657a(abstractC4903i, true);
            } else {
                m33650l();
            }
        } else {
            m33650l();
        }
        C1014a0<C4881e> c1014a0 = this.f31585r;
        if (z10) {
            c4881e = c4881e2;
        }
        c1014a0.postValue(c4881e);
        this.f31590w.postValue(Boolean.valueOf(this.f31574g));
    }

    /* JADX INFO: renamed from: a */
    public final void m33656a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "setAll --> all = " + z10);
        }
        this.f31574g = z10;
        b bVar = this.f31577j;
        if (bVar != null) {
            bVar.m33675a(false);
        }
        AbstractC4903i abstractC4903i = this.f31576i;
        if (abstractC4903i != null) {
            abstractC4903i.m22361a(false);
        }
        this.f31577j = null;
        this.f31576i = null;
        Iterator<Map.Entry<Integer, b>> it = this.f31580m.entrySet().iterator();
        while (it.hasNext()) {
            C6661c c6661cM33677c = it.next().getValue().m33677c();
            if (c6661cM33677c != null) {
                c6661cM33677c.m33551b(false);
            }
        }
        m33650l();
        this.f31585r.postValue(z10 ? this.f31579l : this.f31578k);
        this.f31590w.postValue(Boolean.valueOf(z10));
        this.f31586s.postValue(new c(0));
    }

    /* JADX INFO: renamed from: a */
    public final void m33655a(Set<Integer> set) {
        set.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "setFilter --> filterSet = " + set);
        }
        this.f31575h = set;
        b bVar = this.f31577j;
        if (bVar != null) {
            bVar.m33675a(false);
        }
        AbstractC4903i abstractC4903i = this.f31576i;
        if (abstractC4903i != null) {
            abstractC4903i.m22361a(false);
        }
        this.f31577j = null;
        this.f31576i = null;
        Iterator<Map.Entry<Integer, b>> it = this.f31580m.entrySet().iterator();
        while (it.hasNext()) {
            C6661c c6661cM33677c = it.next().getValue().m33677c();
            if (c6661cM33677c != null) {
                c6661cM33677c.m33551b(false);
            }
        }
        m33650l();
        this.f31586s.postValue(new c(0));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33658a(C6662d c6662d) {
        c6662d.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "pick --> stationWrapper = " + c6662d);
        }
        if (!c6662d.m33568u()) {
            Integer value = this.f31588u.getValue();
            if (value == null) {
                value = 0;
            }
            if (value.intValue() + this.f31572e >= this.f31570c) {
                return false;
            }
        }
        c6662d.m33554b(!c6662d.m33568u());
        Set<AbstractC4903i> setM97518G0 = C20771a0.m97518G0(this.f31583p);
        Set<AbstractC4903i> setM97518G1 = C20771a0.m97518G0(this.f31584q);
        setM97518G0.remove(c6662d);
        setM97518G1.remove(c6662d);
        if (c6662d.m33568u() != c6662d.m33567t()) {
            if (c6662d.m33568u()) {
                setM97518G0.add(c6662d);
            } else {
                setM97518G1.add(c6662d);
            }
        }
        this.f31583p = setM97518G0;
        this.f31584q = setM97518G1;
        m33650l();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33659a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "selectChargeFromClickMap --> selectedUid = " + str);
        }
        AbstractC4903i abstractC4903i = this.f31581n.get(str);
        if (abstractC4903i == null) {
            return false;
        }
        if (abstractC4903i.m22367g()) {
            return true;
        }
        return m33657a(abstractC4903i, true);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33657a(AbstractC4903i abstractC4903i, boolean z10) {
        ArrayList<AbstractC4903i> arrayList;
        C6661c c6661cM33677c;
        abstractC4903i.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "select --> needScrollToTop = " + z10 + ", chargeWrapper = " + abstractC4903i);
        }
        b bVar = this.f31580m.get(Integer.valueOf(abstractC4903i.mo22363c()));
        boolean zM22367g = abstractC4903i.m22367g();
        b bVar2 = this.f31577j;
        if (bVar2 != null) {
            bVar2.m33675a(false);
        }
        AbstractC4903i abstractC4903i2 = this.f31576i;
        if (abstractC4903i2 != null) {
            abstractC4903i2.m22361a(false);
        }
        if (bVar != null) {
            boolean z11 = !zM22367g;
            bVar.m33675a(z11);
            abstractC4903i.m22361a(z11);
            if (bVar.m33680f() && bVar.m33673a().indexOf(abstractC4903i) != 0 && (c6661cM33677c = bVar.m33677c()) != null) {
                c6661cM33677c.m33551b(true);
            }
        }
        if (abstractC4903i.m22367g()) {
            this.f31576i = abstractC4903i;
            this.f31577j = bVar;
        } else {
            this.f31576i = null;
            this.f31577j = null;
        }
        m33650l();
        if (abstractC4903i.m22367g() && z10 && (arrayList = this.f31573f) != null) {
            this.f31586s.postValue(new c(arrayList.indexOf(abstractC4903i)));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    /* JADX INFO: renamed from: a */
    public final AbstractC4903i m33651a(AbstractC4903i abstractC4903i) {
        ArrayList<AbstractC4903i> arrayList;
        abstractC4903i.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListModel", "expand --> chargeWrapper = " + abstractC4903i);
        }
        if (!(abstractC4903i instanceof C6661c)) {
            return null;
        }
        C6661c c6661c = (C6661c) abstractC4903i;
        c6661c.m33551b(!c6661c.m33553i());
        b bVar = this.f31580m.get(Integer.valueOf(abstractC4903i.mo22363c()));
        AbstractC4903i abstractC4903i2 = this.f31576i;
        if (c6661c.m33553i() || bVar == null || !C15526s.m79938b(bVar, this.f31577j) || abstractC4903i2 == null || !(abstractC4903i2 instanceof C6662d)) {
            abstractC4903i2 = null;
        } else {
            C6662d c6662d = (C6662d) abstractC4903i2;
            if (bVar.m33676b() != c6662d.mo22363c() || bVar.m33673a().indexOf(abstractC4903i2) <= 0) {
                abstractC4903i2 = null;
            } else {
                c6662d.m22361a(false);
                bVar.m33675a(false);
                this.f31576i = null;
                this.f31577j = null;
            }
        }
        m33650l();
        if (!c6661c.m33553i()) {
            ArrayList<AbstractC4903i> arrayListM33673a = bVar != null ? bVar.m33673a() : null;
            if ((arrayListM33673a != null ? arrayListM33673a.size() : 0) > 0 && (arrayList = this.f31573f) != null) {
                C1014a0<c> c1014a0 = this.f31586s;
                AbstractC4903i abstractC4903i3 = arrayListM33673a != null ? arrayListM33673a.get(0) : null;
                if (abstractC4903i3 == null) {
                    abstractC4903i3 = -1;
                }
                c1014a0.postValue(new c(C20771a0.m97537c0(arrayList, abstractC4903i3), false));
            }
        }
        return abstractC4903i2;
    }

    /* JADX INFO: renamed from: a */
    public final void m33653a(int i10) {
        this.f31571d = i10;
    }

    /* JADX INFO: renamed from: a */
    private final int m33647a(C4878b c4878b) {
        if (c4878b.m22099m() == 2) {
            return 1;
        }
        return !c4878b.m22108v() ? 3 : 0;
    }
}
