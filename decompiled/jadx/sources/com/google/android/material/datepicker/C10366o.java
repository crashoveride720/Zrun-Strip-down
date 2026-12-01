package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import java.util.Collection;
import java.util.Iterator;
import p630t1.C18590d;

/* JADX INFO: renamed from: com.google.android.material.datepicker.o */
/* JADX INFO: loaded from: classes4.dex */
public class C10366o extends BaseAdapter {

    /* JADX INFO: renamed from: g */
    public static final int f62898g = C10372u.m60447n().getMaximum(4);

    /* JADX INFO: renamed from: h */
    public static final int f62899h = (C10372u.m60447n().getMaximum(5) + C10372u.m60447n().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a */
    public final Month f62900a;

    /* JADX INFO: renamed from: b */
    public final DateSelector<?> f62901b;

    /* JADX INFO: renamed from: c */
    public Collection<Long> f62902c;

    /* JADX INFO: renamed from: d */
    public C10353b f62903d;

    /* JADX INFO: renamed from: e */
    public final CalendarConstraints f62904e;

    /* JADX INFO: renamed from: f */
    public final DayViewDecorator f62905f;

    public C10366o(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f62900a = month;
        this.f62901b = dateSelector;
        this.f62904e = calendarConstraints;
        this.f62905f = dayViewDecorator;
        this.f62902c = dateSelector.getSelectedDays();
    }

    /* JADX INFO: renamed from: a */
    public int m60406a(int i10) {
        return m60407b() + (i10 - 1);
    }

    /* JADX INFO: renamed from: b */
    public int m60407b() {
        return this.f62900a.m60311g(this.f62904e.getFirstDayOfWeek());
    }

    /* JADX INFO: renamed from: c */
    public final String m60408c(Context context, long j10) {
        return C10359h.m60340e(context, j10, m60417l(j10), m60416k(j10), m60412g(j10));
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < m60407b() || i10 > m60418m()) {
            return null;
        }
        return Long.valueOf(this.f62900a.m60312h(m60419n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        m60411f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        int iM60407b = i10 - m60407b();
        if (iM60407b >= 0) {
            Month month = this.f62900a;
            if (iM60407b >= month.f62768e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iM60407b + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        m60420o(textView, item.longValue(), i11);
        return textView;
    }

    /* JADX INFO: renamed from: f */
    public final void m60411f(Context context) {
        if (this.f62903d == null) {
            this.f62903d = new C10353b(context);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m60412g(long j10) {
        Iterator<C18590d<Long, Long>> it = this.f62901b.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f94414b;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f62899h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f62900a.f62767d;
    }

    /* JADX INFO: renamed from: h */
    public boolean m60413h(int i10) {
        return i10 % this.f62900a.f62767d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m60414i(int i10) {
        return (i10 + 1) % this.f62900a.f62767d == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m60415j(long j10) {
        Iterator<Long> it = this.f62901b.getSelectedDays().iterator();
        while (it.hasNext()) {
            if (C10372u.m60434a(j10) == C10372u.m60434a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m60416k(long j10) {
        Iterator<C18590d<Long, Long>> it = this.f62901b.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f94413a;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m60417l(long j10) {
        return C10372u.m60445l().getTimeInMillis() == j10;
    }

    /* JADX INFO: renamed from: m */
    public int m60418m() {
        return (m60407b() + this.f62900a.f62768e) - 1;
    }

    /* JADX INFO: renamed from: n */
    public int m60419n(int i10) {
        return (i10 - m60407b()) + 1;
    }

    /* JADX INFO: renamed from: o */
    public final void m60420o(TextView textView, long j10, int i10) {
        boolean zM60415j;
        C10352a c10352a;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strM60408c = m60408c(context, j10);
        textView.setContentDescription(strM60408c);
        boolean zIsValid = this.f62904e.getDateValidator().isValid(j10);
        if (zIsValid) {
            textView.setEnabled(true);
            zM60415j = m60415j(j10);
            textView.setSelected(zM60415j);
            if (zM60415j) {
                c10352a = this.f62903d.f62789b;
            } else {
                boolean zM60417l = m60417l(j10);
                C10353b c10353b = this.f62903d;
                c10352a = zM60417l ? c10353b.f62790c : c10353b.f62788a;
            }
        } else {
            zM60415j = false;
            textView.setEnabled(false);
            c10352a = this.f62903d.f62794g;
        }
        boolean z10 = zM60415j;
        DayViewDecorator dayViewDecorator = this.f62905f;
        if (dayViewDecorator == null || i10 == -1) {
            c10352a.m60329d(textView);
            return;
        }
        Month month = this.f62900a;
        int i11 = month.f62766c;
        int i12 = month.f62765b;
        c10352a.m60330e(textView, dayViewDecorator.getBackgroundColor(context, i11, i12, i10, zIsValid, z10), this.f62905f.getTextColor(context, i11, i12, i10, zIsValid, z10));
        textView.setCompoundDrawables(this.f62905f.getCompoundDrawableLeft(context, i11, i12, i10, zIsValid, z10), this.f62905f.getCompoundDrawableTop(context, i11, i12, i10, zIsValid, z10), this.f62905f.getCompoundDrawableRight(context, i11, i12, i10, zIsValid, z10), this.f62905f.getCompoundDrawableBottom(context, i11, i12, i10, zIsValid, z10));
        textView.setContentDescription(this.f62905f.getContentDescription(context, i11, i12, i10, zIsValid, z10, strM60408c));
    }

    /* JADX INFO: renamed from: p */
    public final void m60421p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.m60308e(j10).equals(this.f62900a)) {
            int iM60313l = this.f62900a.m60313l(j10);
            m60420o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m60406a(iM60313l) - materialCalendarGridView.getFirstVisiblePosition()), j10, iM60313l);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m60422q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f62902c.iterator();
        while (it.hasNext()) {
            m60421p(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.f62901b;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.getSelectedDays().iterator();
            while (it2.hasNext()) {
                m60421p(materialCalendarGridView, it2.next().longValue());
            }
            this.f62902c = this.f62901b.getSelectedDays();
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m60423r(int i10) {
        return i10 >= m60407b() && i10 <= m60418m();
    }
}
