package com.jieli.jl_rcsp.task.contacts;

import android.content.Context;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.task.GetFileByNameTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ReadContactsTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final String f65191b;

    /* JADX INFO: renamed from: c */
    public ITask f65192c;

    /* JADX INFO: renamed from: d */
    public List<DeviceContacts> f65193d;

    @Deprecated
    public ReadContactsTask(RcspOpImpl rcspOpImpl, Context context) {
        super(rcspOpImpl);
        if (context == null) {
            this.f65191b = "";
            return;
        }
        this.f65191b = context.getExternalCacheDir() + File.separator + "read_call.txt";
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ITask iTask = this.f65192c;
            if (iTask == null) {
                callbackCancel(b10);
            } else {
                iTask.cancel(b10);
            }
        }
    }

    public List<DeviceContacts> getContacts() {
        return this.f65193d;
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase, com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        ITask iTask = this.f65192c;
        return iTask == null ? super.isRun() : iTask.isRun();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(getConnectedDevice());
        if (deviceInfo == null) {
            JL_Log.m62987e(this.tag, "start", "Device is disconnected.");
            callbackError(8192);
            return;
        }
        if (deviceInfo.isContactsTransferBySmallFile()) {
            this.f65192c = new ReadContactsBySmallFileTask(this.mRcspOp);
        } else {
            SDCardBean targetDevFlash2First = DeviceChoseUtil.getTargetDevFlash2First();
            if (targetDevFlash2First == null) {
                JL_Log.m62987e(this.tag, "start", "no target dev");
                callbackError(16384);
                return;
            } else {
                this.f65192c = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(targetDevFlash2First.getDevHandler(), "CALL.TXT", this.f65191b, false));
            }
        }
        this.f65192c.setListener(new TaskListener() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsTask.1
            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onBegin() {
                ReadContactsTask.this.callbackBegin();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i10) {
                ReadContactsTask.this.callbackCancel(i10);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i10, String str) {
                ReadContactsTask.this.callbackError(i10, str);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() throws Throwable {
                FileInputStream fileInputStream;
                IOException e10;
                if (ReadContactsTask.this.f65192c instanceof ReadContactsBySmallFileTask) {
                    ReadContactsTask.this.f65193d = ((ReadContactsBySmallFileTask) ReadContactsTask.this.f65192c).getContacts();
                } else {
                    try {
                        try {
                            try {
                                fileInputStream = new FileInputStream(ReadContactsTask.this.f65191b);
                                try {
                                    byte[] bArr = new byte[fileInputStream.available()];
                                    int iMax = Math.max(fileInputStream.read(bArr), 0);
                                    byte[] bArr2 = new byte[iMax];
                                    System.arraycopy(bArr, 0, bArr2, 0, iMax);
                                    ReadContactsTask.this.f65193d = DeviceContacts.fromData((short) 0, bArr2);
                                    fileInputStream.close();
                                } catch (IOException e11) {
                                    e10 = e11;
                                    e10.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    ReadContactsTask.this.callbackFinish();
                                }
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        } catch (IOException e13) {
                            fileInputStream = null;
                            e10 = e13;
                        } catch (Throwable th2) {
                            fileInputStream = null;
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                ReadContactsTask.this.callbackFinish();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onProgress(int i10) {
                ReadContactsTask.this.callbackProgress(i10);
            }
        });
        this.f65192c.start();
    }

    public ReadContactsTask(RcspOpImpl rcspOpImpl, String str) throws RuntimeException {
        super(rcspOpImpl);
        this.f65191b = str;
    }
}
