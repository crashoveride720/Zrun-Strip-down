package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.i */
/* JADX INFO: loaded from: classes4.dex */
public class C10360i extends BaseAdapter {

    /* JADX INFO: renamed from: d */
    public static final int f62810d = 4;

    /* JADX INFO: renamed from: a */
    public final Calendar f62811a;

    /* JADX INFO: renamed from: b */
    public final int f62812b;

    /* JADX INFO: renamed from: c */
    public final int f62813c;

    public C10360i() {
        Calendar calendarM60447n = C10372u.m60447n();
        this.f62811a = calendarM60447n;
        this.f62812b = calendarM60447n.getMaximum(7);
        this.f62813c = calendarM60447n.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f62812b) {
            return null;
        }
        return Integer.valueOf(m60354b(i10));
    }

    /* JADX INFO: renamed from: b */
    public final int m60354b(int i10) {
        int i11 = i10 + this.f62813c;
        int i12 = this.f62812b;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f62812b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f62811a.set(7, m60354b(i10));
        textView.setText(this.f62811a.getDisplayName(7, f62810d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R$string.mtrl_picker_day_of_week_column_header), this.f62811a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C10360i(int i10) {
        Calendar calendarM60447n = C10372u.m60447n();
        this.f62811a = calendarM60447n;
        this.f62812b = calendarM60447n.getMaximum(7);
        this.f62813c = i10;
    }
}
