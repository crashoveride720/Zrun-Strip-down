package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.p055ar.auth.FeatureCodes;
import java.util.Arrays;
import java.util.Objects;
import p490n6.C16412h0;
import p630t1.C18589c;

/* JADX INFO: loaded from: classes4.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new C10337a();
    private final Month end;
    private final int firstDayOfWeek;
    private final int monthSpan;
    private Month openAt;
    private final Month start;
    private final DateValidator validator;
    private final int yearSpan;

    public interface DateValidator extends Parcelable {
        boolean isValid(long j10);
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CalendarConstraints$a */
    public class C10337a implements Parcelable.Creator<CalendarConstraints> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i10) {
            return new CalendarConstraints[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CalendarConstraints$b */
    public static final class C10338b {

        /* JADX INFO: renamed from: f */
        public static final long f62754f = C10372u.m60434a(Month.m60307b(FeatureCodes.SKY_SEG, 0).f62769f);

        /* JADX INFO: renamed from: g */
        public static final long f62755g = C10372u.m60434a(Month.m60307b(FeatureCodes.TRACK_2D, 11).f62769f);

        /* JADX INFO: renamed from: a */
        public long f62756a;

        /* JADX INFO: renamed from: b */
        public long f62757b;

        /* JADX INFO: renamed from: c */
        public Long f62758c;

        /* JADX INFO: renamed from: d */
        public int f62759d;

        /* JADX INFO: renamed from: e */
        public DateValidator f62760e;

        public C10338b(CalendarConstraints calendarConstraints) {
            this.f62756a = f62754f;
            this.f62757b = f62755g;
            this.f62760e = DateValidatorPointForward.from(Long.MIN_VALUE);
            this.f62756a = calendarConstraints.start.f62769f;
            this.f62757b = calendarConstraints.end.f62769f;
            this.f62758c = Long.valueOf(calendarConstraints.openAt.f62769f);
            this.f62759d = calendarConstraints.firstDayOfWeek;
            this.f62760e = calendarConstraints.validator;
        }

        /* JADX INFO: renamed from: a */
        public CalendarConstraints m60291a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f62760e);
            Month monthM60308e = Month.m60308e(this.f62756a);
            Month monthM60308e2 = Month.m60308e(this.f62757b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f62758c;
            return new CalendarConstraints(monthM60308e, monthM60308e2, dateValidator, l10 == null ? null : Month.m60308e(l10.longValue()), this.f62759d, null);
        }

        /* JADX INFO: renamed from: b */
        public C10338b m60292b(long j10) {
            this.f62758c = Long.valueOf(j10);
            return this;
        }
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.start = month;
        this.end = month2;
        this.openAt = month3;
        this.firstDayOfWeek = i10;
        this.validator = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            C16412h0.m82600a("start Month cannot be after current Month");
            throw null;
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            C16412h0.m82600a("current Month cannot be after end Month");
            throw null;
        }
        if (i10 < 0 || i10 > C10372u.m60447n().getMaximum(7)) {
            C16412h0.m82600a("firstDayOfWeek is not valid");
            throw null;
        }
        this.monthSpan = month.m60317q(month2) + 1;
        this.yearSpan = (month2.f62766c - month.f62766c) + 1;
    }

    public Month clamp(Month month) {
        if (month.compareTo(this.start) < 0) {
            return this.start;
        }
        return month.compareTo(this.end) > 0 ? this.end : month;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.start.equals(calendarConstraints.start) && this.end.equals(calendarConstraints.end) && C18589c.m89993a(this.openAt, calendarConstraints.openAt) && this.firstDayOfWeek == calendarConstraints.firstDayOfWeek && this.validator.equals(calendarConstraints.validator);
    }

    public DateValidator getDateValidator() {
        return this.validator;
    }

    public Month getEnd() {
        return this.end;
    }

    public long getEndMs() {
        return this.end.f62769f;
    }

    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int getMonthSpan() {
        return this.monthSpan;
    }

    public Month getOpenAt() {
        return this.openAt;
    }

    public Long getOpenAtMs() {
        Month month = this.openAt;
        if (month == null) {
            return null;
        }
        return Long.valueOf(month.f62769f);
    }

    public Month getStart() {
        return this.start;
    }

    public long getStartMs() {
        return this.start.f62769f;
    }

    public int getYearSpan() {
        return this.yearSpan;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.start, this.end, this.openAt, Integer.valueOf(this.firstDayOfWeek), this.validator});
    }

    public boolean isWithinBounds(long j10) {
        if (this.start.m60312h(1) > j10) {
            return false;
        }
        Month month = this.end;
        return j10 <= month.m60312h(month.f62768e);
    }

    public void setOpenAt(Month month) {
        this.openAt = month;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.start, 0);
        parcel.writeParcelable(this.end, 0);
        parcel.writeParcelable(this.openAt, 0);
        parcel.writeParcelable(this.validator, 0);
        parcel.writeInt(this.firstDayOfWeek);
    }

    public /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10, C10337a c10337a) {
        this(month, month2, dateValidator, month3, i10);
    }
}
