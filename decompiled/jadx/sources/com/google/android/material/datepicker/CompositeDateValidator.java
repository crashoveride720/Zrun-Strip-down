package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p630t1.C18595i;

/* JADX INFO: loaded from: classes4.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
    private static final int COMPARATOR_ALL_ID = 2;
    private static final int COMPARATOR_ANY_ID = 1;
    private final InterfaceC10342d operator;
    private final List<CalendarConstraints.DateValidator> validators;
    private static final InterfaceC10342d ANY_OPERATOR = new C10339a();
    private static final InterfaceC10342d ALL_OPERATOR = new C10340b();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new C10341c();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CompositeDateValidator$a */
    public class C10339a implements InterfaceC10342d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10342d
        /* JADX INFO: renamed from: a */
        public boolean mo60293a(List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && dateValidator.isValid(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10342d
        public int getId() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CompositeDateValidator$b */
    public class C10340b implements InterfaceC10342d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10342d
        /* JADX INFO: renamed from: a */
        public boolean mo60293a(List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && !dateValidator.isValid(j10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10342d
        public int getId() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CompositeDateValidator$c */
    public class C10341c implements Parcelable.Creator<CompositeDateValidator> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i10 = parcel.readInt();
            InterfaceC10342d interfaceC10342d = (i10 != 2 && i10 == 1) ? CompositeDateValidator.ANY_OPERATOR : CompositeDateValidator.ALL_OPERATOR;
            return new CompositeDateValidator((List) C18595i.m90007g(arrayList), interfaceC10342d, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i10) {
            return new CompositeDateValidator[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.CompositeDateValidator$d */
    public interface InterfaceC10342d {
        /* JADX INFO: renamed from: a */
        boolean mo60293a(List<CalendarConstraints.DateValidator> list, long j10);

        int getId();
    }

    private CompositeDateValidator(List<CalendarConstraints.DateValidator> list, InterfaceC10342d interfaceC10342d) {
        this.validators = list;
        this.operator = interfaceC10342d;
    }

    public static CalendarConstraints.DateValidator allOf(List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, ALL_OPERATOR);
    }

    public static CalendarConstraints.DateValidator anyOf(List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, ANY_OPERATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.validators.equals(compositeDateValidator.validators) && this.operator.getId() == compositeDateValidator.operator.getId();
    }

    public int hashCode() {
        return this.validators.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean isValid(long j10) {
        return this.operator.mo60293a(this.validators, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.validators);
        parcel.writeInt(this.operator.getId());
    }

    public /* synthetic */ CompositeDateValidator(List list, InterfaceC10342d interfaceC10342d, C10339a c10339a) {
        this(list, interfaceC10342d);
    }
}
