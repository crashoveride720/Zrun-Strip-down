package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2AudioSilkyBody implements Parcelable {
    public static final Parcelable.Creator<Text2AudioSilkyBody> CREATOR = new C2689a();
    public Text2AudioSilkyConfig config;
    public String text;
    public final String tid;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Text2AudioSilkyBody$a */
    public static final class C2689a implements Parcelable.Creator<Text2AudioSilkyBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Text2AudioSilkyBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Text2AudioSilkyBody(parcel.readString(), parcel.readInt() == 0 ? null : Text2AudioSilkyConfig.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Text2AudioSilkyBody[] newArray(int i10) {
            return new Text2AudioSilkyBody[i10];
        }
    }

    public /* synthetic */ Text2AudioSilkyBody(String str, Text2AudioSilkyConfig text2AudioSilkyConfig, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : text2AudioSilkyConfig, (i10 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ Text2AudioSilkyBody copy$default(Text2AudioSilkyBody text2AudioSilkyBody, String str, Text2AudioSilkyConfig text2AudioSilkyConfig, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = text2AudioSilkyBody.text;
        }
        if ((i10 & 2) != 0) {
            text2AudioSilkyConfig = text2AudioSilkyBody.config;
        }
        if ((i10 & 4) != 0) {
            str2 = text2AudioSilkyBody.tid;
        }
        return text2AudioSilkyBody.copy(str, text2AudioSilkyConfig, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final Text2AudioSilkyConfig component2() {
        return this.config;
    }

    public final String component3() {
        return this.tid;
    }

    public final Text2AudioSilkyBody copy(String str, Text2AudioSilkyConfig text2AudioSilkyConfig, String str2) {
        str.getClass();
        str2.getClass();
        return new Text2AudioSilkyBody(str, text2AudioSilkyConfig, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2AudioSilkyBody)) {
            return false;
        }
        Text2AudioSilkyBody text2AudioSilkyBody = (Text2AudioSilkyBody) obj;
        return C15526s.m79938b(this.text, text2AudioSilkyBody.text) && C15526s.m79938b(this.config, text2AudioSilkyBody.config) && C15526s.m79938b(this.tid, text2AudioSilkyBody.tid);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Text2AudioSilkyConfig text2AudioSilkyConfig = this.config;
        return ((iHashCode + (text2AudioSilkyConfig == null ? 0 : text2AudioSilkyConfig.hashCode())) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "Text2AudioSilkyBody(text=" + this.text + ", config=" + this.config + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.text);
        Text2AudioSilkyConfig text2AudioSilkyConfig = this.config;
        if (text2AudioSilkyConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            text2AudioSilkyConfig.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.tid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyBody(String str) {
        this(str, null, null, 6, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyBody(String str, Text2AudioSilkyConfig text2AudioSilkyConfig) {
        this(str, text2AudioSilkyConfig, null, 4, null);
        str.getClass();
    }

    public Text2AudioSilkyBody(String str, Text2AudioSilkyConfig text2AudioSilkyConfig, String str2) {
        str.getClass();
        str2.getClass();
        this.text = str;
        this.config = text2AudioSilkyConfig;
        this.tid = str2;
    }

    public Text2AudioSilkyBody() {
        this(null, null, null, 7, null);
    }
}
