package com.hjq.permissions;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/* JADX INFO: loaded from: classes4.dex */
final class WindowPermissionCompat {
    private static final int OP_SYSTEM_ALERT_WINDOW_DEFAULT_VALUE = 24;
    private static final String OP_SYSTEM_ALERT_WINDOW_FIELD_NAME = "OP_SYSTEM_ALERT_WINDOW";

    private static Intent getManageOverlayPermissionIntent(Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        if (!AndroidVersionTools.isAndroid11()) {
            intent.setData(PermissionUtils.getPackageNameUri(context));
        }
        return intent;
    }

    public static Intent getPermissionIntent(Context context) {
        if (AndroidVersionTools.isAndroid6()) {
            if (PhoneRomUtils.isHyperOs()) {
                Intent manageOverlayPermissionIntent = getManageOverlayPermissionIntent(context);
                if (PermissionUtils.areActivityIntent(context, manageOverlayPermissionIntent)) {
                    return manageOverlayPermissionIntent;
                }
            }
            if (AndroidVersionTools.isAndroid11() && PhoneRomUtils.isMiui() && PhoneRomUtils.isMiuiOptimization()) {
                return PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getMiuiPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
            }
            Intent manageOverlayPermissionIntent2 = getManageOverlayPermissionIntent(context);
            return PermissionUtils.areActivityIntent(context, manageOverlayPermissionIntent2) ? manageOverlayPermissionIntent2 : PermissionIntentManager.getApplicationDetailsIntent(context);
        }
        if (PhoneRomUtils.isEmui()) {
            return PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getEmuiWindowPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
        }
        if (PhoneRomUtils.isMiui()) {
            return PermissionActivityIntentHandler.addSubIntentForMainIntent(PhoneRomUtils.isMiuiOptimization() ? PermissionIntentManager.getMiuiWindowPermissionPageIntent(context) : null, PermissionIntentManager.getApplicationDetailsIntent(context));
        }
        if (PhoneRomUtils.isColorOs()) {
            return PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getColorOsWindowPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
        }
        if (PhoneRomUtils.isOriginOs()) {
            return PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getOriginOsWindowPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
        }
        if (PhoneRomUtils.isOneUi()) {
            return PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getOneUiWindowPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
        }
        return (!PhoneRomUtils.isSmartisanOS() || AndroidVersionTools.isAndroid5_1()) ? PermissionIntentManager.getApplicationDetailsIntent(context) : PermissionActivityIntentHandler.addSubIntentForMainIntent(PermissionIntentManager.getSmartisanWindowPermissionPageIntent(context), PermissionIntentManager.getApplicationDetailsIntent(context));
    }

    public static boolean isGrantedPermission(Context context) {
        return AndroidVersionTools.isAndroid6() ? Settings.canDrawOverlays(context) : PermissionUtils.checkOpNoThrow(context, OP_SYSTEM_ALERT_WINDOW_FIELD_NAME, 24);
    }
}
