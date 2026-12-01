package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import com.baidu.p055ar.C3050d0;
import com.google.android.material.R$id;
import com.google.android.material.internal.C10412w;
import java.util.Calendar;
import p630t1.C18590d;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a */
    public final Calendar f62761a;

    /* JADX INFO: renamed from: b */
    public final boolean f62762b;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    public class C10345a extends C0750a {
        public C10345a() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91989i0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f62761a = C10372u.m60447n();
        if (C10363l.m60391z(getContext())) {
            setNextFocusLeftId(R$id.cancel_button);
            setNextFocusRightId(R$id.confirm_button);
        }
        this.f62762b = C10363l.m60380B(getContext());
        C0762c1.m4019o0(this, new C10345a());
    }

    /* JADX INFO: renamed from: d */
    public static int m60302d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m60303e(Long l10, Long l11, Long l12, Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m60304a(int i10, Rect rect) {
        if (i10 == 33) {
            setSelection(getAdapter().m60418m());
        } else if (i10 == 130) {
            setSelection(getAdapter().m60407b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C10366o getAdapter() {
        return (C10366o) super.getAdapter();
    }

    /* JADX INFO: renamed from: c */
    public final View m60306c(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iM60406a;
        int iM60302d;
        int iM60406a2;
        int iM60302d2;
        int width;
        int i10;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C10366o adapter = materialCalendarGridView.getAdapter();
        DateSelector<?> dateSelector = adapter.f62901b;
        C10353b c10353b = adapter.f62903d;
        int iMax = Math.max(adapter.m60407b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.m60418m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        for (C18590d<Long, Long> c18590d : dateSelector.getSelectedRanges()) {
            Long l10 = c18590d.f94413a;
            if (l10 == null) {
                materialCalendarGridView = this;
            } else if (c18590d.f94414b != null) {
                Long l11 = l10;
                long jLongValue = l11.longValue();
                Long l12 = c18590d.f94414b;
                long jLongValue2 = l12.longValue();
                if (!m60303e(item, item2, l11, l12)) {
                    boolean zM60789h = C10412w.m60789h(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iM60302d = adapter.m60413h(iMax) ? 0 : !zM60789h ? materialCalendarGridView.m60306c(iMax - 1).getRight() : materialCalendarGridView.m60306c(iMax - 1).getLeft();
                        iM60406a = iMax;
                    } else {
                        materialCalendarGridView.f62761a.setTimeInMillis(jLongValue);
                        iM60406a = adapter.m60406a(materialCalendarGridView.f62761a.get(5));
                        iM60302d = m60302d(materialCalendarGridView.m60306c(iM60406a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iM60302d2 = adapter.m60414i(iMin) ? materialCalendarGridView.getWidth() : !zM60789h ? materialCalendarGridView.m60306c(iMin).getRight() : materialCalendarGridView.m60306c(iMin).getLeft();
                        iM60406a2 = iMin;
                    } else {
                        materialCalendarGridView.f62761a.setTimeInMillis(jLongValue2);
                        iM60406a2 = adapter.m60406a(materialCalendarGridView.f62761a.get(5));
                        iM60302d2 = m60302d(materialCalendarGridView.m60306c(iM60406a2));
                    }
                    int itemId = (int) adapter.getItemId(iM60406a);
                    int i11 = iMax;
                    int i12 = iMin;
                    int itemId2 = (int) adapter.getItemId(iM60406a2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewM60306c = materialCalendarGridView.m60306c(numColumns);
                        int top = viewM60306c.getTop() + c10353b.f62788a.m60328c();
                        C10366o c10366o = adapter;
                        int bottom = viewM60306c.getBottom() - c10353b.f62788a.m60327b();
                        if (zM60789h) {
                            int i13 = iM60406a2 > numColumns2 ? 0 : iM60302d2;
                            width = numColumns > iM60406a ? getWidth() : iM60302d;
                            i10 = i13;
                        } else {
                            i10 = numColumns > iM60406a ? 0 : iM60302d;
                            width = iM60406a2 > numColumns2 ? getWidth() : iM60302d2;
                        }
                        canvas.drawRect(i10, top, width, bottom, c10353b.f62795h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = c10366o;
                    }
                    materialCalendarGridView = this;
                    iMax = i11;
                    iMin = i12;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            m60304a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m60407b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().m60407b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f62762b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof C10366o) {
            super.setAdapter(listAdapter);
        } else {
            C3050d0.m13405a("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), C10366o.class.getCanonicalName()});
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter().m60407b()) {
            super.setSelection(getAdapter().m60407b());
        } else {
            super.setSelection(i10);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
