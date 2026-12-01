package com.qix.library.legacysdk.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DeviceIdFactory {
    private DeviceIdFactory() {
    }

    public static long build(List<String> list) {
        return com.qix.library.utils.DeviceIdFactory.build(list);
    }

    public static long current() {
        return com.qix.library.utils.DeviceIdFactory.current();
    }
}
