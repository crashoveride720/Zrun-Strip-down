package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyCommunicationWayParam extends BaseParameter {
    public static final int FLAG_RECONNECT_BY_BLE_ADDRESS = 0;
    public static final int FLAG_RECONNECT_BY_CHANGE_BLE_ADDRESS = 1;
    private int flag;
    private final int way;

    public NotifyCommunicationWayParam(int i10, int i11) {
        this.way = i10;
        this.flag = i11;
    }

    public int getFlag() {
        return this.flag;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.way);
        int i10 = this.flag;
        if (i10 >= 0) {
            byteArrayOutputStream.write(i10);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getWay() {
        return this.way;
    }

    public NotifyCommunicationWayParam setFlag(int i10) {
        this.flag = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "NotifyCommunicationWayParam{way=" + this.way + ", flag=" + this.flag + '}';
    }

    public NotifyCommunicationWayParam(int i10) {
        this(i10, -1);
    }
}
