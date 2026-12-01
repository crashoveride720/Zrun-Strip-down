package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R$string;
import com.google.android.material.internal.C10408s;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10356e extends C10408s {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f62800a;

    /* JADX INFO: renamed from: b */
    public final String f62801b;

    /* JADX INFO: renamed from: c */
    public final DateFormat f62802c;

    /* JADX INFO: renamed from: d */
    public final CalendarConstraints f62803d;

    /* JADX INFO: renamed from: e */
    public final String f62804e;

    /* JADX INFO: renamed from: f */
    public final Runnable f62805f;

    /* JADX INFO: renamed from: g */
    public Runnable f62806g;

    /* JADX INFO: renamed from: h */
    public int f62807h = 0;

    public AbstractC10356e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f62801b = str;
        this.f62802c = dateFormat;
        this.f62800a = textInputLayout;
        this.f62803d = calendarConstraints;
        this.f62804e = textInputLayout.getContext().getString(R$string.mtrl_picker_out_of_range);
        this.f62805f = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10356e.m60332b(this.f62796a, str);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m60331a(AbstractC10356e abstractC10356e, long j10) {
        abstractC10356e.getClass();
        abstractC10356e.f62800a.setError(String.format(abstractC10356e.f62804e, abstractC10356e.m60335g(C10359h.m60338c(j10))));
        abstractC10356e.mo60320d();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m60332b(AbstractC10356e abstractC10356e, String str) {
        TextInputLayout textInputLayout = abstractC10356e.f62800a;
        DateFormat dateFormat = abstractC10356e.f62802c;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(R$string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_use), abstractC10356e.m60335g(str)) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_example), abstractC10356e.m60335g(dateFormat.format(new Date(C10372u.m60445l().getTimeInMillis())))));
        abstractC10356e.mo60320d();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f62801b.length() && editable.length() >= this.f62807h) {
            char cCharAt = this.f62801b.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.C10408s, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f62807h = charSequence.length();
    }

    /* JADX INFO: renamed from: c */
    public final Runnable m60333c(final long j10) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10356e.m60331a(this.f62798a, j10);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo60320d();

    /* JADX INFO: renamed from: e */
    public abstract void mo60321e(Long l10);

    /* JADX INFO: renamed from: f */
    public void m60334f(View view, Runnable runnable) {
        view.post(runnable);
    }

    /* JADX INFO: renamed from: g */
    public final String m60335g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // com.google.android.material.internal.C10408s, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f62800a.removeCallbacks(this.f62805f);
        this.f62800a.removeCallbacks(this.f62806g);
        this.f62800a.setError(null);
        mo60321e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f62801b.length()) {
            return;
        }
        try {
            Date date = this.f62802c.parse(charSequence.toString());
            this.f62800a.setError(null);
            long time = date.getTime();
            if (this.f62803d.getDateValidator().isValid(time) && this.f62803d.isWithinBounds(time)) {
                mo60321e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableM60333c = m60333c(time);
            this.f62806g = runnableM60333c;
            m60334f(this.f62800a, runnableM60333c);
        } catch (ParseException unused) {
            m60334f(this.f62800a, this.f62805f);
        }
    }
}
