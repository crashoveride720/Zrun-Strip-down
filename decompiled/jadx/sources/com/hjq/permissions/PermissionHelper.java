package com.hjq.permissions;

import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionHelper {
    private static final Map<String, List<String>> BACKGROUND_PERMISSION_MAP;
    private static final Map<PermissionGroupType, List<String>> DANGEROUS_PERMISSION_GROUP_MAP;
    private static final Map<String, PermissionGroupType> DANGEROUS_PERMISSION_GROUP_TYPE_MAP;
    private static final List<String> LOW_LEVEL_PERMISSION_LIST;
    private static final Map<String, String[]> NEW_AND_OLD_PERMISSION_MAP;
    private static final Map<String, Integer> PERMISSIONS_REQUEST_INTERVAL_TIME;
    private static final Map<String, Integer> PERMISSIONS_RESULT_WAIT_TIME;
    private static final Map<String, Integer> PERMISSION_VERSION_MAP;
    private static final List<String> SPECIAL_PERMISSION_LIST;
    private static final List<String> VIRTUAL_PERMISSION_LIST;

    static {
        ArrayList arrayList = new ArrayList(12);
        SPECIAL_PERMISSION_LIST = arrayList;
        HashMap map = new HashMap(53);
        PERMISSION_VERSION_MAP = map;
        ArrayList arrayList2 = new ArrayList(4);
        VIRTUAL_PERMISSION_LIST = arrayList2;
        HashMap map2 = new HashMap(10);
        NEW_AND_OLD_PERMISSION_MAP = map2;
        HashMap map3 = new HashMap(2);
        BACKGROUND_PERMISSION_MAP = map3;
        EnumMap enumMap = new EnumMap(PermissionGroupType.class);
        DANGEROUS_PERMISSION_GROUP_MAP = enumMap;
        DANGEROUS_PERMISSION_GROUP_TYPE_MAP = new HashMap(25);
        LOW_LEVEL_PERMISSION_LIST = new ArrayList(3);
        PERMISSIONS_REQUEST_INTERVAL_TIME = new HashMap(2);
        PERMISSIONS_RESULT_WAIT_TIME = new HashMap(25);
        arrayList.add(Permission.SCHEDULE_EXACT_ALARM);
        arrayList.add(Permission.MANAGE_EXTERNAL_STORAGE);
        arrayList.add(Permission.REQUEST_INSTALL_PACKAGES);
        arrayList.add(Permission.PICTURE_IN_PICTURE);
        arrayList.add(Permission.SYSTEM_ALERT_WINDOW);
        arrayList.add(Permission.WRITE_SETTINGS);
        arrayList.add(Permission.ACCESS_NOTIFICATION_POLICY);
        arrayList.add(Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
        arrayList.add(Permission.PACKAGE_USAGE_STATS);
        arrayList.add(Permission.NOTIFICATION_SERVICE);
        arrayList.add(Permission.BIND_NOTIFICATION_LISTENER_SERVICE);
        arrayList.add(Permission.BIND_VPN_SERVICE);
        map.put(Permission.SCHEDULE_EXACT_ALARM, 31);
        map.put(Permission.MANAGE_EXTERNAL_STORAGE, 30);
        map.put(Permission.REQUEST_INSTALL_PACKAGES, 26);
        map.put(Permission.PICTURE_IN_PICTURE, 26);
        map.put(Permission.SYSTEM_ALERT_WINDOW, 17);
        map.put(Permission.WRITE_SETTINGS, 23);
        map.put(Permission.ACCESS_NOTIFICATION_POLICY, 23);
        map.put(Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, 23);
        map.put(Permission.PACKAGE_USAGE_STATS, 21);
        map.put(Permission.NOTIFICATION_SERVICE, 19);
        map.put(Permission.BIND_NOTIFICATION_LISTENER_SERVICE, 18);
        map.put(Permission.BIND_VPN_SERVICE, 14);
        map.put(Permission.READ_MEDIA_VISUAL_USER_SELECTED, 34);
        map.put(Permission.POST_NOTIFICATIONS, 33);
        map.put(Permission.NEARBY_WIFI_DEVICES, 33);
        map.put(Permission.BODY_SENSORS_BACKGROUND, 33);
        map.put(Permission.READ_MEDIA_IMAGES, 33);
        map.put(Permission.READ_MEDIA_VIDEO, 33);
        map.put(Permission.READ_MEDIA_AUDIO, 33);
        map.put(Permission.BLUETOOTH_SCAN, 31);
        map.put(Permission.BLUETOOTH_CONNECT, 31);
        map.put(Permission.BLUETOOTH_ADVERTISE, 31);
        map.put(Permission.ACCESS_BACKGROUND_LOCATION, 29);
        map.put(Permission.ACTIVITY_RECOGNITION, 29);
        map.put(Permission.ACCESS_MEDIA_LOCATION, 29);
        map.put(Permission.ACCEPT_HANDOVER, 28);
        map.put(Permission.ANSWER_PHONE_CALLS, 26);
        map.put(Permission.READ_PHONE_NUMBERS, 26);
        map.put(Permission.GET_INSTALLED_APPS, 17);
        map.put(Permission.READ_EXTERNAL_STORAGE, 23);
        map.put(Permission.WRITE_EXTERNAL_STORAGE, 23);
        map.put(Permission.CAMERA, 23);
        map.put(Permission.RECORD_AUDIO, 23);
        map.put(Permission.ACCESS_FINE_LOCATION, 23);
        map.put(Permission.ACCESS_COARSE_LOCATION, 23);
        map.put(Permission.READ_CONTACTS, 23);
        map.put(Permission.WRITE_CONTACTS, 23);
        map.put(Permission.GET_ACCOUNTS, 23);
        map.put(Permission.READ_CALENDAR, 23);
        map.put(Permission.WRITE_CALENDAR, 23);
        map.put(Permission.READ_PHONE_STATE, 23);
        map.put(Permission.CALL_PHONE, 23);
        map.put(Permission.READ_CALL_LOG, 23);
        map.put(Permission.WRITE_CALL_LOG, 23);
        map.put(Permission.ADD_VOICEMAIL, 23);
        map.put(Permission.USE_SIP, 23);
        map.put(Permission.PROCESS_OUTGOING_CALLS, 23);
        map.put(Permission.BODY_SENSORS, 23);
        map.put(Permission.SEND_SMS, 23);
        map.put(Permission.RECEIVE_SMS, 23);
        map.put(Permission.READ_SMS, 23);
        map.put(Permission.RECEIVE_WAP_PUSH, 23);
        map.put(Permission.RECEIVE_MMS, 23);
        arrayList2.add(Permission.NOTIFICATION_SERVICE);
        arrayList2.add(Permission.BIND_NOTIFICATION_LISTENER_SERVICE);
        arrayList2.add(Permission.BIND_VPN_SERVICE);
        arrayList2.add(Permission.PICTURE_IN_PICTURE);
        map2.put(Permission.POST_NOTIFICATIONS, new String[]{Permission.NOTIFICATION_SERVICE});
        map2.put(Permission.NEARBY_WIFI_DEVICES, new String[]{Permission.ACCESS_FINE_LOCATION});
        map2.put(Permission.READ_MEDIA_IMAGES, new String[]{Permission.READ_EXTERNAL_STORAGE});
        map2.put(Permission.READ_MEDIA_VIDEO, new String[]{Permission.READ_EXTERNAL_STORAGE});
        map2.put(Permission.READ_MEDIA_AUDIO, new String[]{Permission.READ_EXTERNAL_STORAGE});
        map2.put(Permission.BLUETOOTH_SCAN, new String[]{Permission.ACCESS_FINE_LOCATION});
        map2.put(Permission.MANAGE_EXTERNAL_STORAGE, new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE});
        map2.put(Permission.READ_PHONE_NUMBERS, new String[]{Permission.READ_PHONE_STATE});
        map3.put(Permission.ACCESS_BACKGROUND_LOCATION, PermissionUtils.asArrayList(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION));
        map3.put(Permission.BODY_SENSORS_BACKGROUND, PermissionUtils.asArrayList(Permission.BODY_SENSORS));
        Set<String> setKeySet = map3.keySet();
        ArrayList arrayListAsArrayList = PermissionUtils.asArrayList(Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE);
        enumMap.put(PermissionGroupType.STORAGE, arrayListAsArrayList);
        Iterator it = arrayListAsArrayList.iterator();
        while (it.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it.next(), PermissionGroupType.STORAGE);
        }
        ArrayList arrayListAsArrayList2 = PermissionUtils.asArrayList(Permission.READ_CALENDAR, Permission.WRITE_CALENDAR);
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.CALENDAR, arrayListAsArrayList2);
        Iterator it2 = arrayListAsArrayList2.iterator();
        while (it2.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it2.next(), PermissionGroupType.CALENDAR);
        }
        ArrayList arrayListAsArrayList3 = PermissionUtils.asArrayList(Permission.READ_CONTACTS, Permission.WRITE_CONTACTS);
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.CONTACTS, arrayListAsArrayList3);
        Iterator it3 = arrayListAsArrayList3.iterator();
        while (it3.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it3.next(), PermissionGroupType.CONTACTS);
        }
        ArrayList arrayListAsArrayList4 = PermissionUtils.asArrayList(Permission.SEND_SMS, Permission.READ_SMS, Permission.RECEIVE_SMS, Permission.RECEIVE_WAP_PUSH, Permission.RECEIVE_MMS);
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.SMS, arrayListAsArrayList4);
        Iterator it4 = arrayListAsArrayList4.iterator();
        while (it4.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it4.next(), PermissionGroupType.SMS);
        }
        ArrayList arrayListAsArrayList5 = PermissionUtils.asArrayList(Permission.ACCESS_COARSE_LOCATION, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_BACKGROUND_LOCATION);
        ArrayList arrayListAsArrayList6 = PermissionUtils.asArrayList(Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT, Permission.BLUETOOTH_ADVERTISE);
        ArrayList arrayList3 = AndroidVersionTools.isAndroid13() ? new ArrayList(arrayListAsArrayList6.size() + 1) : new ArrayList(arrayListAsArrayList6.size());
        if (AndroidVersionTools.isAndroid12()) {
            arrayList3.addAll(arrayListAsArrayList6);
        } else {
            arrayListAsArrayList5.addAll(arrayListAsArrayList6);
        }
        if (AndroidVersionTools.isAndroid13()) {
            arrayList3.add(Permission.NEARBY_WIFI_DEVICES);
        } else {
            arrayListAsArrayList5.add(Permission.NEARBY_WIFI_DEVICES);
        }
        if (!arrayList3.isEmpty()) {
            DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.NEARBY_DEVICES, arrayList3);
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it5.next(), PermissionGroupType.NEARBY_DEVICES);
            }
        }
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.LOCATION, arrayListAsArrayList5);
        Iterator it6 = arrayListAsArrayList5.iterator();
        while (it6.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it6.next(), PermissionGroupType.LOCATION);
        }
        ArrayList arrayListAsArrayList7 = PermissionUtils.asArrayList(Permission.BODY_SENSORS, Permission.BODY_SENSORS_BACKGROUND);
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.SENSORS, arrayListAsArrayList7);
        Iterator it7 = arrayListAsArrayList7.iterator();
        while (it7.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it7.next(), PermissionGroupType.SENSORS);
        }
        ArrayList arrayListAsArrayList8 = PermissionUtils.asArrayList(Permission.READ_PHONE_STATE, Permission.CALL_PHONE, Permission.ADD_VOICEMAIL, Permission.USE_SIP, Permission.READ_PHONE_NUMBERS, Permission.ANSWER_PHONE_CALLS, Permission.ACCEPT_HANDOVER);
        ArrayList arrayListAsArrayList9 = PermissionUtils.asArrayList(Permission.READ_CALL_LOG, Permission.WRITE_CALL_LOG, Permission.PROCESS_OUTGOING_CALLS);
        if (AndroidVersionTools.isAndroid9()) {
            DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.PHONE, arrayListAsArrayList8);
            Iterator it8 = arrayListAsArrayList8.iterator();
            while (it8.hasNext()) {
                DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it8.next(), PermissionGroupType.PHONE);
            }
            DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.CALL_LOG, arrayListAsArrayList9);
            Iterator it9 = arrayListAsArrayList9.iterator();
            while (it9.hasNext()) {
                DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it9.next(), PermissionGroupType.CALL_LOG);
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(arrayListAsArrayList8);
            arrayList4.addAll(arrayListAsArrayList9);
            DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.PHONE, arrayList4);
            Iterator it10 = arrayList4.iterator();
            while (it10.hasNext()) {
                DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it10.next(), PermissionGroupType.PHONE);
            }
        }
        ArrayList arrayListAsArrayList10 = PermissionUtils.asArrayList(Permission.READ_MEDIA_IMAGES, Permission.READ_MEDIA_VIDEO, Permission.READ_MEDIA_VISUAL_USER_SELECTED);
        DANGEROUS_PERMISSION_GROUP_MAP.put(PermissionGroupType.IMAGE_AND_VIDEO_MEDIA, arrayListAsArrayList10);
        Iterator it11 = arrayListAsArrayList10.iterator();
        while (it11.hasNext()) {
            DANGEROUS_PERMISSION_GROUP_TYPE_MAP.put((String) it11.next(), PermissionGroupType.IMAGE_AND_VIDEO_MEDIA);
        }
        List<String> list = LOW_LEVEL_PERMISSION_LIST;
        list.addAll(BACKGROUND_PERMISSION_MAP.keySet());
        list.add(Permission.ACCESS_MEDIA_LOCATION);
        for (String str : setKeySet) {
            if (AndroidVersionTools.getCurrentAndroidVersionCode() >= findAndroidVersionByPermission(str)) {
                PERMISSIONS_REQUEST_INTERVAL_TIME.put(str, Integer.valueOf(BNExpandConstraintLayout.MIN_DISTANCE));
            }
        }
        int i10 = AndroidVersionTools.isAndroid11() ? 200 : 300;
        if (PhoneRomUtils.isEmui() || PhoneRomUtils.isHarmonyOs()) {
            i10 = AndroidVersionTools.isAndroid8() ? 300 : 500;
        }
        for (String str2 : SPECIAL_PERMISSION_LIST) {
            if (AndroidVersionTools.getCurrentAndroidVersionCode() >= findAndroidVersionByPermission(str2)) {
                PERMISSIONS_RESULT_WAIT_TIME.put(str2, Integer.valueOf(i10));
            }
        }
        if (PhoneRomUtils.isMiui() && AndroidVersionTools.isAndroid11() && AndroidVersionTools.getCurrentAndroidVersionCode() >= findAndroidVersionByPermission(Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)) {
            PERMISSIONS_RESULT_WAIT_TIME.put(Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, 1000);
        }
    }

    public static int findAndroidVersionByPermission(String str) {
        Integer num = PERMISSION_VERSION_MAP.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static String getBackgroundPermissionByGroup(List<String> list) {
        for (String str : list) {
            if (isBackgroundPermission(str)) {
                return str;
            }
        }
        return null;
    }

    public static List<String> getDangerousPermissionGroup(PermissionGroupType permissionGroupType) {
        return DANGEROUS_PERMISSION_GROUP_MAP.get(permissionGroupType);
    }

    public static List<String> getLowLevelPermissions() {
        return LOW_LEVEL_PERMISSION_LIST;
    }

    public static int getMaxIntervalTimeByPermissions(List<String> list) {
        Iterator<String> it = list.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            Integer num = PERMISSIONS_REQUEST_INTERVAL_TIME.get(it.next());
            if (num != null) {
                iMax = Math.max(iMax, num.intValue());
            }
        }
        return iMax;
    }

    public static int getMaxWaitTimeByPermissions(List<String> list) {
        Iterator<String> it = list.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            Integer num = PERMISSIONS_RESULT_WAIT_TIME.get(it.next());
            if (num != null) {
                iMax = Math.max(iMax, num.intValue());
            }
        }
        return iMax;
    }

    public static boolean isBackgroundPermission(String str) {
        return BACKGROUND_PERMISSION_MAP.containsKey(str);
    }

    public static boolean isSpecialPermission(String str) {
        return PermissionUtils.containsPermission(SPECIAL_PERMISSION_LIST, str);
    }

    public static boolean isVirtualPermission(String str) {
        return PermissionUtils.containsPermission(VIRTUAL_PERMISSION_LIST, str);
    }

    public static PermissionGroupType queryDangerousPermissionGroupType(String str) {
        return DANGEROUS_PERMISSION_GROUP_TYPE_MAP.get(str);
    }

    public static List<String> queryForegroundPermissionByBackgroundPermission(String str) {
        return BACKGROUND_PERMISSION_MAP.get(str);
    }

    public static String[] queryOldPermissionByNewPermission(String str) {
        return NEW_AND_OLD_PERMISSION_MAP.get(str);
    }
}
