package com.hjq.permissions;

/* JADX INFO: loaded from: classes4.dex */
public final class PermissionFragmentSupportBySpecial extends PermissionFragmentSupport {
    private final RequestPermissionDelegateImpl mRequestPermissionDelegateImpl = new RequestPermissionDelegateImplBySpecial(this);

    @Override // com.hjq.permissions.IFragmentMethodExtension
    public RequestPermissionDelegateImpl getRequestPermissionDelegateImpl() {
        return this.mRequestPermissionDelegateImpl;
    }
}
