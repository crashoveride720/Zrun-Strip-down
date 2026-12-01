package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2MusicBody implements Parcelable {
    public static final Parcelable.Creator<Text2MusicBody> CREATOR = new C2697a();
    public String prompt;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Text2MusicBody$a */
    public static final class C2697a implements Parcelable.Creator<Text2MusicBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Text2MusicBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Text2MusicBody(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Text2MusicBody[] newArray(int i10) {
            return new Text2MusicBody[i10];
        }
    }

    public Text2MusicBody(String str) {
        str.getClass();
        this.prompt = str;
    }

    public static /* synthetic */ Text2MusicBody copy$default(Text2MusicBody text2MusicBody, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = text2MusicBody.prompt;
        }
        return text2MusicBody.copy(str);
    }

    public final String component1() {
        return this.prompt;
    }

    public final Text2MusicBody copy(String str) {
        str.getClass();
        return new Text2MusicBody(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Text2MusicBody) && C15526s.m79938b(this.prompt, ((Text2MusicBody) obj).prompt);
    }

    public int hashCode() {
        return this.prompt.hashCode();
    }

    public String toString() {
        return "Text2MusicBody(prompt=" + this.prompt + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.prompt);
    }
}
