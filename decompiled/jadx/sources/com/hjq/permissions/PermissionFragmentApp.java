package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PermissionFragmentApp extends Fragment implements IFragmentMethod<Activity, FragmentManager> {
    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void commitAttach(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().add(this, toString()).commitAllowingStateLoss();
    }

    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void commitDetach() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        getRequestPermissionDelegateImpl().onFragmentActivityResult(i10, i11, intent);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getRequestPermissionDelegateImpl().onFragmentDestroy();
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        getRequestPermissionDelegateImpl().onFragmentRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        getRequestPermissionDelegateImpl().onFragmentResume();
    }

    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void setCallback(OnPermissionFlowCallback onPermissionFlowCallback) {
        getRequestPermissionDelegateImpl().setCallback(onPermissionFlowCallback);
    }

    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void setRequestFlag(boolean z10) {
        getRequestPermissionDelegateImpl().setRequestFlag(z10);
    }
}
