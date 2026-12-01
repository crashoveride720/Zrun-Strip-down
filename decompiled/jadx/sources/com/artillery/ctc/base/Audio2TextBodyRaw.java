package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.artillery.ctc.uitls.DeviceUtils;
import java.io.File;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Audio2TextBodyRaw implements Parcelable {
    public static final Parcelable.Creator<Audio2TextBodyRaw> CREATOR = new C2603a();
    public String cuid;
    public Integer dev_pid;
    public String language;
    public File rawFile;
    public String tid;
    public String token;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Audio2TextBodyRaw$a */
    public static final class C2603a implements Parcelable.Creator<Audio2TextBodyRaw> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Audio2TextBodyRaw createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Audio2TextBodyRaw((File) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Audio2TextBodyRaw[] newArray(int i10) {
            return new Audio2TextBodyRaw[i10];
        }
    }

    public /* synthetic */ Audio2TextBodyRaw(File file, String str, Integer num, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this(file, (i10 & 2) != 0 ? DeviceUtils.getUniqueDeviceId() : str, (i10 & 4) != 0 ? 1537 : num, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4);
    }

    public static /* synthetic */ Audio2TextBodyRaw copy$default(Audio2TextBodyRaw audio2TextBodyRaw, File file, String str, Integer num, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = audio2TextBodyRaw.rawFile;
        }
        if ((i10 & 2) != 0) {
            str = audio2TextBodyRaw.cuid;
        }
        if ((i10 & 4) != 0) {
            num = audio2TextBodyRaw.dev_pid;
        }
        if ((i10 & 8) != 0) {
            str2 = audio2TextBodyRaw.token;
        }
        if ((i10 & 16) != 0) {
            str3 = audio2TextBodyRaw.tid;
        }
        if ((i10 & 32) != 0) {
            str4 = audio2TextBodyRaw.language;
        }
        String str5 = str3;
        String str6 = str4;
        return audio2TextBodyRaw.copy(file, str, num, str2, str5, str6);
    }

    public final File component1() {
        return this.rawFile;
    }

    public final String component2() {
        return this.cuid;
    }

    public final Integer component3() {
        return this.dev_pid;
    }

    public final String component4() {
        return this.token;
    }

    public final String component5() {
        return this.tid;
    }

    public final String component6() {
        return this.language;
    }

    public final Audio2TextBodyRaw copy(File file, String str, Integer num, String str2, String str3, String str4) {
        file.getClass();
        str3.getClass();
        str4.getClass();
        return new Audio2TextBodyRaw(file, str, num, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Audio2TextBodyRaw)) {
            return false;
        }
        Audio2TextBodyRaw audio2TextBodyRaw = (Audio2TextBodyRaw) obj;
        return C15526s.m79938b(this.rawFile, audio2TextBodyRaw.rawFile) && C15526s.m79938b(this.cuid, audio2TextBodyRaw.cuid) && C15526s.m79938b(this.dev_pid, audio2TextBodyRaw.dev_pid) && C15526s.m79938b(this.token, audio2TextBodyRaw.token) && C15526s.m79938b(this.tid, audio2TextBodyRaw.tid) && C15526s.m79938b(this.language, audio2TextBodyRaw.language);
    }

    public int hashCode() {
        int iHashCode = this.rawFile.hashCode() * 31;
        String str = this.cuid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.dev_pid;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.token;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tid.hashCode()) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "Audio2TextBodyRaw(rawFile=" + this.rawFile + ", cuid=" + this.cuid + ", dev_pid=" + this.dev_pid + ", token=" + this.token + ", tid=" + this.tid + ", language=" + this.language + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iIntValue;
        parcel.getClass();
        parcel.writeSerializable(this.rawFile);
        parcel.writeString(this.cuid);
        Integer num = this.dev_pid;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeString(this.token);
        parcel.writeString(this.tid);
        parcel.writeString(this.language);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBodyRaw(File file, String str) {
        this(file, str, null, null, null, null, 60, null);
        file.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBodyRaw(File file, String str, Integer num) {
        this(file, str, num, null, null, null, 56, null);
        file.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBodyRaw(File file, String str, Integer num, String str2) {
        this(file, str, num, str2, null, null, 48, null);
        file.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBodyRaw(File file, String str, Integer num, String str2, String str3) {
        this(file, str, num, str2, str3, null, 32, null);
        file.getClass();
        str3.getClass();
    }

    public Audio2TextBodyRaw(File file, String str, Integer num, String str2, String str3, String str4) {
        file.getClass();
        str3.getClass();
        str4.getClass();
        this.rawFile = file;
        this.cuid = str;
        this.dev_pid = num;
        this.token = str2;
        this.tid = str3;
        this.language = str4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBodyRaw(File file) {
        this(file, null, null, null, null, null, 62, null);
        file.getClass();
    }
}
