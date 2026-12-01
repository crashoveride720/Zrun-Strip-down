package com.baidu.nplatform.comapi.map.gesture.opt;

import android.util.Pair;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.nplatform.comapi.map.gesture.C7534a;
import com.baidu.nplatform.comapi.map.gesture.C7536c;
import com.baidu.nplatform.comapi.map.gesture.detector.C7538b;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.opt.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7540b implements C7538b.a {

    /* JADX INFO: renamed from: a */
    private LinkedList<C7534a.a> f36272a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    private C7536c f36273b;

    /* JADX INFO: renamed from: c */
    private ViewOnKeyListenerC7547l f36274c;

    /* JADX INFO: renamed from: d */
    private boolean f36275d;

    /* JADX INFO: renamed from: e */
    private AbstractC7539a f36276e;

    /* JADX INFO: renamed from: f */
    private int f36277f;

    public C7540b(ViewOnKeyListenerC7547l viewOnKeyListenerC7547l) {
        C7536c c7536c = new C7536c();
        this.f36273b = c7536c;
        this.f36275d = false;
        this.f36274c = viewOnKeyListenerC7547l;
        this.f36277f = c7536c.f36259c / 3;
    }

    /* JADX INFO: renamed from: a */
    private boolean m39983a() {
        this.f36275d = true;
        Iterator<C7534a.a> it = this.f36272a.iterator();
        while (it.hasNext()) {
            if (C7534a.d.m39960a(C7534a.f36241a.m39959c(), it.next().m39959c()) > 45.0d) {
                return false;
            }
        }
        Pair<C7534a.d, C7534a.d> pairM39967c = this.f36273b.m39967c();
        C7534a.d dVar = (C7534a.d) pairM39967c.first;
        C7534a.d dVar2 = (C7534a.d) pairM39967c.second;
        boolean z10 = Math.abs(dVar.f36251b) > ((double) this.f36277f) && Math.abs(dVar2.f36251b) > ((double) this.f36277f);
        C7534a.a first = this.f36272a.getFirst();
        C7534a.a last = this.f36272a.getLast();
        C7534a.a aVar = new C7534a.a(last.f36243a, first.f36243a);
        C7534a.a aVar2 = new C7534a.a(last.f36244b, first.f36244b);
        C7534a.d dVarM39959c = aVar.m39959c();
        C7534a.a aVar3 = C7534a.f36242b;
        int iM39960a = (int) C7534a.d.m39960a(dVarM39959c, aVar3.m39959c());
        int iM39960a2 = (int) C7534a.d.m39960a(aVar2.m39959c(), aVar3.m39959c());
        if (dVar.f36251b > 0.0d && dVar2.f36251b > 0.0d) {
            iM39960a += 180;
            iM39960a2 += 180;
        }
        return z10 && (Math.abs(iM39960a) < 40 && Math.abs(iM39960a2) < 40);
    }

    /* JADX INFO: renamed from: d */
    private void m39984d(C7538b c7538b) {
        this.f36276e.mo39980a(c7538b);
        C7541c c7541c = new C7541c(this.f36274c);
        this.f36276e = c7541c;
        c7541c.mo39981b(c7538b);
    }

    /* JADX INFO: renamed from: e */
    private void m39985e(C7538b c7538b) {
        if (this.f36272a.size() < 5) {
            this.f36272a.addLast(c7538b.f36266c);
            this.f36273b.m39965a(c7538b.f36267d);
        } else if (!this.f36275d && this.f36272a.size() == 5 && m39983a()) {
            m39984d(c7538b);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.detector.C7538b.a
    /* JADX INFO: renamed from: b */
    public boolean mo39978b(C7538b c7538b) {
        m39985e(c7538b);
        if (this.f36272a.size() == 1) {
            this.f36276e.mo39981b(c7538b);
        }
        this.f36276e.mo39982c(c7538b);
        return true;
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.detector.C7538b.a
    /* JADX INFO: renamed from: c */
    public boolean mo39979c(C7538b c7538b) {
        this.f36273b.m39964a();
        this.f36276e.mo39980a(c7538b);
        return true;
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.detector.C7538b.a
    /* JADX INFO: renamed from: a */
    public boolean mo39977a(C7538b c7538b) {
        this.f36272a.clear();
        this.f36273b.m39966b();
        this.f36276e = new C7542d(this.f36274c);
        this.f36275d = false;
        return true;
    }
}
