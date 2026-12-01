package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.C1061w;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.math.C17283a;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionChecker {
    public static void checkActivityStatus(Activity activity) {
        if (activity == null) {
            C16412h0.m82600a("The instance of the context must be an activity object");
        } else if (activity.isFinishing()) {
            C18248r0.m88772a("The activity has been finishing, please manually determine the status of the activity");
        } else if (activity.isDestroyed()) {
            C18248r0.m88772a("The activity has been destroyed, please manually determine the status of the activity");
        }
    }

    public static void checkAppFragmentStatus(Fragment fragment) {
        if (!fragment.isAdded()) {
            C18248r0.m88772a("This app fragment has no binding added, please manually determine the status of the app fragment");
        } else if (fragment.isRemoving()) {
            C18248r0.m88772a("This app fragment has been removed, please manually determine the status of the app fragment");
        }
    }

    public static void checkBodySensorsPermission(List<String> list) {
        if (PermissionUtils.containsPermission(list, Permission.BODY_SENSORS_BACKGROUND) && PermissionUtils.containsPermission(list, Permission.BODY_SENSORS_BACKGROUND) && !PermissionUtils.containsPermission(list, Permission.BODY_SENSORS)) {
            C16412h0.m82600a("Applying for background sensor permissions must contain android.permission.BODY_SENSORS");
        }
    }

    public static void checkGetInstallAppsPermission(Context context, List<String> list, AndroidManifestInfo androidManifestInfo) {
        if (androidManifestInfo != null && PermissionUtils.containsPermission(list, Permission.GET_INSTALLED_APPS) && AndroidVersionTools.getTargetSdkVersionCode(context) >= 30) {
            AndroidVersionTools.isAndroid11();
            if (findPermissionInfoByList(androidManifestInfo.permissionInfoList, "android.permission.QUERY_ALL_PACKAGES") == null && androidManifestInfo.queriesPackageList.isEmpty()) {
                C1061w.m5370a("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"", "android.permission.QUERY_ALL_PACKAGES", "\" />, or add the app package name to the <queries> tag in the AndroidManifest.xml file");
            }
        }
    }

    public static void checkLocationPermission(List<String> list) {
        if (PermissionUtils.containsPermission(list, Permission.ACCESS_BACKGROUND_LOCATION) && PermissionUtils.containsPermission(list, Permission.ACCESS_COARSE_LOCATION) && !PermissionUtils.containsPermission(list, Permission.ACCESS_FINE_LOCATION)) {
            C16412h0.m82600a("Applying for background positioning permissions must include android.permission.ACCESS_FINE_LOCATION");
        }
    }

    public static void checkManifestPermission(List<AndroidManifestInfo.PermissionInfo> list, String str, int i10) {
        String str2;
        AndroidManifestInfo.PermissionInfo permissionInfoFindPermissionInfoByList = findPermissionInfoByList(list, str);
        if (permissionInfoFindPermissionInfoByList == null) {
            C1061w.m5370a("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"", str, "\" />");
            return;
        }
        int i11 = permissionInfoFindPermissionInfoByList.maxSdkVersion;
        if (i11 < i10) {
            StringBuilder sb2 = new StringBuilder("The AndroidManifest.xml file <uses-permission android:name=\"");
            sb2.append(str);
            sb2.append("\" android:maxSdkVersion=\"");
            sb2.append(i11);
            sb2.append("\" /> does not meet the requirements, ");
            if (i10 != Integer.MAX_VALUE) {
                str2 = "the minimum requirement for maxSdkVersion is " + i10;
            } else {
                str2 = "please delete the android:maxSdkVersion=\"" + i11 + "\" attribute";
            }
            sb2.append(str2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public static void checkManifestPermissions(Context context, List<String> list, AndroidManifestInfo androidManifestInfo) {
        int i10;
        if (androidManifestInfo == null) {
            return;
        }
        List<AndroidManifestInfo.PermissionInfo> list2 = androidManifestInfo.permissionInfoList;
        if (list2.isEmpty()) {
            C18248r0.m88772a("No permissions are registered in the AndroidManifest.xml file");
            return;
        }
        if (AndroidVersionTools.isAndroid7()) {
            i10 = context.getApplicationInfo().minSdkVersion;
        } else {
            AndroidManifestInfo.UsesSdkInfo usesSdkInfo = androidManifestInfo.usesSdkInfo;
            i10 = usesSdkInfo != null ? usesSdkInfo.minSdkVersion : 17;
        }
        for (String str : list) {
            if (!PermissionHelper.isVirtualPermission(str)) {
                if (PermissionUtils.equalsPermission(str, Permission.WRITE_EXTERNAL_STORAGE)) {
                    checkWriteExternalStoragePermission(context, androidManifestInfo.applicationInfo, list2);
                } else {
                    checkManifestPermission(list2, str);
                }
                if (PermissionUtils.equalsPermission(str, Permission.BODY_SENSORS_BACKGROUND)) {
                    checkManifestPermission(list2, Permission.BODY_SENSORS);
                } else if (!PermissionUtils.equalsPermission(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
                    if (i10 >= PermissionHelper.findAndroidVersionByPermission(str)) {
                        return;
                    }
                    if (PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VIDEO) || PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_AUDIO)) {
                        checkManifestPermission(list2, Permission.READ_EXTERNAL_STORAGE, 32);
                    } else if (PermissionUtils.equalsPermission(str, Permission.NEARBY_WIFI_DEVICES)) {
                        checkManifestPermission(list2, Permission.ACCESS_FINE_LOCATION, 32);
                    } else if (PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_SCAN)) {
                        checkManifestPermission(list2, "android.permission.BLUETOOTH_ADMIN", 30);
                        checkManifestPermission(list2, Permission.ACCESS_FINE_LOCATION, 30);
                    } else if (PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_CONNECT)) {
                        checkManifestPermission(list2, "android.permission.BLUETOOTH", 30);
                    } else if (PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_ADVERTISE)) {
                        checkManifestPermission(list2, "android.permission.BLUETOOTH_ADMIN", 30);
                    } else if (PermissionUtils.equalsPermission(str, Permission.MANAGE_EXTERNAL_STORAGE)) {
                        checkManifestPermission(list2, Permission.READ_EXTERNAL_STORAGE, 29);
                        checkManifestPermission(list2, Permission.WRITE_EXTERNAL_STORAGE, 29);
                    } else if (PermissionUtils.equalsPermission(str, Permission.READ_PHONE_NUMBERS)) {
                        checkManifestPermission(list2, Permission.READ_PHONE_STATE, 25);
                    }
                } else if (AndroidVersionTools.getTargetSdkVersionCode(context) >= 31) {
                    checkManifestPermission(list2, Permission.ACCESS_FINE_LOCATION, 30);
                    checkManifestPermission(list2, Permission.ACCESS_COARSE_LOCATION);
                } else {
                    checkManifestPermission(list2, Permission.ACCESS_FINE_LOCATION);
                }
            }
        }
    }

    public static void checkMediaLocationPermission(Context context, List<String> list) {
        if (PermissionUtils.containsPermission(list, Permission.ACCESS_MEDIA_LOCATION)) {
            if (AndroidVersionTools.getTargetSdkVersionCode(context) < 33) {
                if (PermissionUtils.containsPermission(list, Permission.READ_EXTERNAL_STORAGE) || PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE)) {
                    return;
                }
                C16412h0.m82600a("You must add android.permission.READ_EXTERNAL_STORAGE or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
                return;
            }
            if (PermissionUtils.containsPermission(list, Permission.READ_MEDIA_IMAGES) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_VIDEO) || PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE)) {
                return;
            }
            C16412h0.m82600a("You must add android.permission.READ_MEDIA_IMAGES or android.permission.READ_MEDIA_VIDEO or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
        }
    }

    public static void checkNearbyDevicesPermission(List<String> list, AndroidManifestInfo androidManifestInfo) {
        if ((!PermissionUtils.containsPermission(list, Permission.BLUETOOTH_SCAN) && !PermissionUtils.containsPermission(list, Permission.NEARBY_WIFI_DEVICES)) || PermissionUtils.containsPermission(list, Permission.ACCESS_FINE_LOCATION) || androidManifestInfo == null) {
            return;
        }
        for (AndroidManifestInfo.PermissionInfo permissionInfo : androidManifestInfo.permissionInfoList) {
            if (PermissionUtils.equalsPermission(permissionInfo.name, Permission.BLUETOOTH_SCAN) || PermissionUtils.equalsPermission(permissionInfo.name, Permission.NEARBY_WIFI_DEVICES)) {
                if (!permissionInfo.neverForLocation()) {
                    String str = permissionInfo.maxSdkVersion != Integer.MAX_VALUE ? "android:maxSdkVersion=\"" + permissionInfo.maxSdkVersion + "\" " : "";
                    throw new IllegalArgumentException("If your app doesn't use " + permissionInfo.name + " to get physical location, please change the <uses-permission android:name=\"" + permissionInfo.name + "\" " + str + "/> node in the manifest file to <uses-permission android:name=\"" + permissionInfo.name + "\" android:usesPermissionFlags=\"neverForLocation\" " + str + "/> node, if your app need use " + permissionInfo.name + " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions");
                }
            }
        }
    }

    public static void checkNotificationListenerPermission(List<String> list, AndroidManifestInfo androidManifestInfo) {
        if (PermissionUtils.containsPermission(list, Permission.BIND_NOTIFICATION_LISTENER_SERVICE) && androidManifestInfo != null) {
            List<AndroidManifestInfo.ServiceInfo> list2 = androidManifestInfo.serviceInfoList;
            for (int i10 = 0; i10 < list2.size(); i10++) {
                if (TextUtils.equals(list2.get(i10).permission, Permission.BIND_NOTIFICATION_LISTENER_SERVICE)) {
                    return;
                }
            }
            C16412h0.m82600a("No service registered permission attribute, please register <service android:permission=\"android.permission.BIND_NOTIFICATION_LISTENER_SERVICE\" > in AndroidManifest.xml");
        }
    }

    public static void checkPermissionList(List<String> list) {
        if (list == null || list.isEmpty()) {
            C16412h0.m82600a("The requested permission cannot be empty");
            return;
        }
        if (AndroidVersionTools.getCurrentAndroidVersionCode() > AndroidVersionTools.getLatestAdaptationAndroidVersionCode()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = Permission.class.getDeclaredFields();
        if (declaredFields.length == 0) {
            return;
        }
        for (Field field : declaredFields) {
            if (String.class.equals(field.getType())) {
                try {
                    arrayList.add((String) field.get(null));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
        for (String str : list) {
            if (!PermissionUtils.containsPermission(arrayList, str)) {
                C17283a.m84787a("The ", str, " is not a dangerous permission or special permission, please do not request dynamically");
                return;
            }
        }
    }

    public static void checkPictureInPicturePermission(Activity activity, List<String> list, AndroidManifestInfo androidManifestInfo) {
        if (PermissionUtils.containsPermission(list, Permission.PICTURE_IN_PICTURE) && androidManifestInfo != null) {
            List<AndroidManifestInfo.ActivityInfo> list2 = androidManifestInfo.activityInfoList;
            for (int i10 = 0; i10 < list2.size(); i10++) {
                if (list2.get(i10).supportsPictureInPicture) {
                    return;
                }
            }
            C17283a.m84787a("No activity registered supportsPictureInPicture attribute, please register \n<activity android:name=\"", activity.getClass().getName().replace(activity.getPackageName(), ""), "\" android:supportsPictureInPicture=\"true\" > in AndroidManifest.xml");
        }
    }

    public static void checkReadMediaVisualUserSelectedPermission(List<String> list) {
        if (!PermissionUtils.containsPermission(list, Permission.READ_MEDIA_VISUAL_USER_SELECTED) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_IMAGES) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_VIDEO)) {
            return;
        }
        C16412h0.m82600a("You cannot request the android.permission.READ_MEDIA_VISUAL_USER_SELECTED permission alone. must add either android.permission.READ_MEDIA_IMAGES or android.permission.READ_MEDIA_VIDEO permission, or maybe both");
    }

    public static void checkStoragePermission(Context context, List<String> list, AndroidManifestInfo androidManifestInfo) {
        AndroidManifestInfo.ApplicationInfo applicationInfo;
        if (PermissionUtils.containsPermission(list, Permission.READ_MEDIA_IMAGES) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_VIDEO) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_AUDIO) || PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE) || PermissionUtils.containsPermission(list, Permission.READ_EXTERNAL_STORAGE) || PermissionUtils.containsPermission(list, Permission.WRITE_EXTERNAL_STORAGE)) {
            if (AndroidVersionTools.getTargetSdkVersionCode(context) >= 33 && PermissionUtils.containsPermission(list, Permission.READ_EXTERNAL_STORAGE)) {
                C16412h0.m82600a("When targetSdkVersion >= 33 should use android.permission.READ_MEDIA_IMAGES, android.permission.READ_MEDIA_VIDEO, android.permission.READ_MEDIA_AUDIO, rather than android.permission.READ_EXTERNAL_STORAGE");
                return;
            }
            if (PermissionUtils.containsPermission(list, Permission.READ_MEDIA_IMAGES) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_VIDEO) || PermissionUtils.containsPermission(list, Permission.READ_MEDIA_AUDIO)) {
                if (PermissionUtils.containsPermission(list, Permission.READ_EXTERNAL_STORAGE)) {
                    C16412h0.m82600a("If you have applied for media permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
                    return;
                } else {
                    if (PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE)) {
                        C16412h0.m82600a("Because the MANAGE_EXTERNAL_STORAGE permission range is very large, you can read media files with it, and there is no need to apply for additional media permissions.");
                        return;
                    }
                    return;
                }
            }
            if (PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE) && (PermissionUtils.containsPermission(list, Permission.READ_EXTERNAL_STORAGE) || PermissionUtils.containsPermission(list, Permission.WRITE_EXTERNAL_STORAGE))) {
                C16412h0.m82600a("If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
                return;
            }
            if (PermissionUtils.containsPermission(list, Permission.ACCESS_MEDIA_LOCATION) || androidManifestInfo == null || (applicationInfo = androidManifestInfo.applicationInfo) == null) {
                return;
            }
            boolean zIsScopedStorage = PermissionUtils.isScopedStorage(context);
            int targetSdkVersionCode = AndroidVersionTools.getTargetSdkVersionCode(context);
            boolean z10 = applicationInfo.requestLegacyExternalStorage;
            if (targetSdkVersionCode >= 29 && !z10 && (PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE) || !zIsScopedStorage)) {
                C18248r0.m88772a("Please register the android:requestLegacyExternalStorage=\"true\" attribute in the AndroidManifest.xml file, otherwise it will cause incompatibility with the old version");
            } else {
                if (targetSdkVersionCode < 30 || PermissionUtils.containsPermission(list, Permission.MANAGE_EXTERNAL_STORAGE) || zIsScopedStorage) {
                    return;
                }
                C16412h0.m82600a("The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use android.permission.MANAGE_EXTERNAL_STORAGE to apply for permission");
            }
        }
    }

    public static void checkSupportFragmentStatus(androidx.fragment.app.Fragment fragment) {
        if (!fragment.isAdded()) {
            C18248r0.m88772a("This support fragment has no binding added, please manually determine the status of the support fragment");
        } else if (fragment.isRemoving()) {
            C18248r0.m88772a("This support fragment has been removed, please manually determine the status of the support fragment");
        }
    }

    public static void checkTargetSdkVersion(Context context, List<String> list) {
        for (String str : list) {
            int iFindAndroidVersionByPermission = PermissionUtils.equalsPermission(str, Permission.READ_MEDIA_VISUAL_USER_SELECTED) ? 33 : (PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_SCAN) || PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_CONNECT) || PermissionUtils.equalsPermission(str, Permission.BLUETOOTH_ADVERTISE)) ? 23 : PermissionHelper.findAndroidVersionByPermission(str);
            if (AndroidVersionTools.getTargetSdkVersionCode(context) < iFindAndroidVersionByPermission) {
                throw new IllegalStateException("Request " + str + " permission, The targetSdkVersion SDK must be " + iFindAndroidVersionByPermission + " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permission");
            }
        }
    }

    public static void checkWriteExternalStoragePermission(Context context, AndroidManifestInfo.ApplicationInfo applicationInfo, List<AndroidManifestInfo.PermissionInfo> list) {
        if (applicationInfo == null) {
            return;
        }
        if (AndroidVersionTools.getTargetSdkVersionCode(context) < 29) {
            checkManifestPermission(list, Permission.WRITE_EXTERNAL_STORAGE);
            return;
        }
        if (AndroidVersionTools.getTargetSdkVersionCode(context) >= 30 && findPermissionInfoByList(list, Permission.MANAGE_EXTERNAL_STORAGE) != null) {
            checkManifestPermission(list, Permission.WRITE_EXTERNAL_STORAGE, 29);
        } else if (applicationInfo.requestLegacyExternalStorage) {
            checkManifestPermission(list, Permission.WRITE_EXTERNAL_STORAGE, 29);
        } else {
            checkManifestPermission(list, Permission.WRITE_EXTERNAL_STORAGE, 28);
        }
    }

    public static AndroidManifestInfo.PermissionInfo findPermissionInfoByList(List<AndroidManifestInfo.PermissionInfo> list, String str) {
        for (AndroidManifestInfo.PermissionInfo permissionInfo : list) {
            if (TextUtils.equals(permissionInfo.name, str)) {
                return permissionInfo;
            }
        }
        return null;
    }

    public static void checkManifestPermission(List<AndroidManifestInfo.PermissionInfo> list, String str) {
        checkManifestPermission(list, str, Integer.MAX_VALUE);
    }
}
