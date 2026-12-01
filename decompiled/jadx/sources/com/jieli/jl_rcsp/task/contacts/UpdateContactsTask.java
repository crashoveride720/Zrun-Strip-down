package com.jieli.jl_rcsp.task.contacts;

import android.content.Context;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.task.CallTransferTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateContactsTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final String f65200b;

    /* JADX INFO: renamed from: c */
    public final List<DeviceContacts> f65201c;

    /* JADX INFO: renamed from: d */
    public ITask f65202d;

    @Deprecated
    public UpdateContactsTask(RcspOpImpl rcspOpImpl, Context context, List<DeviceContacts> list) throws RuntimeException {
        super(rcspOpImpl);
        if (list == null) {
            C3552j.m15396a("contacts can not be null.");
            throw null;
        }
        if (context == null) {
            this.f65200b = null;
        } else {
            this.f65200b = context.getExternalCacheDir() + File.separator + "CALL.TXT";
        }
        this.f65201c = list;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ITask iTask = this.f65202d;
            if (iTask == null) {
                callbackCancel(b10);
            } else {
                iTask.cancel(b10);
            }
        }
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase, com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        ITask iTask = this.f65202d;
        return iTask == null ? super.isRun() : iTask.isRun();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() throws Throwable {
        ITask iTask;
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
            return;
        }
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(getConnectedDevice());
        if (deviceInfo == null) {
            callbackError(8192);
            return;
        }
        if (deviceInfo.isContactsTransferBySmallFile()) {
            this.f65202d = new UpdateContactsBySmallFileTask(this.mRcspOp, this.f65201c);
        } else {
            SDCardBean targetDevFlash2First = DeviceChoseUtil.getTargetDevFlash2First();
            if (targetDevFlash2First == null) {
                callbackError(16384);
                return;
            }
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = targetDevFlash2First.getDevHandler();
            param.useFlash = targetDevFlash2First.getType() == 2;
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(this.f65200b);
                        try {
                            byte[] data = DeviceContacts.toData(this.f65201c);
                            if (data.length == 0) {
                                data = new byte[20];
                            }
                            fileOutputStream2.write(data);
                            this.f65202d = new CallTransferTask(this.mRcspOp, this.f65200b, param);
                            fileOutputStream2.close();
                        } catch (IOException e10) {
                            e = e10;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            callbackError(16389, "IO Exception = " + e.getMessage());
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            iTask = this.f65202d;
                            if (iTask != null) {
                                iTask.setListener(this.listener);
                                this.f65202d.start();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                } catch (IOException e13) {
                    e = e13;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        iTask = this.f65202d;
        if (iTask != null) {
            iTask.setListener(this.listener);
            this.f65202d.start();
        }
    }

    public UpdateContactsTask(RcspOpImpl rcspOpImpl, String str, List<DeviceContacts> list) throws RuntimeException {
        super(rcspOpImpl);
        if (list != null) {
            this.f65200b = str;
            this.f65201c = list;
        } else {
            C3552j.m15396a("contacts can not be null.");
            throw null;
        }
    }
}
