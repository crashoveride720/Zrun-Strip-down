package com.jieli.jl_rcsp.model.device.settings.p258v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkOTAState extends NetworkBase {
    public static final Parcelable.Creator<NetworkOTAState> CREATOR = new Parcelable.Creator<NetworkOTAState>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTAState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkOTAState createFromParcel(Parcel parcel) {
            return new NetworkOTAState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkOTAState[] newArray(int i10) {
            return new NetworkOTAState[i10];
        }
    };
    public static final int RESULT_UPGRADE_FAILED = 1;
    public static final int RESULT_UPGRADE_SUCCESS = 0;
    public static final int RESULT_UPGRADE_TIMEOUT = 2;
    public static final int STATE_TRANSFERRING = 2;
    public static final int STATE_UPGRADE_END = 0;
    public static final int STATE_UPGRADE_START = 1;
    private int code;
    private int state;

    public NetworkOTAState(Parcel parcel) {
        super(parcel);
        this.state = parcel.readInt();
        this.code = parcel.readInt();
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public int getState() {
        return this.state;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        this.type = -1;
        this.state = -1;
        this.code = -1;
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        this.type = CHexConver.byteToInt(bArr[0]);
        this.state = CHexConver.byteToInt(bArr[1]);
        if (bArr.length <= 2) {
            return 2;
        }
        this.code = CHexConver.byteToInt(bArr[2]);
        return 3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        int i10 = this.state;
        int i11 = this.type;
        return i10 == 0 ? new byte[]{(byte) i11, (byte) i10, (byte) this.code} : new byte[]{(byte) i11, (byte) i10};
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase
    public String toString() {
        return "NetworkOTAState{state=" + this.state + ", code=" + this.code + '}';
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.state);
        parcel.writeInt(this.code);
    }

    public NetworkOTAState(int i10, int i11) {
        super(1);
        this.state = i10;
        this.code = i11;
    }

    public NetworkOTAState(byte[] bArr) {
        super(bArr);
    }
}
