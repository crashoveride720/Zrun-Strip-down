package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C10365n<S> extends AbstractC10369r<S> {

    /* JADX INFO: renamed from: e */
    public int f62894e;

    /* JADX INFO: renamed from: f */
    public DateSelector<S> f62895f;

    /* JADX INFO: renamed from: g */
    public CalendarConstraints f62896g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.n$a */
    public class a extends AbstractC10368q<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC10368q
        /* JADX INFO: renamed from: a */
        public void mo60402a() {
            Iterator<AbstractC10368q<S>> it = C10365n.this.f62915d.iterator();
            while (it.hasNext()) {
                it.next().mo60402a();
            }
        }

        @Override // com.google.android.material.datepicker.AbstractC10368q
        /* JADX INFO: renamed from: b */
        public void mo60403b(S s10) {
            Iterator<AbstractC10368q<S>> it = C10365n.this.f62915d.iterator();
            while (it.hasNext()) {
                it.next().mo60403b(s10);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static <T> C10365n<T> m60405m(DateSelector<T> dateSelector, int i10, CalendarConstraints calendarConstraints) {
        C10365n<T> c10365n = new C10365n<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        c10365n.setArguments(bundle);
        return c10365n;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62894e = bundle.getInt("THEME_RES_ID_KEY");
        this.f62895f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f62896g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f62895f.onCreateTextInputView(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f62894e)), viewGroup, bundle, this.f62896g, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f62894e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f62895f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f62896g);
    }
}
