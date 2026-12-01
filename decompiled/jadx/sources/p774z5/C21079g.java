package p774z5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p387i6.RunnableC14493b;
import p748y5.AbstractC20542j;
import p748y5.AbstractC20549q;
import p748y5.AbstractC20552t;
import p748y5.EnumC20536d;
import p748y5.InterfaceC20545m;

/* JADX INFO: renamed from: z5.g */
/* JADX INFO: loaded from: classes.dex */
public class C21079g extends AbstractC20549q {

    /* JADX INFO: renamed from: j */
    public static final String f102429j = AbstractC20542j.m96938f("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    public final C21081i f102430a;

    /* JADX INFO: renamed from: b */
    public final String f102431b;

    /* JADX INFO: renamed from: c */
    public final EnumC20536d f102432c;

    /* JADX INFO: renamed from: d */
    public final List<? extends AbstractC20552t> f102433d;

    /* JADX INFO: renamed from: e */
    public final List<String> f102434e;

    /* JADX INFO: renamed from: f */
    public final List<String> f102435f;

    /* JADX INFO: renamed from: g */
    public final List<C21079g> f102436g;

    /* JADX INFO: renamed from: h */
    public boolean f102437h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20545m f102438i;

    public C21079g(C21081i c21081i, String str, EnumC20536d enumC20536d, List<? extends AbstractC20552t> list, List<C21079g> list2) {
        this.f102430a = c21081i;
        this.f102431b = str;
        this.f102432c = enumC20536d;
        this.f102433d = list;
        this.f102436g = list2;
        this.f102434e = new ArrayList(list.size());
        this.f102435f = new ArrayList();
        if (list2 != null) {
            Iterator<C21079g> it = list2.iterator();
            while (it.hasNext()) {
                this.f102435f.addAll(it.next().f102435f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strM96958a = list.get(i10).m96958a();
            this.f102434e.add(strM96958a);
            this.f102435f.add(strM96958a);
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m98442i(C21079g c21079g, Set<String> set) {
        set.addAll(c21079g.m98446c());
        Set<String> setM98443l = m98443l(c21079g);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setM98443l.contains(it.next())) {
                return true;
            }
        }
        List<C21079g> listM98448e = c21079g.m98448e();
        if (listM98448e != null && !listM98448e.isEmpty()) {
            Iterator<C21079g> it2 = listM98448e.iterator();
            while (it2.hasNext()) {
                if (m98442i(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c21079g.m98446c());
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static Set<String> m98443l(C21079g c21079g) {
        HashSet hashSet = new HashSet();
        List<C21079g> listM98448e = c21079g.m98448e();
        if (listM98448e != null && !listM98448e.isEmpty()) {
            Iterator<C21079g> it = listM98448e.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().m98446c());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC20545m m98444a() {
        if (this.f102437h) {
            AbstractC20542j.m96936c().mo96943h(f102429j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f102434e)), new Throwable[0]);
        } else {
            RunnableC14493b runnableC14493b = new RunnableC14493b(this);
            this.f102430a.m98471p().mo78890b(runnableC14493b);
            this.f102438i = runnableC14493b.m75829d();
        }
        return this.f102438i;
    }

    /* JADX INFO: renamed from: b */
    public EnumC20536d m98445b() {
        return this.f102432c;
    }

    /* JADX INFO: renamed from: c */
    public List<String> m98446c() {
        return this.f102434e;
    }

    /* JADX INFO: renamed from: d */
    public String m98447d() {
        return this.f102431b;
    }

    /* JADX INFO: renamed from: e */
    public List<C21079g> m98448e() {
        return this.f102436g;
    }

    /* JADX INFO: renamed from: f */
    public List<? extends AbstractC20552t> m98449f() {
        return this.f102433d;
    }

    /* JADX INFO: renamed from: g */
    public C21081i m98450g() {
        return this.f102430a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m98451h() {
        return m98442i(this, new HashSet());
    }

    /* JADX INFO: renamed from: j */
    public boolean m98452j() {
        return this.f102437h;
    }

    /* JADX INFO: renamed from: k */
    public void m98453k() {
        this.f102437h = true;
    }

    public C21079g(C21081i c21081i, List<? extends AbstractC20552t> list) {
        this(c21081i, null, EnumC20536d.KEEP, list, null);
    }
}
