package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: renamed from: androidx.core.widget.f */
/* JADX INFO: loaded from: classes.dex */
public class C0869f extends AbstractViewOnTouchListenerC0864a {

    /* JADX INFO: renamed from: s */
    public final ListView f3891s;

    public C0869f(ListView listView) {
        super(listView);
        this.f3891s = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0864a
    /* JADX INFO: renamed from: a */
    public boolean mo4343a(int i10) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0864a
    /* JADX INFO: renamed from: b */
    public boolean mo4344b(int i10) {
        ListView listView = this.f3891s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0864a
    /* JADX INFO: renamed from: j */
    public void mo4350j(int i10, int i11) {
        this.f3891s.scrollListBy(i11);
    }
}
