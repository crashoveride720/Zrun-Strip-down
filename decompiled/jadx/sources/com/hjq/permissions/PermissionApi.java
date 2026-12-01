package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionApi {
    private static final IPermissionDelegate DELEGATE = new PermissionDelegateImplV34();

    public static void addOldPermissionsByNewPermissions(List<String> list) {
        String[] strArrQueryOldPermissionByNewPermission;
        ArrayList arrayList = null;
        for (String str : list) {
            if (AndroidVersionTools.getCurrentAndroidVersionCode() < PermissionHelper.findAndroidVersionByPermission(str) && (strArrQueryOldPermissionByNewPermission = PermissionHelper.queryOldPermissionByNewPermission(str)) != null) {
                for (String str2 : strArrQueryOldPermissionByNewPermission) {
                    if (!PermissionUtils.containsPermission(list, str2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        if (!PermissionUtils.containsPermission(arrayList, str2)) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        list.addAll(arrayList);
    }

    public static void adjustPermissionsSort(List<String> list) {
        for (String str : PermissionHelper.getLowLevelPermissions()) {
            if (PermissionUtils.containsPermission(list, str)) {
                list.remove(str);
                list.add(str);
            }
        }
    }

    public static boolean areAllDangerousPermission(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (isSpecialPermission(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsBackgroundPermission(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (isBackgroundPermission(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean containsSpecialPermission(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (isSpecialPermission(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Intent getBestPermissionSettingIntent(Context context, List<String> list) {
        if (list == null || list.isEmpty()) {
            return PermissionIntentManager.getApplicationDetailsIntent(context);
        }
        ArrayList arrayList = new ArrayList(list);
        for (String str : list) {
            if (PermissionHelper.findAndroidVersionByPermission(str) > AndroidVersionTools.getCurrentAndroidVersionCode()) {
                arrayList.remove(str);
            } else {
                ArrayList arrayListAsArrayList = PermissionUtils.asArrayList(PermissionHelper.queryOldPermissionByNewPermission(str));
                if (!arrayListAsArrayList.isEmpty() && (isSpecialPermission(str) || containsSpecialPermission(arrayListAsArrayList))) {
                    arrayList.removeAll(arrayListAsArrayList);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return PermissionIntentManager.getApplicationDetailsIntent(context);
        }
        return arrayList.size() == 1 ? getPermissionSettingIntent(context, (String) arrayList.get(0)) : PermissionIntentManager.getApplicationDetailsIntent(context, arrayList);
    }

    public static List<String> getDeniedPermissions(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (!isGrantedPermission(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<String> getGrantedPermissions(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (isGrantedPermission(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static Intent getPermissionSettingIntent(Context context, String str) {
        return DELEGATE.getPermissionSettingIntent(context, str);
    }

    public static boolean isBackgroundPermission(String str) {
        return PermissionHelper.isBackgroundPermission(str);
    }

    public static boolean isDoNotAskAgainPermission(Activity activity, String str) {
        return DELEGATE.isDoNotAskAgainPermission(activity, str);
    }

    public static boolean isDoNotAskAgainPermissions(Activity activity, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (isDoNotAskAgainPermission(activity, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isGrantedPermission(Context context, String str, boolean z10) {
        return DELEGATE.isGrantedPermission(context, str, z10);
    }

    public static boolean isGrantedPermissions(Context context, List<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!isGrantedPermission(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSpecialPermission(String str) {
        return PermissionHelper.isSpecialPermission(str);
    }

    public static boolean isGrantedPermission(Context context, String str) {
        return isGrantedPermission(context, str, true);
    }
}
