package com.jieli.bluetooth_connect.util;

import android.os.ParcelUuid;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class UuidUtil {
    private static final String ST_UUID_SUFFIX = "0000-1000-8000-00805F9B34FB";

    public static boolean equalUUID(UUID uuid, UUID uuid2) {
        if (uuid == null || uuid2 == null) {
            return false;
        }
        return uuid.toString().equalsIgnoreCase(uuid2.toString());
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static String getDescriptorName(UUID uuid) {
        String strReplace = read16BitUUID(uuid).replace("0x", "");
        strReplace.getClass();
        switch (strReplace) {
            case "2900":
                return "Characteristic Extended Properties";
            case "2901":
                return "Characteristic User Description";
            case "2902":
                return "Client Characteristic Configuration";
            case "2903":
                return "Server Characteristic Configuration";
            case "2904":
                return "Characteristic Presentation Format";
            case "2905":
                return "Characteristic Aggregate Format";
            default:
                return "Unknown Descriptor";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String getUUIDName(UUID uuid) {
        String strReplace = read16BitUUID(uuid).replace("0x", "");
        strReplace.getClass();
        byte b10 = -1;
        switch (strReplace.hashCode()) {
            case 1508385:
                if (strReplace.equals("1101")) {
                    b10 = 0;
                }
                break;
            case 1508386:
                if (strReplace.equals("1102")) {
                    b10 = 1;
                }
                break;
            case 1508387:
                if (strReplace.equals("1103")) {
                    b10 = 2;
                }
                break;
            case 1508388:
                if (strReplace.equals("1104")) {
                    b10 = 3;
                }
                break;
            case 1508389:
                if (strReplace.equals("1105")) {
                    b10 = 4;
                }
                break;
            case 1508390:
                if (strReplace.equals("1106")) {
                    b10 = 5;
                }
                break;
            case 1508391:
                if (strReplace.equals("1107")) {
                    b10 = 6;
                }
                break;
            case 1508392:
                if (strReplace.equals("1108")) {
                    b10 = 7;
                }
                break;
            case 1508393:
                if (strReplace.equals("1109")) {
                    b10 = 8;
                }
                break;
            case 1508401:
                if (strReplace.equals("110A")) {
                    b10 = 9;
                }
                break;
            case 1508402:
                if (strReplace.equals("110B")) {
                    b10 = 10;
                }
                break;
            case 1508403:
                if (strReplace.equals("110C")) {
                    b10 = 11;
                }
                break;
            case 1508404:
                if (strReplace.equals("110D")) {
                    b10 = 12;
                }
                break;
            case 1508405:
                if (strReplace.equals("110E")) {
                    b10 = 13;
                }
                break;
            case 1508406:
                if (strReplace.equals("110F")) {
                    b10 = 14;
                }
                break;
            case 1508415:
                if (strReplace.equals("1110")) {
                    b10 = 15;
                }
                break;
            case 1508416:
                if (strReplace.equals("1111")) {
                    b10 = 16;
                }
                break;
            case 1508417:
                if (strReplace.equals("1112")) {
                    b10 = 17;
                }
                break;
            case 1508436:
                if (strReplace.equals("111E")) {
                    b10 = 18;
                }
                break;
            case 1508437:
                if (strReplace.equals("111F")) {
                    b10 = 19;
                }
                break;
            case 1508450:
                if (strReplace.equals("1124")) {
                    b10 = 20;
                }
                break;
            case 1515111:
                if (strReplace.equals("1800")) {
                    b10 = 21;
                }
                break;
            case 1515112:
                if (strReplace.equals("1801")) {
                    b10 = 22;
                }
                break;
            case 1515119:
                if (strReplace.equals("1808")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case 1515120:
                if (strReplace.equals("1809")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case 1515128:
                if (strReplace.equals("180A")) {
                    b10 = 25;
                }
                break;
            case 1515131:
                if (strReplace.equals("180D")) {
                    b10 = 26;
                }
                break;
            case 1515133:
                if (strReplace.equals("180F")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case 1515142:
                if (strReplace.equals("1810")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 1515143:
                if (strReplace.equals("1811")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 1515144:
                if (strReplace.equals("1812")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 1515146:
                if (strReplace.equals("1814")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 1515148:
                if (strReplace.equals("1816")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
            case 1515150:
                if (strReplace.equals("1818")) {
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                }
                break;
            case 1515159:
                if (strReplace.equals("181A")) {
                    b10 = CommandCode.COMMAND_RET_STEP_DATA;
                }
                break;
            case 1515173:
                if (strReplace.equals("1820")) {
                    b10 = CommandCode.COMMAND_RET_SLEEP_DATA;
                }
                break;
            case 1515179:
                if (strReplace.equals("1826")) {
                    b10 = CommandCode.COMMAND_RET_HR_DATA;
                }
                break;
            case 1515180:
                if (strReplace.equals("1827")) {
                    b10 = CommandCode.COMMAND_RET_PRESSURE_DATA;
                }
                break;
            case 1515181:
                if (strReplace.equals("1828")) {
                    b10 = CommandCode.COMMAND_RET_OXYGEN_DATA;
                }
                break;
            case 1515239:
                if (strReplace.equals("1844")) {
                    b10 = CommandCode.COMMAND_RET_BATTERY_DATA;
                }
                break;
            case 1515240:
                if (strReplace.equals("1845")) {
                    b10 = CommandCode.COMMAND_RET_FIRMWA_DATA;
                }
                break;
            case 1515257:
                if (strReplace.equals("184F")) {
                    b10 = CommandCode.COMMAND_REQ_DATA;
                }
                break;
            case 1515266:
                if (strReplace.equals("1850")) {
                    b10 = CommandCode.COMMAND_SEND_HEALTH_DETECT;
                }
                break;
            case 1515267:
                if (strReplace.equals("1851")) {
                    b10 = CommandCode.COMMAND_SEND_WEATHER;
                }
                break;
            case 1515268:
                if (strReplace.equals("1852")) {
                    b10 = 44;
                }
                break;
            case 1515270:
                if (strReplace.equals("1854")) {
                    b10 = CommandCode.COMMAND_REQ_SPORT_DATA;
                }
                break;
            case 1553551:
                if (strReplace.equals("2A00")) {
                    b10 = 46;
                }
                break;
            case 1553552:
                if (strReplace.equals("2A01")) {
                    b10 = 47;
                }
                break;
            case 1553555:
                if (strReplace.equals("2A04")) {
                    b10 = 48;
                }
                break;
            case 1553556:
                if (strReplace.equals("2A05")) {
                    b10 = 49;
                }
                break;
            case 1553591:
                if (strReplace.equals("2A19")) {
                    b10 = 50;
                }
                break;
            case 1553601:
                if (strReplace.equals("2A1C")) {
                    b10 = CommandCode.COMMAND_REQ_TEMP_TEST;
                }
                break;
            case 1553616:
                if (strReplace.equals("2A23")) {
                    b10 = CommandCode.COMMAND_SET_ALIPAY_INFO;
                }
                break;
            case 1553617:
                if (strReplace.equals("2A24")) {
                    b10 = CommandCode.COMMAND_SET_PAYMENT_INFO;
                }
                break;
            case 1553618:
                if (strReplace.equals("2A25")) {
                    b10 = CommandCode.COMMAND_RET_BS_DATA;
                }
                break;
            case 1553619:
                if (strReplace.equals("2A26")) {
                    b10 = CommandCode.COMMAND_RET_UA_DATA;
                }
                break;
            case 1553620:
                if (strReplace.equals("2A27")) {
                    b10 = CommandCode.COMMAND_RET_BF_DATA;
                }
                break;
            case 1553621:
                if (strReplace.equals("2A28")) {
                    b10 = 57;
                }
                break;
            case 1553622:
                if (strReplace.equals("2A29")) {
                    b10 = 58;
                }
                break;
            case 1553651:
                if (strReplace.equals("2A37")) {
                    b10 = 59;
                }
                break;
            case 1553711:
                if (strReplace.equals("2A55")) {
                    b10 = 60;
                }
                break;
            case 1553724:
                if (strReplace.equals("2A5B")) {
                    b10 = 61;
                }
                break;
            case 1553725:
                if (strReplace.equals("2A5C")) {
                    b10 = 62;
                }
                break;
            case 1553726:
                if (strReplace.equals("2A5D")) {
                    b10 = 63;
                }
                break;
        }
        switch (b10) {
            case 0:
                return "Serial Port Profile(SPP)";
            case 1:
                return "LAN Access Using PPP Profile";
            case 2:
                return "Dialup Networking Profile";
            case 3:
                return "IrMC Sync Profile";
            case 4:
                return "Object Push Profile(OPP)";
            case 5:
                return "File Transfer Profile(SPP)";
            case 6:
                return "IrMC Sync Command Profile";
            case 7:
                return "Headset Profile";
            case 8:
                return "Cordless Telephony Profile";
            case 9:
                return "Audio Source Profile";
            case 10:
                return "Advanced Audio Distribution Profile(A2DP)";
            case 11:
                return "Audio/Video Remote Control Target Profile";
            case 12:
                return "Advanced Audio Distribution Profile";
            case 13:
                return "Audio/Video Remote Control Profile(AVRCP)";
            case 14:
                return "Video Conferencing Profile";
            case 15:
                return "Intercom Profile";
            case 16:
                return "Fax Profile";
            case 17:
                return "Headset Audio Gateway Profile";
            case 18:
                return "Heads-Free Profile(HFP)";
            case 19:
                return "Hands-Free Audio Gateway Profile(HFP)";
            case 20:
                return "Human Interface Device Profile(HID)";
            case 21:
                return "Generic Access Service";
            case 22:
                return "Generic Attribute Profile";
            case 23:
                return "Glucose Service";
            case 24:
                return "Health Thermometer Service";
            case 25:
                return "Device Information Service";
            case 26:
                return "Heart Rate Service";
            case 27:
                return "Battery Service";
            case 28:
                return "Blood Pressure Service";
            case 29:
                return "Alert Notification Service";
            case 30:
                return "Human Interface Device (HID) Service";
            case 31:
                return "Running Speed and Cadence Service";
            case 32:
                return "Cycling Speed and Cadence Service";
            case 33:
                return "Cycling Power Service";
            case 34:
                return "Environmental Sensing Service";
            case 35:
                return "Internet Protocol Support Service";
            case 36:
                return "Fitness Machine Service";
            case 37:
                return "Mesh Provisioning Service";
            case 38:
                return "Mesh Proxy Service";
            case 39:
                return "Volume Control Service";
            case 40:
                return "Volume Offset Control Service";
            case 41:
                return "Broadcast Audio Scan Service";
            case 42:
                return "Published Audio Capabilities Service";
            case 43:
                return "Basic Audio Announcement Service";
            case 44:
                return "Broadcast Audio Announcement Service";
            case 45:
                return "Hearing Access Service";
            case 46:
                return "Device Name";
            case 47:
                return "Appearance";
            case 48:
                return "Peripheral Preferred Connection Parameters";
            case 49:
                return "RSSI Characteristic";
            case 50:
                return "Battery Level";
            case 51:
                return "Temperature Measurement";
            case 52:
                return "System ID";
            case 53:
                return "Model Number String";
            case 54:
                return "Serial Number String";
            case 55:
                return "Firmware Revision String";
            case 56:
                return "Hardware Revision String";
            case 57:
                return "Software Revision String";
            case 58:
                return "Manufacturer Name String";
            case 59:
                return "Heart Rate Measurement";
            case 60:
                return "SC Control Point";
            case 61:
                return "Cycling Speed and Cadence Measurement";
            case 62:
                return "Cycling Speed and Cadence Feature";
            case 63:
                return "Sensor Location";
            default:
                return "Unknown UUID";
        }
    }

    public static String read16BitUUID(UUID uuid) {
        String[] strArrSplit = uuid.toString().split("-", 2);
        if (strArrSplit.length == 2 && strArrSplit[1].equalsIgnoreCase(ST_UUID_SUFFIX)) {
            String str = strArrSplit[0];
            return str.length() != 8 ? uuid.toString() : formatString("0x%s", str.substring(4).toUpperCase(Locale.getDefault()));
        }
        return uuid.toString();
    }

    public static String read32BitUUID(UUID uuid) {
        String[] strArrSplit = uuid.toString().split("-", 2);
        if (strArrSplit.length == 2 && strArrSplit[1].equalsIgnoreCase(ST_UUID_SUFFIX)) {
            String str = strArrSplit[0];
            return str.length() != 8 ? uuid.toString() : formatString("0x%s", str);
        }
        return uuid.toString();
    }

    public static UUID to128BitUUID(String str) {
        return UUID.fromString(str);
    }

    public static UUID to16BitUUID(String str) {
        return UUID.fromString(formatString("0000%s-0000-1000-8000-00805F9B34FB", str));
    }

    public static UUID to32BitUUID(String str) {
        return UUID.fromString(formatString("%s-0000-1000-8000-00805F9B34FB", str));
    }

    public static ParcelUuid toUUID(String str) {
        int length = str.length();
        if (length != 4) {
            return length != 8 ? new ParcelUuid(to128BitUUID(str)) : new ParcelUuid(to32BitUUID(str));
        }
        return new ParcelUuid(to16BitUUID(str));
    }
}
