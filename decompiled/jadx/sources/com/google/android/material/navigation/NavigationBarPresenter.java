package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.SubMenuC0543l;
import com.google.android.material.badge.C10281b;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationBarPresenter implements InterfaceC0540i {

    /* JADX INFO: renamed from: a */
    public C0536e f63235a;

    /* JADX INFO: renamed from: b */
    public AbstractC10429e f63236b;

    /* JADX INFO: renamed from: c */
    public boolean f63237c = false;

    /* JADX INFO: renamed from: d */
    public int f63238d;

    /* JADX INFO: renamed from: a */
    public void m60799a(int i10) {
        this.f63238d = i10;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
    }

    /* JADX INFO: renamed from: c */
    public void m60800c(AbstractC10429e abstractC10429e) {
        this.f63236b = abstractC10429e;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: d */
    public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f63236b.m60872l(savedState.f63239a);
            this.f63236b.m60871k(C10281b.m59702b(this.f63236b.getContext(), savedState.f63240b));
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    public int getId() {
        return this.f63238d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        SavedState savedState = new SavedState();
        savedState.f63239a = this.f63236b.getSelectedItemId();
        savedState.f63240b = C10281b.m59703c(this.f63236b.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        if (this.f63237c) {
            return;
        }
        AbstractC10429e abstractC10429e = this.f63236b;
        if (z10) {
            abstractC10429e.m60864d();
        } else {
            abstractC10429e.m60873m();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: j */
    public boolean mo2117j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: k */
    public boolean mo2097k(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: l */
    public void mo2098l(Context context, C0536e c0536e) {
        this.f63235a = c0536e;
        this.f63236b.mo2082a(c0536e);
    }

    /* JADX INFO: renamed from: m */
    public void m60801m(boolean z10) {
        this.f63237c = z10;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10415a();

        /* JADX INFO: renamed from: a */
        public int f63239a;

        /* JADX INFO: renamed from: b */
        public ParcelableSparseArray f63240b;

        /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarPresenter$SavedState$a */
        public class C10415a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this.f63239a = parcel.readInt();
            this.f63240b = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f63239a);
            parcel.writeParcelable(this.f63240b, 0);
        }

        public SavedState() {
        }
    }
}
