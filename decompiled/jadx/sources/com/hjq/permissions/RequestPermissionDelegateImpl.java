package com.hjq.permissions;

import android.app.Activity;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class RequestPermissionDelegateImpl implements IFragmentCallback {
    static final String REQUEST_CODE = "request_code";
    static final String REQUEST_PERMISSIONS = "request_permissions";
    private boolean mAlreadyRequest;
    private OnPermissionFlowCallback mCallBack;
    private final IFragmentMethod<?, ?> mFragmentMethod;
    private boolean mManualDetach;
    private boolean mRequestFlag;
    private final Object mTaskToken = new Object();

    public RequestPermissionDelegateImpl(IFragmentMethod<?, ?> iFragmentMethod) {
        this.mFragmentMethod = iFragmentMethod;
    }

    public void cancelTask() {
        PermissionTaskHandler.cancelTask(this.mTaskToken);
    }

    public void commitDetach() {
        this.mManualDetach = true;
        this.mFragmentMethod.commitDetach();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Activity] */
    public Activity getActivity() {
        return this.mFragmentMethod.getActivity();
    }

    public OnPermissionFlowCallback getCallBack() {
        return this.mCallBack;
    }

    public int getPermissionRequestCode() {
        Bundle arguments = this.mFragmentMethod.getArguments();
        if (arguments == null) {
            return 0;
        }
        return arguments.getInt(REQUEST_CODE);
    }

    public List<String> getPermissionRequestList() {
        Bundle arguments = this.mFragmentMethod.getArguments();
        if (arguments == null) {
            return null;
        }
        return arguments.getStringArrayList(REQUEST_PERMISSIONS);
    }

    public IStartActivityDelegate getStartActivityDelegate() {
        return this.mFragmentMethod;
    }

    public boolean isFragmentUnavailable() {
        return !this.mFragmentMethod.isAdded() || this.mFragmentMethod.isRemoving();
    }

    @Override // com.hjq.permissions.IFragmentCallback
    public void onFragmentDestroy() {
        cancelTask();
        OnPermissionFlowCallback callBack = getCallBack();
        if (callBack != null) {
            callBack.onRequestPermissionAnomaly();
            setCallback(null);
        }
        if (this.mManualDetach) {
            return;
        }
        Activity activity = getActivity();
        if (PermissionUtils.isActivityUnavailable(activity)) {
            return;
        }
        ActivityOrientationControl.unlockActivityOrientation(activity);
    }

    @Override // com.hjq.permissions.IFragmentCallback
    public void onFragmentResume() {
        int permissionRequestCode;
        List<String> permissionRequestList;
        if (!this.mRequestFlag) {
            this.mFragmentMethod.commitDetach();
            return;
        }
        if (this.mAlreadyRequest) {
            return;
        }
        this.mAlreadyRequest = true;
        Activity activity = getActivity();
        if (PermissionUtils.isActivityUnavailable(activity) || (permissionRequestCode = getPermissionRequestCode()) <= 0 || (permissionRequestList = getPermissionRequestList()) == null || permissionRequestList.isEmpty()) {
            return;
        }
        startPermissionRequest(activity, permissionRequestList, permissionRequestCode);
        ActivityOrientationControl.lockActivityOrientation(activity);
        OnPermissionFlowCallback callBack = getCallBack();
        if (callBack == null) {
            return;
        }
        callBack.onRequestPermissionNow();
    }

    public void requestPermissions(String[] strArr, int i10) {
        this.mFragmentMethod.requestPermissions(strArr, i10);
    }

    public void sendTask(Runnable runnable, long j10) {
        PermissionTaskHandler.sendTask(runnable, this.mTaskToken, j10);
    }

    public void setCallback(OnPermissionFlowCallback onPermissionFlowCallback) {
        this.mCallBack = onPermissionFlowCallback;
    }

    public void setRequestFlag(boolean z10) {
        this.mRequestFlag = z10;
    }

    public abstract void startPermissionRequest(Activity activity, List<String> list, int i10);
}
