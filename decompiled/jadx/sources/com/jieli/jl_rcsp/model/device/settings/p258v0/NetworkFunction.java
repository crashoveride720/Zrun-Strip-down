package com.jieli.jl_rcsp.model.device.settings.p258v0;

import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkFunction extends SettingFunction {
    public NetworkBase networkBase;

    public NetworkFunction(Parcel parcel) {
        super(parcel);
        this.networkBase = (NetworkBase) parcel.readParcelable(NetworkBase.class.getClassLoader());
    }

    public NetworkBase getNetworkBase() {
        return this.networkBase;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 > 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                if (getOp() == 1) {
                    this.networkBase = new NetworkOTA(payload);
                    return i10;
                }
                NetworkBase networkBase = new NetworkBase(payload);
                this.networkBase = networkBase;
                int type = networkBase.getType();
                if (type == 0) {
                    this.networkBase = new NetworkInfo(payload);
                    return i10;
                }
                if (type == 1) {
                    this.networkBase = new NetworkOTAState(payload);
                    return i10;
                }
            }
        }
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData
    public String toString() {
        return "NetworkFunction{networkBase=" + this.networkBase + '}';
    }

    public NetworkFunction(int i10, NetworkBase networkBase) {
        super(5, 0, i10, networkBase == null ? new byte[0] : networkBase.toData());
        this.networkBase = networkBase;
    }

    public NetworkFunction(byte[] bArr) {
        super(bArr);
    }
}
