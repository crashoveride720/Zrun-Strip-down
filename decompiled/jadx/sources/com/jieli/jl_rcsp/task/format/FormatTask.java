package com.jieli.jl_rcsp.task.format;

import android.content.Context;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.task.CallTransferTask;
import com.jieli.jl_rcsp.task.GetFileByNameTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class FormatTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final Context f65214b;

    /* JADX INFO: renamed from: c */
    public final SDCardBean f65215c;

    /* JADX INFO: renamed from: d */
    public final Queue<ITask> f65216d;

    public class AddTaskListener extends NextListener {

        /* JADX INFO: renamed from: c */
        public final ITask f65217c;

        public AddTaskListener(ITask iTask, String str) {
            super(str);
            this.f65217c = iTask;
        }

        @Override // com.jieli.jl_rcsp.task.format.FormatTask.NextListener, com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            FormatTask.this.f65216d.add(this.f65217c);
            super.onFinish();
        }
    }

    public class ErrorStopListener extends NextListener {
        public ErrorStopListener(String str) {
            super(str);
        }

        @Override // com.jieli.jl_rcsp.task.format.FormatTask.NextListener, com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            JL_Log.m62994w(((TaskBase) FormatTask.this).tag, "onError", "Formatting process stopped：task is --》" + this.f65220a);
            FormatTask.this.callbackError(i10, str);
        }
    }

    public class NextListener implements TaskListener {

        /* JADX INFO: renamed from: a */
        public String f65220a;

        public NextListener(String str) {
            this.f65220a = str;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            JL_Log.m62990i(((TaskBase) FormatTask.this).tag, "onBegin", " Task begin :" + this.f65220a);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            onError(i10, "cancel");
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            JL_Log.m62994w(((TaskBase) FormatTask.this).tag, "onError", "The formatting task is error, do next task: error task --》" + this.f65220a);
            FormatTask.this.m62650c();
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            FormatTask.this.m62650c();
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
        }
    }

    public FormatTask(RcspOpImpl rcspOpImpl, Context context, SDCardBean sDCardBean) throws RuntimeException {
        super(rcspOpImpl);
        this.f65216d = new ArrayBlockingQueue(6);
        if (context == null) {
            C3552j.m15396a("Context can not be null.");
            throw null;
        }
        if (sDCardBean == null) {
            C3552j.m15396a("Device storage can not be null.");
            throw null;
        }
        this.f65214b = context;
        this.f65215c = sDCardBean;
    }

    /* JADX INFO: renamed from: c */
    public final void m62650c() {
        ITask iTaskPeek = this.f65216d.peek();
        if (iTaskPeek == null) {
            callbackFinish();
        } else {
            iTaskPeek.start();
            this.f65216d.poll();
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not cancel");
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        callbackBegin();
        int devHandler = this.f65215c.getDevHandler();
        FormatBatchCmdTask formatBatchCmdTask = new FormatBatchCmdTask(this.mRcspOp, (byte) 0);
        FormatBatchCmdTask formatBatchCmdTask2 = new FormatBatchCmdTask(this.mRcspOp, (byte) -128);
        FormatCmdTask formatCmdTask = new FormatCmdTask(this.mRcspOp, (byte) -128, devHandler);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f65214b.getCacheDir());
        String str = File.separator;
        sb2.append(str);
        sb2.append("WMEM.BIN");
        String string = sb2.toString();
        GetFileByNameTask getFileByNameTask = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(devHandler, "WMEM.BIN", string, false));
        String str2 = this.f65214b.getCacheDir() + str + "call.txt";
        GetFileByNameTask getFileByNameTask2 = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(devHandler, "call.txt", str2, false));
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = devHandler;
        param.useFlash = this.f65215c.getType() == 2;
        TransferTask transferTask = new TransferTask(this.mRcspOp, string, param);
        transferTask.setListener(new NextListener("wmenSave task"));
        CallTransferTask callTransferTask = new CallTransferTask(this.mRcspOp, str2, param);
        callTransferTask.setListener(new NextListener("callSave task"));
        this.f65216d.add(formatBatchCmdTask);
        this.f65216d.add(getFileByNameTask);
        this.f65216d.add(getFileByNameTask2);
        this.f65216d.add(formatCmdTask);
        formatBatchCmdTask.setListener(new ErrorStopListener("start format batch cmd task"));
        getFileByNameTask.setListener(new AddTaskListener(transferTask, "wmen read task"));
        getFileByNameTask2.setListener(new AddTaskListener(callTransferTask, "call read  task"));
        formatCmdTask.setListener(new AddTaskListener(formatBatchCmdTask2, "  format cmd task"));
        formatBatchCmdTask2.setListener(new ErrorStopListener("stop format batch cmd task"));
        m62650c();
    }
}
