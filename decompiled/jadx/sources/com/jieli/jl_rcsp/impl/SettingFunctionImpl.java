package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.setting.ISettingFunction;
import com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class SettingFunctionImpl extends BasicFunction implements ISettingFunction {

    /* JADX INFO: renamed from: c */
    public static volatile SettingFunctionImpl f65017c;

    /* JADX INFO: renamed from: a */
    public final CallbackManager f65018a;

    /* JADX INFO: renamed from: b */
    public final OnRcspCallback f65019b;

    public SettingFunctionImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f65018a = new CallbackManager();
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.SettingFunctionImpl.2
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                PublicSettingsCmd publicSettingsCmd;
                PublicSettingsCmd.Param param;
                if (bluetoothDevice == null || commandBase == null || commandBase.getId() != 51 || (param = (publicSettingsCmd = (PublicSettingsCmd) commandBase).getParam()) == null) {
                    return;
                }
                SettingData settingData = param.getSettingData();
                SettingFunctionImpl.this.f65018a.onSettingData(bluetoothDevice, settingData);
                if (settingData instanceof SettingFunction) {
                    SettingFunction settingFunction = (SettingFunction) settingData;
                    JL_Log.m62984d(SettingFunctionImpl.this.tag, "onRcspCommand", "" + settingFunction);
                    SettingFunctionImpl.this.f65018a.onSettingFunction(bluetoothDevice, settingFunction);
                }
                if (commandBase.getType() == 2) {
                    publicSettingsCmd.setParam(new PublicSettingsCmd.ResultParam(0));
                    publicSettingsCmd.setStatus(0);
                    SettingFunctionImpl.this.mRcspOp.sendCommandResponse(bluetoothDevice, publicSettingsCmd, null);
                }
            }
        };
        this.f65019b = onRcspCallback;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static SettingFunctionImpl instance(RcspOpImpl rcspOpImpl) {
        if (f65017c == null) {
            synchronized (SettingFunctionImpl.class) {
                try {
                    if (f65017c == null) {
                        f65017c = new SettingFunctionImpl(rcspOpImpl);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65017c;
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void addOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.f65018a.registerCallback(onSettingFunctionListener);
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        super.destroy();
        this.mRcspOp.unregisterOnRcspCallback(this.f65019b);
        this.f65018a.release();
        f65017c = null;
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void removeOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.f65018a.unregisterCallback(onSettingFunctionListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void settingFunction(BluetoothDevice bluetoothDevice, PublicSettingsCmd.Param param, OnOperationCallback<PublicSettingsCmd.Response> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, new PublicSettingsCmd(param), new CustomRcspActionCallback("settingFunction", onOperationCallback, new IHandleResult<PublicSettingsCmd.Response, PublicSettingsCmd>() { // from class: com.jieli.jl_rcsp.impl.SettingFunctionImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public PublicSettingsCmd.Response handleResult(BluetoothDevice bluetoothDevice2, PublicSettingsCmd publicSettingsCmd) {
                if (publicSettingsCmd == null || publicSettingsCmd.getStatus() != 0) {
                    return null;
                }
                return publicSettingsCmd.getResponse();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, PublicSettingsCmd publicSettingsCmd) {
                return 0;
            }
        }));
    }

    public static class CallbackManager extends BaseCallbackManager<OnSettingFunctionListener> implements OnSettingFunctionListener {
        public CallbackManager() {
        }

        @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
        public void onSettingData(final BluetoothDevice bluetoothDevice, final SettingData settingData) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.r
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnSettingFunctionListener) obj).onSettingData(bluetoothDevice, settingData);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
        public void onSettingFunction(final BluetoothDevice bluetoothDevice, final SettingFunction settingFunction) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.q
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnSettingFunctionListener) obj).onSettingFunction(bluetoothDevice, settingFunction);
                }
            });
        }
    }
}
