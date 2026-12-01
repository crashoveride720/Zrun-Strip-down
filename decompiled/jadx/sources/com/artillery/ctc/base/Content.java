package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Content implements Parcelable {
    public static final Parcelable.Creator<Content> CREATOR = new C2618a();
    private final int index;
    private final TextStr text;
    private final String type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Content$a */
    public static final class C2618a implements Parcelable.Creator<Content> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Content createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Content(parcel.readInt(), TextStr.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Content[] newArray(int i10) {
            return new Content[i10];
        }
    }

    public Content(int i10, TextStr textStr, String str) {
        textStr.getClass();
        str.getClass();
        this.index = i10;
        this.text = textStr;
        this.type = str;
    }

    public static /* synthetic */ Content copy$default(Content content, int i10, TextStr textStr, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = content.index;
        }
        if ((i11 & 2) != 0) {
            textStr = content.text;
        }
        if ((i11 & 4) != 0) {
            str = content.type;
        }
        return content.copy(i10, textStr, str);
    }

    public final int component1() {
        return this.index;
    }

    public final TextStr component2() {
        return this.text;
    }

    public final String component3() {
        return this.type;
    }

    public final Content copy(int i10, TextStr textStr, String str) {
        textStr.getClass();
        str.getClass();
        return new Content(i10, textStr, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        return this.index == content.index && C15526s.m79938b(this.text, content.text) && C15526s.m79938b(this.type, content.type);
    }

    public final int getIndex() {
        return this.index;
    }

    public final TextStr getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + this.text.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "Content(index=" + this.index + ", text=" + this.text + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.index);
        this.text.writeToParcel(parcel, i10);
        parcel.writeString(this.type);
    }
}
