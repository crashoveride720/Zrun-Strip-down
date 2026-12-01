package com.baidu.navisdk.routetab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes2.dex */
public class MultiTabHorizontalScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a */
    private InterfaceC6415a f29576a;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView$a */
    public interface InterfaceC6415a {
        /* JADX INFO: renamed from: a */
        void mo31261a();

        /* JADX INFO: renamed from: b */
        void mo31262b();

        /* JADX INFO: renamed from: c */
        void mo31263c();
    }

    public MultiTabHorizontalScrollView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        if (this.f29576a != null) {
            if (getScrollX() == 0) {
                this.f29576a.mo31263c();
                return;
            }
            View childAt = getChildAt(0);
            if (childAt == null || childAt.getMeasuredWidth() != getScrollX() + getWidth()) {
                this.f29576a.mo31261a();
            } else {
                this.f29576a.mo31262b();
            }
        }
    }

    public void setOnScrollChangeListener(InterfaceC6415a interfaceC6415a) {
        this.f29576a = interfaceC6415a;
    }

    public MultiTabHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
