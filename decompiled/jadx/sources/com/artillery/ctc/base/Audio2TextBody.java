package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.artillery.ctc.uitls.DeviceUtils;
import com.baidu.navisdk.util.common.ScreenUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Audio2TextBody implements Parcelable {
    public static final Parcelable.Creator<Audio2TextBody> CREATOR = new C2602a();
    public int channel;
    public String cuid;
    public Integer dev_pid;
    public String format;
    public String lan;
    public long len;
    public Integer lm_id;
    public int rate;
    public String speech;
    public final String tid;
    public String token;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Audio2TextBody$a */
    public static final class C2602a implements Parcelable.Creator<Audio2TextBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Audio2TextBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Audio2TextBody(parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Audio2TextBody[] newArray(int i10) {
            return new Audio2TextBody[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, String str6, int i12, C15509j c15509j) {
        String uniqueDeviceId;
        str = (i12 & 1) != 0 ? "" : str;
        long j11 = (i12 & 2) != 0 ? 0L : j10;
        String str7 = (i12 & 4) != 0 ? "pcm" : str2;
        int i13 = (i12 & 8) != 0 ? 16000 : i10;
        int i14 = (i12 & 16) != 0 ? 1 : i11;
        if ((i12 & 32) != 0) {
            uniqueDeviceId = DeviceUtils.getUniqueDeviceId();
            uniqueDeviceId.getClass();
        } else {
            uniqueDeviceId = str3;
        }
        this(str, j11, str7, i13, i14, uniqueDeviceId, (i12 & 64) != 0 ? null : num, (i12 & 128) != 0 ? null : num2, (i12 & 256) == 0 ? str4 : null, (i12 & 512) != 0 ? "" : str5, (i12 & 1024) != 0 ? "" : str6);
    }

    public static /* synthetic */ Audio2TextBody copy$default(Audio2TextBody audio2TextBody, String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, String str6, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = audio2TextBody.speech;
        }
        if ((i12 & 2) != 0) {
            j10 = audio2TextBody.len;
        }
        if ((i12 & 4) != 0) {
            str2 = audio2TextBody.format;
        }
        if ((i12 & 8) != 0) {
            i10 = audio2TextBody.rate;
        }
        if ((i12 & 16) != 0) {
            i11 = audio2TextBody.channel;
        }
        if ((i12 & 32) != 0) {
            str3 = audio2TextBody.cuid;
        }
        if ((i12 & 64) != 0) {
            num = audio2TextBody.dev_pid;
        }
        if ((i12 & 128) != 0) {
            num2 = audio2TextBody.lm_id;
        }
        if ((i12 & 256) != 0) {
            str4 = audio2TextBody.lan;
        }
        if ((i12 & 512) != 0) {
            str5 = audio2TextBody.token;
        }
        if ((i12 & 1024) != 0) {
            str6 = audio2TextBody.tid;
        }
        String str7 = str5;
        String str8 = str6;
        Integer num3 = num2;
        String str9 = str4;
        Integer num4 = num;
        int i13 = i11;
        String str10 = str2;
        return audio2TextBody.copy(str, j10, str10, i10, i13, str3, num4, num3, str9, str7, str8);
    }

    public final String component1() {
        return this.speech;
    }

    public final String component10() {
        return this.token;
    }

    public final String component11() {
        return this.tid;
    }

    public final long component2() {
        return this.len;
    }

    public final String component3() {
        return this.format;
    }

    public final int component4() {
        return this.rate;
    }

    public final int component5() {
        return this.channel;
    }

    public final String component6() {
        return this.cuid;
    }

    public final Integer component7() {
        return this.dev_pid;
    }

    public final Integer component8() {
        return this.lm_id;
    }

    public final String component9() {
        return this.lan;
    }

    public final Audio2TextBody copy(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
        return new Audio2TextBody(str, j10, str2, i10, i11, str3, num, num2, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Audio2TextBody)) {
            return false;
        }
        Audio2TextBody audio2TextBody = (Audio2TextBody) obj;
        return C15526s.m79938b(this.speech, audio2TextBody.speech) && this.len == audio2TextBody.len && C15526s.m79938b(this.format, audio2TextBody.format) && this.rate == audio2TextBody.rate && this.channel == audio2TextBody.channel && C15526s.m79938b(this.cuid, audio2TextBody.cuid) && C15526s.m79938b(this.dev_pid, audio2TextBody.dev_pid) && C15526s.m79938b(this.lm_id, audio2TextBody.lm_id) && C15526s.m79938b(this.lan, audio2TextBody.lan) && C15526s.m79938b(this.token, audio2TextBody.token) && C15526s.m79938b(this.tid, audio2TextBody.tid);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.speech.hashCode() * 31) + Long.hashCode(this.len)) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.rate)) * 31) + Integer.hashCode(this.channel)) * 31) + this.cuid.hashCode()) * 31;
        Integer num = this.dev_pid;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lm_id;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.lan;
        return ((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.token.hashCode()) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "Audio2TextBody(speech=" + this.speech + ", len=" + this.len + ", format=" + this.format + ", rate=" + this.rate + ", channel=" + this.channel + ", cuid=" + this.cuid + ", dev_pid=" + this.dev_pid + ", lm_id=" + this.lm_id + ", lan=" + this.lan + ", token=" + this.token + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.speech);
        parcel.writeLong(this.len);
        parcel.writeString(this.format);
        parcel.writeInt(this.rate);
        parcel.writeInt(this.channel);
        parcel.writeString(this.cuid);
        Integer num = this.dev_pid;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.lm_id;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.lan);
        parcel.writeString(this.token);
        parcel.writeString(this.tid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str) {
        this(str, 0L, null, 0, 0, null, null, null, null, null, null, 2046, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10) {
        this(str, j10, null, 0, 0, null, null, null, null, null, null, 2044, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2) {
        this(str, j10, str2, 0, 0, null, null, null, null, null, null, 2040, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10) {
        this(str, j10, str2, i10, 0, null, null, null, null, null, null, 2032, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11) {
        this(str, j10, str2, i10, i11, null, null, null, null, null, null, 2016, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3) {
        this(str, j10, str2, i10, i11, str3, null, null, null, null, null, 1984, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num) {
        this(str, j10, str2, i10, i11, str3, num, null, null, null, null, ScreenUtil.DEFAULT_HEIGHT, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2) {
        this(str, j10, str2, i10, i11, str3, num, num2, null, null, null, 1792, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4) {
        this(str, j10, str2, i10, i11, str3, num, num2, str4, null, null, 1536, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5) {
        this(str, j10, str2, i10, i11, str3, num, num2, str4, str5, null, 1024, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
    }

    public Audio2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
        this.speech = str;
        this.len = j10;
        this.format = str2;
        this.rate = i10;
        this.channel = i11;
        this.cuid = str3;
        this.dev_pid = num;
        this.lm_id = num2;
        this.lan = str4;
        this.token = str5;
        this.tid = str6;
    }

    public Audio2TextBody() {
        this(null, 0L, null, 0, 0, null, null, null, null, null, null, 2047, null);
    }
}
