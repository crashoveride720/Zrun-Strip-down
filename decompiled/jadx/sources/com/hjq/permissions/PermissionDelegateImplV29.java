package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;

/* JADX INFO: loaded from: classes4.dex */
class PermissionDelegateImplV29 extends PermissionDelegateImplV28 {
    private boolean isGrantedReadMediaPermission(Context context) {
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(context, 33)) {
            return PermissionUtils.isGrantedPermission(context, Permission.READ_MEDIA_IMAGES) || PermissionUtils.isGrantedPermission(context, Permission.READ_MEDIA_VIDEO) || isGrantedPermission(context, Permission.MANAGE_EXTERNAL_STORAGE, false);
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(context, 30)) {
            return PermissionUtils.isGrantedPermission(context, Permission.READ_EXTERNAL_STORAGE) || isGrantedPermission(context, Permission.MANAGE_EXTERNAL_STORAGE, false);
        }
        return PermissionUtils.isGrantedPermission(context, Permission.READ_EXTERNAL_STORAGE);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
            if (AndroidVersionTools.isAndroid10() && PermissionUtils.isGrantedPermission(activity, Permission.ACCESS_FINE_LOCATION)) {
                return PermissionUtils.isDoNotAskAgainPermission(activity, str);
            }
            return PermissionUtils.isDoNotAskAgainPermission(activity, Permission.ACCESS_FINE_LOCATION);
        }
        if (PermissionUtils.equalsPermission(str, Permission.ACCESS_MEDIA_LOCATION)) {
            if (AndroidVersionTools.isAndroid10()) {
                return isGrantedReadMediaPermission(activity) && PermissionUtils.isDoNotAskAgainPermission(activity, str);
            }
            return PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_EXTERNAL_STORAGE);
        }
        if (PermissionUtils.equalsPermission(str, Permission.ACTIVITY_RECOGNITION)) {
            if (AndroidVersionTools.isAndroid10()) {
                return PermissionUtils.isDoNotAskAgainPermission(activity, str);
            }
            return false;
        }
        if (!PermissionUtils.equalsPermission(str, Permission.WRITE_EXTERNAL_STORAGE)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(activity, 30)) {
            return false;
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(activity, 29) && isUseDeprecationExternalStorage()) {
            return false;
        }
        return PermissionUtils.isDoNotAskAgainPermission(activity, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isGrantedPermission(Context context, String str, boolean z10) {
        if (PermissionUtils.equalsPermission(str, Permission.ACCESS_MEDIA_LOCATION)) {
            if (AndroidVersionTools.isAndroid10()) {
                return isGrantedReadMediaPermission(context) && PermissionUtils.isGrantedPermission(context, Permission.ACCESS_MEDIA_LOCATION);
            }
            return PermissionUtils.isGrantedPermission(context, Permission.READ_EXTERNAL_STORAGE);
        }
        if (PermissionUtils.equalsPermission(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
            return !AndroidVersionTools.isAndroid10() ? PermissionUtils.isGrantedPermission(context, Permission.ACCESS_FINE_LOCATION) : PermissionUtils.isGrantedPermission(context, str);
        }
        if (PermissionUtils.equalsPermission(str, Permission.ACTIVITY_RECOGNITION)) {
            if (AndroidVersionTools.isAndroid10()) {
                return PermissionUtils.isGrantedPermission(context, str);
            }
            return true;
        }
        if (!PermissionUtils.equalsPermission(str, Permission.WRITE_EXTERNAL_STORAGE)) {
            return super.isGrantedPermission(context, str, z10);
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(context, 30)) {
            return true;
        }
        return AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(context, 29) ? isUseDeprecationExternalStorage() : PermissionUtils.isGrantedPermission(context, str);
    }

    public boolean isUseDeprecationExternalStorage() {
        return Environment.isExternalStorageLegacy();
    }
}
