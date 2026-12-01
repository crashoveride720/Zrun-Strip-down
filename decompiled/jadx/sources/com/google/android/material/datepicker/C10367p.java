package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.C0762c1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.material.datepicker.p */
/* JADX INFO: loaded from: classes4.dex */
public class C10367p extends RecyclerView.AbstractC1126h<b> {

    /* JADX INFO: renamed from: q */
    public final CalendarConstraints f62906q;

    /* JADX INFO: renamed from: r */
    public final DateSelector<?> f62907r;

    /* JADX INFO: renamed from: s */
    public final DayViewDecorator f62908s;

    /* JADX INFO: renamed from: t */
    public final C10361j.m f62909t;

    /* JADX INFO: renamed from: u */
    public final int f62910u;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.p$a */
    public class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MaterialCalendarGridView f62911a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.f62911a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f62911a.getAdapter().m60423r(i10)) {
                C10367p.this.f62909t.mo60378a(this.f62911a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.p$b */
    public static class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public final TextView f62913G;

        /* JADX INFO: renamed from: H */
        public final MaterialCalendarGridView f62914H;

        public b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.f62913G = textView;
            C0762c1.m4021p0(textView, true);
            this.f62914H = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public C10367p(Context context, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, C10361j.m mVar) {
        Month start = calendarConstraints.getStart();
        Month end = calendarConstraints.getEnd();
        Month openAt = calendarConstraints.getOpenAt();
        if (start.compareTo(openAt) > 0) {
            C16412h0.m82600a("firstPage cannot be after currentPage");
            throw null;
        }
        if (openAt.compareTo(end) > 0) {
            C16412h0.m82600a("currentPage cannot be after lastPage");
            throw null;
        }
        this.f62910u = (C10366o.f62898g * C10361j.m60364z(context)) + (C10363l.m60391z(context) ? C10361j.m60364z(context) : 0);
        this.f62906q = calendarConstraints;
        this.f62907r = dateSelector;
        this.f62908s = dayViewDecorator;
        this.f62909t = mVar;
        setHasStableIds(true);
    }

    /* JADX INFO: renamed from: f */
    public Month m60425f(int i10) {
        return this.f62906q.getStart().m60316o(i10);
    }

    /* JADX INFO: renamed from: g */
    public CharSequence m60426g(int i10) {
        return m60425f(i10).m60314m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f62906q.getMonthSpan();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return this.f62906q.getStart().m60316o(i10).m60315n();
    }

    /* JADX INFO: renamed from: h */
    public int m60427h(Month month) {
        return this.f62906q.getStart().m60317q(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        Month monthM60316o = this.f62906q.getStart().m60316o(i10);
        bVar.f62913G.setText(monthM60316o.m60314m());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f62914H.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthM60316o.equals(materialCalendarGridView.getAdapter().f62900a)) {
            C10366o c10366o = new C10366o(monthM60316o, this.f62907r, this.f62906q, this.f62908s);
            materialCalendarGridView.setNumColumns(monthM60316o.f62767d);
            materialCalendarGridView.setAdapter((ListAdapter) c10366o);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m60422q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C10363l.m60391z(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C1135q(-1, this.f62910u));
        return new b(linearLayout, true);
    }
}
