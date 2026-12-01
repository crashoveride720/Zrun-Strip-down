package com.qix.library.orchestration;

import com.qix.library.bean.BindResponse;
import com.qix.library.utils.ALog;

/* JADX INFO: loaded from: classes3.dex */
public interface OrchestratorHooks {
    public static final String TAG = "[OrchestratorHooks]";

    static String[] split4(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 4) {
            return strArrSplit;
        }
        return null;
    }

    default int fixFirmwareVersion(BindResponse bindResponse) {
        String[] strArrSplit4;
        String[] strArrSplit5;
        int serialNumber = bindResponse.getSerialNumber();
        if ((serialNumber == 109 || serialNumber == 114) && (strArrSplit4 = split4(bindResponse.getFirmwaVersion())) != null) {
            try {
                if (Integer.parseInt(strArrSplit4[3]) < 6) {
                    return 1;
                }
            } catch (NumberFormatException unused) {
                ALog.m63851e(TAG, "fixFirmwareVersion: 固件版本非数字 " + bindResponse.getFirmwaVersion());
            }
        }
        if (serialNumber == 116 && (strArrSplit5 = split4(bindResponse.getFirmwaVersion())) != null) {
            try {
                int i10 = Integer.parseInt(strArrSplit5[1] + strArrSplit5[2] + strArrSplit5[3]);
                if (i10 <= 114 && i10 >= 111) {
                    return 0;
                }
            } catch (NumberFormatException unused2) {
                ALog.m63851e(TAG, "fixFirmwareVersion: 固件版本非数字 " + bindResponse.getFirmwaVersion());
            }
        }
        return serialNumber;
    }

    default void onAiCapability(BindResponse bindResponse) {
    }

    default void onAlipayRequested() {
    }

    default void onCtkdRequired() {
    }

    default void onJlEvent() {
    }

    default void onPayAuthorize() {
    }

    default void onWeatherRequested() {
    }
}
