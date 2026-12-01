package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class TextStr implements Parcelable {
    public static final Parcelable.Creator<TextStr> CREATOR = new C2698a();
    private final String value;

    /* JADX INFO: renamed from: com.artillery.ctc.base.TextStr$a */
    public static final class C2698a implements Parcelable.Creator<TextStr> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextStr createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TextStr(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextStr[] newArray(int i10) {
            return new TextStr[i10];
        }
    }

    public TextStr(String str) {
        str.getClass();
        this.value = str;
    }

    public static /* synthetic */ TextStr copy$default(TextStr textStr, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = textStr.value;
        }
        return textStr.copy(str);
    }

    public final String component1() {
        return this.value;
    }

    public final TextStr copy(String str) {
        str.getClass();
        return new TextStr(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TextStr) && C15526s.m79938b(this.value, ((TextStr) obj).value);
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return "TextStr(value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.value);
    }
}
