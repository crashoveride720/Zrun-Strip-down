package com.jieli.bluetooth_connect.constant;

/* JADX INFO: loaded from: classes4.dex */
public class JLChipFlag {
    public static final int COMMON_SDK = 254;
    public static final int JL_CHIP_FLAG_692X_AI_SOUNDBOX = 0;
    public static final int JL_CHIP_FLAG_692X_ST_SOUNDBOX = 1;
    public static final int JL_CHIP_FLAG_693X_TWS_HEADSET = 2;
    public static final int JL_CHIP_FLAG_695X_CHARGINGBIN = 3;
    public static final int JL_CHIP_FLAG_695X_SOUND_CARD = 7;
    public static final int JL_CHIP_FLAG_695X_WATCH = 8;
    public static final int JL_CHIP_FLAG_696X_SOUNDBOX = 5;
    public static final int JL_CHIP_FLAG_696X_TWS_SOUNDBOX = 6;
    public static final int JL_CHIP_FLAG_697X_TWS_HEADSET = 4;
    public static final int JL_CHIP_FLAG_701X_WATCH = 9;
    public static final int JL_CHIP_FLAG_707N_WATCH = 13;
    public static final int JL_CHIP_FLAG_DONGLE_SDK = 14;
    public static final int JL_CHIP_FLAG_MANIFEST_EARPHONE = 10;
    public static final int JL_CHIP_FLAG_MANIFEST_SOUNDBOX = 11;
    public static final int JL_COLOR_SCREEN_CHARGING_CASE = 12;

    public static String printSDKType(int i10) {
        if (i10 == 254) {
            return "COMMON_SDK(254)";
        }
        switch (i10) {
            case 0:
                return "AC692N_AI_SOUND_BOX_SDK(0)";
            case 1:
                return "AC692N_ST_SOUND_BOX_SDK(1)";
            case 2:
                return "AC693N_TWS_HEADSET_SDK(2)";
            case 3:
                return "AC695N_CHARGING_BIN_SDK(3)";
            case 4:
                return "AC697N_AC693N_TWS_HEADSET_SDK(4)";
            case 5:
                return "AC696N_SOUND_BOX_SDK(5)";
            case 6:
                return "AC696N_TWS_SOUND_BOX_SDK(6)";
            case 7:
                return "AC695N_SOUND_CARD_SDK(7)";
            case 8:
                return "AC695N_WATCH_SDK(8)";
            case 9:
                return "JL701N_WATCH_SDK(9)";
            case 10:
                return "MANIFEST_EARPHONE_SDK(10)";
            case 11:
                return "MANIFEST_SOUND_BOX_SDK(11)";
            case 12:
                return "COLOR_SCREEN_CHARGING_CASE_SDK(12)";
            case 13:
                return "JL707N_WATCH_SDK(13)";
            case 14:
                return "DONGLE_SDK(14)";
            default:
                return "UNKNOWN_SDK(" + i10 + ")";
        }
    }
}
