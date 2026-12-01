package com.hjq.permissions;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PermissionFragmentSupport extends Fragment implements IFragmentMethod<FragmentActivity, FragmentManager> {
    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void commitAttach(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.m4873p().m5116e(this, toString()).mo4964i();
    }

    @Override // com.hjq.permissions.IFragmentMethodExtension
    public void commitDetach() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.m4873p().mo4970p(this).mo4964i();
    }

    @Override // com.hjq.permissions.IFragmentMethodNative
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        getRequestPermissionDelegateImpl().onFragmentActivityResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getRequestPermissionDelegateImpl().onFragmentDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        getRequestPermissionDelegateImpl().onFragmentRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // androidx.fragment.app.Fragment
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
