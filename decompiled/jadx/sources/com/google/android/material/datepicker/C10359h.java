package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.R$string;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p630t1.C18590d;

/* JADX INFO: renamed from: com.google.android.material.datepicker.h */
/* JADX INFO: loaded from: classes4.dex */
public class C10359h {
    /* JADX INFO: renamed from: a */
    public static C18590d<String, String> m60336a(Long l10, Long l11) {
        return m60337b(l10, l11, null);
    }

    /* JADX INFO: renamed from: b */
    public static C18590d<String, String> m60337b(Long l10, Long l11, SimpleDateFormat simpleDateFormat) {
        if (l10 == null && l11 == null) {
            return C18590d.m89998a(null, null);
        }
        if (l10 == null) {
            return C18590d.m89998a(null, m60339d(l11.longValue(), simpleDateFormat));
        }
        if (l11 == null) {
            return C18590d.m89998a(m60339d(l10.longValue(), simpleDateFormat), null);
        }
        Calendar calendarM60445l = C10372u.m60445l();
        Calendar calendarM60447n = C10372u.m60447n();
        calendarM60447n.setTimeInMillis(l10.longValue());
        Calendar calendarM60447n2 = C10372u.m60447n();
        calendarM60447n2.setTimeInMillis(l11.longValue());
        if (simpleDateFormat != null) {
            return C18590d.m89998a(simpleDateFormat.format(new Date(l10.longValue())), simpleDateFormat.format(new Date(l11.longValue())));
        }
        if (calendarM60447n.get(1) == calendarM60447n2.get(1)) {
            return calendarM60447n.get(1) == calendarM60445l.get(1) ? C18590d.m89998a(m60342g(l10.longValue(), Locale.getDefault()), m60342g(l11.longValue(), Locale.getDefault())) : C18590d.m89998a(m60342g(l10.longValue(), Locale.getDefault()), m60349n(l11.longValue(), Locale.getDefault()));
        }
        return C18590d.m89998a(m60349n(l10.longValue(), Locale.getDefault()), m60349n(l11.longValue(), Locale.getDefault()));
    }

    /* JADX INFO: renamed from: c */
    public static String m60338c(long j10) {
        return m60339d(j10, null);
    }

    /* JADX INFO: renamed from: d */
    public static String m60339d(long j10, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j10));
        }
        return m60352q(j10) ? m60341f(j10) : m60348m(j10);
    }

    /* JADX INFO: renamed from: e */
    public static String m60340e(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strM60345j = m60345j(j10);
        if (z10) {
            strM60345j = String.format(context.getString(R$string.mtrl_picker_today_description), strM60345j);
        }
        if (z11) {
            return String.format(context.getString(R$string.mtrl_picker_start_date_description), strM60345j);
        }
        return z12 ? String.format(context.getString(R$string.mtrl_picker_end_date_description), strM60345j) : strM60345j;
    }

    /* JADX INFO: renamed from: f */
    public static String m60341f(long j10) {
        return m60342g(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: g */
    public static String m60342g(long j10, Locale locale) {
        return C10372u.m60435b(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: h */
    public static String m60343h(long j10) {
        return m60344i(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: i */
    public static String m60344i(long j10, Locale locale) {
        return C10372u.m60441h(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: j */
    public static String m60345j(long j10) {
        return m60352q(j10) ? m60343h(j10) : m60350o(j10);
    }

    /* JADX INFO: renamed from: k */
    public static String m60346k(Context context, int i10) {
        return C10372u.m60445l().get(1) == i10 ? String.format(context.getString(R$string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(R$string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: l */
    public static String m60347l(long j10) {
        return C10372u.m60450q(Locale.getDefault()).format(new Date(j10));
    }

    /* JADX INFO: renamed from: m */
    public static String m60348m(long j10) {
        return m60349n(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: n */
    public static String m60349n(long j10, Locale locale) {
        return C10372u.m60449p(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: o */
    public static String m60350o(long j10) {
        return m60351p(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: p */
    public static String m60351p(long j10, Locale locale) {
        return C10372u.m60451r(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m60352q(long j10) {
        Calendar calendarM60445l = C10372u.m60445l();
        Calendar calendarM60447n = C10372u.m60447n();
        calendarM60447n.setTimeInMillis(j10);
        return calendarM60445l.get(1) == calendarM60447n.get(1);
    }
}
