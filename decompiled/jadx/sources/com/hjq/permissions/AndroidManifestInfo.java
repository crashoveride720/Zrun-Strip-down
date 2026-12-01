package com.hjq.permissions;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AndroidManifestInfo {
    ApplicationInfo applicationInfo;
    UsesSdkInfo usesSdkInfo;
    String packageName = "";
    final List<PermissionInfo> permissionInfoList = new ArrayList();
    final List<String> queriesPackageList = new ArrayList();
    final List<ActivityInfo> activityInfoList = new ArrayList();
    final List<ServiceInfo> serviceInfoList = new ArrayList();

    public static final class ActivityInfo {
        String name = "";
        boolean supportsPictureInPicture;
    }

    public static final class ApplicationInfo {
        String name = "";
        boolean requestLegacyExternalStorage;
    }

    public static final class PermissionInfo {
        private static final int REQUESTED_PERMISSION_NEVER_FOR_LOCATION;
        int maxSdkVersion;
        String name;
        int usesPermissionFlags;

        static {
            if (AndroidVersionTools.isAndroid12()) {
                REQUESTED_PERMISSION_NEVER_FOR_LOCATION = 65536;
            } else {
                REQUESTED_PERMISSION_NEVER_FOR_LOCATION = 65536;
            }
        }

        public boolean neverForLocation() {
            return (this.usesPermissionFlags & REQUESTED_PERMISSION_NEVER_FOR_LOCATION) != 0;
        }
    }

    public static final class ServiceInfo {
        String name = "";
        String permission;
    }

    public static final class UsesSdkInfo {
        int minSdkVersion;
    }
}
