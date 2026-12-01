package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class PermissionDelegateImplV34 extends PermissionDelegateImplV33 {
    @Override // com.hjq.permissions.PermissionDelegateImplV33, com.hjq.permissions.PermissionDelegateImplV31, com.hjq.permissions.PermissionDelegateImplV30, com.hjq.permissions.PermissionDelegateImplV29, com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (!PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VISUAL_USER_SELECTED)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersionTools.isAndroid14()) {
            return PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        return false;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV33, com.hjq.permissions.PermissionDelegateImplV31, com.hjq.permissions.PermissionDelegateImplV30, com.hjq.permissions.PermissionDelegateImplV29, com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isGrantedPermission(Context context, String str, boolean z10) {
        if (!PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VISUAL_USER_SELECTED)) {
            return (!z10 && AndroidVersionTools.isAndroid14() && (PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VIDEO))) ? isGrantedPermission(context, Permission.READ_MEDIA_VISUAL_USER_SELECTED, z10) : super.isGrantedPermission(context, str, z10);
        }
        if (AndroidVersionTools.isAndroid14()) {
            return PermissionUtils.isGrantedPermission(context, str);
        }
        return true;
    }
}
