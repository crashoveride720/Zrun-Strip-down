package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBase;
import com.jieli.bluetooth_connect.tool.task.TaskManager;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothCore {
    private static final String TAG = "BluetoothCore";

    @SuppressLint({"StaticFieldLeak"})
    private static Context context;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile BluetoothCore instance;
    private static volatile boolean isInit;
    private static BluetoothOption mOption = BluetoothOption.createDefaultOption();

    private BluetoothCore() {
        if (isInit()) {
            return;
        }
        C3552j.m15396a("`init` method must be called first");
        throw null;
    }

    public static Context getContext() {
        return context;
    }

    public static BluetoothCore getInstance() {
        if (instance == null) {
            synchronized (BluetoothCore.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothCore();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public static BluetoothOption getOption() {
        return mOption;
    }

    public static void init(Context context2, BluetoothOption bluetoothOption) {
        context = (Context) ConnectUtil.checkNotNull(context2);
        setOption(bluetoothOption);
        JL_Log.m61890i(TAG, "init", ConnectUtil.formatString("Lib name = v%s(%d),\n ", BluetoothConstant.getLibVersionName(), Integer.valueOf(BluetoothConstant.getLibVersionCode()), bluetoothOption));
        isInit = true;
    }

    public static boolean isInit() {
        return isInit;
    }

    public static void setOption(BluetoothOption bluetoothOption) {
        JL_Log.m61886d(TAG, "setOption", "" + bluetoothOption);
        mOption = (BluetoothOption) ConnectUtil.checkNotNull(bluetoothOption);
    }

    public IBluetoothBase getBluetoothFunction(String str) {
        str.getClass();
        switch (str) {
            case "discovery":
                return BluetoothDiscovery.getInstance();
            case "ble":
                return BluetoothBle.getInstance();
            case "spp":
                return BluetoothSpp.getInstance();
            case "bound":
                return BluetoothPair.getInstance();
            case "classic":
                return BluetoothBrEdr.getInstance();
            case "history":
                return HistoryRecordDbHelper.getInstance();
            case "bluetooth":
                return BluetoothManager.getInstance();
            default:
                return null;
        }
    }

    public void release() {
        if (isInit()) {
            BluetoothDiscovery.getInstance().destroy();
            BluetoothPair.getInstance().destroy();
            BluetoothBle.getInstance().destroy();
            BluetoothSpp.getInstance().destroy();
            BluetoothBrEdr.getInstance().destroy();
            HistoryRecordDbHelper.getInstance().destroy();
            BluetoothManager.getInstance().destroy();
            TaskManager.getInstance().close();
            context = null;
            isInit = false;
            instance = null;
        }
    }
}
