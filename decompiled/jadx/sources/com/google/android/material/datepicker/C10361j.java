package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.recyclerview.widget.C1176u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p630t1.C18590d;
import p646u1.C18939t;

/* JADX INFO: renamed from: com.google.android.material.datepicker.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C10361j<S> extends AbstractC10369r<S> {

    /* JADX INFO: renamed from: r */
    public static final Object f62814r = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: s */
    public static final Object f62815s = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: t */
    public static final Object f62816t = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: u */
    public static final Object f62817u = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: e */
    public int f62818e;

    /* JADX INFO: renamed from: f */
    public DateSelector<S> f62819f;

    /* JADX INFO: renamed from: g */
    public CalendarConstraints f62820g;

    /* JADX INFO: renamed from: h */
    public DayViewDecorator f62821h;

    /* JADX INFO: renamed from: i */
    public Month f62822i;

    /* JADX INFO: renamed from: j */
    public l f62823j;

    /* JADX INFO: renamed from: k */
    public C10353b f62824k;

    /* JADX INFO: renamed from: l */
    public RecyclerView f62825l;

    /* JADX INFO: renamed from: m */
    public RecyclerView f62826m;

    /* JADX INFO: renamed from: n */
    public View f62827n;

    /* JADX INFO: renamed from: o */
    public View f62828o;

    /* JADX INFO: renamed from: p */
    public View f62829p;

    /* JADX INFO: renamed from: q */
    public View f62830q;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10367p f62831a;

        public a(C10367p c10367p) {
            this.f62831a = c10367p;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = C10361j.this.m60365B().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                C10361j.this.m60367E(this.f62831a.m60425f(iFindLastVisibleItemPosition));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f62833a;

        public b(int i10) {
            this.f62833a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C10361j.this.f62826m.smoothScrollToPosition(this.f62833a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$c */
    public class c extends C0750a {
        public c() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91989i0(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$d */
    public class d extends C10370s {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f62836b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f62836b = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.C1116a0 c1116a0, int[] iArr) {
            int i10 = this.f62836b;
            C10361j c10361j = C10361j.this;
            if (i10 == 0) {
                iArr[0] = c10361j.f62826m.getWidth();
                iArr[1] = C10361j.this.f62826m.getWidth();
            } else {
                iArr[0] = c10361j.f62826m.getHeight();
                iArr[1] = C10361j.this.f62826m.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$e */
    public class e implements m {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.C10361j.m
        /* JADX INFO: renamed from: a */
        public void mo60378a(long j10) {
            if (C10361j.this.f62820g.getDateValidator().isValid(j10)) {
                C10361j.this.f62819f.select(j10);
                Iterator<AbstractC10368q<S>> it = C10361j.this.f62915d.iterator();
                while (it.hasNext()) {
                    it.next().mo60403b(C10361j.this.f62819f.getSelection());
                }
                C10361j.this.f62826m.getAdapter().notifyDataSetChanged();
                if (C10361j.this.f62825l != null) {
                    C10361j.this.f62825l.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$f */
    public class f extends C0750a {
        public f() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m92022z0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$g */
    public class g extends RecyclerView.AbstractC1133o {

        /* JADX INFO: renamed from: d */
        public final Calendar f62840d = C10372u.m60447n();

        /* JADX INFO: renamed from: e */
        public final Calendar f62841e = C10372u.m60447n();

        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
            if ((recyclerView.getAdapter() instanceof C10373v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C10373v c10373v = (C10373v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C18590d<Long, Long> c18590d : C10361j.this.f62819f.getSelectedRanges()) {
                    Long l10 = c18590d.f94413a;
                    if (l10 != null && c18590d.f94414b != null) {
                        this.f62840d.setTimeInMillis(l10.longValue());
                        this.f62841e.setTimeInMillis(c18590d.f94414b.longValue());
                        int iM60454g = c10373v.m60454g(this.f62840d.get(1));
                        int iM60454g2 = c10373v.m60454g(this.f62841e.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iM60454g);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iM60454g2);
                        int iM5837o = iM60454g / gridLayoutManager.m5837o();
                        int iM5837o2 = iM60454g2 / gridLayoutManager.m5837o();
                        int i10 = iM5837o;
                        while (i10 <= iM5837o2) {
                            View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.m5837o() * i10);
                            if (viewFindViewByPosition3 != null) {
                                canvas.drawRect((i10 != iM5837o || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), viewFindViewByPosition3.getTop() + C10361j.this.f62824k.f62791d.m60328c(), (i10 != iM5837o2 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), viewFindViewByPosition3.getBottom() - C10361j.this.f62824k.f62791d.m60327b(), C10361j.this.f62824k.f62795h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$h */
    public class h extends C0750a {
        public h() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            int visibility = C10361j.this.f62830q.getVisibility();
            C10361j c10361j = C10361j.this;
            c18939t.m92004q0(visibility == 0 ? c10361j.getString(R$string.mtrl_picker_toggle_to_year_selection) : c10361j.getString(R$string.mtrl_picker_toggle_to_day_selection));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$i */
    public class i extends RecyclerView.AbstractC1139u {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C10367p f62844b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MaterialButton f62845c;

        public i(C10367p c10367p, MaterialButton materialButton) {
            this.f62844b = c10367p;
            this.f62845c = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f62845c.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            C10361j c10361j = C10361j.this;
            int iFindFirstVisibleItemPosition = i10 < 0 ? c10361j.m60365B().findFirstVisibleItemPosition() : c10361j.m60365B().findLastVisibleItemPosition();
            C10361j.this.f62822i = this.f62844b.m60425f(iFindFirstVisibleItemPosition);
            this.f62845c.setText(this.f62844b.m60426g(iFindFirstVisibleItemPosition));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C10361j.this.m60370H();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$k */
    public class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10367p f62848a;

        public k(C10367p c10367p) {
            this.f62848a = c10367p;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = C10361j.this.m60365B().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < C10361j.this.f62826m.getAdapter().getItemCount()) {
                C10361j.this.m60367E(this.f62848a.m60425f(iFindFirstVisibleItemPosition));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$l */
    public enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$m */
    public interface m {
        /* JADX INFO: renamed from: a */
        void mo60378a(long j10);
    }

    /* JADX INFO: renamed from: A */
    public static int m60355A(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i10 = C10366o.f62898g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding);
    }

    /* JADX INFO: renamed from: C */
    public static <T> C10361j<T> m60356C(DateSelector<T> dateSelector, int i10, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        C10361j<T> c10361j = new C10361j<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.getOpenAt());
        c10361j.setArguments(bundle);
        return c10361j;
    }

    /* JADX INFO: renamed from: z */
    public static int m60364z(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    /* JADX INFO: renamed from: B */
    public LinearLayoutManager m60365B() {
        return (LinearLayoutManager) this.f62826m.getLayoutManager();
    }

    /* JADX INFO: renamed from: D */
    public final void m60366D(int i10) {
        this.f62826m.post(new b(i10));
    }

    /* JADX INFO: renamed from: E */
    public void m60367E(Month month) {
        C10367p c10367p = (C10367p) this.f62826m.getAdapter();
        int iM60427h = c10367p.m60427h(month);
        int iM60427h2 = iM60427h - c10367p.m60427h(this.f62822i);
        boolean z10 = Math.abs(iM60427h2) > 3;
        boolean z11 = iM60427h2 > 0;
        this.f62822i = month;
        if (z10 && z11) {
            this.f62826m.scrollToPosition(iM60427h - 3);
            m60366D(iM60427h);
        } else if (!z10) {
            m60366D(iM60427h);
        } else {
            this.f62826m.scrollToPosition(iM60427h + 3);
            m60366D(iM60427h);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m60368F(l lVar) {
        this.f62823j = lVar;
        if (lVar == l.YEAR) {
            this.f62825l.getLayoutManager().scrollToPosition(((C10373v) this.f62825l.getAdapter()).m60454g(this.f62822i.f62766c));
            this.f62829p.setVisibility(0);
            this.f62830q.setVisibility(8);
            this.f62827n.setVisibility(8);
            this.f62828o.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f62829p.setVisibility(8);
            this.f62830q.setVisibility(0);
            this.f62827n.setVisibility(0);
            this.f62828o.setVisibility(0);
            m60367E(this.f62822i);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m60369G() {
        C0762c1.m4019o0(this.f62826m, new f());
    }

    /* JADX INFO: renamed from: H */
    public void m60370H() {
        l lVar = this.f62823j;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            m60368F(l.DAY);
        } else if (lVar == l.DAY) {
            m60368F(lVar2);
        }
    }

    @Override // com.google.android.material.datepicker.AbstractC10369r
    /* JADX INFO: renamed from: k */
    public boolean mo60371k(AbstractC10368q<S> abstractC10368q) {
        return super.mo60371k(abstractC10368q);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62818e = bundle.getInt("THEME_RES_ID_KEY");
        this.f62819f = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f62820g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f62821h = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f62822i = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f62818e);
        this.f62824k = new C10353b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month start = this.f62820g.getStart();
        if (C10363l.m60391z(contextThemeWrapper)) {
            i10 = R$layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R$layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(m60355A(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        C0762c1.m4019o0(gridView, new c());
        int firstDayOfWeek = this.f62820g.getFirstDayOfWeek();
        gridView.setAdapter((ListAdapter) (firstDayOfWeek > 0 ? new C10360i(firstDayOfWeek) : new C10360i()));
        gridView.setNumColumns(start.f62767d);
        gridView.setEnabled(false);
        this.f62826m = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.f62826m.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f62826m.setTag(f62814r);
        C10367p c10367p = new C10367p(contextThemeWrapper, this.f62819f, this.f62820g, this.f62821h, new e());
        this.f62826m.setAdapter(c10367p);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f62825l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f62825l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f62825l.setAdapter(new C10373v(this));
            this.f62825l.addItemDecoration(m60373u());
        }
        if (viewInflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            m60372t(viewInflate, c10367p);
        }
        if (!C10363l.m60391z(contextThemeWrapper)) {
            new C1176u().m6172b(this.f62826m);
        }
        this.f62826m.scrollToPosition(c10367p.m60427h(this.f62822i));
        m60369G();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f62818e);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f62819f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f62820g);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f62821h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f62822i);
    }

    /* JADX INFO: renamed from: t */
    public final void m60372t(View view, C10367p c10367p) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        materialButton.setTag(f62817u);
        C0762c1.m4019o0(materialButton, new h());
        View viewFindViewById = view.findViewById(R$id.month_navigation_previous);
        this.f62827n = viewFindViewById;
        viewFindViewById.setTag(f62815s);
        View viewFindViewById2 = view.findViewById(R$id.month_navigation_next);
        this.f62828o = viewFindViewById2;
        viewFindViewById2.setTag(f62816t);
        this.f62829p = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f62830q = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        m60368F(l.DAY);
        materialButton.setText(this.f62822i.m60314m());
        this.f62826m.addOnScrollListener(new i(c10367p, materialButton));
        materialButton.setOnClickListener(new j());
        this.f62828o.setOnClickListener(new k(c10367p));
        this.f62827n.setOnClickListener(new a(c10367p));
    }

    /* JADX INFO: renamed from: u */
    public final RecyclerView.AbstractC1133o m60373u() {
        return new g();
    }

    /* JADX INFO: renamed from: v */
    public CalendarConstraints m60374v() {
        return this.f62820g;
    }

    /* JADX INFO: renamed from: w */
    public C10353b m60375w() {
        return this.f62824k;
    }

    /* JADX INFO: renamed from: x */
    public Month m60376x() {
        return this.f62822i;
    }

    /* JADX INFO: renamed from: y */
    public DateSelector<S> m60377y() {
        return this.f62819f;
    }
}
