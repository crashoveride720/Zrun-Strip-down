package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import p456ld.C15703m0;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new C8562a();

    /* JADX INFO: renamed from: ID */
    public static final String f41882ID = "----";
    public final String description;
    public final String domain;
    public final String text;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.id3.InternalFrame$a */
    public class C8562a implements Parcelable.Creator<InternalFrame> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i10) {
            return new InternalFrame[i10];
        }
    }

    public InternalFrame(Parcel parcel) {
        super(f41882ID);
        this.domain = (String) C15703m0.m80634j(parcel.readString());
        this.description = (String) C15703m0.m80634j(parcel.readString());
        this.text = (String) C15703m0.m80634j(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && InternalFrame.class == obj.getClass()) {
            InternalFrame internalFrame = (InternalFrame) obj;
            if (C15703m0.m80620c(this.description, internalFrame.description) && C15703m0.m80620c(this.domain, internalFrame.domain) && C15703m0.m80620c(this.text, internalFrame.text)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.domain;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f41881id;
        String str2 = this.domain;
        String str3 = this.description;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": domain=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f41881id);
        parcel.writeString(this.domain);
        parcel.writeString(this.text);
    }

    public InternalFrame(String str, String str2, String str3) {
        super(f41882ID);
        this.domain = str;
        this.description = str2;
        this.text = str3;
    }
}
