package com.jieli.component.network;

import com.jieli.component.Logcat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class NetWorkUtil {
    public static final String ACTION_JIELI_NET_WORK_STATE_CHANGE = "jieli_network_state_Change";
    private static final String[] ADDRESSES = {"www.baidu.com", "www.qq.com", "www.aliyun.com", "www.fmprc.gov.cn"};
    public static final String EXTRA_DATA_NETWORK_IS_AVAILABLE = "isavailable";
    public static final String EXTRA_DATA_NETWORK_MODE = "networkmode";
    public static final int MOBILE_MODE = 2;
    public static final int UNKONW_MODE = 0;
    public static final int WIFI_MODE = 1;
    private static Thread mWorkThread = null;
    private static final String tag = "NetWorkUtil";

    public interface NetStateCheckCallback {
        void onBack(boolean z10);
    }

    public static boolean checkNetworkIsAvailable(String str) {
        Process processExec = null;
        int iWaitFor = -1;
        try {
            try {
                processExec = Runtime.getRuntime().exec("/system/bin/ping  -c 1 -w 1000 " + str);
                for (int i10 = 0; i10 < 5; i10++) {
                    long time = new Date().getTime();
                    iWaitFor = processExec.waitFor();
                    Logcat.m61900d(tag, "-checkNetworkIsAvailable-->address=" + str + "\ttake time=" + (new Date().getTime() - time) + "\tstate:" + iWaitFor + "\ti=" + i10);
                    if (iWaitFor == 0) {
                        break;
                    }
                    Thread.sleep(i10 * 20);
                }
                if (processExec != null) {
                    processExec.destroy();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (processExec != null) {
                }
            }
            return iWaitFor == 0;
        } catch (Throwable th2) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th2;
        }
    }

    public static boolean checkNetworkIsAvailable() {
        int i10 = 0;
        while (true) {
            try {
                String[] strArr = ADDRESSES;
                if (i10 >= strArr.length) {
                    break;
                }
                boolean zCheckNetworkIsAvailable = checkNetworkIsAvailable(strArr[i10]);
                if (zCheckNetworkIsAvailable) {
                    return zCheckNetworkIsAvailable;
                }
                i10++;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static void checkNetworkIsAvailable(final NetStateCheckCallback netStateCheckCallback) {
        if (mWorkThread == null) {
            Thread thread = new Thread() { // from class: com.jieli.component.network.NetWorkUtil.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    boolean z10 = false;
                    for (String str : NetWorkUtil.ADDRESSES) {
                        if (NetWorkUtil.checkNetworkIsAvailable(str)) {
                            z10 = true;
                            break;
                        }
                    }
                    netStateCheckCallback.onBack(z10);
                    Thread unused = NetWorkUtil.mWorkThread = null;
                }
            };
            mWorkThread = thread;
            thread.start();
        }
    }
}
