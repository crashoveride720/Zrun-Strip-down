package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.viewpager2.widget.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1276b extends ViewPager2.AbstractC1269i {

    /* JADX INFO: renamed from: a */
    public final List<ViewPager2.AbstractC1269i> f5954a;

    public C1276b(int i10) {
        this.f5954a = new ArrayList(i10);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
    /* JADX INFO: renamed from: a */
    public void mo6740a(int i10) {
        try {
            Iterator<ViewPager2.AbstractC1269i> it = this.f5954a.iterator();
            while (it.hasNext()) {
                it.next().mo6740a(i10);
            }
        } catch (ConcurrentModificationException e10) {
            m6773f(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
    /* JADX INFO: renamed from: b */
    public void mo6761b(int i10, float f10, int i11) {
        try {
            Iterator<ViewPager2.AbstractC1269i> it = this.f5954a.iterator();
            while (it.hasNext()) {
                it.next().mo6761b(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            m6773f(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
    /* JADX INFO: renamed from: c */
    public void mo6741c(int i10) {
        try {
            Iterator<ViewPager2.AbstractC1269i> it = this.f5954a.iterator();
            while (it.hasNext()) {
                it.next().mo6741c(i10);
            }
        } catch (ConcurrentModificationException e10) {
            m6773f(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6771d(ViewPager2.AbstractC1269i abstractC1269i) {
        this.f5954a.add(abstractC1269i);
    }

    /* JADX INFO: renamed from: e */
    public void m6772e(ViewPager2.AbstractC1269i abstractC1269i) {
        this.f5954a.remove(abstractC1269i);
    }

    /* JADX INFO: renamed from: f */
    public final void m6773f(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
