package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
class PermissionDelegateImplV33 extends PermissionDelegateImplV31 {
    @Override // com.hjq.permissions.PermissionDelegateImplV31, com.hjq.permissions.PermissionDelegateImplV30, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public Intent getPermissionSettingIntent(Context context, String str) {
        return PermissionUtils.equalsPermission(str, Permission.POST_NOTIFICATIONS) ? NotificationPermissionCompat.getPermissionIntent(context) : super.getPermissionSettingIntent(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV31, com.hjq.permissions.PermissionDelegateImplV30, com.hjq.permissions.PermissionDelegateImplV29, com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isDoNotAskAgainPermission(Activity activity, String str) {
        if (PermissionUtils.equalsPermission(str, Permission.BODY_SENSORS_BACKGROUND)) {
            if (AndroidVersionTools.isAndroid13() && PermissionUtils.isGrantedPermission(activity, Permission.BODY_SENSORS)) {
                return PermissionUtils.isDoNotAskAgainPermission(activity, str);
            }
            return PermissionUtils.isDoNotAskAgainPermission(activity, Permission.BODY_SENSORS);
        }
        if (PermissionUtils.equalsPermission(str, Permission.POST_NOTIFICATIONS)) {
            if (AndroidVersionTools.isAndroid13()) {
                return PermissionUtils.isDoNotAskAgainPermission(activity, str);
            }
            return false;
        }
        if (PermissionUtils.equalsPermission(str, Permission.NEARBY_WIFI_DEVICES)) {
            return !AndroidVersionTools.isAndroid13() ? PermissionUtils.isDoNotAskAgainPermission(activity, Permission.ACCESS_FINE_LOCATION) : PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        if (PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VIDEO) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_AUDIO)) {
            return !AndroidVersionTools.isAndroid13() ? PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_EXTERNAL_STORAGE) : PermissionUtils.isDoNotAskAgainPermission(activity, str);
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(activity, 33) && PermissionUtils.equalsPermission(str, Permission.READ_EXTERNAL_STORAGE)) {
            return PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_MEDIA_IMAGES) && PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_MEDIA_VIDEO) && PermissionUtils.isDoNotAskAgainPermission(activity, Permission.READ_MEDIA_AUDIO);
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV31, com.hjq.permissions.PermissionDelegateImplV30, com.hjq.permissions.PermissionDelegateImplV29, com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImpl, com.hjq.permissions.IPermissionDelegate
    public boolean isGrantedPermission(Context context, String str, boolean z10) {
        if (PermissionUtils.equalsPermission(str, Permission.BODY_SENSORS_BACKGROUND)) {
            if (AndroidVersionTools.isAndroid13()) {
                return PermissionUtils.isGrantedPermission(context, Permission.BODY_SENSORS) && PermissionUtils.isGrantedPermission(context, str);
            }
            return PermissionUtils.isGrantedPermission(context, Permission.BODY_SENSORS);
        }
        if (PermissionUtils.equalsPermission(str, Permission.POST_NOTIFICATIONS)) {
            return !AndroidVersionTools.isAndroid13() ? NotificationPermissionCompat.isGrantedPermission(context) : PermissionUtils.isGrantedPermission(context, str);
        }
        if (PermissionUtils.equalsPermission(str, Permission.NEARBY_WIFI_DEVICES)) {
            return !AndroidVersionTools.isAndroid13() ? PermissionUtils.isGrantedPermission(context, Permission.ACCESS_FINE_LOCATION) : PermissionUtils.isGrantedPermission(context, str);
        }
        if (PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VIDEO) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_AUDIO)) {
            return !AndroidVersionTools.isAndroid13() ? PermissionUtils.isGrantedPermission(context, Permission.READ_EXTERNAL_STORAGE) : PermissionUtils.isGrantedPermission(context, str);
        }
        if (AndroidVersionTools.isAdaptationAndroidVersionNewFeatures(context, 33) && PermissionUtils.equalsPermission(str, Permission.READ_EXTERNAL_STORAGE)) {
            return PermissionUtils.isGrantedPermission(context, Permission.READ_MEDIA_IMAGES) && PermissionUtils.isGrantedPermission(context, Permission.READ_MEDIA_VIDEO) && PermissionUtils.isGrantedPermission(context, Permission.READ_MEDIA_AUDIO);
        }
        return super.isGrantedPermission(context, str, z10);
    }
}
