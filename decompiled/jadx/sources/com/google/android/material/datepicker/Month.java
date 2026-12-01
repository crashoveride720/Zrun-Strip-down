package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new C10346a();

    /* JADX INFO: renamed from: a */
    public final Calendar f62764a;

    /* JADX INFO: renamed from: b */
    public final int f62765b;

    /* JADX INFO: renamed from: c */
    public final int f62766c;

    /* JADX INFO: renamed from: d */
    public final int f62767d;

    /* JADX INFO: renamed from: e */
    public final int f62768e;

    /* JADX INFO: renamed from: f */
    public final long f62769f;

    /* JADX INFO: renamed from: g */
    public String f62770g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Month$a */
    public class C10346a implements Parcelable.Creator<Month> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.m60307b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i10) {
            return new Month[i10];
        }
    }

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM60438e = C10372u.m60438e(calendar);
        this.f62764a = calendarM60438e;
        this.f62765b = calendarM60438e.get(2);
        this.f62766c = calendarM60438e.get(1);
        this.f62767d = calendarM60438e.getMaximum(7);
        this.f62768e = calendarM60438e.getActualMaximum(5);
        this.f62769f = calendarM60438e.getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    public static Month m60307b(int i10, int i11) {
        Calendar calendarM60447n = C10372u.m60447n();
        calendarM60447n.set(1, i10);
        calendarM60447n.set(2, i11);
        return new Month(calendarM60447n);
    }

    /* JADX INFO: renamed from: e */
    public static Month m60308e(long j10) {
        Calendar calendarM60447n = C10372u.m60447n();
        calendarM60447n.setTimeInMillis(j10);
        return new Month(calendarM60447n);
    }

    /* JADX INFO: renamed from: f */
    public static Month m60309f() {
        return new Month(C10372u.m60445l());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f62764a.compareTo(month.f62764a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f62765b == month.f62765b && this.f62766c == month.f62766c;
    }

    /* JADX INFO: renamed from: g */
    public int m60311g(int i10) {
        int i11 = this.f62764a.get(7);
        if (i10 <= 0) {
            i10 = this.f62764a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f62767d : i12;
    }

    /* JADX INFO: renamed from: h */
    public long m60312h(int i10) {
        Calendar calendarM60438e = C10372u.m60438e(this.f62764a);
        calendarM60438e.set(5, i10);
        return calendarM60438e.getTimeInMillis();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f62765b), Integer.valueOf(this.f62766c)});
    }

    /* JADX INFO: renamed from: l */
    public int m60313l(long j10) {
        Calendar calendarM60438e = C10372u.m60438e(this.f62764a);
        calendarM60438e.setTimeInMillis(j10);
        return calendarM60438e.get(5);
    }

    /* JADX INFO: renamed from: m */
    public String m60314m() {
        if (this.f62770g == null) {
            this.f62770g = C10359h.m60347l(this.f62764a.getTimeInMillis());
        }
        return this.f62770g;
    }

    /* JADX INFO: renamed from: n */
    public long m60315n() {
        return this.f62764a.getTimeInMillis();
    }

    /* JADX INFO: renamed from: o */
    public Month m60316o(int i10) {
        Calendar calendarM60438e = C10372u.m60438e(this.f62764a);
        calendarM60438e.add(2, i10);
        return new Month(calendarM60438e);
    }

    /* JADX INFO: renamed from: q */
    public int m60317q(Month month) {
        if (this.f62764a instanceof GregorianCalendar) {
            return ((month.f62766c - this.f62766c) * 12) + (month.f62765b - this.f62765b);
        }
        C16412h0.m82600a("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f62766c);
        parcel.writeInt(this.f62765b);
    }
}
