package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.FileBrowseUtil;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.NotifyFileStructureChangeCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopFileBrowseCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopLrcGetCmd;
import com.jieli.jl_rcsp.model.command.sys.GetSysInfoCmd;
import com.jieli.jl_rcsp.model.command.sys.UpdateSysInfoCmd;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DevStorageState;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.model.parameter.GetSysInfoParam;
import com.jieli.jl_rcsp.model.parameter.StopFileBrowseParam;
import com.jieli.jl_rcsp.model.parameter.UpdateSysInfoParam;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class OnFileBrowseCallbackImpl extends OnRcspCallback implements OnFileBrowseCallback, OnLrcCallback {

    /* JADX INFO: renamed from: d */
    public static final String f64962d = "OnFileBrowseCallbackImpl";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f64963a;

    /* JADX INFO: renamed from: b */
    public final OnFileBrowseCallback f64964b;

    /* JADX INFO: renamed from: c */
    public final OnLrcCallback f64965c;

    public OnFileBrowseCallbackImpl(RcspOpImpl rcspOpImpl, OnFileBrowseCallback onFileBrowseCallback, OnLrcCallback onLrcCallback) {
        this.f64963a = rcspOpImpl;
        this.f64964b = onFileBrowseCallback;
        this.f64965c = onLrcCallback;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void OnFlayCallback(boolean z10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.OnFlayCallback(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<SDCardBean> m62489a(byte[] bArr, BluetoothDevice bluetoothDevice) {
        DevStorageInfo devStorageInfo = new DevStorageInfo();
        devStorageInfo.parseData(bArr);
        List<DevStorageState> storageStates = devStorageInfo.getStorageStates();
        ArrayList arrayList = new ArrayList();
        for (DevStorageState devStorageState : storageStates) {
            int index = devStorageState.getIndex();
            arrayList.add(new SDCardBean().setDevice(bluetoothDevice).setIndex(devStorageState.getIndex()).setOnline(devStorageState.isOnline()).setDevHandler(devStorageState.getHandle()).setName(FileBrowseUtil.getDevName(index)).setType(SDCardBean.getStorageType(index)));
        }
        DeviceInfo deviceInfo = this.f64963a.getDeviceInfo(bluetoothDevice);
        ArrayList arrayList2 = new ArrayList();
        if (deviceInfo == null) {
            deviceInfo = new DeviceInfo();
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            SDCardBean sDCardBean = (SDCardBean) obj;
            JL_Log.m62984d(f64962d, "covert", "sd--->" + sDCardBean.toString());
            if (sDCardBean.getIndex() == 0 && deviceInfo.isSupportUsb()) {
                arrayList2.add(sDCardBean);
            } else if (sDCardBean.getIndex() == 1 && deviceInfo.isSupportSd0()) {
                arrayList2.add(sDCardBean);
            } else if (sDCardBean.getIndex() == 2 && deviceInfo.isSupportSd1()) {
                arrayList2.add(sDCardBean);
            } else {
                arrayList2.add(sDCardBean);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public final void m62492b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        this.f64963a.sendCommandResponse(bluetoothDevice, commandBase, null);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onBluetoothConnectionChange(bluetoothDevice, i10);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
        super.onConnectStateChange(bluetoothDevice, i10);
        if (i10 == 0 && FileBrowseManager.getInstance().isInit()) {
            FileBrowseManager.getInstance().cleanCache(bluetoothDevice);
        }
        onBluetoothConnectionChange(bluetoothDevice, i10);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileDataReceive(byte[] bArr) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileDataReceive(bArr);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadFailed(int i10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadFailed(i10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStart() {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadStart();
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStop(boolean z10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadStop(z10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileStructureChange(FileChangeInfo fileChangeInfo) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileStructureChange(fileChangeInfo);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcDataReceive(byte[] bArr) {
        OnLrcCallback onLrcCallback = this.f64965c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcDataReceive(bArr);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadFailed(int i10) {
        OnLrcCallback onLrcCallback = this.f64965c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadFailed(i10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStart() {
        OnLrcCallback onLrcCallback = this.f64965c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadStart();
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStop() {
        OnLrcCallback onLrcCallback = this.f64965c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadStop();
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.onRcspCommand(bluetoothDevice, commandBase);
        int id2 = commandBase.getId();
        if (id2 == 9 || id2 == 13 || id2 == 16 || id2 == 242) {
            m62491a(bluetoothDevice, commandBase);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.onRcspDataCmd(bluetoothDevice, commandBase);
        if (commandBase.getId() != 1) {
            return;
        }
        DataParam param = ((DataCmd) commandBase).getParam();
        int xmOpCode = param.getXmOpCode();
        if (xmOpCode == 12) {
            onFileDataReceive(param.getData());
        } else {
            if (xmOpCode != 15) {
                return;
            }
            onLrcDataReceive(param.getData());
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
        if (z10) {
            m62490a(bluetoothDevice);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onSdCardChange(List<SDCardBean> list) {
        OnFileBrowseCallback onFileBrowseCallback = this.f64964b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onSdCardChange(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m62491a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        NotifyFileStructureChangeCmd.Param param;
        if (commandBase == null) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 9) {
            UpdateSysInfoParam updateSysInfoParam = (UpdateSysInfoParam) ((UpdateSysInfoCmd) commandBase).getParam();
            if ((updateSysInfoParam.getFunction() & 255) == 255) {
                for (AttrBean attrBean : updateSysInfoParam.getAttrBeanList()) {
                    if ((attrBean.getType() & 255) == 2) {
                        onSdCardChange(m62489a(attrBean.getAttrData(), bluetoothDevice));
                    }
                }
                return;
            }
            return;
        }
        if (id2 == 13) {
            StopFileBrowseCmd stopFileBrowseCmd = (StopFileBrowseCmd) commandBase;
            byte reason = ((StopFileBrowseParam) stopFileBrowseCmd.getParam()).getReason();
            if (reason == 0 || reason == 1) {
                onFileReadStop(reason == 1);
            } else if (reason != 2) {
                onFileReadFailed(reason);
            } else {
                OnFlayCallback(true);
            }
            stopFileBrowseCmd.setStatus(0);
            m62492b(bluetoothDevice, stopFileBrowseCmd);
            return;
        }
        if (id2 != 16) {
            if (id2 == 242 && (param = (NotifyFileStructureChangeCmd.Param) ((NotifyFileStructureChangeCmd) commandBase).getParam()) != null) {
                onFileStructureChange(new FileChangeInfo(param.getDevHandle(), param.getOp(), param.getCluster(), param.getFilePath()));
                return;
            }
            return;
        }
        StopLrcGetCmd stopLrcGetCmd = (StopLrcGetCmd) commandBase;
        int status = stopLrcGetCmd.getStatus();
        if (status != 0) {
            onLrcReadFailed(status);
        }
        stopLrcGetCmd.setStatus(0);
        m62492b(bluetoothDevice, stopLrcGetCmd);
    }

    /* JADX INFO: renamed from: a */
    public final void m62490a(BluetoothDevice bluetoothDevice) {
        this.f64963a.sendRcspCommand(bluetoothDevice, new GetSysInfoCmd(new GetSysInfoParam(-1, 4)), new RcspCommandCallback<GetSysInfoCmd>() { // from class: com.jieli.jl_rcsp.impl.OnFileBrowseCallbackImpl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, GetSysInfoCmd getSysInfoCmd) {
                SysInfoResponse sysInfoResponse;
                if (getSysInfoCmd.getStatus() != 0 || (sysInfoResponse = (SysInfoResponse) getSysInfoCmd.getResponse()) == null || sysInfoResponse.getAttrs() == null) {
                    return;
                }
                for (AttrBean attrBean : sysInfoResponse.getAttrs()) {
                    if ((attrBean.getType() & 255) == 2) {
                        OnFileBrowseCallbackImpl.this.onSdCardChange(OnFileBrowseCallbackImpl.this.m62489a(attrBean.getAttrData(), bluetoothDevice2));
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
            }
        });
    }
}
