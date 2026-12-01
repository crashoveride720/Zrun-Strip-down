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
public final class Text2AudioBody implements Parcelable {
    public static final Parcelable.Creator<Text2AudioBody> CREATOR = new C2688a();
    public int aue;
    public String ctp;
    public String cuid;
    public String lan;
    public int per;
    public int pit;
    public int spd;
    public String tex;
    public final String tid;
    public String tok;
    public int vol;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Text2AudioBody$a */
    public static final class C2688a implements Parcelable.Creator<Text2AudioBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Text2AudioBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Text2AudioBody(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Text2AudioBody[] newArray(int i10) {
            return new Text2AudioBody[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14, String str5, String str6, int i15, C15509j c15509j) {
        String uniqueDeviceId;
        String str7 = (i15 & 2) != 0 ? "zh" : str2;
        if ((i15 & 4) != 0) {
            uniqueDeviceId = DeviceUtils.getUniqueDeviceId();
            uniqueDeviceId.getClass();
        } else {
            uniqueDeviceId = str3;
        }
        this(str, str7, uniqueDeviceId, (i15 & 8) != 0 ? "1" : str4, (i15 & 16) != 0 ? 5 : i10, (i15 & 32) != 0 ? 5 : i11, (i15 & 64) == 0 ? i12 : 5, (i15 & 128) != 0 ? 3 : i13, (i15 & 256) == 0 ? i14 : 3, (i15 & 512) != 0 ? "" : str5, (i15 & 1024) != 0 ? "" : str6);
    }

    public static /* synthetic */ Text2AudioBody copy$default(Text2AudioBody text2AudioBody, String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14, String str5, String str6, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = text2AudioBody.tex;
        }
        if ((i15 & 2) != 0) {
            str2 = text2AudioBody.lan;
        }
        if ((i15 & 4) != 0) {
            str3 = text2AudioBody.cuid;
        }
        if ((i15 & 8) != 0) {
            str4 = text2AudioBody.ctp;
        }
        if ((i15 & 16) != 0) {
            i10 = text2AudioBody.spd;
        }
        if ((i15 & 32) != 0) {
            i11 = text2AudioBody.pit;
        }
        if ((i15 & 64) != 0) {
            i12 = text2AudioBody.vol;
        }
        if ((i15 & 128) != 0) {
            i13 = text2AudioBody.per;
        }
        if ((i15 & 256) != 0) {
            i14 = text2AudioBody.aue;
        }
        if ((i15 & 512) != 0) {
            str5 = text2AudioBody.tok;
        }
        if ((i15 & 1024) != 0) {
            str6 = text2AudioBody.tid;
        }
        String str7 = str5;
        String str8 = str6;
        int i16 = i13;
        int i17 = i14;
        int i18 = i11;
        int i19 = i12;
        int i20 = i10;
        String str9 = str3;
        return text2AudioBody.copy(str, str2, str9, str4, i20, i18, i19, i16, i17, str7, str8);
    }

    public final String component1() {
        return this.tex;
    }

    public final String component10() {
        return this.tok;
    }

    public final String component11() {
        return this.tid;
    }

    public final String component2() {
        return this.lan;
    }

    public final String component3() {
        return this.cuid;
    }

    public final String component4() {
        return this.ctp;
    }

    public final int component5() {
        return this.spd;
    }

    public final int component6() {
        return this.pit;
    }

    public final int component7() {
        return this.vol;
    }

    public final int component8() {
        return this.per;
    }

    public final int component9() {
        return this.aue;
    }

    public final Text2AudioBody copy(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new Text2AudioBody(str, str2, str3, str4, i10, i11, i12, i13, i14, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2AudioBody)) {
            return false;
        }
        Text2AudioBody text2AudioBody = (Text2AudioBody) obj;
        return C15526s.m79938b(this.tex, text2AudioBody.tex) && C15526s.m79938b(this.lan, text2AudioBody.lan) && C15526s.m79938b(this.cuid, text2AudioBody.cuid) && C15526s.m79938b(this.ctp, text2AudioBody.ctp) && this.spd == text2AudioBody.spd && this.pit == text2AudioBody.pit && this.vol == text2AudioBody.vol && this.per == text2AudioBody.per && this.aue == text2AudioBody.aue && C15526s.m79938b(this.tok, text2AudioBody.tok) && C15526s.m79938b(this.tid, text2AudioBody.tid);
    }

    public int hashCode() {
        return (((((((((((((((((((this.tex.hashCode() * 31) + this.lan.hashCode()) * 31) + this.cuid.hashCode()) * 31) + this.ctp.hashCode()) * 31) + Integer.hashCode(this.spd)) * 31) + Integer.hashCode(this.pit)) * 31) + Integer.hashCode(this.vol)) * 31) + Integer.hashCode(this.per)) * 31) + Integer.hashCode(this.aue)) * 31) + this.tok.hashCode()) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "Text2AudioBody(tex=" + this.tex + ", lan=" + this.lan + ", cuid=" + this.cuid + ", ctp=" + this.ctp + ", spd=" + this.spd + ", pit=" + this.pit + ", vol=" + this.vol + ", per=" + this.per + ", aue=" + this.aue + ", tok=" + this.tok + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.tex);
        parcel.writeString(this.lan);
        parcel.writeString(this.cuid);
        parcel.writeString(this.ctp);
        parcel.writeInt(this.spd);
        parcel.writeInt(this.pit);
        parcel.writeInt(this.vol);
        parcel.writeInt(this.per);
        parcel.writeInt(this.aue);
        parcel.writeString(this.tok);
        parcel.writeString(this.tid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2) {
        this(str, str2, null, null, 0, 0, 0, 0, 0, null, null, 2044, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3) {
        this(str, str2, str3, null, 0, 0, 0, 0, 0, null, null, 2040, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, 0, 0, 0, 0, 0, null, null, 2032, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10) {
        this(str, str2, str3, str4, i10, 0, 0, 0, 0, null, null, 2016, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11) {
        this(str, str2, str3, str4, i10, i11, 0, 0, 0, null, null, 1984, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12) {
        this(str, str2, str3, str4, i10, i11, i12, 0, 0, null, null, ScreenUtil.DEFAULT_HEIGHT, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13) {
        this(str, str2, str3, str4, i10, i11, i12, i13, 0, null, null, 1792, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14) {
        this(str, str2, str3, str4, i10, i11, i12, i13, i14, null, null, 1536, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14, String str5) {
        this(str, str2, str3, str4, i10, i11, i12, i13, i14, str5, null, 1024, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    public Text2AudioBody(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, int i14, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.tex = str;
        this.lan = str2;
        this.cuid = str3;
        this.ctp = str4;
        this.spd = i10;
        this.pit = i11;
        this.vol = i12;
        this.per = i13;
        this.aue = i14;
        this.tok = str5;
        this.tid = str6;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Text2AudioBody(String str) {
        this(str, null, null, null, 0, 0, 0, 0, 0, null, null, 2046, null);
        str.getClass();
    }
}
