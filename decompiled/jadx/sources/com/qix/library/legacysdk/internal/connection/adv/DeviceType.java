package com.qix.library.legacysdk.internal.connection.adv;

/* JADX INFO: loaded from: classes3.dex */
public enum DeviceType {
    WATCH(185, "手表"),
    PHONE_CASE(176, "手机壳"),
    ALARM_CLOCK(177, "闹钟"),
    SPEAKER(178, "音响"),
    BAJI(179, "吧唧");

    private final String displayName;
    private final int typeTag;

    DeviceType(int i10, String str) {
        this.typeTag = i10;
        this.displayName = str;
    }

    public static DeviceType fromTypeTag(int i10) {
        for (DeviceType deviceType : values()) {
            if (deviceType.typeTag == i10) {
                return deviceType;
            }
        }
        return WATCH;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getTypeTag() {
        return this.typeTag;
    }
}
