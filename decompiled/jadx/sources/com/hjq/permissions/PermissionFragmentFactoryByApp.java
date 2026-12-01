package com.hjq.permissions;

import android.app.Activity;
import android.app.FragmentManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionFragmentFactoryByApp extends PermissionFragmentFactory<Activity, FragmentManager> {
    public PermissionFragmentFactoryByApp(Activity activity, FragmentManager fragmentManager) {
        super(activity, fragmentManager);
    }

    @Override // com.hjq.permissions.PermissionFragmentFactory
    public void createAndCommitFragment(List<String> list, PermissionType permissionType, OnPermissionFlowCallback onPermissionFlowCallback) {
        IFragmentMethod permissionFragmentAppBySpecial = permissionType == PermissionType.SPECIAL ? new PermissionFragmentAppBySpecial() : new PermissionFragmentAppByDangerous();
        permissionFragmentAppBySpecial.setArguments(generatePermissionArguments(list, PermissionRequestCodeManager.generateRandomRequestCode(65535)));
        permissionFragmentAppBySpecial.setRetainInstance(true);
        permissionFragmentAppBySpecial.setRequestFlag(true);
        permissionFragmentAppBySpecial.setCallback(onPermissionFlowCallback);
        permissionFragmentAppBySpecial.commitAttach(getFragmentManager());
    }
}
