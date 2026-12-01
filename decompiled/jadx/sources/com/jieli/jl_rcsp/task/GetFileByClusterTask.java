package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd;

/* JADX INFO: loaded from: classes4.dex */
public class GetFileByClusterTask extends GetFileTask {

    /* JADX INFO: renamed from: m */
    public final Param f65118m;

    public static class Param {
        public int cluster;
        public int devHandler;
        public int offset;
        public String outPath;

        public Param(int i10, int i11, int i12, String str) {
            this.devHandler = i10;
            this.offset = i11;
            this.cluster = i12;
            this.outPath = str;
        }
    }

    public GetFileByClusterTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl, m62549a(param));
        this.f65118m = param;
    }

    /* JADX INFO: renamed from: a */
    public static String m62549a(Param param) throws RuntimeException {
        if (param != null) {
            return param.outPath;
        }
        C3552j.m15396a("GetFileByClusterTask.Param can not be null");
        return null;
    }

    @Override // com.jieli.jl_rcsp.task.GetFileTask
    public ReadFileFromDeviceCmd.Param createParam(BluetoothDevice bluetoothDevice) {
        Param param = this.f65118m;
        return new ReadFileFromDeviceCmd.StartWithClusterParam(param.devHandler, param.offset, param.cluster);
    }
}
