package androidx.coordinatorlayout.widget;

import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p490n6.C16412h0;
import p630t1.C18592f;
import p630t1.InterfaceC18591e;
import p743y0.C20374l;

/* JADX INFO: renamed from: androidx.coordinatorlayout.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0740a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18591e<ArrayList<T>> f3670a = new C18592f(10);

    /* JADX INFO: renamed from: b */
    public final C20374l<T, ArrayList<T>> f3671b = new C20374l<>();

    /* JADX INFO: renamed from: c */
    public final ArrayList<T> f3672c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final HashSet<T> f3673d = new HashSet<>();

    /* JADX INFO: renamed from: a */
    public void m3754a(T t10, T t11) {
        if (!this.f3671b.containsKey(t10) || !this.f3671b.containsKey(t11)) {
            C16412h0.m82600a("All nodes must be present in the graph before being added as an edge");
            return;
        }
        ArrayList<T> arrayListM3759f = this.f3671b.get(t10);
        if (arrayListM3759f == null) {
            arrayListM3759f = m3759f();
            this.f3671b.put(t10, arrayListM3759f);
        }
        arrayListM3759f.add(t11);
    }

    /* JADX INFO: renamed from: b */
    public void m3755b(T t10) {
        if (this.f3671b.containsKey(t10)) {
            return;
        }
        this.f3671b.put(t10, null);
    }

    /* JADX INFO: renamed from: c */
    public void m3756c() {
        int size = this.f3671b.size();
        int i10 = 0;
        while (true) {
            C20374l<T, ArrayList<T>> c20374l = this.f3671b;
            if (i10 >= size) {
                c20374l.clear();
                return;
            }
            ArrayList<T> arrayListM96047l = c20374l.m96047l(i10);
            if (arrayListM96047l != null) {
                m3765l(arrayListM96047l);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m3757d(T t10) {
        return this.f3671b.containsKey(t10);
    }

    /* JADX INFO: renamed from: e */
    public final void m3758e(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t10)) {
            return;
        }
        if (hashSet.contains(t10)) {
            C3552j.m15396a("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(t10);
        ArrayList<T> arrayList2 = this.f3671b.get(t10);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                m3758e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t10);
        arrayList.add(t10);
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList<T> m3759f() {
        ArrayList<T> arrayListMo75879b = this.f3670a.mo75879b();
        return arrayListMo75879b == null ? new ArrayList<>() : arrayListMo75879b;
    }

    /* JADX INFO: renamed from: g */
    public List<T> m3760g(T t10) {
        ArrayList<T> arrayListM3761h = m3761h(t10);
        if (arrayListM3761h == null) {
            return null;
        }
        return new ArrayList(arrayListM3761h);
    }

    /* JADX INFO: renamed from: h */
    public ArrayList<T> m3761h(T t10) {
        return this.f3671b.get(t10);
    }

    /* JADX INFO: renamed from: i */
    public List<T> m3762i(T t10) {
        int size = this.f3671b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListM96047l = this.f3671b.m96047l(i10);
            if (arrayListM96047l != null && arrayListM96047l.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f3671b.m96046f(i10));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public ArrayList<T> m3763j() {
        this.f3672c.clear();
        this.f3673d.clear();
        int size = this.f3671b.size();
        for (int i10 = 0; i10 < size; i10++) {
            m3758e(this.f3671b.m96046f(i10), this.f3672c, this.f3673d);
        }
        return this.f3672c;
    }

    /* JADX INFO: renamed from: k */
    public boolean m3764k(T t10) {
        int size = this.f3671b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListM96047l = this.f3671b.m96047l(i10);
            if (arrayListM96047l != null && arrayListM96047l.contains(t10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m3765l(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f3670a.mo75878a(arrayList);
    }
}
