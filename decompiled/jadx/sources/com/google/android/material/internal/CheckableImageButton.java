package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.R$attr;
import androidx.appcompat.widget.C0627n;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes4.dex */
public class CheckableImageButton extends C0627n implements Checkable {

    /* JADX INFO: renamed from: g */
    public static final int[] f63034g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d */
    public boolean f63035d;

    /* JADX INFO: renamed from: e */
    public boolean f63036e;

    /* JADX INFO: renamed from: f */
    public boolean f63037f;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a */
    public class C10385a extends C0750a {
        public C10385a() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: f */
        public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3808f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91982e0(CheckableImageButton.this.m60574a());
            c18939t.m91984f0(CheckableImageButton.this.isChecked());
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63036e = true;
        this.f63037f = true;
        C0762c1.m4019o0(this, new C10385a());
    }

    /* JADX INFO: renamed from: a */
    public boolean m60574a() {
        return this.f63036e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f63035d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f63035d) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f63034g;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.f63038a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f63038a = this.f63035d;
        return savedState;
    }

    public void setCheckable(boolean z10) {
        if (this.f63036e != z10) {
            this.f63036e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f63036e || this.f63035d == z10) {
            return;
        }
        this.f63035d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z10) {
        this.f63037f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f63037f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f63035d);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10384a();

        /* JADX INFO: renamed from: a */
        public boolean f63038a;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$SavedState$a */
        public class C10384a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m60575a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private void m60575a(Parcel parcel) {
            this.f63038a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f63038a ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.imageButtonStyle);
    }
}
