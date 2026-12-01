package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.io.File;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Audio2TextSilkyBody implements Parcelable {
    public static final Parcelable.Creator<Audio2TextSilkyBody> CREATOR = new C2604a();
    public File file;
    public AsrSilkyModel model;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Audio2TextSilkyBody$a */
    public static final class C2604a implements Parcelable.Creator<Audio2TextSilkyBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Audio2TextSilkyBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Audio2TextSilkyBody((File) parcel.readSerializable(), parcel.readInt() == 0 ? null : AsrSilkyModel.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Audio2TextSilkyBody[] newArray(int i10) {
            return new Audio2TextSilkyBody[i10];
        }
    }

    public Audio2TextSilkyBody(File file, AsrSilkyModel asrSilkyModel) {
        file.getClass();
        this.file = file;
        this.model = asrSilkyModel;
    }

    public static /* synthetic */ Audio2TextSilkyBody copy$default(Audio2TextSilkyBody audio2TextSilkyBody, File file, AsrSilkyModel asrSilkyModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = audio2TextSilkyBody.file;
        }
        if ((i10 & 2) != 0) {
            asrSilkyModel = audio2TextSilkyBody.model;
        }
        return audio2TextSilkyBody.copy(file, asrSilkyModel);
    }

    public final File component1() {
        return this.file;
    }

    public final AsrSilkyModel component2() {
        return this.model;
    }

    public final Audio2TextSilkyBody copy(File file, AsrSilkyModel asrSilkyModel) {
        file.getClass();
        return new Audio2TextSilkyBody(file, asrSilkyModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Audio2TextSilkyBody)) {
            return false;
        }
        Audio2TextSilkyBody audio2TextSilkyBody = (Audio2TextSilkyBody) obj;
        return C15526s.m79938b(this.file, audio2TextSilkyBody.file) && C15526s.m79938b(this.model, audio2TextSilkyBody.model);
    }

    public int hashCode() {
        int iHashCode = this.file.hashCode() * 31;
        AsrSilkyModel asrSilkyModel = this.model;
        return iHashCode + (asrSilkyModel == null ? 0 : asrSilkyModel.hashCode());
    }

    public String toString() {
        return "Audio2TextSilkyBody(file=" + this.file + ", model=" + this.model + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeSerializable(this.file);
        AsrSilkyModel asrSilkyModel = this.model;
        if (asrSilkyModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            asrSilkyModel.writeToParcel(parcel, i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Audio2TextSilkyBody(File file) {
        this(file, null, 2, 0 == true ? 1 : 0);
        file.getClass();
    }

    public /* synthetic */ Audio2TextSilkyBody(File file, AsrSilkyModel asrSilkyModel, int i10, C15509j c15509j) {
        this(file, (i10 & 2) != 0 ? null : asrSilkyModel);
    }
}
