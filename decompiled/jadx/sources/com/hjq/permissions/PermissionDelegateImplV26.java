package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
class PermissionDelegateImplV26 extends PermissionDelegateImplV23 {
    private static Intent getInstallPermissionIntent(Context context) {
        if (!AndroidVersionTools.isAndroid8()) {
            return PermissionDelegateImpl.getApplicationDetailsIntent(context);
        }
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? PermissionDelegateImpl.getApplicationDetailsIntent(context) : intent;
    }

    private static Intent getPictureInPicturePermissionIntent(Context context) {
        if (!AndroidVersionTools.isAndroid8()) {
            return PermissionDelegateImpl.getApplicationDetailsIntent(context);
        }
        Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent.setData(PermissionUtils.getPackageNameUri(context));
        return !PermissionUtils.areActivityIntent(context, intent) ? PermissionDelegateImpl.getApplicationDetailsIntent(context) : intent;
    }

    private static boolean isGrantedInstallPermission(Context context) {
        if (AndroidVersionTools.isAndroid8()) {
            return context.getPackageManager().canRequestPackageInstalls();
        }
        return true;
    }

    private static boolean isGrantedPictureInPicturePermission(Context context) {
        if (AndroidVersionTools.isAndroid8()) {
            return PermissionUtils.checkOpNoThrow(context, "android:picture_in_picture");
        }
        return true;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public Intent getPermissionSettingIntent(Context context, String str) {
        if (PermissionUtils.equalsPermission(str, Permission.REQUEST_INSTALL_PACKAGES)) {
            return getInstallPermissionIntent(context);
        }
        return PermissionUtils.equalsPermission(str, Permission.PICTURE_IN_PICTURE) ? getPictureInPicturePermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, Permission.REQUEST_INSTALL_PACKAGES) || PermissionUtils.equalsPermission(str, Permission.PICTURE_IN_PICTURE)) {
            return false;
        }
        if (PermissionUtils.equalsPermission(str, Permission.READ_PHONE_NUMBERS)) {
            return !AndroidVersionTools.isAndroid8() ? PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_PHONE_STATE) : PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        if (!PermissionUtils.equalsPermission(str, Permission.ANSWER_PHONE_CALLS)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersionTools.isAndroid8()) {
            return PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        return false;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isGrantedPermission(Context context, String str, boolean z10) {
        if (PermissionUtils.equalsPermission(str, Permission.REQUEST_INSTALL_PACKAGES)) {
            return isGrantedInstallPermission(context);
        }
        if (PermissionUtils.equalsPermission(str, Permission.PICTURE_IN_PICTURE)) {
            return isGrantedPictureInPicturePermission(context);
        }
        if (PermissionUtils.equalsPermission(str, Permission.READ_PHONE_NUMBERS)) {
            return !AndroidVersionTools.isAndroid8() ? PermissionUtils.isGrantedPermission(context, Permission.READ_PHONE_STATE) : PermissionUtils.isGrantedPermission(context, str);
        }
        if (!PermissionUtils.equalsPermission(str, Permission.ANSWER_PHONE_CALLS)) {
            return super.isGrantedPermission(context, str, z10);
        }
        if (AndroidVersionTools.isAndroid8()) {
            return PermissionUtils.isGrantedPermission(context, str);
        }
        return true;
    }
}
