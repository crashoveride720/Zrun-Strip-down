package com.qix.library.utils;

import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceIdFactory {
    private DeviceIdFactory() {
    }

    public static long build(List<String> list) {
        StringBuilder sb2 = new StringBuilder("35");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().length() % 10);
        }
        return ((long) sb2.toString().hashCode()) & 4294967295L;
    }

    public static long current() {
        return build(Arrays.asList(Build.BOARD, Build.BRAND, Build.DEVICE, Build.DISPLAY, Build.HOST, Build.ID, Build.MANUFACTURER, Build.MODEL, Build.PRODUCT));
    }
}
