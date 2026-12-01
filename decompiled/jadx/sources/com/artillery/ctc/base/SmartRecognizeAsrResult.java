package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class SmartRecognizeAsrResult implements Parcelable {
    public static final Parcelable.Creator<SmartRecognizeAsrResult> CREATOR = new C2686a();
    private final int index;
    private final String language;
    private final String status;
    private final String text;

    /* JADX INFO: renamed from: com.artillery.ctc.base.SmartRecognizeAsrResult$a */
    public static final class C2686a implements Parcelable.Creator<SmartRecognizeAsrResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SmartRecognizeAsrResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SmartRecognizeAsrResult(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SmartRecognizeAsrResult[] newArray(int i10) {
            return new SmartRecognizeAsrResult[i10];
        }
    }

    public SmartRecognizeAsrResult(String str, String str2, String str3, int i10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.text = str;
        this.status = str2;
        this.language = str3;
        this.index = i10;
    }

    public static /* synthetic */ SmartRecognizeAsrResult copy$default(SmartRecognizeAsrResult smartRecognizeAsrResult, String str, String str2, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = smartRecognizeAsrResult.text;
        }
        if ((i11 & 2) != 0) {
            str2 = smartRecognizeAsrResult.status;
        }
        if ((i11 & 4) != 0) {
            str3 = smartRecognizeAsrResult.language;
        }
        if ((i11 & 8) != 0) {
            i10 = smartRecognizeAsrResult.index;
        }
        return smartRecognizeAsrResult.copy(str, str2, str3, i10);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.status;
    }

    public final String component3() {
        return this.language;
    }

    public final int component4() {
        return this.index;
    }

    public final SmartRecognizeAsrResult copy(String str, String str2, String str3, int i10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new SmartRecognizeAsrResult(str, str2, str3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartRecognizeAsrResult)) {
            return false;
        }
        SmartRecognizeAsrResult smartRecognizeAsrResult = (SmartRecognizeAsrResult) obj;
        return C15526s.m79938b(this.text, smartRecognizeAsrResult.text) && C15526s.m79938b(this.status, smartRecognizeAsrResult.status) && C15526s.m79938b(this.language, smartRecognizeAsrResult.language) && this.index == smartRecognizeAsrResult.index;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.status.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.index);
    }

    public String toString() {
        return "SmartRecognizeAsrResult(text=" + this.text + ", status=" + this.status + ", language=" + this.language + ", index=" + this.index + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.status);
        parcel.writeString(this.language);
        parcel.writeInt(this.index);
    }
}
