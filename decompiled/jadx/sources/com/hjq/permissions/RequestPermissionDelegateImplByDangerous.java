package com.hjq.permissions;

import android.app.Activity;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class RequestPermissionDelegateImplByDangerous extends RequestPermissionDelegateImpl {
    public RequestPermissionDelegateImplByDangerous(IFragmentMethod<?, ?> iFragmentMethod) {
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
    public void onFragmentRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0 || i10 != getPermissionRequestCode()) {
            return;
        }
        PermissionRequestCodeManager.releaseRequestCode(i10);
        sendTask(new Runnable() { // from class: com.hjq.permissions.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f64066a.dispatchPermissionCallback();
            }
        }, PermissionHelper.getMaxWaitTimeByPermissions(PermissionUtils.asArrayList(strArr)));
    }

    @Override // com.hjq.permissions.RequestPermissionDelegateImpl
    public void startPermissionRequest(Activity activity, List<String> list, int i10) {
        String[] strArr = (String[]) list.toArray(new String[list.size()]);
        if (AndroidVersionTools.isAndroid6()) {
            requestPermissions(strArr, i10);
            return;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = PermissionApi.isGrantedPermission(activity, list.get(i11)) ? 0 : -1;
        }
        onFragmentRequestPermissionsResult(i10, strArr, iArr);
    }
}
