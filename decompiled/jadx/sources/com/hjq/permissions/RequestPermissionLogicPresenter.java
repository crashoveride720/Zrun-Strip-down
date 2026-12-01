package com.hjq.permissions;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class RequestPermissionLogicPresenter {
    private final Activity mActivity;
    private final OnPermissionCallback mCallBack;
    private final PermissionFragmentFactory<?, ?> mFragmentFactory;
    private final OnPermissionDescription mPermissionDescription;
    private final OnPermissionInterceptor mPermissionInterceptor;
    private final List<String> mRequestPermissions;

    /* JADX INFO: renamed from: com.hjq.permissions.RequestPermissionLogicPresenter$1 */
    public class RunnableC107241 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ PermissionFragmentFactory val$fragmentFactory;
        final /* synthetic */ Iterator val$iterator;
        final /* synthetic */ OnPermissionDescription val$permissionDescription;

        public RunnableC107241(Iterator it, Activity activity, PermissionFragmentFactory permissionFragmentFactory, OnPermissionDescription onPermissionDescription) {
            this.val$iterator = it;
            this.val$activity = activity;
            this.val$fragmentFactory = permissionFragmentFactory;
            this.val$permissionDescription = onPermissionDescription;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m61707a(RunnableC107241 runnableC107241, Activity activity, List list, PermissionFragmentFactory permissionFragmentFactory, OnPermissionDescription onPermissionDescription) {
            runnableC107241.getClass();
            RequestPermissionLogicPresenter.requestPermissions(activity, list, permissionFragmentFactory, onPermissionDescription, runnableC107241);
        }

        @Override // java.lang.Runnable
        public void run() {
            List<String> listQueryForegroundPermissionByBackgroundPermission;
            final List list = null;
            while (this.val$iterator.hasNext() && (list == null || list.isEmpty())) {
                list = (List) this.val$iterator.next();
            }
            if (list == null || list.isEmpty()) {
                RequestPermissionLogicPresenter.this.postDelayedHandlerRequestPermissionsResult();
                return;
            }
            if (list.size() == 1 && PermissionApi.isBackgroundPermission((String) list.get(0)) && (listQueryForegroundPermissionByBackgroundPermission = PermissionHelper.queryForegroundPermissionByBackgroundPermission((String) list.get(0))) != null && !listQueryForegroundPermissionByBackgroundPermission.isEmpty() && !PermissionApi.isGrantedPermissions(this.val$activity, listQueryForegroundPermissionByBackgroundPermission)) {
                run();
                return;
            }
            int maxIntervalTimeByPermissions = PermissionHelper.getMaxIntervalTimeByPermissions(list);
            final Activity activity = this.val$activity;
            if (maxIntervalTimeByPermissions == 0) {
                RequestPermissionLogicPresenter.requestPermissions(activity, list, this.val$fragmentFactory, this.val$permissionDescription, this);
                return;
            }
            final PermissionFragmentFactory permissionFragmentFactory = this.val$fragmentFactory;
            final OnPermissionDescription onPermissionDescription = this.val$permissionDescription;
            PermissionTaskHandler.sendTask(new Runnable() { // from class: com.hjq.permissions.n
                @Override // java.lang.Runnable
                public final void run() {
                    RequestPermissionLogicPresenter.RunnableC107241.m61707a(this.f64076a, activity, list, permissionFragmentFactory, onPermissionDescription);
                }
            }, maxIntervalTimeByPermissions);
        }
    }

    public RequestPermissionLogicPresenter(Activity activity, List<String> list, PermissionFragmentFactory<?, ?> permissionFragmentFactory, OnPermissionInterceptor onPermissionInterceptor, OnPermissionDescription onPermissionDescription, OnPermissionCallback onPermissionCallback) {
        this.mActivity = activity;
        this.mRequestPermissions = list;
        this.mFragmentFactory = permissionFragmentFactory;
        this.mPermissionInterceptor = onPermissionInterceptor;
        this.mPermissionDescription = onPermissionDescription;
        this.mCallBack = onPermissionCallback;
    }

    private static List<List<String>> getUnauthorizedPermissions(Activity activity, List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (String str : list) {
            if (!PermissionUtils.containsPermission(arrayList2, str)) {
                arrayList2.add(str);
                if (!PermissionApi.isGrantedPermission(activity, str) && AndroidVersionTools.getCurrentAndroidVersionCode() >= PermissionHelper.findAndroidVersionByPermission(str)) {
                    if (PermissionApi.isSpecialPermission(str)) {
                        arrayList.add(PermissionUtils.asArrayList(str));
                    } else {
                        PermissionGroupType permissionGroupTypeQueryDangerousPermissionGroupType = PermissionHelper.queryDangerousPermissionGroupType(str);
                        if (permissionGroupTypeQueryDangerousPermissionGroupType == null) {
                            arrayList.add(PermissionUtils.asArrayList(str));
                        } else {
                            ArrayList arrayList3 = new ArrayList(PermissionHelper.getDangerousPermissionGroup(permissionGroupTypeQueryDangerousPermissionGroupType));
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                String str2 = (String) it.next();
                                if (!PermissionUtils.containsPermission(arrayList2, str2)) {
                                    arrayList2.add(str2);
                                    if (PermissionHelper.findAndroidVersionByPermission(str2) > AndroidVersionTools.getCurrentAndroidVersionCode()) {
                                        it.remove();
                                    } else if (!PermissionUtils.containsPermission(list, str2)) {
                                        it.remove();
                                    }
                                }
                            }
                            if (!arrayList3.isEmpty() && !PermissionApi.isGrantedPermissions(activity, arrayList3)) {
                                String backgroundPermissionByGroup = PermissionHelper.getBackgroundPermissionByGroup(arrayList3);
                                if (TextUtils.isEmpty(backgroundPermissionByGroup)) {
                                    arrayList.add(arrayList3);
                                } else {
                                    ArrayList arrayList4 = new ArrayList(arrayList3);
                                    arrayList4.remove(backgroundPermissionByGroup);
                                    if (!arrayList4.isEmpty() && !PermissionApi.isGrantedPermissions(activity, arrayList4)) {
                                        arrayList.add(arrayList4);
                                    }
                                    arrayList.add(PermissionUtils.asArrayList(backgroundPermissionByGroup));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePermissionRequestResult() {
        OnPermissionCallback onPermissionCallback = this.mCallBack;
        OnPermissionInterceptor onPermissionInterceptor = this.mPermissionInterceptor;
        List<String> list = this.mRequestPermissions;
        Activity activity = this.mActivity;
        if (PermissionUtils.isActivityUnavailable(activity)) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (String str : list) {
            if (PermissionApi.isGrantedPermission(activity, str, false)) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        if (arrayList.size() == list.size()) {
            onPermissionInterceptor.grantedPermissionRequest(activity, list, arrayList, true, onPermissionCallback);
            onPermissionInterceptor.finishPermissionRequest(activity, list, false, onPermissionCallback);
            postDelayedUnlockActivityOrientation(activity);
        } else {
            onPermissionInterceptor.deniedPermissionRequest(activity, list, arrayList2, PermissionApi.isDoNotAskAgainPermissions(activity, arrayList2), onPermissionCallback);
            if (!arrayList.isEmpty()) {
                onPermissionInterceptor.grantedPermissionRequest(activity, list, arrayList, false, onPermissionCallback);
            }
            onPermissionInterceptor.finishPermissionRequest(activity, list, false, onPermissionCallback);
            postDelayedUnlockActivityOrientation(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postDelayedHandlerRequestPermissionsResult() {
        PermissionTaskHandler.sendTask(new Runnable() { // from class: com.hjq.permissions.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f64075a.handlePermissionRequestResult();
            }
        }, 100L);
    }

    private void postDelayedUnlockActivityOrientation(final Activity activity) {
        PermissionTaskHandler.sendTask(new Runnable() { // from class: com.hjq.permissions.k
            @Override // java.lang.Runnable
            public final void run() {
                ActivityOrientationControl.unlockActivityOrientation(activity);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void requestPermissions(final Activity activity, final List<String> list, final PermissionFragmentFactory<?, ?> permissionFragmentFactory, final OnPermissionDescription onPermissionDescription, final Runnable runnable) {
        if (list.isEmpty()) {
            runnable.run();
            return;
        }
        final PermissionType permissionType = PermissionApi.areAllDangerousPermission(list) ? PermissionType.DANGEROUS : PermissionType.SPECIAL;
        if (permissionType != PermissionType.DANGEROUS || AndroidVersionTools.isAndroid6()) {
            onPermissionDescription.askWhetherRequestPermission(activity, list, new Runnable() { // from class: com.hjq.permissions.l
                @Override // java.lang.Runnable
                public final void run() {
                    PermissionFragmentFactory permissionFragmentFactory2 = permissionFragmentFactory;
                    List list2 = list;
                    permissionFragmentFactory2.createAndCommitFragment(list2, permissionType, new OnPermissionFlowCallback() { // from class: com.hjq.permissions.RequestPermissionLogicPresenter.2
                        @Override // com.hjq.permissions.OnPermissionFlowCallback
                        public void onRequestPermissionAnomaly() {
                            onPermissionDescription.onRequestPermissionEnd(activity, list2);
                        }

                        @Override // com.hjq.permissions.OnPermissionFlowCallback
                        public void onRequestPermissionFinish() {
                            onPermissionDescription.onRequestPermissionEnd(activity, list2);
                            runnable.run();
                        }

                        @Override // com.hjq.permissions.OnPermissionFlowCallback
                        public void onRequestPermissionNow() {
                            onPermissionDescription.onRequestPermissionStart(activity, list2);
                        }
                    });
                }
            }, runnable);
        } else {
            runnable.run();
        }
    }

    public void request() {
        if (this.mRequestPermissions.isEmpty()) {
            return;
        }
        List<List<String>> unauthorizedPermissions = getUnauthorizedPermissions(this.mActivity, this.mRequestPermissions);
        if (unauthorizedPermissions.isEmpty()) {
            handlePermissionRequestResult();
            return;
        }
        Iterator<List<String>> it = unauthorizedPermissions.iterator();
        List<String> next = null;
        while (it.hasNext() && (next == null || next.isEmpty())) {
            next = it.next();
        }
        if (next == null || next.isEmpty()) {
            handlePermissionRequestResult();
            return;
        }
        Activity activity = this.mActivity;
        PermissionFragmentFactory<?, ?> permissionFragmentFactory = this.mFragmentFactory;
        OnPermissionDescription onPermissionDescription = this.mPermissionDescription;
        requestPermissions(activity, next, permissionFragmentFactory, onPermissionDescription, new RunnableC107241(it, activity, permissionFragmentFactory, onPermissionDescription));
    }
}
