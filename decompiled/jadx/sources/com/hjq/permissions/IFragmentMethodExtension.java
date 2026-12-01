package com.hjq.permissions;

/* JADX INFO: loaded from: classes4.dex */
public interface IFragmentMethodExtension<FM> {
    void commitAttach(FM fm2);

    void commitDetach();

    RequestPermissionDelegateImpl getRequestPermissionDelegateImpl();

    void setCallback(OnPermissionFlowCallback onPermissionFlowCallback);

    void setRequestFlag(boolean z10);
}
