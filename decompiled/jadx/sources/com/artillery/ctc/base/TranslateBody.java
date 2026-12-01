package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class TranslateBody implements Parcelable, BaseCat {
    public static final Parcelable.Creator<TranslateBody> CREATOR = new C2699a();
    public String from;
    public String text;
    private final String tid;

    /* JADX INFO: renamed from: to */
    public String f12190to;
    public int type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.TranslateBody$a */
    public static final class C2699a implements Parcelable.Creator<TranslateBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TranslateBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TranslateBody(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TranslateBody[] newArray(int i10) {
            return new TranslateBody[i10];
        }
    }

    public TranslateBody(String str, String str2, String str3, int i10, String str4) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        this.text = str;
        this.from = str2;
        this.f12190to = str3;
        this.type = i10;
        this.tid = str4;
    }

    public static /* synthetic */ TranslateBody copy$default(TranslateBody translateBody, String str, String str2, String str3, int i10, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = translateBody.text;
        }
        if ((i11 & 2) != 0) {
            str2 = translateBody.from;
        }
        if ((i11 & 4) != 0) {
            str3 = translateBody.f12190to;
        }
        if ((i11 & 8) != 0) {
            i10 = translateBody.type;
        }
        if ((i11 & 16) != 0) {
            str4 = translateBody.tid;
        }
        String str5 = str4;
        String str6 = str3;
        return translateBody.copy(str, str2, str6, i10, str5);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.from;
    }

    public final String component3() {
        return this.f12190to;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.tid;
    }

    public final TranslateBody copy(String str, String str2, String str3, int i10, String str4) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        return new TranslateBody(str, str2, str3, i10, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslateBody)) {
            return false;
        }
        TranslateBody translateBody = (TranslateBody) obj;
        return C15526s.m79938b(this.text, translateBody.text) && C15526s.m79938b(this.from, translateBody.from) && C15526s.m79938b(this.f12190to, translateBody.f12190to) && this.type == translateBody.type && C15526s.m79938b(this.tid, translateBody.tid);
    }

    @Override // com.artillery.ctc.base.BaseCat
    public int getCatType() {
        return this.type;
    }

    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.from;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f12190to.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "TranslateBody(text=" + this.text + ", from=" + this.from + ", to=" + this.f12190to + ", type=" + this.type + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.from);
        parcel.writeString(this.f12190to);
        parcel.writeInt(this.type);
        parcel.writeString(this.tid);
    }

    public /* synthetic */ TranslateBody(String str, String str2, String str3, int i10, String str4, int i11, C15509j c15509j) {
        this(str, str2, str3, (i11 & 8) != 0 ? 2 : i10, (i11 & 16) != 0 ? "" : str4);
    }
}
