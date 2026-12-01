package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.t */
/* JADX INFO: loaded from: classes4.dex */
public class C10371t {

    /* JADX INFO: renamed from: c */
    public static final C10371t f62917c = new C10371t(null, null);

    /* JADX INFO: renamed from: a */
    public final Long f62918a;

    /* JADX INFO: renamed from: b */
    public final TimeZone f62919b;

    public C10371t(Long l10, TimeZone timeZone) {
        this.f62918a = l10;
        this.f62919b = timeZone;
    }

    /* JADX INFO: renamed from: c */
    public static C10371t m60431c() {
        return f62917c;
    }

    /* JADX INFO: renamed from: a */
    public Calendar m60432a() {
        return m60433b(this.f62919b);
    }

    /* JADX INFO: renamed from: b */
    public Calendar m60433b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f62918a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
