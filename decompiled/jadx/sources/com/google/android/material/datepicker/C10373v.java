package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.v */
/* JADX INFO: loaded from: classes4.dex */
public class C10373v extends RecyclerView.AbstractC1126h<b> {

    /* JADX INFO: renamed from: q */
    public final C10361j<?> f62921q;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.v$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f62922a;

        public a(int i10) {
            this.f62922a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C10373v.this.f62921q.m60367E(C10373v.this.f62921q.m60374v().clamp(Month.m60307b(this.f62922a, C10373v.this.f62921q.m60376x().f62765b)));
            C10373v.this.f62921q.m60368F(C10361j.l.DAY);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.v$b */
    public static class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public final TextView f62924G;

        public b(TextView textView) {
            super(textView);
            this.f62924G = textView;
        }
    }

    public C10373v(C10361j<?> c10361j) {
        this.f62921q = c10361j;
    }

    /* JADX INFO: renamed from: f */
    public final View.OnClickListener m60453f(int i10) {
        return new a(i10);
    }

    /* JADX INFO: renamed from: g */
    public int m60454g(int i10) {
        return i10 - this.f62921q.m60374v().getStart().f62766c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f62921q.m60374v().getYearSpan();
    }

    /* JADX INFO: renamed from: h */
    public int m60455h(int i10) {
        return this.f62921q.m60374v().getStart().f62766c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        int iM60455h = m60455h(i10);
        bVar.f62924G.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM60455h)));
        TextView textView = bVar.f62924G;
        textView.setContentDescription(C10359h.m60346k(textView.getContext(), iM60455h));
        C10353b c10353bM60375w = this.f62921q.m60375w();
        Calendar calendarM60445l = C10372u.m60445l();
        C10352a c10352a = calendarM60445l.get(1) == iM60455h ? c10353bM60375w.f62793f : c10353bM60375w.f62791d;
        Iterator<Long> it = this.f62921q.m60377y().getSelectedDays().iterator();
        while (it.hasNext()) {
            calendarM60445l.setTimeInMillis(it.next().longValue());
            if (calendarM60445l.get(1) == iM60455h) {
                c10352a = c10353bM60375w.f62792e;
            }
        }
        c10352a.m60329d(bVar.f62924G);
        bVar.f62924G.setOnClickListener(m60453f(iM60455h));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
