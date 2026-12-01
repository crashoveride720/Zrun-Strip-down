package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class OverseasRealTimeResult implements Parcelable {
    public static final Parcelable.Creator<OverseasRealTimeResult> CREATOR = new C2684a();
    private final Long end_time;
    private final String err_msg;
    private final int err_no;
    private final Long log_id;
    private final String result;

    /* JADX INFO: renamed from: sn */
    private final String f12182sn;
    private final String type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.OverseasRealTimeResult$a */
    public static final class C2684a implements Parcelable.Creator<OverseasRealTimeResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OverseasRealTimeResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OverseasRealTimeResult(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final OverseasRealTimeResult[] newArray(int i10) {
            return new OverseasRealTimeResult[i10];
        }
    }

    public OverseasRealTimeResult(int i10, String str, String str2, String str3, String str4, Long l10, Long l11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.err_no = i10;
        this.err_msg = str;
        this.type = str2;
        this.result = str3;
        this.f12182sn = str4;
        this.end_time = l10;
        this.log_id = l11;
    }

    public static /* synthetic */ OverseasRealTimeResult copy$default(OverseasRealTimeResult overseasRealTimeResult, int i10, String str, String str2, String str3, String str4, Long l10, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = overseasRealTimeResult.err_no;
        }
        if ((i11 & 2) != 0) {
            str = overseasRealTimeResult.err_msg;
        }
        if ((i11 & 4) != 0) {
            str2 = overseasRealTimeResult.type;
        }
        if ((i11 & 8) != 0) {
            str3 = overseasRealTimeResult.result;
        }
        if ((i11 & 16) != 0) {
            str4 = overseasRealTimeResult.f12182sn;
        }
        if ((i11 & 32) != 0) {
            l10 = overseasRealTimeResult.end_time;
        }
        if ((i11 & 64) != 0) {
            l11 = overseasRealTimeResult.log_id;
        }
        Long l12 = l10;
        Long l13 = l11;
        String str5 = str4;
        String str6 = str2;
        return overseasRealTimeResult.copy(i10, str, str6, str3, str5, l12, l13);
    }

    public final int component1() {
        return this.err_no;
    }

    public final String component2() {
        return this.err_msg;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.result;
    }

    public final String component5() {
        return this.f12182sn;
    }

    public final Long component6() {
        return this.end_time;
    }

    public final Long component7() {
        return this.log_id;
    }

    public final OverseasRealTimeResult copy(int i10, String str, String str2, String str3, String str4, Long l10, Long l11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new OverseasRealTimeResult(i10, str, str2, str3, str4, l10, l11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverseasRealTimeResult)) {
            return false;
        }
        OverseasRealTimeResult overseasRealTimeResult = (OverseasRealTimeResult) obj;
        return this.err_no == overseasRealTimeResult.err_no && C15526s.m79938b(this.err_msg, overseasRealTimeResult.err_msg) && C15526s.m79938b(this.type, overseasRealTimeResult.type) && C15526s.m79938b(this.result, overseasRealTimeResult.result) && C15526s.m79938b(this.f12182sn, overseasRealTimeResult.f12182sn) && C15526s.m79938b(this.end_time, overseasRealTimeResult.end_time) && C15526s.m79938b(this.log_id, overseasRealTimeResult.log_id);
    }

    public final Long getEnd_time() {
        return this.end_time;
    }

    public final String getErr_msg() {
        return this.err_msg;
    }

    public final int getErr_no() {
        return this.err_no;
    }

    public final Long getLog_id() {
        return this.log_id;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getSn() {
        return this.f12182sn;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.err_no) * 31) + this.err_msg.hashCode()) * 31) + this.type.hashCode()) * 31) + this.result.hashCode()) * 31) + this.f12182sn.hashCode()) * 31;
        Long l10 = this.end_time;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.log_id;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final boolean isFinish() {
        return C15526s.m79938b(this.type, "FINISH_TEXT");
    }

    public String toString() {
        return "OverseasRealTimeResult(err_no=" + this.err_no + ", err_msg=" + this.err_msg + ", type=" + this.type + ", result=" + this.result + ", sn=" + this.f12182sn + ", end_time=" + this.end_time + ", log_id=" + this.log_id + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.err_no);
        parcel.writeString(this.err_msg);
        parcel.writeString(this.type);
        parcel.writeString(this.result);
        parcel.writeString(this.f12182sn);
        Long l10 = this.end_time;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        Long l11 = this.log_id;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
    }

    public /* synthetic */ OverseasRealTimeResult(int i10, String str, String str2, String str3, String str4, Long l10, Long l11, int i11, C15509j c15509j) {
        this(i10, str, str2, str3, str4, (i11 & 32) != 0 ? null : l10, (i11 & 64) != 0 ? null : l11);
    }
}
