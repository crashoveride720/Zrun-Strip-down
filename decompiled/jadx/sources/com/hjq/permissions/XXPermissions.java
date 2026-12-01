package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class XXPermissions {
    public static final int REQUEST_CODE = 1025;
    private static Boolean sCheckMode;
    private static Class<? extends OnPermissionDescription> sPermissionDescriptionClass;
    private static OnPermissionInterceptor sPermissionInterceptor;
    private Fragment mAppFragment;
    private Boolean mCheckMode;
    private Context mContext;
    private OnPermissionDescription mPermissionDescription;
    private OnPermissionInterceptor mPermissionInterceptor;
    private final List<String> mPermissions = new ArrayList();
    private androidx.fragment.app.Fragment mSupportFragment;

    private XXPermissions(Fragment fragment) {
        this.mAppFragment = fragment;
        if (fragment == null) {
            return;
        }
        this.mContext = fragment.getActivity();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m61708a(Activity activity, Fragment fragment, List list, OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        dispatchPermissionPageCallback(activity, list, onPermissionPageCallback);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61709b(Activity activity, androidx.fragment.app.Fragment fragment, List list, OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        dispatchPermissionPageCallback(activity, list, onPermissionPageCallback);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m61710c(Activity activity, List list, OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isActivityUnavailable(activity)) {
            return;
        }
        dispatchPermissionPageCallback(activity, list, onPermissionPageCallback);
    }

    public static boolean containsBackgroundPermission(String... strArr) {
        return containsBackgroundPermission(PermissionUtils.asArrayList(strArr));
    }

    public static boolean containsSpecialPermission(String... strArr) {
        return containsSpecialPermission(PermissionUtils.asArrayList(strArr));
    }

    private static void dispatchPermissionPageCallback(Context context, List<String> list, OnPermissionPageCallback onPermissionPageCallback) {
        if (onPermissionPageCallback == null) {
            return;
        }
        if (isGrantedPermissions(context, list)) {
            onPermissionPageCallback.onGranted();
        } else {
            onPermissionPageCallback.onDenied();
        }
    }

    private static PermissionFragmentFactory<?, ?> generatePermissionFragmentFactory(Activity activity, androidx.fragment.app.Fragment fragment, Fragment fragment2) {
        if (fragment != null) {
            return new PermissionFragmentFactoryBySupport(fragment.getActivity(), fragment.getChildFragmentManager());
        }
        if (fragment2 != null) {
            return new PermissionFragmentFactoryByApp(fragment2.getActivity(), fragment2.getChildFragmentManager());
        }
        if (!(activity instanceof FragmentActivity)) {
            return new PermissionFragmentFactoryByApp(activity, activity.getFragmentManager());
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        return new PermissionFragmentFactoryBySupport(fragmentActivity, fragmentActivity.getSupportFragmentManager());
    }

    public static List<String> getDeniedPermissions(Context context, String... strArr) {
        return getDeniedPermissions(context, PermissionUtils.asArrayList(strArr));
    }

    public static List<String> getGrantedPermissions(Context context, String... strArr) {
        return getGrantedPermissions(context, PermissionUtils.asArrayList(strArr));
    }

    public static OnPermissionDescription getPermissionDescription() {
        OnPermissionDescription onPermissionDescriptionNewInstance;
        Class<? extends OnPermissionDescription> cls = sPermissionDescriptionClass;
        if (cls != null) {
            try {
                onPermissionDescriptionNewInstance = cls.newInstance();
            } catch (Exception e10) {
                e10.printStackTrace();
                onPermissionDescriptionNewInstance = null;
            }
        } else {
            onPermissionDescriptionNewInstance = null;
        }
        return onPermissionDescriptionNewInstance == null ? new OnPermissionDescription() { // from class: com.hjq.permissions.XXPermissions.2
            @Override // com.hjq.permissions.OnPermissionDescription
            public void onRequestPermissionEnd(Activity activity, List<String> list) {
            }

            @Override // com.hjq.permissions.OnPermissionDescription
            public void onRequestPermissionStart(Activity activity, List<String> list) {
            }
        } : onPermissionDescriptionNewInstance;
    }

    public static OnPermissionInterceptor getPermissionInterceptor() {
        if (sPermissionInterceptor == null) {
            sPermissionInterceptor = new OnPermissionInterceptor() { // from class: com.hjq.permissions.XXPermissions.1
            };
        }
        return sPermissionInterceptor;
    }

    public static boolean isBackgroundPermission(String str) {
        return PermissionApi.isBackgroundPermission(str);
    }

    private boolean isCheckMode(Context context) {
        if (this.mCheckMode == null) {
            if (sCheckMode == null) {
                sCheckMode = Boolean.valueOf(PermissionUtils.isDebugMode(context));
            }
            this.mCheckMode = sCheckMode;
        }
        return this.mCheckMode.booleanValue();
    }

    public static boolean isDoNotAskAgainPermissions(Activity activity, String... strArr) {
        return isDoNotAskAgainPermissions(activity, PermissionUtils.asArrayList(strArr));
    }

    public static boolean isGrantedPermissions(Context context, String... strArr) {
        return isGrantedPermissions(context, PermissionUtils.asArrayList(strArr));
    }

    public static boolean isHighVersionPermission(String str) {
        return PermissionHelper.findAndroidVersionByPermission(str) > AndroidVersionTools.getCurrentAndroidVersionCode();
    }

    public static boolean isSpecialPermission(String str) {
        return PermissionApi.isSpecialPermission(str);
    }

    public static void setCheckMode(boolean z10) {
        sCheckMode = Boolean.valueOf(z10);
    }

    public static void setPermissionDescription(Class<? extends OnPermissionDescription> cls) {
        sPermissionDescriptionClass = cls;
    }

    public static void setPermissionInterceptor(OnPermissionInterceptor onPermissionInterceptor) {
        sPermissionInterceptor = onPermissionInterceptor;
    }

    public static void startPermissionActivity(final Fragment fragment, final List<String> list, final OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        final Activity activity = fragment.getActivity();
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        if (list.isEmpty()) {
            PermissionActivityIntentHandler.startActivity(fragment, PermissionIntentManager.getApplicationDetailsIntent(activity));
        } else {
            generatePermissionFragmentFactory(activity, fragment).createAndCommitFragment(list, PermissionType.SPECIAL, new OnPermissionFlowCallback() { // from class: com.hjq.permissions.t
                @Override // com.hjq.permissions.OnPermissionFlowCallback
                public final void onRequestPermissionFinish() {
                    XXPermissions.m61708a(activity, fragment, list, onPermissionPageCallback);
                }
            });
        }
    }

    public static XXPermissions with(Context context) {
        return new XXPermissions(context);
    }

    public XXPermissions description(OnPermissionDescription onPermissionDescription) {
        this.mPermissionDescription = onPermissionDescription;
        return this;
    }

    public XXPermissions interceptor(OnPermissionInterceptor onPermissionInterceptor) {
        this.mPermissionInterceptor = onPermissionInterceptor;
        return this;
    }

    public XXPermissions permission(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (!PermissionUtils.containsPermission(this.mPermissions, str)) {
                    this.mPermissions.add(str);
                }
            }
        }
        return this;
    }

    public void request(OnPermissionCallback onPermissionCallback) {
        if (this.mContext == null) {
            return;
        }
        if (this.mPermissionInterceptor == null) {
            this.mPermissionInterceptor = getPermissionInterceptor();
        }
        if (this.mPermissionDescription == null) {
            this.mPermissionDescription = getPermissionDescription();
        }
        Context context = this.mContext;
        Fragment fragment = this.mAppFragment;
        androidx.fragment.app.Fragment fragment2 = this.mSupportFragment;
        OnPermissionInterceptor onPermissionInterceptor = this.mPermissionInterceptor;
        OnPermissionDescription onPermissionDescription = this.mPermissionDescription;
        ArrayList arrayList = new ArrayList(this.mPermissions);
        Activity activityFindActivity = PermissionUtils.findActivity(context);
        if (isCheckMode(context)) {
            PermissionChecker.checkActivityStatus(activityFindActivity);
            if (fragment != null) {
                PermissionChecker.checkAppFragmentStatus(fragment);
            } else if (fragment2 != null) {
                PermissionChecker.checkSupportFragmentStatus(fragment2);
            }
            PermissionChecker.checkPermissionList(arrayList);
            AndroidManifestInfo androidManifestInfo = PermissionUtils.getAndroidManifestInfo(context);
            PermissionChecker.checkMediaLocationPermission(context, arrayList);
            PermissionChecker.checkStoragePermission(context, arrayList, androidManifestInfo);
            PermissionChecker.checkBodySensorsPermission(arrayList);
            PermissionChecker.checkLocationPermission(arrayList);
            PermissionChecker.checkPictureInPicturePermission(activityFindActivity, arrayList, androidManifestInfo);
            PermissionChecker.checkNotificationListenerPermission(arrayList, androidManifestInfo);
            PermissionChecker.checkNearbyDevicesPermission(arrayList, androidManifestInfo);
            PermissionChecker.checkReadMediaVisualUserSelectedPermission(arrayList);
            PermissionChecker.checkGetInstallAppsPermission(context, arrayList, androidManifestInfo);
            PermissionChecker.checkTargetSdkVersion(context, arrayList);
            PermissionChecker.checkManifestPermissions(context, arrayList, androidManifestInfo);
        }
        PermissionApi.addOldPermissionsByNewPermissions(arrayList);
        PermissionApi.adjustPermissionsSort(arrayList);
        if (PermissionUtils.isActivityUnavailable(activityFindActivity)) {
            return;
        }
        if (PermissionApi.isGrantedPermissions(context, arrayList)) {
            onPermissionInterceptor.grantedPermissionRequest(activityFindActivity, arrayList, arrayList, true, onPermissionCallback);
            onPermissionInterceptor.finishPermissionRequest(activityFindActivity, arrayList, true, onPermissionCallback);
        } else if (fragment == null || !PermissionUtils.isFragmentUnavailable(fragment)) {
            if (fragment2 == null || !PermissionUtils.isFragmentUnavailable(fragment2)) {
                onPermissionInterceptor.launchPermissionRequest(activityFindActivity, arrayList, generatePermissionFragmentFactory(activityFindActivity, fragment2, fragment), onPermissionDescription, onPermissionCallback);
            }
        }
    }

    public boolean revokeOnKill() {
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        List<String> list = this.mPermissions;
        if (list.isEmpty() || !AndroidVersionTools.isAndroid13()) {
            return false;
        }
        try {
            if (list.size() == 1) {
                context.revokeSelfPermissionOnKill(list.get(0));
            } else {
                context.revokeSelfPermissionsOnKill(list);
            }
            return true;
        } catch (IllegalArgumentException e10) {
            if (isCheckMode(context)) {
                throw e10;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public XXPermissions unchecked() {
        this.mCheckMode = Boolean.FALSE;
        return this;
    }

    public static XXPermissions with(Fragment fragment) {
        return new XXPermissions(fragment);
    }

    public static XXPermissions with(androidx.fragment.app.Fragment fragment) {
        return new XXPermissions(fragment);
    }

    public static boolean containsBackgroundPermission(List<String> list) {
        return PermissionApi.containsBackgroundPermission(list);
    }

    public static boolean containsSpecialPermission(List<String> list) {
        return PermissionApi.containsSpecialPermission(list);
    }

    public static List<String> getDeniedPermissions(Context context, String[]... strArr) {
        return getDeniedPermissions(context, PermissionUtils.asArrayLists(strArr));
    }

    public static List<String> getGrantedPermissions(Context context, String[]... strArr) {
        return getGrantedPermissions(context, PermissionUtils.asArrayLists(strArr));
    }

    public static boolean isDoNotAskAgainPermissions(Activity activity, String[]... strArr) {
        return isDoNotAskAgainPermissions(activity, PermissionUtils.asArrayLists(strArr));
    }

    public static boolean isGrantedPermissions(Context context, String[]... strArr) {
        return isGrantedPermissions(context, PermissionUtils.asArrayLists(strArr));
    }

    public static List<String> getDeniedPermissions(Context context, List<String> list) {
        return PermissionApi.getDeniedPermissions(context, list);
    }

    public static List<String> getGrantedPermissions(Context context, List<String> list) {
        return PermissionApi.getGrantedPermissions(context, list);
    }

    public static boolean isDoNotAskAgainPermissions(Activity activity, List<String> list) {
        return PermissionApi.isDoNotAskAgainPermissions(activity, list);
    }

    public static boolean isGrantedPermissions(Context context, List<String> list) {
        return PermissionApi.isGrantedPermissions(context, list);
    }

    private XXPermissions(Context context) {
        this.mContext = context;
    }

    private XXPermissions(androidx.fragment.app.Fragment fragment) {
        this.mSupportFragment = fragment;
        if (fragment == null) {
            return;
        }
        this.mContext = fragment.getActivity();
    }

    public XXPermissions permission(String... strArr) {
        return permission(PermissionUtils.asArrayList(strArr));
    }

    public XXPermissions permission(String[]... strArr) {
        return permission(PermissionUtils.asArrayLists(strArr));
    }

    public XXPermissions permission(String str) {
        if (str == null || PermissionUtils.containsPermission(this.mPermissions, str)) {
            return this;
        }
        this.mPermissions.add(str);
        return this;
    }

    public static void startPermissionActivity(Context context, String... strArr) {
        startPermissionActivity(context, PermissionUtils.asArrayList(strArr));
    }

    public static void startPermissionActivity(Context context, String[]... strArr) {
        startPermissionActivity(context, PermissionUtils.asArrayLists(strArr));
    }

    public static void startPermissionActivity(Context context, List<String> list) {
        Activity activityFindActivity = PermissionUtils.findActivity(context);
        if (activityFindActivity != null) {
            startPermissionActivity(activityFindActivity, list);
            return;
        }
        Intent bestPermissionSettingIntent = PermissionApi.getBestPermissionSettingIntent(context, list);
        if (!(context instanceof Activity)) {
            bestPermissionSettingIntent.addFlags(268435456);
        }
        PermissionActivityIntentHandler.startActivity(context, bestPermissionSettingIntent);
    }

    private static PermissionFragmentFactory<?, ?> generatePermissionFragmentFactory(Activity activity, androidx.fragment.app.Fragment fragment) {
        return generatePermissionFragmentFactory(activity, fragment, null);
    }

    private static PermissionFragmentFactory<?, ?> generatePermissionFragmentFactory(Activity activity, Fragment fragment) {
        return generatePermissionFragmentFactory(activity, null, fragment);
    }

    private static PermissionFragmentFactory<?, ?> generatePermissionFragmentFactory(Activity activity) {
        return generatePermissionFragmentFactory(activity, null, null);
    }

    public static void startPermissionActivity(Activity activity) {
        startPermissionActivity(activity, (List<String>) new ArrayList(0));
    }

    public static void startPermissionActivity(Activity activity, String... strArr) {
        startPermissionActivity(activity, (List<String>) PermissionUtils.asArrayList(strArr));
    }

    public static void startPermissionActivity(Activity activity, String[]... strArr) {
        startPermissionActivity(activity, (List<String>) PermissionUtils.asArrayLists(strArr));
    }

    public static void startPermissionActivity(Activity activity, List<String> list) {
        startPermissionActivity(activity, list, 1025);
    }

    public static void startPermissionActivity(Activity activity, List<String> list, int i10) {
        PermissionActivityIntentHandler.startActivityForResult(activity, PermissionApi.getBestPermissionSettingIntent(activity, list), i10);
    }

    public static void startPermissionActivity(Activity activity, String str, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(activity, PermissionUtils.asArrayList(str), onPermissionPageCallback);
    }

    public static void startPermissionActivity(Activity activity, String[] strArr, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(activity, PermissionUtils.asArrayLists(strArr), onPermissionPageCallback);
    }

    public static void startPermissionActivity(final Activity activity, final List<String> list, final OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isActivityUnavailable(activity)) {
            return;
        }
        if (list.isEmpty()) {
            PermissionActivityIntentHandler.startActivity(activity, PermissionIntentManager.getApplicationDetailsIntent(activity));
        } else {
            generatePermissionFragmentFactory(activity).createAndCommitFragment(list, PermissionType.SPECIAL, new OnPermissionFlowCallback() { // from class: com.hjq.permissions.q
                @Override // com.hjq.permissions.OnPermissionFlowCallback
                public final void onRequestPermissionFinish() {
                    XXPermissions.m61710c(activity, list, onPermissionPageCallback);
                }
            });
        }
    }

    public static void startPermissionActivity(Fragment fragment) {
        startPermissionActivity(fragment, new ArrayList(0));
    }

    public static void startPermissionActivity(Fragment fragment, String... strArr) {
        startPermissionActivity(fragment, PermissionUtils.asArrayList(strArr));
    }

    public static void startPermissionActivity(Fragment fragment, String[]... strArr) {
        startPermissionActivity(fragment, PermissionUtils.asArrayLists(strArr));
    }

    public static void startPermissionActivity(Fragment fragment, List<String> list) {
        startPermissionActivity(fragment, list, 1025);
    }

    public static void startPermissionActivity(Fragment fragment, List<String> list, int i10) {
        if (PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        Activity activity = fragment.getActivity();
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        if (list.isEmpty()) {
            PermissionActivityIntentHandler.startActivity(fragment, PermissionIntentManager.getApplicationDetailsIntent(activity));
        } else {
            PermissionActivityIntentHandler.startActivityForResult(fragment, PermissionApi.getBestPermissionSettingIntent(activity, list), i10);
        }
    }

    public static void startPermissionActivity(Fragment fragment, String str, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(fragment, PermissionUtils.asArrayList(str), onPermissionPageCallback);
    }

    public static void startPermissionActivity(Fragment fragment, String[] strArr, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(fragment, PermissionUtils.asArrayLists(strArr), onPermissionPageCallback);
    }

    public static void startPermissionActivity(Context context) {
        startPermissionActivity(context, new ArrayList(0));
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment) {
        startPermissionActivity(fragment, new ArrayList());
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, String... strArr) {
        startPermissionActivity(fragment, PermissionUtils.asArrayList(strArr));
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, String[]... strArr) {
        startPermissionActivity(fragment, PermissionUtils.asArrayLists(strArr));
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, List<String> list) {
        startPermissionActivity(fragment, list, 1025);
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, List<String> list, int i10) {
        if (PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        if (list.isEmpty()) {
            PermissionActivityIntentHandler.startActivity(fragment, PermissionIntentManager.getApplicationDetailsIntent(activity));
        } else {
            PermissionActivityIntentHandler.startActivityForResult(fragment, PermissionApi.getBestPermissionSettingIntent(activity, list), i10);
        }
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, String str, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(fragment, PermissionUtils.asArrayList(str), onPermissionPageCallback);
    }

    public static void startPermissionActivity(androidx.fragment.app.Fragment fragment, String[] strArr, OnPermissionPageCallback onPermissionPageCallback) {
        startPermissionActivity(fragment, PermissionUtils.asArrayLists(strArr), onPermissionPageCallback);
    }

    public static void startPermissionActivity(final androidx.fragment.app.Fragment fragment, final List<String> list, final OnPermissionPageCallback onPermissionPageCallback) {
        if (PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        final FragmentActivity activity = fragment.getActivity();
        if (PermissionUtils.isActivityUnavailable(activity) || PermissionUtils.isFragmentUnavailable(fragment)) {
            return;
        }
        if (list.isEmpty()) {
            PermissionActivityIntentHandler.startActivity(fragment, PermissionIntentManager.getApplicationDetailsIntent(activity));
        } else {
            generatePermissionFragmentFactory(activity, fragment).createAndCommitFragment(list, PermissionType.SPECIAL, new OnPermissionFlowCallback() { // from class: com.hjq.permissions.s
                @Override // com.hjq.permissions.OnPermissionFlowCallback
                public final void onRequestPermissionFinish() {
                    XXPermissions.m61709b(activity, fragment, list, onPermissionPageCallback);
                }
            });
        }
    }
}
