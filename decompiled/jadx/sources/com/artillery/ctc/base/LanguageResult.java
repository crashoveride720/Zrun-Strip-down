package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class LanguageResult implements Parcelable {
    public static final Parcelable.Creator<LanguageResult> CREATOR = new C2672a();
    private final String language;
    private final String vcn;

    /* JADX INFO: renamed from: com.artillery.ctc.base.LanguageResult$a */
    public static final class C2672a implements Parcelable.Creator<LanguageResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LanguageResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LanguageResult(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LanguageResult[] newArray(int i10) {
            return new LanguageResult[i10];
        }
    }

    public LanguageResult(String str, String str2) {
        str.getClass();
        this.language = str;
        this.vcn = str2;
    }

    public static /* synthetic */ LanguageResult copy$default(LanguageResult languageResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = languageResult.language;
        }
        if ((i10 & 2) != 0) {
            str2 = languageResult.vcn;
        }
        return languageResult.copy(str, str2);
    }

    public final String component1() {
        return this.language;
    }

    public final String component2() {
        return this.vcn;
    }

    public final LanguageResult copy(String str, String str2) {
        str.getClass();
        return new LanguageResult(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LanguageResult)) {
            return false;
        }
        LanguageResult languageResult = (LanguageResult) obj;
        return C15526s.m79938b(this.language, languageResult.language) && C15526s.m79938b(this.vcn, languageResult.vcn);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getVcn() {
        return this.vcn;
    }

    public int hashCode() {
        int iHashCode = this.language.hashCode() * 31;
        String str = this.vcn;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LanguageResult(language=" + this.language + ", vcn=" + this.vcn + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.language);
        parcel.writeString(this.vcn);
    }

    public /* synthetic */ LanguageResult(String str, String str2, int i10, C15509j c15509j) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }
}
