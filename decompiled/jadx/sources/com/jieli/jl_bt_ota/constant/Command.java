package com.jieli.jl_bt_ota.constant;

import com.jieli.jl_bt_ota.interfaces.command.ICmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.CustomCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.DataCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.DisconnectClassicBluetoothCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.GetDevMD5CmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.GetTargetFeatureMapCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.GetTargetInfoCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.NotifyCommunicationWayCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.OtaCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.SettingsMtuCmdHandler;
import com.jieli.jl_bt_ota.model.cmdHandler.TwsCmdHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Command {
    public static final int CMD_ADV_DEVICE_NOTIFY = 194;
    public static final int CMD_ADV_DEV_REQUEST_OPERATION = 196;
    public static final int CMD_ADV_NOTIFY_SETTINGS = 195;
    public static final int CMD_CUSTOM = 240;
    public static final int CMD_DATA = 1;
    public static final int CMD_DISCONNECT_CLASSIC_BLUETOOTH = 6;
    public static final int CMD_EXTRA_CUSTOM = 255;
    public static final int CMD_GET_DEV_MD5 = 212;
    public static final int CMD_GET_TARGET_FEATURE_MAP = 2;
    public static final int CMD_GET_TARGET_INFO = 3;
    public static final int CMD_OTA_ENTER_UPDATE_MODE = 227;
    public static final int CMD_OTA_EXIT_UPDATE_MODE = 228;
    public static final int CMD_OTA_GET_DEVICE_REFRESH_FIRMWARE_STATUS = 230;
    public static final int CMD_OTA_GET_DEVICE_UPDATE_FILE_INFO_OFFSET = 225;
    public static final int CMD_OTA_INQUIRE_DEVICE_IF_CAN_UPDATE = 226;
    public static final int CMD_OTA_NOTIFY_UPDATE_CONTENT_SIZE = 232;
    public static final int CMD_OTA_SEND_FIRMWARE_UPDATE_BLOCK = 229;
    public static final int CMD_REBOOT_DEVICE = 231;
    public static final int CMD_SETTINGS_COMMUNICATION_MTU = 209;
    public static final int CMD_SWITCH_DEVICE_REQUEST = 11;

    /* JADX INFO: renamed from: a */
    private static Map<Integer, ICmdHandler> f64425a;

    public static Map<Integer, ICmdHandler> getValidCommandList() {
        Map<Integer, ICmdHandler> map = f64425a;
        if (map == null || map.isEmpty()) {
            HashMap map2 = new HashMap();
            f64425a = map2;
            map2.put(1, new DataCmdHandler());
            f64425a.put(2, new GetTargetFeatureMapCmdHandler());
            f64425a.put(3, new GetTargetInfoCmdHandler());
            f64425a.put(6, new DisconnectClassicBluetoothCmdHandler());
            f64425a.put(11, new NotifyCommunicationWayCmdHandler());
            f64425a.put(225, new OtaCmdHandler());
            f64425a.put(226, new OtaCmdHandler());
            f64425a.put(227, new OtaCmdHandler());
            f64425a.put(228, new OtaCmdHandler());
            f64425a.put(229, new OtaCmdHandler());
            f64425a.put(230, new OtaCmdHandler());
            f64425a.put(231, new OtaCmdHandler());
            f64425a.put(232, new OtaCmdHandler());
            f64425a.put(209, new SettingsMtuCmdHandler());
            f64425a.put(212, new GetDevMD5CmdHandler());
            f64425a.put(240, new RcspCmdHandler());
            f64425a.put(255, new CustomCmdHandler());
            f64425a.put(194, new TwsCmdHandler());
            f64425a.put(195, new TwsCmdHandler());
            f64425a.put(196, new TwsCmdHandler());
        }
        return f64425a;
    }

    public static boolean isValidCmd(int i10) {
        return getValidCommandList().containsKey(Integer.valueOf(i10));
    }
}
