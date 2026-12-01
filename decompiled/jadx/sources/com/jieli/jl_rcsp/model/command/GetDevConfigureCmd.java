package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.CommandWithResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.configuration.DongleConfiguration;
import com.jieli.jl_rcsp.model.device.configuration.SoundBoxConfiguration;
import com.jieli.jl_rcsp.model.device.configuration.TwsHeadsetConfiguration;
import com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public class GetDevConfigureCmd extends CommandWithResponse<Response> {
    public GetDevConfigureCmd() {
        super(Command.CMD_GET_DEVICE_CONFIG_INFO, GetDevConfigureCmd.class.getSimpleName());
    }

    public static class Response extends CommonResponse implements IDataOp {
        private DeviceConfiguration deviceConfiguration;

        public Response() {
            this(new DeviceConfiguration());
        }

        public byte[] getData() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            return deviceConfiguration == null ? new byte[0] : deviceConfiguration.getData();
        }

        public DeviceConfiguration getDeviceConfiguration() {
            return this.deviceConfiguration;
        }

        public int getProductFlag() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            if (deviceConfiguration == null) {
                return -1;
            }
            return deviceConfiguration.getType();
        }

        public int getVersion() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            if (deviceConfiguration == null) {
                return 0;
            }
            return deviceConfiguration.getVersion();
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            DeviceConfiguration watchConfiguration;
            if (bArr == null || bArr.length < 2) {
                return 0;
            }
            setRawData(bArr);
            if (this.deviceConfiguration == null) {
                this.deviceConfiguration = new DeviceConfiguration();
            }
            int i10 = this.deviceConfiguration.parse(bArr);
            if (i10 > 0) {
                int type = this.deviceConfiguration.getType();
                if (type == 0) {
                    watchConfiguration = new WatchConfiguration();
                } else if (type == 1) {
                    watchConfiguration = new TwsHeadsetConfiguration();
                } else if (type != 2) {
                    watchConfiguration = type != 3 ? null : new DongleConfiguration();
                } else {
                    watchConfiguration = new SoundBoxConfiguration();
                }
                if (watchConfiguration != null && watchConfiguration.parse(bArr) > 0) {
                    this.deviceConfiguration = watchConfiguration;
                }
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            return deviceConfiguration == null ? new byte[0] : deviceConfiguration.toData();
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "Response{deviceConfiguration=" + this.deviceConfiguration + '}';
        }

        public Response(DeviceConfiguration deviceConfiguration) {
            this.deviceConfiguration = deviceConfiguration;
        }
    }
}
