package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class RcspActionCallbackHandler<T, C extends CommandBase<?, ?>> implements RcspCommandCallback<C> {

    /* JADX INFO: renamed from: a */
    public final String f65402a;

    /* JADX INFO: renamed from: b */
    public final String f65403b;

    /* JADX INFO: renamed from: c */
    public final OnRcspActionCallback<T> f65404c;

    /* JADX INFO: renamed from: d */
    public final IResultParser<T, C> f65405d;

    public interface IResultParser<T, C extends CommandBase<?, ?>> {
        int hasResultCode(C c10);

        T parseResult(C c10) throws ParseDataException;
    }

    public RcspActionCallbackHandler(String str, String str2, OnRcspActionCallback<T> onRcspActionCallback, IResultParser<T, C> iResultParser) {
        this.f65402a = str;
        this.f65403b = str2;
        this.f65404c = onRcspActionCallback;
        this.f65405d = iResultParser;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onCommandResponse(BluetoothDevice bluetoothDevice, C c10) {
        if (c10 == null) {
            onErrCode(bluetoothDevice, new BaseError(12289));
            return;
        }
        int status = c10.getStatus();
        if (status != 0) {
            if (status == 2) {
                onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(c10.getId()).setSn(c10.getOpCodeSn()));
                return;
            } else {
                onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(c10.getStatus())));
                return;
            }
        }
        IResultParser<T, C> iResultParser = this.f65405d;
        int iHasResultCode = iResultParser == null ? 0 : iResultParser.hasResultCode(c10);
        if (iHasResultCode != 0) {
            onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12293, iHasResultCode, RcspUtil.formatInt(iHasResultCode)));
            return;
        }
        try {
            IResultParser<T, C> iResultParser2 = this.f65405d;
            T result = iResultParser2 == null ? null : iResultParser2.parseResult(c10);
            OnRcspActionCallback<T> onRcspActionCallback = this.f65404c;
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, result);
            }
        } catch (ParseDataException e10) {
            onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), e10.getErrorCode(), e10.getReason(), e10.getMessage()));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
        RcspUtil.callbackRcspError(this.f65402a, this.f65403b, this.f65404c, bluetoothDevice, baseError);
    }

    public RcspActionCallbackHandler(String str, OnRcspActionCallback<T> onRcspActionCallback, IResultParser<T, C> iResultParser) {
        this("RcspActionCallbackHandler", str, onRcspActionCallback, iResultParser);
    }
}
