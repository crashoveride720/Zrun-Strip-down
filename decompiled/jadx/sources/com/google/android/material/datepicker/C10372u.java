package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import com.google.android.material.R$string;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.u */
/* JADX INFO: loaded from: classes4.dex */
public class C10372u {

    /* JADX INFO: renamed from: a */
    public static AtomicReference<C10371t> f62920a = new AtomicReference<>();

    /* JADX INFO: renamed from: a */
    public static long m60434a(long j10) {
        Calendar calendarM60447n = m60447n();
        calendarM60447n.setTimeInMillis(j10);
        return m60438e(calendarM60447n).getTimeInMillis();
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: b */
    public static DateFormat m60435b(Locale locale) {
        return m60436c("MMMd", locale);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: c */
    public static DateFormat m60436c(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m60446m());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: d */
    public static String m60437d(String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    /* JADX INFO: renamed from: e */
    public static Calendar m60438e(Calendar calendar) {
        Calendar calendarM60448o = m60448o(calendar);
        Calendar calendarM60447n = m60447n();
        calendarM60447n.set(calendarM60448o.get(1), calendarM60448o.get(2), calendarM60448o.get(5));
        return calendarM60447n;
    }

    /* JADX INFO: renamed from: f */
    public static SimpleDateFormat m60439f() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(m60437d(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(m60444k());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: g */
    public static String m60440g(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(R$string.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(R$string.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(R$string.mtrl_picker_text_input_day_abbr);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: h */
    public static DateFormat m60441h(Locale locale) {
        return m60436c("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: i */
    public static java.text.DateFormat m60442i(java.text.DateFormat dateFormat) {
        java.text.DateFormat dateFormat2 = (java.text.DateFormat) dateFormat.clone();
        dateFormat2.setTimeZone(m60444k());
        return dateFormat2;
    }

    /* JADX INFO: renamed from: j */
    public static C10371t m60443j() {
        C10371t c10371t = f62920a.get();
        return c10371t == null ? C10371t.m60431c() : c10371t;
    }

    /* JADX INFO: renamed from: k */
    public static TimeZone m60444k() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: l */
    public static Calendar m60445l() {
        Calendar calendarM60432a = m60443j().m60432a();
        calendarM60432a.set(11, 0);
        calendarM60432a.set(12, 0);
        calendarM60432a.set(13, 0);
        calendarM60432a.set(14, 0);
        calendarM60432a.setTimeZone(m60444k());
        return calendarM60432a;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: m */
    public static android.icu.util.TimeZone m60446m() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: n */
    public static Calendar m60447n() {
        return m60448o(null);
    }

    /* JADX INFO: renamed from: o */
    public static Calendar m60448o(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m60444k());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: p */
    public static DateFormat m60449p(Locale locale) {
        return m60436c("yMMMd", locale);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: q */
    public static DateFormat m60450q(Locale locale) {
        return m60436c("yMMMM", locale);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: r */
    public static DateFormat m60451r(Locale locale) {
        return m60436c("yMMMMEEEEd", locale);
    }
}
