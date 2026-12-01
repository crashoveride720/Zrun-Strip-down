package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class PermissionDelegateImplV28 extends PermissionDelegateImplV26 {
    @Override // com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (!PermissionUtils.equalsPermission(str, Permission.ACCEPT_HANDOVER)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersionTools.isAndroid9()) {
            return PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        return false;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isGrantedPermission(Context context, String str, boolean z10) {
        if (!PermissionUtils.equalsPermission(str, Permission.ACCEPT_HANDOVER)) {
            return super.isGrantedPermission(context, str, z10);
        }
        if (AndroidVersionTools.isAndroid9()) {
            return PermissionUtils.isGrantedPermission(context, str);
        }
        return true;
    }
}
