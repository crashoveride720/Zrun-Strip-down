package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.zijun.voicelib.tts.TtsConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2AudioSilkyConfig implements Parcelable {
    public static final Parcelable.Creator<Text2AudioSilkyConfig> CREATOR = new C2690a();
    public String aue;
    public String auf;
    public Integer bgs;
    public String language;
    public Integer pitch;
    public String rdn;
    public String reg;
    public int sfl;
    public Integer speed;
    public String tte;
    public String vcn;
    public Integer volume;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Text2AudioSilkyConfig$a */
    public static final class C2690a implements Parcelable.Creator<Text2AudioSilkyConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Text2AudioSilkyConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Text2AudioSilkyConfig(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Text2AudioSilkyConfig[] newArray(int i10) {
            return new Text2AudioSilkyConfig[i10];
        }
    }

    public /* synthetic */ Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, String str6, String str7, int i11, C15509j c15509j) {
        this(str, (i11 & 2) != 0 ? "lame" : str2, (i11 & 4) != 0 ? 1 : i10, (i11 & 8) != 0 ? TtsConfig.VOICE_XIAOYAN : str3, (i11 & 16) != 0 ? "utf8" : str4, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? null : num2, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : num3, (i11 & 512) != 0 ? null : num4, (i11 & 1024) != 0 ? null : str6, (i11 & 2048) != 0 ? null : str7);
    }

    public static /* synthetic */ Text2AudioSilkyConfig copy$default(Text2AudioSilkyConfig text2AudioSilkyConfig, String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = text2AudioSilkyConfig.language;
        }
        if ((i11 & 2) != 0) {
            str2 = text2AudioSilkyConfig.aue;
        }
        if ((i11 & 4) != 0) {
            i10 = text2AudioSilkyConfig.sfl;
        }
        if ((i11 & 8) != 0) {
            str3 = text2AudioSilkyConfig.vcn;
        }
        if ((i11 & 16) != 0) {
            str4 = text2AudioSilkyConfig.tte;
        }
        if ((i11 & 32) != 0) {
            num = text2AudioSilkyConfig.speed;
        }
        if ((i11 & 64) != 0) {
            num2 = text2AudioSilkyConfig.pitch;
        }
        if ((i11 & 128) != 0) {
            str5 = text2AudioSilkyConfig.auf;
        }
        if ((i11 & 256) != 0) {
            num3 = text2AudioSilkyConfig.volume;
        }
        if ((i11 & 512) != 0) {
            num4 = text2AudioSilkyConfig.bgs;
        }
        if ((i11 & 1024) != 0) {
            str6 = text2AudioSilkyConfig.reg;
        }
        if ((i11 & 2048) != 0) {
            str7 = text2AudioSilkyConfig.rdn;
        }
        String str8 = str6;
        String str9 = str7;
        Integer num5 = num3;
        Integer num6 = num4;
        Integer num7 = num2;
        String str10 = str5;
        String str11 = str4;
        Integer num8 = num;
        return text2AudioSilkyConfig.copy(str, str2, i10, str3, str11, num8, num7, str10, num5, num6, str8, str9);
    }

    public final String component1() {
        return this.language;
    }

    public final Integer component10() {
        return this.bgs;
    }

    public final String component11() {
        return this.reg;
    }

    public final String component12() {
        return this.rdn;
    }

    public final String component2() {
        return this.aue;
    }

    public final int component3() {
        return this.sfl;
    }

    public final String component4() {
        return this.vcn;
    }

    public final String component5() {
        return this.tte;
    }

    public final Integer component6() {
        return this.speed;
    }

    public final Integer component7() {
        return this.pitch;
    }

    public final String component8() {
        return this.auf;
    }

    public final Integer component9() {
        return this.volume;
    }

    public final Text2AudioSilkyConfig copy(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new Text2AudioSilkyConfig(str, str2, i10, str3, str4, num, num2, str5, num3, num4, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2AudioSilkyConfig)) {
            return false;
        }
        Text2AudioSilkyConfig text2AudioSilkyConfig = (Text2AudioSilkyConfig) obj;
        return C15526s.m79938b(this.language, text2AudioSilkyConfig.language) && C15526s.m79938b(this.aue, text2AudioSilkyConfig.aue) && this.sfl == text2AudioSilkyConfig.sfl && C15526s.m79938b(this.vcn, text2AudioSilkyConfig.vcn) && C15526s.m79938b(this.tte, text2AudioSilkyConfig.tte) && C15526s.m79938b(this.speed, text2AudioSilkyConfig.speed) && C15526s.m79938b(this.pitch, text2AudioSilkyConfig.pitch) && C15526s.m79938b(this.auf, text2AudioSilkyConfig.auf) && C15526s.m79938b(this.volume, text2AudioSilkyConfig.volume) && C15526s.m79938b(this.bgs, text2AudioSilkyConfig.bgs) && C15526s.m79938b(this.reg, text2AudioSilkyConfig.reg) && C15526s.m79938b(this.rdn, text2AudioSilkyConfig.rdn);
    }

    public int hashCode() {
        int iHashCode = ((((((this.language.hashCode() * 31) + this.aue.hashCode()) * 31) + Integer.hashCode(this.sfl)) * 31) + this.vcn.hashCode()) * 31;
        String str = this.tte;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.speed;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pitch;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.auf;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.volume;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bgs;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.reg;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rdn;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Text2AudioSilkyConfig(language=" + this.language + ", aue=" + this.aue + ", sfl=" + this.sfl + ", vcn=" + this.vcn + ", tte=" + this.tte + ", speed=" + this.speed + ", pitch=" + this.pitch + ", auf=" + this.auf + ", volume=" + this.volume + ", bgs=" + this.bgs + ", reg=" + this.reg + ", rdn=" + this.rdn + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.language);
        parcel.writeString(this.aue);
        parcel.writeInt(this.sfl);
        parcel.writeString(this.vcn);
        parcel.writeString(this.tte);
        Integer num = this.speed;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.pitch;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.auf);
        Integer num3 = this.volume;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.bgs;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        parcel.writeString(this.reg);
        parcel.writeString(this.rdn);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2) {
        this(str, str2, 0, null, null, null, null, null, null, null, null, null, 4092, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10) {
        this(str, str2, i10, null, null, null, null, null, null, null, null, null, 4088, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3) {
        this(str, str2, i10, str3, null, null, null, null, null, null, null, null, 4080, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4) {
        this(str, str2, i10, str3, str4, null, null, null, null, null, null, null, 4064, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num) {
        this(str, str2, i10, str3, str4, num, null, null, null, null, null, null, 4032, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2) {
        this(str, str2, i10, str3, str4, num, num2, null, null, null, null, null, 3968, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5) {
        this(str, str2, i10, str3, str4, num, num2, str5, null, null, null, null, 3840, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3) {
        this(str, str2, i10, str3, str4, num, num2, str5, num3, null, null, null, 3584, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4) {
        this(str, str2, i10, str3, str4, num, num2, str5, num3, num4, null, null, FileBrowseManager.f64829y, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, String str6) {
        this(str, str2, i10, str3, str4, num, num2, str5, num3, num4, str6, null, 2048, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public Text2AudioSilkyConfig(String str, String str2, int i10, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.language = str;
        this.aue = str2;
        this.sfl = i10;
        this.vcn = str3;
        this.tte = str4;
        this.speed = num;
        this.pitch = num2;
        this.auf = str5;
        this.volume = num3;
        this.bgs = num4;
        this.reg = str6;
        this.rdn = str7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioSilkyConfig(String str) {
        this(str, null, 0, null, null, null, null, null, null, null, null, null, 4094, null);
        str.getClass();
    }
}
