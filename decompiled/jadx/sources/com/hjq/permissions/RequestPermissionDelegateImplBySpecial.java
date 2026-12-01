package com.hjq.permissions;

import android.app.Activity;
import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class RequestPermissionDelegateImplBySpecial extends RequestPermissionDelegateImpl {
    public RequestPermissionDelegateImplBySpecial(IFragmentMethod<?, ?> iFragmentMethod) {
        super(iFragmentMethod);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchPermissionCallback() {
        if (isFragmentUnavailable() || PermissionUtils.isActivityUnavailable(getActivity())) {
            return;
        }
        OnPermissionFlowCallback callBack = getCallBack();
        setCallback(null);
        if (callBack != null) {
            callBack.onRequestPermissionFinish();
        }
        commitDetach();
    }

    @Override // com.hjq.permissions.IFragmentCallback
    public void onFragmentActivityResult(int i10, int i11, Intent intent) {
        super.onFragmentActivityResult(i10, i11, intent);
        if (i10 != getPermissionRequestCode()) {
            return;
        }
        PermissionRequestCodeManager.releaseRequestCode(i10);
        List<String> permissionRequestList = getPermissionRequestList();
        if (permissionRequestList == null || permissionRequestList.isEmpty()) {
            return;
        }
        sendTask(new Runnable() { // from class: com.hjq.permissions.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f64067a.dispatchPermissionCallback();
            }
        }, PermissionHelper.getMaxWaitTimeByPermissions(permissionRequestList));
    }

    @Override // com.hjq.permissions.RequestPermissionDelegateImpl
    public void startPermissionRequest(Activity activity, List<String> list, int i10) {
        PermissionActivityIntentHandler.startActivityForResult(getStartActivityDelegate(), PermissionApi.getBestPermissionSettingIntent(activity, list), i10);
    }
}
