package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.nfc.INfcOp;
import com.jieli.jl_rcsp.interfaces.nfc.OnNfcEventCallback;
import com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.task.nfc.NfcSyncTask;
import com.jieli.jl_rcsp.tool.BooleanNfcActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.NfcEventCbHelper;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NfcOpImpl extends BasicFunction implements INfcOp {

    /* JADX INFO: renamed from: a */
    public final NfcEventCbHelper f64926a;

    /* JADX INFO: renamed from: b */
    public ITask f64927b;

    /* JADX INFO: renamed from: c */
    public List<NfcMsg> f64928c;

    /* JADX INFO: renamed from: d */
    public short f64929d;

    /* JADX INFO: renamed from: e */
    public final OnRcspCallback f64930e;

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.impl.NfcOpImpl$7 */
    public class C110737 implements TaskListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TaskListener f64952a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BluetoothDevice f64953b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f64954c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f64955d;

        public C110737(TaskListener taskListener, BluetoothDevice bluetoothDevice, int i10, String str) {
            this.f64952a = taskListener;
            this.f64953b = bluetoothDevice;
            this.f64954c = i10;
            this.f64955d = str;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            JL_Log.m62987e(NfcOpImpl.this.tag, "startTransferTask", "onBegin >> ");
            TaskListener taskListener = this.f64952a;
            if (taskListener != null) {
                taskListener.onBegin();
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            TaskListener taskListener = this.f64952a;
            if (taskListener != null) {
                taskListener.onCancel(i10);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            JL_Log.m62987e(NfcOpImpl.this.tag, "startTransferTask", "onError = " + i10 + ", msg = " + str);
            NfcOpImpl.this.f64927b = null;
            TaskListener taskListener = this.f64952a;
            if (taskListener != null) {
                taskListener.onError(i10, str);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            JL_Log.m62987e(NfcOpImpl.this.tag, "startTransferTask", "onFinish >> ");
            NfcOpImpl.this.f64927b = null;
            NfcOpImpl nfcOpImpl = NfcOpImpl.this;
            nfcOpImpl.mRcspOp.sendRcspCommand(this.f64953b, CommandBuilder.buildInsertNfcFileEndCmd(this.f64954c, nfcOpImpl.m62482a(this.f64955d)), new BooleanNfcActionCallback("InsertNfcFileEnd", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.7.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TaskListener taskListener = C110737.this.f64952a;
                    if (taskListener != null) {
                        taskListener.onError(baseError.getSubCode(), baseError.getMessage());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    C110737 c110737 = C110737.this;
                    NfcOpImpl.this.syncNfcMsg(c110737.f64953b, c110737.f64954c, new OnSyncNfcMsgListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.7.1.1
                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onError(BaseError baseError) {
                            TaskListener taskListener = C110737.this.f64952a;
                            if (taskListener != null) {
                                taskListener.onError(baseError.getSubCode(), baseError.getMessage());
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onFinish(List<NfcMsg> list) {
                            JL_Log.m62987e(NfcOpImpl.this.tag, "startTransferTask", "success >> list = " + list.size());
                            TaskListener taskListener = C110737.this.f64952a;
                            if (taskListener != null) {
                                taskListener.onFinish();
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onStart() {
                        }
                    });
                }
            }));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            TaskListener taskListener = this.f64952a;
            if (taskListener != null) {
                taskListener.onProgress(i10);
            }
        }
    }

    public NfcOpImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f64926a = new NfcEventCbHelper();
        this.f64929d = (short) 255;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase.getId() == 164 && (commandBase instanceof NFCOperationNoResponseCmd)) {
                    NFCOperationNoResponseCmd.Param param = (NFCOperationNoResponseCmd.Param) ((NFCOperationNoResponseCmd) commandBase).getParam();
                    if (param instanceof NFCOperationNoResponseCmd.NotifyDefaultNfcParam) {
                        NfcOpImpl.this.f64929d = ((NFCOperationNoResponseCmd.NotifyDefaultNfcParam) param).getId();
                        NfcOpImpl.this.f64926a.onDefaultNfc(bluetoothDevice, NfcOpImpl.this.f64929d);
                    }
                }
            }
        };
        this.f64930e = onRcspCallback;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX INFO: renamed from: a */
    public final void m62485a(BluetoothDevice bluetoothDevice, NFCOperationCmd.ModifyMsgParam modifyMsgParam) {
        NfcMsg nfcMsgByID;
        boolean z10;
        String strTrim;
        if (this.f64928c == null || modifyMsgParam == null || modifyMsgParam.getValue() == null || (nfcMsgByID = getNfcMsgByID(modifyMsgParam.getId())) == null) {
            return;
        }
        int i10 = 0;
        boolean zCheckMaskHasBit = RcspUtil.checkMaskHasBit(modifyMsgParam.getMask(), (byte) 0);
        boolean z11 = true;
        boolean zCheckMaskHasBit2 = RcspUtil.checkMaskHasBit(modifyMsgParam.getMask(), (byte) 1);
        byte[] value = modifyMsgParam.getValue();
        JL_Log.m62990i(this.tag, "modifyNfcMsg", "hasTime : " + zCheckMaskHasBit + ", hasNickname = " + zCheckMaskHasBit2 + ",  value : " + value.length);
        if (!zCheckMaskHasBit || 4 > value.length) {
            z10 = false;
        } else {
            long jIntToTime = RcspUtil.intToTime(CHexConver.bytesToInt(value, 0, 4));
            JL_Log.m62990i(this.tag, "modifyNfcMsg", "realTime : " + jIntToTime + ", UpdateTime = " + nfcMsgByID.getUpdateTime());
            if (nfcMsgByID.getUpdateTime() != jIntToTime) {
                nfcMsgByID.setUpdateTime(jIntToTime);
                z10 = true;
            } else {
                z10 = false;
            }
            i10 = 4;
        }
        if (!zCheckMaskHasBit2 || i10 + 24 > value.length) {
            z11 = z10;
        } else {
            try {
                strTrim = new String(value, i10, 24).trim();
            } catch (Exception e10) {
                e10.printStackTrace();
                strTrim = null;
            }
            JL_Log.m62990i(this.tag, "modifyNfcMsg", "name : " + strTrim + ", Nickname = " + nfcMsgByID.getNickname());
            if (strTrim == null || strTrim.equalsIgnoreCase(nfcMsgByID.getNickname())) {
                z11 = z10;
            } else {
                nfcMsgByID.setNickname(strTrim);
            }
        }
        if (z11) {
            JL_Log.m62990i(this.tag, "modifyNfcMsg", "nfcMsg = " + nfcMsgByID);
            this.f64926a.onModifyNfcMsg(bluetoothDevice, nfcMsgByID);
            this.f64926a.onNfcMsgChange(bluetoothDevice, this.f64928c);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void addNfcFile(final BluetoothDevice bluetoothDevice, final String str, final int i10, final TaskListener taskListener) {
        JL_Log.m62990i(this.tag, "addNfcFile", "path : " + str);
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildInsertNfcFileCmd(i10, (int) file.length(), file.getName()), new BooleanNfcActionCallback("addNfcFile", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62990i(NfcOpImpl.this.tag, "addNfcFile", "onFailed :: " + baseError);
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onError(baseError.getSubCode(), baseError.getMessage());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    JL_Log.m62990i(NfcOpImpl.this.tag, "addNfcFile", "onSuccess :: " + bool);
                    NfcOpImpl.this.m62486a(bluetoothDevice, str, i10, taskListener);
                }
            }));
        } else if (taskListener != null) {
            taskListener.onError(4, "File not found.");
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void addOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback) {
        this.f64926a.registerCallback(onNfcEventCallback);
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        m62483a();
        this.mRcspOp.unregisterOnRcspCallback(this.f64930e);
        this.f64926a.release();
        this.f64928c.clear();
        this.f64929d = (short) 255;
        super.destroy();
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void getDefaultNfc(BluetoothDevice bluetoothDevice, int i10, OnOperationCallback<Short> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDefaultNfcOpCmd(i10), new CustomRcspActionCallback("getDefaultNfc", onOperationCallback, new IHandleResult<Short, NFCOperationCmd>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Short handleResult(BluetoothDevice bluetoothDevice2, NFCOperationCmd nFCOperationCmd) {
                NfcOpImpl.this.f64929d = ((NFCOperationCmd.GetDefaultNfcResponse) nFCOperationCmd.getResponse()).getId();
                NfcOpImpl.this.f64926a.onDefaultNfc(bluetoothDevice2, NfcOpImpl.this.f64929d);
                return Short.valueOf(NfcOpImpl.this.f64929d);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, NFCOperationCmd nFCOperationCmd) {
                if (nFCOperationCmd == null) {
                    return 1;
                }
                if (nFCOperationCmd.getStatus() != 1) {
                    return nFCOperationCmd.getStatus();
                }
                if (nFCOperationCmd.getResponse() == 0) {
                    return 1;
                }
                return ((NFCOperationCmd.Response) nFCOperationCmd.getResponse()).getResult();
            }
        }));
    }

    public short getDefaultNfcId() {
        return this.f64929d;
    }

    public NfcMsg getNfcMsgByID(short s10) {
        List<NfcMsg> list = this.f64928c;
        if (list == null) {
            return null;
        }
        for (NfcMsg nfcMsg : list) {
            if (nfcMsg.getId() == s10) {
                return nfcMsg;
            }
        }
        return null;
    }

    public List<NfcMsg> getNfcMsgList() {
        return this.f64928c;
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void modifyNfcMsg(final BluetoothDevice bluetoothDevice, final NFCOperationCmd.ModifyMsgParam modifyMsgParam, final OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildModifyNFCInfoCmd(modifyMsgParam), new BooleanNfcActionCallback("modifyNfcMsg", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.m62485a(bluetoothDevice, modifyMsgParam);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void removeNfcMsg(final BluetoothDevice bluetoothDevice, int i10, final short s10, final OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildDeleteNFCInfoSyncCmd(i10, s10), new BooleanNfcActionCallback("removeNfcMsg", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.4
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.m62487a(bluetoothDevice, s10);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void removeOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback) {
        this.f64926a.registerCallback(onNfcEventCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void setDefaultNfc(final BluetoothDevice bluetoothDevice, int i10, final short s10, final OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetDefaultNfcOpCmd(i10, s10), new BooleanNfcActionCallback("setDefaultNfc", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.6
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.f64929d = s10;
                NfcOpImpl.this.f64926a.onDefaultNfc(bluetoothDevice, NfcOpImpl.this.f64929d);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void syncNfcMsg(final BluetoothDevice bluetoothDevice, int i10, final OnSyncNfcMsgListener onSyncNfcMsgListener) {
        m62484a(bluetoothDevice, i10, new OnSyncNfcMsgListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onError(BaseError baseError) {
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onError(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onFinish(List<NfcMsg> list) {
                NfcOpImpl.this.f64928c = list;
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onFinish(list);
                }
                NfcOpImpl.this.f64926a.onNfcMsgChange(bluetoothDevice, list);
                String str = NfcOpImpl.this.tag;
                StringBuilder sb2 = new StringBuilder("onFinish =  ");
                sb2.append(list == null ? 0 : list.size());
                JL_Log.m62987e(str, "syncNfcMsg", sb2.toString());
            }

            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onStart() {
                JL_Log.m62990i(NfcOpImpl.this.tag, "syncNfcMsg", "onStart >>>>>>");
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onStart();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62486a(BluetoothDevice bluetoothDevice, String str, int i10, TaskListener taskListener) {
        ITask iTask = this.f64927b;
        if (iTask != null && iTask.isRun()) {
            if (this.f64927b.isRun()) {
                if (taskListener != null) {
                    taskListener.onError(4352, "Operation is in operation.");
                    return;
                }
                return;
            }
        } else {
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = i10;
            this.f64927b = new TransferTask(this.mRcspOp, str, param);
        }
        this.f64927b.setListener(new C110737(taskListener, bluetoothDevice, i10, str));
        ((TransferTask) this.f64927b).setPath(str);
        JL_Log.m62987e(this.tag, "startTransferTask", "Task =  " + this.f64927b + " start");
        this.f64927b.start();
    }

    /* JADX INFO: renamed from: a */
    public final String m62482a(String str) {
        if (str == null) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(WatchConstant.FAT_FS_ROOT);
        if (iLastIndexOf == -1) {
            return str;
        }
        return iLastIndexOf == str.length() + (-1) ? "" : str.substring(iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: a */
    public final void m62484a(BluetoothDevice bluetoothDevice, int i10, final OnSyncNfcMsgListener onSyncNfcMsgListener) {
        ITask iTask = this.f64927b;
        if (iTask == null || !iTask.isRun()) {
            NfcSyncTask nfcSyncTask = new NfcSyncTask(this.mRcspOp, bluetoothDevice, i10);
            this.f64927b = nfcSyncTask;
            nfcSyncTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.8
                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onBegin() {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onStart();
                    }
                }

                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onError(int i11, String str) {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onError(new BaseError(i11, str));
                    }
                }

                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onFinish() {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onFinish(((NfcSyncTask) NfcOpImpl.this.f64927b).getNfcMsgs());
                    }
                }
            });
        }
        this.f64927b.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m62483a() {
        ITask iTask = this.f64927b;
        if (iTask != null) {
            if (iTask.isRun()) {
                this.f64927b.cancel((byte) 0);
            }
            this.f64927b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62487a(BluetoothDevice bluetoothDevice, short s10) {
        NfcMsg nfcMsgByID;
        if (this.f64928c == null || (nfcMsgByID = getNfcMsgByID(s10)) == null || !this.f64928c.remove(nfcMsgByID)) {
            return;
        }
        this.f64926a.onNfcMsgChange(bluetoothDevice, this.f64928c);
    }
}
