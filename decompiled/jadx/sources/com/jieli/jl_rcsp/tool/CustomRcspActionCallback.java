package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class CustomRcspActionCallback<T, C extends CommandBase> implements RcspCommandCallback<C> {
    protected final String funcName;
    protected final OnOperationCallback<T> mCallback;
    protected final IHandleResult<T, C> mParser;
    protected final String tag = getClass().getSimpleName();

    public CustomRcspActionCallback(String str, OnOperationCallback<T> onOperationCallback, IHandleResult<T, C> iHandleResult) {
        this.funcName = str;
        this.mCallback = onOperationCallback;
        this.mParser = iHandleResult;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onCommandResponse(BluetoothDevice bluetoothDevice, C c10) {
        if (c10 == null) {
            return;
        }
        int status = c10.getStatus();
        IHandleResult<T, C> iHandleResult = this.mParser;
        int iHasResult = iHandleResult == null ? 0 : iHandleResult.hasResult(bluetoothDevice, c10);
        if (status == 0 && iHasResult == 0) {
            IHandleResult<T, C> iHandleResult2 = this.mParser;
            T tHandleResult = iHandleResult2 == null ? null : iHandleResult2.handleResult(bluetoothDevice, c10);
            OnOperationCallback<T> onOperationCallback = this.mCallback;
            if (onOperationCallback != null) {
                onOperationCallback.onSuccess(tHandleResult);
                return;
            }
            return;
        }
        if (status == 0) {
            onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12293, iHasResult, RcspUtil.formatInt(iHasResult)));
        } else if (status == 2) {
            onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(c10.getId()).setSn(c10.getOpCodeSn()));
        } else {
            onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(status)));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
        JL_Log.m62987e(this.tag, this.funcName, RcspUtil.formatString("onErrCode ---> Device(%s) : %s", bluetoothDevice, baseError));
        OnOperationCallback<T> onOperationCallback = this.mCallback;
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }
}
