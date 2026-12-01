package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.it */
/* JADX INFO: loaded from: classes.dex */
public final class C3224it {

    /* JADX INFO: renamed from: zh */
    private C3216im f15281zh;

    /* JADX INFO: renamed from: zi */
    private ArrayList<C3213ij> f15282zi;

    /* JADX INFO: renamed from: zj */
    private int f15283zj;

    /* JADX INFO: renamed from: zk */
    private int f15284zk;

    /* JADX INFO: renamed from: zl */
    private boolean f15285zl;

    /* JADX INFO: renamed from: zm */
    private List<String> f15286zm;

    /* JADX INFO: renamed from: zn */
    private a f15287zn;

    /* JADX INFO: renamed from: com.baidu.ar.it$a */
    public interface a {
        /* JADX INFO: renamed from: M */
        void mo14171M(int i10);
    }

    public C3224it(C3216im c3216im, int i10, int i11) {
        this.f15281zh = c3216im;
        i10 = i10 <= 0 ? 20 : i10;
        this.f15283zj = i10;
        this.f15284zk = i11 < i10 ? i10 : i11;
        this.f15282zi = new ArrayList<>(this.f15283zj);
        this.f15285zl = false;
        this.f15286zm = null;
        this.f15287zn = null;
    }

    /* JADX INFO: renamed from: m */
    private boolean m14212m(C3213ij c3213ij) {
        return m14215bK(c3213ij.m14159fS());
    }

    /* JADX INFO: renamed from: a */
    public void m14213a(a aVar) {
        this.f15287zn = aVar;
    }

    /* JADX INFO: renamed from: bJ */
    public boolean m14214bJ(String str) {
        return !this.f15285zl || m14215bK(str);
    }

    /* JADX INFO: renamed from: bK */
    public boolean m14215bK(String str) {
        List<String> list = this.f15286zm;
        return list != null && list.contains(str);
    }

    /* JADX INFO: renamed from: gb */
    public int m14216gb() {
        int size = this.f15282zi.size();
        if (size > 0) {
            synchronized (this.f15281zh) {
                this.f15281zh.addAll(this.f15282zi);
            }
            this.f15282zi.clear();
            a aVar = this.f15287zn;
            if (aVar != null) {
                aVar.mo14171M(size);
                return size;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: j */
    public void m14217j(List<String> list) {
        ArrayList<C3213ij> arrayList;
        this.f15286zm = list;
        this.f15285zl = true;
        if (this.f15282zi.isEmpty()) {
            return;
        }
        List<String> list2 = this.f15286zm;
        if (list2 == null || list2.isEmpty()) {
            this.f15282zi.clear();
            return;
        }
        int size = this.f15282zi.size() - 1;
        while (true) {
            arrayList = this.f15282zi;
            if (size < 0) {
                break;
            }
            if (!this.f15286zm.contains(arrayList.get(size).m14159fS())) {
                this.f15286zm.remove(size);
            }
            size--;
        }
        if (arrayList.size() >= this.f15283zj) {
            m14216gb();
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m14218n(C3213ij c3213ij) {
        if (!this.f15285zl) {
            if (this.f15282zi.size() >= this.f15284zk) {
                return false;
            }
            this.f15282zi.add(c3213ij);
            return true;
        }
        if (!m14212m(c3213ij)) {
            return false;
        }
        this.f15282zi.add(c3213ij);
        if (this.f15282zi.size() >= this.f15283zj) {
            m14216gb();
        }
        return true;
    }
}
