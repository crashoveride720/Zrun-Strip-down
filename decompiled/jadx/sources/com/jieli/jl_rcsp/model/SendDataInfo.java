package com.jieli.jl_rcsp.model;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.tool.datahandles.ParseHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SendDataInfo extends DataInfo {
    private final int cmdType;
    private CommandBase command;
    private int deviceReceiveMtu;
    private boolean isSend;
    private RcspCommandCallback rcspCmdCallback;
    private int reSendCount;
    private int reSendMax;
    private long sendTime;
    private int timeoutMs;

    public SendDataInfo(BluetoothDevice bluetoothDevice, int i10, CommandBase commandBase, int i11, RcspCommandCallback rcspCommandCallback) {
        super(0, bluetoothDevice);
        this.deviceReceiveMtu = 530;
        this.reSendMax = 3;
        this.cmdType = i10;
        this.command = commandBase;
        this.timeoutMs = i11;
        this.rcspCmdCallback = rcspCommandCallback;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            SendDataInfo sendDataInfo = (SendDataInfo) obj;
            if (this.cmdType == sendDataInfo.cmdType && Objects.equals(this.command, sendDataInfo.command)) {
                return true;
            }
        }
        return false;
    }

    public BasePacket getBasePacket() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return null;
        }
        return ParseHelper.convert2BasePacket(commandBase, this.cmdType);
    }

    public int getCmdType() {
        return this.cmdType;
    }

    public CommandBase getCommand() {
        return this.command;
    }

    public int getDeviceReceiveMtu() {
        return this.deviceReceiveMtu;
    }

    public int getOpCode() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return Integer.MAX_VALUE;
        }
        return commandBase.getId();
    }

    public RcspCommandCallback getRcspCmdCallback() {
        return this.rcspCmdCallback;
    }

    public int getReSendCount() {
        return this.reSendCount;
    }

    public int getReSendMax() {
        return this.reSendMax;
    }

    public byte[] getSendData() {
        BasePacket basePacket = getBasePacket();
        return basePacket == null ? new byte[0] : ParseHelper.packSendBasePacket(basePacket);
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getSn() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return -1;
        }
        return commandBase.getOpCodeSn();
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.cmdType), this.command);
    }

    public boolean isSend() {
        return this.isSend;
    }

    public void setCommand(CommandBase commandBase) {
        if (commandBase == null) {
            return;
        }
        this.command = commandBase;
    }

    public SendDataInfo setDeviceReceiveMtu(int i10) {
        this.deviceReceiveMtu = i10;
        return this;
    }

    public SendDataInfo setRcspCmdCallback(RcspCommandCallback rcspCommandCallback) {
        this.rcspCmdCallback = rcspCommandCallback;
        return this;
    }

    public SendDataInfo setReSendCount(int i10) {
        this.reSendCount = i10;
        return this;
    }

    public SendDataInfo setReSendMax(int i10) {
        this.reSendMax = i10;
        return this;
    }

    public SendDataInfo setSend(boolean z10) {
        this.isSend = z10;
        return this;
    }

    public SendDataInfo setSendTime(long j10) {
        this.sendTime = j10;
        return this;
    }

    public SendDataInfo setTimeoutMs(int i10) {
        this.timeoutMs = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.DataInfo
    public String toString() {
        return "SendDataInfo{device=" + this.device + ",\n cmdType=" + this.cmdType + ", command=" + this.command + ",\n timeoutMs=" + this.timeoutMs + ", rcspCmdCallback=" + this.rcspCmdCallback + ", deviceReceiveMtu=" + this.deviceReceiveMtu + ", reSendMax=" + this.reSendMax + ", reSendCount=" + this.reSendCount + ", isSend=" + this.isSend + ", sendTime=" + this.sendTime + '}';
    }
}
