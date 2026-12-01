package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.internal.C10397h;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import p630t1.C18590d;
import p630t1.C18595i;
import p731xf.C20155b;

/* JADX INFO: loaded from: classes4.dex */
public class RangeDateSelector implements DateSelector<C18590d<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new C10349c();
    private CharSequence error;
    private String invalidRangeStartError;
    private SimpleDateFormat textInputFormat;
    private final String invalidRangeEndError = " ";
    private Long selectedStartItem = null;
    private Long selectedEndItem = null;
    private Long proposedTextStart = null;
    private Long proposedTextEnd = null;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.RangeDateSelector$a */
    public class C10347a extends AbstractC10356e {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextInputLayout f62771i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextInputLayout f62772j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC10368q f62773k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10347a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC10368q abstractC10368q) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f62771i = textInputLayout2;
            this.f62772j = textInputLayout3;
            this.f62773k = abstractC10368q;
        }

        @Override // com.google.android.material.datepicker.AbstractC10356e
        /* JADX INFO: renamed from: d */
        public void mo60320d() {
            RangeDateSelector.this.proposedTextStart = null;
            RangeDateSelector.this.updateIfValidTextProposal(this.f62771i, this.f62772j, this.f62773k);
        }

        @Override // com.google.android.material.datepicker.AbstractC10356e
        /* JADX INFO: renamed from: e */
        public void mo60321e(Long l10) {
            RangeDateSelector.this.proposedTextStart = l10;
            RangeDateSelector.this.updateIfValidTextProposal(this.f62771i, this.f62772j, this.f62773k);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.RangeDateSelector$b */
    public class C10348b extends AbstractC10356e {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextInputLayout f62775i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextInputLayout f62776j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC10368q f62777k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10348b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC10368q abstractC10368q) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f62775i = textInputLayout2;
            this.f62776j = textInputLayout3;
            this.f62777k = abstractC10368q;
        }

        @Override // com.google.android.material.datepicker.AbstractC10356e
        /* JADX INFO: renamed from: d */
        public void mo60320d() {
            RangeDateSelector.this.proposedTextEnd = null;
            RangeDateSelector.this.updateIfValidTextProposal(this.f62775i, this.f62776j, this.f62777k);
        }

        @Override // com.google.android.material.datepicker.AbstractC10356e
        /* JADX INFO: renamed from: e */
        public void mo60321e(Long l10) {
            RangeDateSelector.this.proposedTextEnd = l10;
            RangeDateSelector.this.updateIfValidTextProposal(this.f62775i, this.f62776j, this.f62777k);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.RangeDateSelector$c */
    public class C10349c implements Parcelable.Creator<RangeDateSelector> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.selectedStartItem = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.selectedEndItem = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i10) {
            return new RangeDateSelector[i10];
        }
    }

    private void clearInvalidRange(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.invalidRangeStartError.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean isValidRange(long j10, long j11) {
        return j10 <= j11;
    }

    private void setInvalidRange(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.invalidRangeStartError);
        textInputLayout2.setError(" ");
    }

    private void updateError(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.error = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.error = null;
        } else {
            this.error = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIfValidTextProposal(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, AbstractC10368q<C18590d<Long, Long>> abstractC10368q) {
        Long l10 = this.proposedTextStart;
        if (l10 == null || this.proposedTextEnd == null) {
            clearInvalidRange(textInputLayout, textInputLayout2);
            abstractC10368q.mo60402a();
        } else if (isValidRange(l10.longValue(), this.proposedTextEnd.longValue())) {
            this.selectedStartItem = this.proposedTextStart;
            this.selectedEndItem = this.proposedTextEnd;
            abstractC10368q.mo60403b(getSelection());
        } else {
            setInvalidRange(textInputLayout, textInputLayout2);
            abstractC10368q.mo60402a();
        }
        updateError(textInputLayout, textInputLayout2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return C20155b.m95358d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R$dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R$attr.materialCalendarTheme : R$attr.materialCalendarFullscreenTheme, C10363l.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultTitleResId() {
        return R$string.mtrl_picker_range_header_title;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String getError() {
        if (TextUtils.isEmpty(this.error)) {
            return null;
        }
        return this.error.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.selectedStartItem;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.selectedEndItem;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection<C18590d<Long, Long>> getSelectedRanges() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C18590d(this.selectedStartItem, this.selectedEndItem));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public C18590d<Long, Long> getSelection() {
        return new C18590d<>(this.selectedStartItem, this.selectedEndItem);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String getSelectionContentDescription(Context context) {
        Resources resources = context.getResources();
        C18590d<String, String> c18590dM60336a = C10359h.m60336a(this.selectedStartItem, this.selectedEndItem);
        String str = c18590dM60336a.f94413a;
        String string = str == null ? resources.getString(R$string.mtrl_picker_announce_current_selection_none) : str;
        String str2 = c18590dM60336a.f94414b;
        return resources.getString(R$string.mtrl_picker_announce_current_range_selection, string, str2 == null ? resources.getString(R$string.mtrl_picker_announce_current_selection_none) : str2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String getSelectionDisplayString(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.selectedStartItem;
        if (l10 == null && this.selectedEndItem == null) {
            return resources.getString(R$string.mtrl_picker_range_header_unselected);
        }
        Long l11 = this.selectedEndItem;
        if (l11 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_start_selected, C10359h.m60338c(l10.longValue()));
        }
        if (l10 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_end_selected, C10359h.m60338c(l11.longValue()));
        }
        C18590d<String, String> c18590dM60336a = C10359h.m60336a(l10, l11);
        return resources.getString(R$string.mtrl_picker_range_header_selected, c18590dM60336a.f94413a, c18590dM60336a.f94414b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        Long l10 = this.selectedStartItem;
        return (l10 == null || this.selectedEndItem == null || !isValidRange(l10.longValue(), this.selectedEndItem.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View onCreateTextInputView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC10368q<C18590d<Long, Long>> abstractC10368q) {
        View viewInflate = layoutInflater.inflate(R$layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (C10397h.m60669b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.invalidRangeStartError = viewInflate.getResources().getString(R$string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatM60439f = this.textInputFormat;
        boolean z10 = simpleDateFormatM60439f != null;
        if (!z10) {
            simpleDateFormatM60439f = C10372u.m60439f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM60439f;
        Long l10 = this.selectedStartItem;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
            this.proposedTextStart = this.selectedStartItem;
        }
        Long l11 = this.selectedEndItem;
        if (l11 != null) {
            editText2.setText(simpleDateFormat.format(l11));
            this.proposedTextEnd = this.selectedEndItem;
        }
        String pattern = z10 ? simpleDateFormat.toPattern() : C10372u.m60440g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new C10347a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, abstractC10368q));
        editText2.addTextChangedListener(new C10348b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, abstractC10368q));
        DateSelector.showKeyboardWithAutoHideBehavior(editText, editText2);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long j10) {
        Long l10 = this.selectedStartItem;
        if (l10 == null) {
            this.selectedStartItem = Long.valueOf(j10);
        } else if (this.selectedEndItem == null && isValidRange(l10.longValue(), j10)) {
            this.selectedEndItem = Long.valueOf(j10);
        } else {
            this.selectedEndItem = null;
            this.selectedStartItem = Long.valueOf(j10);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setSelection(C18590d<Long, Long> c18590d) {
        Long l10 = c18590d.f94413a;
        if (l10 != null && c18590d.f94414b != null) {
            C18595i.m90001a(isValidRange(l10.longValue(), c18590d.f94414b.longValue()));
        }
        Long l11 = c18590d.f94413a;
        this.selectedStartItem = l11 == null ? null : Long.valueOf(C10372u.m60434a(l11.longValue()));
        Long l12 = c18590d.f94414b;
        this.selectedEndItem = l12 != null ? Long.valueOf(C10372u.m60434a(l12.longValue())) : null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setTextInputFormat(SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            simpleDateFormat = (SimpleDateFormat) C10372u.m60442i(simpleDateFormat);
        }
        this.textInputFormat = simpleDateFormat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.selectedStartItem);
        parcel.writeValue(this.selectedEndItem);
    }
}
