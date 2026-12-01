package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd;

/* JADX INFO: loaded from: classes4.dex */
public class GetFileByNameTask extends GetFileTask {

    /* JADX INFO: renamed from: m */
    public final Param f65119m;

    public GetFileByNameTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl, m62550a(param));
        this.f65119m = param;
    }

    /* JADX INFO: renamed from: a */
    public static String m62550a(Param param) throws RuntimeException {
        if (param != null) {
            return param.f65120a;
        }
        C3552j.m15396a("GetFileByNameTask.Param can not be null");
        return null;
    }

    @Override // com.jieli.jl_rcsp.task.GetFileTask
    public ReadFileFromDeviceCmd.Param createParam(BluetoothDevice bluetoothDevice) {
        if (this.mRcspOp.getDeviceInfo(bluetoothDevice) != null && !this.mRcspOp.getDeviceInfo(bluetoothDevice).isGetFileByNameWithDev()) {
            this.useCrc = false;
            int i10 = this.f65119m.f65122c;
            Param param = this.f65119m;
            return new ReadFileFromDeviceCmd.StartWithNameParam(i10, param.name, param.f65121b);
        }
        Param param2 = this.f65119m;
        int i11 = param2.devHandler;
        if (i11 == -1) {
            C3552j.m15396a("please set devHandler");
            return null;
        }
        int i12 = param2.f65122c;
        Param param3 = this.f65119m;
        return new ReadFileFromDeviceCmd.StartWithDevAndNameParam(i11, i12, param3.name, param3.f65121b);
    }

    public void setName(String str) {
        Param param = this.f65119m;
        if (param != null) {
            param.name = str;
        }
    }

    public static class Param {

        /* JADX INFO: renamed from: a */
        public String f65120a;

        /* JADX INFO: renamed from: b */
        public boolean f65121b;

        /* JADX INFO: renamed from: c */
        public int f65122c;
        public int devHandler;
        public String name;

        public Param(int i10, String str, String str2, boolean z10) {
            this.devHandler = i10;
            this.name = str;
            this.f65120a = str2;
            this.f65121b = z10;
        }

        public Param(int i10, String str, String str2) {
            this(i10, str, str2, false);
        }
    }
}
