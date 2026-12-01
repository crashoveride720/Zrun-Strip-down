package com.hjq.permissions;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionFragmentFactoryBySupport extends PermissionFragmentFactory<FragmentActivity, FragmentManager> {
    public PermissionFragmentFactoryBySupport(FragmentActivity fragmentActivity, FragmentManager fragmentManager) {
        super(fragmentActivity, fragmentManager);
    }

    @Override // com.hjq.permissions.PermissionFragmentFactory
    public void createAndCommitFragment(List<String> list, PermissionType permissionType, OnPermissionFlowCallback onPermissionFlowCallback) {
        IFragmentMethod permissionFragmentSupportBySpecial = permissionType == PermissionType.SPECIAL ? new PermissionFragmentSupportBySpecial() : new PermissionFragmentSupportByDangerous();
        int i10 = 65535;
        if (permissionType == PermissionType.DANGEROUS) {
            try {
                getActivity().validateRequestPermissionsRequestCode(65535);
            } catch (IllegalArgumentException unused) {
                i10 = 255;
            } catch (Exception unused2) {
            }
        }
        permissionFragmentSupportBySpecial.setArguments(generatePermissionArguments(list, PermissionRequestCodeManager.generateRandomRequestCode(i10)));
        permissionFragmentSupportBySpecial.setRetainInstance(true);
        permissionFragmentSupportBySpecial.setRequestFlag(true);
        permissionFragmentSupportBySpecial.setCallback(onPermissionFlowCallback);
        permissionFragmentSupportBySpecial.commitAttach(getFragmentManager());
    }
}
