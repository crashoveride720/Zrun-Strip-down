package com.qix.library.sdk;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.bean.AlarmClockReturn;
import com.qix.library.bean.BloodOxygenDetectReturn;
import com.qix.library.bean.BloodPressureDetectReturn;
import com.qix.library.bean.CustomTheme;
import com.qix.library.bean.DeviceContacts;
import com.qix.library.bean.DeviceNavigation;
import com.qix.library.bean.DisturbReturn;
import com.qix.library.bean.FunctionReturn;
import com.qix.library.bean.HRAlarmReturn;
import com.qix.library.bean.HRDetectReturn;
import com.qix.library.bean.HealthDetect;
import com.qix.library.bean.MensCycle;
import com.qix.library.bean.MoreDial;
import com.qix.library.bean.NewsBean;
import com.qix.library.bean.ScheduleBean;
import com.qix.library.bean.SedentaryReturn;
import com.qix.library.bean.StockBean;
import com.qix.library.bean.TempDetectReturn;
import com.qix.library.bean.Theme;
import com.qix.library.bean.UserReturn;
import com.qix.library.bean.WCAppRepEvent;
import com.qix.library.bean.WCAppSendMsgBean;
import com.qix.library.bean.WCSendMsgStateBean;
import com.qix.library.bean.WeChatMsgType;
import com.qix.library.bean.Weather;
import com.qix.library.command.CommandCode;
import com.qix.library.command.ReceiveCommandParse;
import com.qix.library.utils.ALog;
import com.qix.library.utils.DateTools;
import com.qix.library.utils.TypeConversion;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class BTCommandManager {
    private static final String TAG = "[BTCommandManager]";
    private static BTCommandManager instance;
    A2dFrameCapturer a2dFrameCapturerForTest;
    private BTBluetoothManager mBluetoothManager;
    private ReceiveCommandParse receiveCommandParse = null;
    private int serialNumber = 0;
    private boolean updating = false;
    private int pactVersion = 23;

    public interface A2dFrameCapturer {
        void onFrame(byte[] bArr, boolean z10);
    }

    private BTCommandManager() {
        this.mBluetoothManager = null;
        this.mBluetoothManager = BTBluetoothManager.getInstance();
    }

    private byte getCheck(byte[] bArr) {
        byte b10 = bArr[0];
        for (int i10 = 1; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 + bArr[i10]);
        }
        return b10;
    }

    private byte getFlagStatus(boolean z10, boolean z11, boolean z12, boolean z13) {
        byte b10;
        synchronized (this) {
            try {
                if (this.serialNumber >= 16) {
                    this.serialNumber = 0;
                }
                byte b11 = (byte) ((z10 ? 1 : 0) << 7);
                byte b12 = (byte) ((z11 ? 1 : 0) << 2);
                byte b13 = (byte) ((z12 ? 1 : 0) << 1);
                byte b14 = z13 ? (byte) 1 : (byte) 0;
                int i10 = this.serialNumber;
                b10 = (byte) (b11 | (i10 << 3) | b12 | b13 | b14);
                this.serialNumber = i10 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return b10;
    }

    public static BTCommandManager getInstance() {
        if (instance == null) {
            synchronized (BTCommandManager.class) {
                try {
                    if (instance == null) {
                        instance = new BTCommandManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void sendCommandData(byte b10, byte[] bArr) {
        if (this.mBluetoothManager == null) {
            Log.d(TAG, "mBluetoothManager is null ");
            return;
        }
        if (this.updating) {
            Log.d(TAG, "sendCommandData: Updating firmware.");
            return;
        }
        boolean z10 = bArr.length + 6 > 20;
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = getFlagStatus(false, z10, true, false);
        bArr2[1] = b10;
        bArr2[2] = (byte) (bArr.length & 255);
        bArr2[3] = (byte) ((bArr.length >> 8) & 255);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArr3 = new byte[bArr.length + 6];
        bArr3[0] = CommandCode.COMMAND_MARK;
        bArr3[1] = getCheck(bArr2);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        dispatchA2dFrame(bArr3, false);
        Log.d(TAG, "sendCommandData: sendValue = " + TypeConversion.bin2HexStr(bArr3));
    }

    private void sendRequestConfigCommandData(byte b10, byte[] bArr) {
        if (this.mBluetoothManager == null) {
            Log.d(TAG, "mBluetoothManager is null ");
            return;
        }
        if (this.updating) {
            Log.d(TAG, "sendRequestConfigCommandData: Updating firmware.");
            return;
        }
        boolean z10 = bArr.length + 6 > 20;
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = getFlagStatus(true, z10, true, false);
        bArr2[1] = b10;
        bArr2[2] = (byte) (bArr.length & 255);
        bArr2[3] = (byte) ((bArr.length >> 8) & 255);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArr3 = new byte[bArr.length + 6];
        bArr3[0] = CommandCode.COMMAND_MARK;
        bArr3[1] = getCheck(bArr2);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        dispatchA2dFrame(bArr3, true);
        Log.d(TAG, "sendCommandData: sendValue = " + TypeConversion.bin2HexStr(bArr3));
    }

    private static long toDeviceLocalEpoch(long j10) {
        return j10 + ((long) (TimeZone.getDefault().getOffset(1000 * j10) / 1000));
    }

    public static long toVoiceIdFromUtcMillis(long j10) {
        return j10 + ((long) TimeZone.getDefault().getOffset(j10));
    }

    public void command_a2d_bindRequest(Context context, long j10) {
        byte[] bArr = new byte[13];
        int i10 = !Locale.getDefault().getLanguage().equals("zh") ? 1 : 0;
        bArr[0] = (byte) ((((!DateFormat.is24HourFormat(context) ? 1 : 0) << 2) | (i10 << 1)) & 255);
        byte[] bArrLongToBytes = TypeConversion.longToBytes(j10);
        byte[] bArrLongToBytes2 = TypeConversion.longToBytes(j10);
        System.arraycopy(bArrLongToBytes, 0, bArr, 1, bArrLongToBytes.length);
        System.arraycopy(bArrLongToBytes2, 0, bArr, 7, bArrLongToBytes2.length);
        sendCommandData(CommandCode.COMMAND_REQ_BIND, bArr);
    }

    public void command_a2d_bind_qr_code(int i10, int i11, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            ALog.m63850d(TAG, "command_a2d_bind_qr_code: qrCode is null");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        int length = bytes.length;
        int length2 = bytes2.length;
        int i12 = length + 4;
        byte[] bArr = new byte[i12 + length2];
        bArr[0] = (byte) i10;
        bArr[1] = (byte) i11;
        bArr[2] = (byte) length;
        System.arraycopy(bytes, 0, bArr, 3, length);
        bArr[length + 3] = (byte) length2;
        System.arraycopy(bytes2, 0, bArr, i12, length2);
        sendCommandData(CommandCode.COMMAND_BIND_QR_CODE, bArr, false, false);
    }

    public void command_a2d_camera(int i10) {
        sendCommandData((byte) -127, new byte[]{(byte) i10});
    }

    public void command_a2d_close() {
        sendCommandData(CommandCode.COMMAND_TEST_CLOSE, new byte[0]);
    }

    public void command_a2d_controlUpgrade(int i10) {
        sendCommandData(CommandCode.COMMAND_CON_UPGRADE, new byte[]{(byte) i10});
    }

    public void command_a2d_findDevice() {
        sendCommandData((byte) -128, new byte[1]);
    }

    public void command_a2d_getAlarmClock() {
        sendRequestConfigCommandData((byte) 3, new byte[0]);
    }

    public void command_a2d_getAlarmRingNumber() {
        sendRequestConfigCommandData(CommandCode.COMMAND_REQ_ALARM_RING, new byte[0]);
    }

    public void command_a2d_getBloodOxygenDetect() {
        sendRequestConfigCommandData((byte) 7, new byte[0]);
    }

    public void command_a2d_getBloodPressureDetect() {
        sendRequestConfigCommandData((byte) 18, new byte[0]);
    }

    public void command_a2d_getCustomThemeData() {
        sendRequestConfigCommandData((byte) 26, new byte[0]);
    }

    public void command_a2d_getDeviceFunction() {
        sendRequestConfigCommandData((byte) 12, new byte[0]);
    }

    public void command_a2d_getDisturb() {
        sendRequestConfigCommandData((byte) 5, new byte[0]);
    }

    public void command_a2d_getDormant() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_BRIGHT_SCREEN, new byte[0]);
    }

    public void command_a2d_getDrinkEnable() {
        sendRequestConfigCommandData((byte) 20, new byte[0]);
    }

    public void command_a2d_getHRAlert() {
        sendRequestConfigCommandData((byte) 10, new byte[0]);
    }

    public void command_a2d_getHRDetect() {
        sendRequestConfigCommandData((byte) 11, new byte[0]);
    }

    public void command_a2d_getHourSystem() {
        sendRequestConfigCommandData((byte) 21, new byte[0]);
    }

    public void command_a2d_getMassiveDialInfo() {
        sendRequestConfigCommandData(CommandCode.COMMAND_MASSIVE_DIAL_INFO, new byte[0]);
    }

    public void command_a2d_getMemory() {
        byte[] bArr = new byte[6];
        bArr[1] = 2;
        bArr[4] = 16;
        sendRequestConfigCommandData(CommandCode.COMMAND_TEST_GET_MEMORY, bArr);
    }

    public void command_a2d_getMetricSystem() {
        sendRequestConfigCommandData((byte) 19, new byte[0]);
    }

    public void command_a2d_getNotifySwitch() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_NOTIFY, new byte[0]);
    }

    public void command_a2d_getPictureSize() {
        sendCommandData(CommandCode.COMMAND_REQ_PICTURE_SIZE, new byte[0]);
    }

    public void command_a2d_getPushDialInfo() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_PUSH_DIAL, new byte[0]);
    }

    public void command_a2d_getQRCodeInfo() {
        sendRequestConfigCommandData((byte) 17, new byte[0]);
    }

    public void command_a2d_getRaiseHand() {
        sendRequestConfigCommandData((byte) 8, new byte[0]);
    }

    public void command_a2d_getSedentary() {
        sendRequestConfigCommandData((byte) 4, new byte[0]);
    }

    public void command_a2d_getSosContactsSwitchState() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, new byte[0]);
    }

    public void command_a2d_getSportGoal() {
        sendRequestConfigCommandData((byte) 1, new byte[0]);
    }

    public void command_a2d_getSportMode() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_SPORT_MODE, new byte[0]);
    }

    public void command_a2d_getSportModeSupportSteps() {
        sendRequestConfigCommandData((byte) 16, new byte[0]);
    }

    public void command_a2d_getSupportQrCode() {
        sendRequestConfigCommandData(CommandCode.COMMAND_QUERY_QR_CODE, new byte[0]);
    }

    public void command_a2d_getTempDetect() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_TEMP_DETECT, new byte[0]);
    }

    public void command_a2d_getThemeData() {
        sendRequestConfigCommandData((byte) 25, new byte[0]);
    }

    public void command_a2d_getTotalContacts() {
        sendRequestConfigCommandData(CommandCode.COMMAND_GET_CONTACTS, new byte[0]);
    }

    public void command_a2d_getUserInfo() {
        sendRequestConfigCommandData((byte) 0, new byte[0]);
    }

    public void command_a2d_get_ai_config(int i10) {
        sendCommandData(CommandCode.COMMAND_CON_AI_CONFIG, new byte[]{0, (byte) i10});
    }

    public void command_a2d_get_boot_ani_info() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SET_BOOT_ANI, new byte[0]);
    }

    public void command_a2d_get_shave_switch_status() {
        sendRequestConfigCommandData(CommandCode.COMMAND_SHAVE_SWITCH, new byte[0]);
    }

    public void command_a2d_hangPhone(int i10) {
        sendCommandData(CommandCode.COMMAND_CON_CALL, new byte[]{(byte) i10}, false, false);
    }

    public void command_a2d_healthDetect(HealthDetect healthDetect) {
        sendCommandData(CommandCode.COMMAND_SEND_HEALTH_DETECT, new byte[]{(byte) (healthDetect.getType().getValue() & 255), healthDetect.isEnable() ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_into_interpretation(boolean z10) {
        sendCommandData(CommandCode.COMMAND_CON_INTERPRETATION, new byte[]{1, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_into_record(boolean z10, boolean z11) {
        sendCommandData(z11 ? CommandCode.COMMAND_CON_NEW_AI_RECORD : CommandCode.COMMAND_CON_AI_RECORD, new byte[]{1, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_into_schedule(boolean z10) {
        sendCommandData(CommandCode.COMMAND_CON_AI_SCHEDULE, new byte[]{1, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_notify_expand() {
        sendRequestConfigCommandData(CommandCode.COMMAND_GET_NOTIFY_TYPE, new byte[0]);
    }

    public void command_a2d_notify_switch_state() {
        sendRequestConfigCommandData(CommandCode.COMMAND_GET_NOTIFY_STATE, new byte[0]);
    }

    public void command_a2d_operateMassiveDial(int i10, int i11) {
        sendCommandData(CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, new byte[]{(byte) (i10 & 255), (byte) (i11 & 255), (byte) ((i11 >> 8) & 255)});
    }

    public void command_a2d_pay_authorize_status() {
        sendCommandData(CommandCode.COMMAND_RET_PAY_AUTH_STATUS, new byte[0]);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public void command_a2d_rep_wechat_device_event(WCAppRepEvent wCAppRepEvent) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        int eventType = wCAppRepEvent.getEventType();
        if (eventType == 0) {
            bArr = new byte[]{0, (byte) wCAppRepEvent.getAuthState()};
        } else {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        byte[] bytes = wCAppRepEvent.getUserId().getBytes();
                        byte[] bArr4 = new byte[bytes.length + 2];
                        bArr4[0] = 3;
                        bArr4[1] = (byte) wCAppRepEvent.getChatAppType();
                        System.arraycopy(bytes, 0, bArr4, 2, bytes.length);
                        bArr2 = bArr4;
                    } else if (eventType == 4) {
                        bArr3 = new byte[]{4, (byte) wCAppRepEvent.getChatAppType(), (byte) (!wCAppRepEvent.isResult() ? 1 : 0)};
                    } else if (eventType == 5) {
                        bArr3 = new byte[]{5, (byte) wCAppRepEvent.getChatAppType(), (byte) (!wCAppRepEvent.isResult() ? 1 : 0)};
                    } else if (eventType != 15) {
                        bArr2 = null;
                    } else {
                        bArr = new byte[]{15};
                    }
                    if (bArr2 != null) {
                        sendCommandData(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2, false, false);
                    }
                }
                byte[] bytes2 = wCAppRepEvent.getLoginCode().getBytes();
                bArr3 = new byte[bytes2.length + 2];
                bArr3[0] = 2;
                bArr3[1] = (byte) wCAppRepEvent.getChatAppType();
                System.arraycopy(bytes2, 0, bArr3, 2, bytes2.length);
                bArr2 = bArr3;
                if (bArr2 != null) {
                    sendCommandData(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2, false, false);
                }
            }
            bArr = new byte[]{1, (byte) wCAppRepEvent.getChatAppType(), (byte) wCAppRepEvent.getLoginState()};
        }
        bArr2 = bArr;
        if (bArr2 != null) {
            sendCommandData(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2, false, false);
        }
    }

    public void command_a2d_req_badge_config() {
        sendCommandData(CommandCode.COMMAND_REQ_BADGE_INFO, new byte[]{CommandCode.COMMAND_SET_REAL_SYNCH, 1});
    }

    public void command_a2d_req_badge_info() {
        sendCommandData(CommandCode.COMMAND_REQ_BADGE_INFO, new byte[]{1});
    }

    public void command_a2d_requestData(int i10, int i11) {
        if (this.pactVersion < 25) {
            i10 = (i10 | ((i10 & 128) >> 2)) & ErrorCode.ERR_ENC_FAILURE;
        }
        sendCommandData(CommandCode.COMMAND_REQ_DATA, new byte[]{(byte) (i10 & 255), (byte) (i11 & 255)});
    }

    public void command_a2d_requestSportData(int i10) {
        sendCommandData(CommandCode.COMMAND_REQ_SPORT_DATA, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_restore() {
        sendCommandData(CommandCode.COMMAND_TEST_RESTORE, new byte[0]);
    }

    public void command_a2d_schedule(List<ScheduleBean> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        Iterator<ScheduleBean> it = list.iterator();
        int length = 2;
        int length2 = 2;
        while (it.hasNext()) {
            String title = it.next().getTitle();
            byte[] bytes = title == null ? new byte[0] : title.getBytes();
            arrayList.add(bytes);
            length2 += bytes.length + 6;
        }
        byte[] bArr = new byte[length2];
        bArr[0] = (byte) 20;
        bArr[1] = (byte) (size & 255);
        for (int i10 = 0; i10 < size; i10++) {
            ScheduleBean scheduleBean = list.get(i10);
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(TypeConversion.intToBytes((int) scheduleBean.getTime()), 0, bArr, length, 4);
            bArr[length + 4] = (byte) (bArr2.length & 255);
            bArr[length + 5] = (byte) ((bArr2.length >> 8) & 255);
            int i11 = length + 6;
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            length = i11 + bArr2.length;
        }
        sendCommandData((byte) 14, bArr);
    }

    public void command_a2d_sendAlipayInfo(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.d(TAG, "command_a2d_sendAlipayInfo: 内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        byte[] bArr = new byte[bytes.length + 2 + bytes2.length];
        bArr[0] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        int length = bytes.length;
        bArr[1 + length] = (byte) (bytes2.length & 255);
        System.arraycopy(bytes2, 0, bArr, length + 2, bytes2.length);
        sendCommandData(CommandCode.COMMAND_SET_ALIPAY_INFO, bArr);
    }

    public void command_a2d_sendChatAI_OPST(byte b10, byte b11) {
        sendCommandData(CommandCode.COMMAND_SEND_CHATAI_OPST, new byte[]{b10, b11});
    }

    public void command_a2d_sendChatAI_ReqTxt(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        sendCommandData(CommandCode.COMMAND_SEND_CHATAI_REQTXT, bArr, false, false);
    }

    public void command_a2d_sendChatAI_ResTxt(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        sendCommandData(CommandCode.COMMAND_SEND_CHATAI_RESTXT, bArr, false, false);
    }

    public void command_a2d_sendContacts(DeviceContacts deviceContacts, boolean z10) {
        byte[] bArr;
        if (deviceContacts == null) {
            byte[] bArr2 = new byte[6];
            bArr2[0] = 1;
            bArr2[1] = 1;
            sendCommandData(CommandCode.COMMAND_SEND_CONTACTS, bArr2);
            return;
        }
        int total = deviceContacts.getTotal();
        int index = deviceContacts.getIndex();
        String name = deviceContacts.getName();
        String phoneNum = deviceContacts.getPhoneNum();
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = name.getBytes(charset);
        byte[] bytes2 = phoneNum.getBytes(charset);
        int i10 = 4;
        if (z10) {
            bArr = new byte[bytes.length + 6 + bytes2.length];
            bArr[0] = (byte) (total & 255);
            bArr[1] = (byte) ((total >> 8) & 255);
            bArr[2] = (byte) (index & 255);
            bArr[3] = (byte) ((index >> 8) & 255);
        } else {
            bArr = new byte[bytes.length + 4 + bytes2.length];
            bArr[0] = (byte) (total & 255);
            bArr[1] = (byte) (index & 255);
            i10 = 2;
        }
        int i11 = i10 + 1;
        bArr[i10] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, i11, bytes.length);
        int length = i11 + bytes.length;
        bArr[length] = (byte) (bytes2.length & 255);
        System.arraycopy(bytes2, 0, bArr, length + 1, bytes2.length);
        sendCommandData(CommandCode.COMMAND_SEND_CONTACTS, bArr);
    }

    public void command_a2d_sendNavigation(DeviceNavigation deviceNavigation) {
        byte[] bArr;
        if (deviceNavigation == null) {
            Log.d(TAG, "command_a2d_sendNavigation: deviceNavigation is null");
            return;
        }
        int type = deviceNavigation.getType();
        if (type == 1) {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationOrientation()};
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
        } else if (type == 2) {
            bArr = new byte[5];
            bArr[0] = (byte) type;
            byte[] bArrIntToBytes = TypeConversion.intToBytes(deviceNavigation.getResidueDis());
            System.arraycopy(bArrIntToBytes, 0, bArr, 1, bArrIntToBytes.length);
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
        } else if (type == 3) {
            bArr = new byte[5];
            bArr[0] = (byte) type;
            byte[] bArrIntToBytes2 = TypeConversion.intToBytes(deviceNavigation.getResidueTime());
            System.arraycopy(bArrIntToBytes2, 0, bArr, 1, bArrIntToBytes2.length);
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
        } else if (type == 4) {
            byte[] bytes = deviceNavigation.getNavigationText().getBytes();
            byte[] bArr2 = new byte[bytes.length + 1];
            bArr2[0] = (byte) type;
            bArr2[1] = (byte) (bytes.length & 255);
            System.arraycopy(bytes, 0, bArr2, 2, bytes.length);
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr2, false, false);
            bArr = bArr2;
        } else if (type == 5) {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationMode()};
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
        } else if (type == 6) {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationType()};
            sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
        } else {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationState()};
        }
        sendCommandData(CommandCode.COMMAND_SEND_NAVIGATION, bArr, false, false);
    }

    public byte[] command_a2d_sendNavigation1(DeviceNavigation deviceNavigation) {
        byte[] bArr;
        if (deviceNavigation == null) {
            Log.d(TAG, "command_a2d_sendNavigation: deviceNavigation is null");
            return null;
        }
        int type = deviceNavigation.getType();
        if (type == 1) {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationOrientation()};
        } else if (type == 2) {
            bArr = new byte[5];
            bArr[0] = (byte) type;
            byte[] bArrIntToBytes = TypeConversion.intToBytes(deviceNavigation.getResidueDis());
            System.arraycopy(bArrIntToBytes, 0, bArr, 1, bArrIntToBytes.length);
        } else if (type == 3) {
            bArr = new byte[5];
            bArr[0] = (byte) type;
            byte[] bArrIntToBytes2 = TypeConversion.intToBytes(deviceNavigation.getResidueTime());
            System.arraycopy(bArrIntToBytes2, 0, bArr, 1, bArrIntToBytes2.length);
        } else if (type == 4) {
            byte[] bytes = deviceNavigation.getNavigationText().getBytes();
            bArr = new byte[bytes.length + 1];
            bArr[0] = (byte) type;
            System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        } else if (type == 5) {
            bArr = new byte[]{(byte) type, (byte) deviceNavigation.getNavigationMode()};
        } else {
            bArr = type == 6 ? new byte[]{(byte) type, (byte) deviceNavigation.getNavigationType()} : new byte[]{(byte) type, (byte) deviceNavigation.getNavigationState()};
        }
        return getHeadCommand(CommandCode.COMMAND_SEND_NAVIGATION, bArr, true, false);
    }

    public void command_a2d_sendNotification(byte b10, String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 3];
        bArr[0] = b10;
        bArr[1] = (byte) (bytes.length & 255);
        bArr[2] = (byte) ((bytes.length >> 8) & 255);
        System.arraycopy(bytes, 0, bArr, 3, bytes.length);
        sendCommandData(CommandCode.COMMAND_SEND_NOTIFY, bArr, false, false);
    }

    public void command_a2d_sendPaymentInfo(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.d(TAG, "command_a2d_sendPaymentInfo: 内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        byte[] bArr = new byte[bytes.length + 2 + bytes2.length];
        bArr[0] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        int length = bytes.length;
        bArr[1 + length] = (byte) (bytes2.length & 255);
        System.arraycopy(bytes2, 0, bArr, length + 2, bytes2.length);
        sendCommandData(CommandCode.COMMAND_SET_PAYMENT_INFO, bArr);
    }

    public void command_a2d_sendResponse(byte b10, boolean z10) {
        sendCommandData((byte) -1, new byte[]{b10, (byte) (!z10 ? 1 : 0)}, false, true);
    }

    public void command_a2d_sendSosContacts(DeviceContacts deviceContacts) {
        int total = deviceContacts.getTotal();
        int index = deviceContacts.getIndex();
        String name = deviceContacts.getName();
        String phoneNum = deviceContacts.getPhoneNum();
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = name.getBytes(charset);
        byte[] bytes2 = phoneNum.getBytes(charset);
        byte[] bArr = new byte[bytes.length + 4 + bytes2.length];
        bArr[0] = (byte) (total & 255);
        bArr[1] = (byte) (index & 255);
        bArr[2] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, 3, bytes.length);
        int length = bytes.length;
        bArr[3 + length] = (byte) (bytes2.length & 255);
        System.arraycopy(bytes2, 0, bArr, length + 4, bytes2.length);
        sendCommandData(CommandCode.COMMAND_SEND_SOS_CONTACTS, bArr);
    }

    public void command_a2d_sendWeather(String str, List<Weather> list) {
        if (list.isEmpty()) {
            Log.e(TAG, "Weather data error.");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = " ";
        }
        byte[] bytes = str.getBytes();
        int size = list.size();
        byte[] bArr = new byte[bytes.length + 2 + (size * 6)];
        bArr[0] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        int length = bytes.length;
        int i10 = length + 1;
        int i11 = length + 2;
        bArr[i10] = (byte) (size & 255);
        for (int i12 = 0; i12 < size; i12++) {
            Weather weather = list.get(i12);
            bArr[i11] = (byte) (weather.getState() & 255);
            bArr[i11 + 1] = (byte) (weather.getPollution() & 255);
            bArr[i11 + 2] = (byte) ((weather.getPollution() >> 8) & 255);
            bArr[i11 + 3] = (byte) weather.getTemp();
            int i13 = i11 + 5;
            bArr[i11 + 4] = (byte) weather.getLowTemp();
            i11 += 6;
            bArr[i13] = (byte) weather.getHighTemp();
        }
        sendCommandData(CommandCode.COMMAND_SEND_WEATHER, bArr);
        ALog.m63850d(TAG, "天气数据：" + TypeConversion.bin2HexStr(bArr));
    }

    public void command_a2d_send_AiDial_InfoST(byte b10) {
        sendCommandData(CommandCode.COMMAND_RET_AI_DIAL_INFO, new byte[]{b10});
    }

    public void command_a2d_send_AiDial_MakeST(byte b10) {
        sendCommandData(CommandCode.COMMAND_RET_AI_DIAL_MAKEST, new byte[]{b10});
    }

    public void command_a2d_send_AiDial_Msg(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        sendCommandData(CommandCode.COMMAND_RET_AI_DIAL_VTXT, bArr, false, false);
    }

    public void command_a2d_send_AiDial_Style(byte b10) {
        sendCommandData(CommandCode.COMMAND_RET_AI_DIAL_STYLE, new byte[]{b10});
    }

    public void command_a2d_send_altitude_air_pressure(float f10, int i10) {
        byte[] bArr = new byte[8];
        System.arraycopy(TypeConversion.intToBytes((int) (f10 * 100.0f)), 0, bArr, 0, 4);
        System.arraycopy(TypeConversion.intToBytes(i10), 0, bArr, 4, 4);
        sendCommandData(CommandCode.COMMAND_GET_VIDEO_ALTITUDE, bArr, false, false);
    }

    public void command_a2d_send_interpretation_original(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 3];
        bArr[0] = 7;
        bArr[1] = (byte) (bytes.length & 255);
        bArr[2] = (byte) ((bytes.length >> 8) & 255);
        System.arraycopy(bytes, 0, bArr, 3, bytes.length);
        sendCommandData(CommandCode.COMMAND_CON_INTERPRETATION, bArr);
    }

    public void command_a2d_send_interpretation_state(int i10) {
        sendCommandData(CommandCode.COMMAND_CON_INTERPRETATION, new byte[]{2, (byte) (i10 & 255)});
    }

    public void command_a2d_send_interpretation_translated(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 3];
        bArr[0] = 8;
        bArr[1] = (byte) (bytes.length & 255);
        bArr[2] = (byte) ((bytes.length >> 8) & 255);
        System.arraycopy(bytes, 0, bArr, 3, bytes.length);
        sendCommandData(CommandCode.COMMAND_CON_INTERPRETATION, bArr);
    }

    public void command_a2d_send_msg_state(WCSendMsgStateBean wCSendMsgStateBean) {
        byte[] bArr = new byte[11];
        bArr[1] = (byte) wCSendMsgStateBean.getMsgType();
        System.arraycopy(TypeConversion.longTo8Bytes(wCSendMsgStateBean.getMsgSerNum()), 0, bArr, 2, 8);
        bArr[10] = (byte) wCSendMsgStateBean.getStateCode();
        sendCommandData(CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, bArr, false, false);
    }

    public void command_a2d_send_news_content(List<NewsBean> list) {
        if (list.isEmpty()) {
            return;
        }
        byte[] bArr = {(byte) list.get(0).getType(), (byte) list.size()};
        Iterator<NewsBean> it = list.iterator();
        while (it.hasNext()) {
            byte[] bytes = it.next().getTitle().getBytes();
            int length = bytes.length;
            int i10 = length + 1;
            byte[] bArr2 = new byte[i10];
            bArr2[0] = (byte) length;
            System.arraycopy(bytes, 0, bArr2, 1, length);
            byte[] bArr3 = new byte[bArr.length + i10];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, i10);
            bArr = bArr3;
        }
        sendCommandData(CommandCode.COMMAND_SEND_NEWS_CONTENT, bArr, false, false);
    }

    public void command_a2d_send_record_state(int i10, boolean z10) {
        sendCommandData(z10 ? CommandCode.COMMAND_CON_NEW_AI_RECORD : CommandCode.COMMAND_CON_AI_RECORD, new byte[]{2, (byte) (i10 & 255)});
    }

    public void command_a2d_send_schedule_state(int i10) {
        sendCommandData(CommandCode.COMMAND_CON_AI_SCHEDULE, new byte[]{2, (byte) (i10 & 255)});
    }

    public void command_a2d_send_translator_cur_msg(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = 4;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        sendCommandData(CommandCode.COMMAND_CON_TRANSLATOR, bArr, false, false);
    }

    public void command_a2d_send_translator_language() {
        sendCommandData(CommandCode.COMMAND_CON_TRANSLATOR, new byte[]{1});
    }

    public void command_a2d_send_translator_state(byte b10) {
        sendCommandData(CommandCode.COMMAND_CON_TRANSLATOR, new byte[]{3, b10});
    }

    public void command_a2d_send_translator_target_msg(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendNotification: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = 5;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        sendCommandData(CommandCode.COMMAND_CON_TRANSLATOR, bArr, false, false);
    }

    public void command_a2d_sendgeoaddr(String str, double d10, double d11) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendgeoaddr: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length > 255) {
            Log.w(TAG, "消息过长，将被截断至255字节");
            length = 255;
        }
        int iRound = (int) Math.round(d10 * 1000000.0d);
        int iRound2 = (int) Math.round(d11 * 1000000.0d);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 9);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.put((byte) length);
        byteBufferAllocate.put(bytes, 0, length);
        byteBufferAllocate.putInt(iRound);
        byteBufferAllocate.putInt(iRound2);
        sendCommandData(CommandCode.COMMAND_SET_GeoInfo, byteBufferAllocate.array(), false, false);
    }

    public void command_a2d_set24HourSystem(boolean z10) {
        sendCommandData((byte) 21, new byte[]{(byte) (!z10 ? 1 : 0)});
    }

    public void command_a2d_setAlarmClock(ArrayList<AlarmClockReturn> arrayList, boolean z10) {
        byte[] bArr;
        if (arrayList == null) {
            Log.e(TAG, "List is null");
            return;
        }
        int size = arrayList.size();
        int i10 = z10 ? 7 : 5;
        int i11 = 1;
        if (size == 0) {
            bArr = new byte[i10 + 1];
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            bArr[5] = 0;
            if (z10) {
                bArr[6] = 0;
                bArr[7] = 0;
            }
        } else {
            byte[] bArr2 = new byte[(i10 * size) + 1];
            bArr2[0] = (byte) (size & 255);
            for (int i12 = 0; i12 < size; i12++) {
                AlarmClockReturn alarmClockReturn = arrayList.get(i12);
                bArr2[i11] = (byte) (alarmClockReturn.getType() & 255);
                bArr2[i11 + 1] = alarmClockReturn.isEnable() ? (byte) 1 : (byte) 0;
                bArr2[i11 + 2] = (byte) (alarmClockReturn.getHour() & 255);
                bArr2[i11 + 3] = (byte) (alarmClockReturn.getMinute() & 255);
                int i13 = i11 + 5;
                bArr2[i11 + 4] = (byte) (alarmClockReturn.getRepeat() & 255);
                if (z10) {
                    int i14 = i11 + 6;
                    bArr2[i13] = alarmClockReturn.getRingEnable() ? (byte) 1 : (byte) 0;
                    i11 += 7;
                    bArr2[i14] = (byte) (alarmClockReturn.getRingIndex() & 255);
                } else {
                    i11 = i13;
                }
            }
            bArr = bArr2;
        }
        sendCommandData((byte) 3, bArr);
    }

    public void command_a2d_setBloodOxygenDetect(BloodOxygenDetectReturn bloodOxygenDetectReturn) {
        if (bloodOxygenDetectReturn != null) {
            sendCommandData((byte) 7, new byte[]{bloodOxygenDetectReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (bloodOxygenDetectReturn.getInterval() & 255), (byte) ((bloodOxygenDetectReturn.getInterval() >> 8) & 255)});
        }
    }

    public void command_a2d_setBloodPressureDetect(BloodPressureDetectReturn bloodPressureDetectReturn) {
        if (bloodPressureDetectReturn != null) {
            sendCommandData((byte) 18, new byte[]{bloodPressureDetectReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (bloodPressureDetectReturn.getInterval() & 255), (byte) ((bloodPressureDetectReturn.getInterval() >> 8) & 255)});
        }
    }

    public void command_a2d_setCustomMassiveDial(int i10) {
        sendCommandData(CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, new byte[]{2, (byte) (i10 & 255)});
    }

    public void command_a2d_setCustomThemeData(CustomTheme customTheme) {
        sendCommandData((byte) 26, new byte[]{(byte) (customTheme.getWidth() & 255), (byte) ((customTheme.getWidth() >> 8) & 255), (byte) (customTheme.getHeight() & 255), (byte) ((customTheme.getHeight() >> 8) & 255), (byte) (customTheme.getSupportCustom() & 255), (byte) ((customTheme.getSupportCustom() >> 8) & 255), (byte) (customTheme.getCustomState() & 255), (byte) ((customTheme.getCustomState() >> 8) & 255)});
    }

    public void command_a2d_setDefaultBootAni(int i10, int i11) {
        sendCommandData(CommandCode.COMMAND_SET_BOOT_ANI, new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) (i11 & 255), (byte) ((i11 >> 8) & 255), 0});
    }

    public void command_a2d_setDeviceFunction(FunctionReturn functionReturn) {
        byte[] bArr;
        int[] serial = functionReturn.getSerial();
        int function = functionReturn.getFunction();
        int i10 = 2;
        int i11 = 0;
        if (this.pactVersion > 24) {
            bArr = new byte[serial.length + 5];
            bArr[0] = (byte) (function & 255);
            bArr[1] = (byte) ((function >> 8) & 255);
            bArr[2] = (byte) ((function >> 16) & 255);
            bArr[3] = (byte) ((function >> 24) & 255);
            i10 = 4;
        } else {
            bArr = new byte[serial.length + 3];
            bArr[0] = (byte) (function & 255);
            bArr[1] = (byte) ((function >> 8) & 255);
        }
        int i12 = i10 + 1;
        bArr[i10] = (byte) (functionReturn.getSerialLength() & 255);
        int length = serial.length;
        while (i11 < length) {
            bArr[i12] = (byte) (serial[i11] & 255);
            i11++;
            i12++;
        }
        sendCommandData((byte) 12, bArr);
    }

    public void command_a2d_setDisturb(DisturbReturn disturbReturn) {
        if (disturbReturn != null) {
            sendCommandData((byte) 5, new byte[]{disturbReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (disturbReturn.getStartHour() & 255), (byte) (disturbReturn.getStartMinute() & 255), (byte) (disturbReturn.getEndHour() & 255), (byte) (disturbReturn.getEndMinute() & 255)});
        }
    }

    public void command_a2d_setDormant(int i10) {
        sendCommandData(CommandCode.COMMAND_SET_BRIGHT_SCREEN, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_setDrinkEnable(boolean z10) {
        sendCommandData((byte) 20, new byte[]{z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_setHRAlert(HRAlarmReturn hRAlarmReturn) {
        if (hRAlarmReturn != null) {
            sendCommandData((byte) 10, new byte[]{hRAlarmReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (hRAlarmReturn.getLowValue() & 255), (byte) (hRAlarmReturn.getHighValue() & 255)});
        }
    }

    public void command_a2d_setHRDetect(HRDetectReturn hRDetectReturn) {
        if (hRDetectReturn != null) {
            sendCommandData((byte) 11, new byte[]{hRDetectReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (hRDetectReturn.getInterval() & 255)});
        }
    }

    public void command_a2d_setLanguage(int i10) {
        sendCommandData((byte) 22, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_setMensCycle(MensCycle mensCycle) {
        sendCommandData(CommandCode.COMMAND_SET_MENS_CYCLE, new byte[]{mensCycle.getShowswitch(), mensCycle.getMenslength(), mensCycle.getCyclelength(), (byte) (mensCycle.getLastyear() & 255), (byte) ((mensCycle.getLastyear() >> 8) & 255), mensCycle.getLastmonth(), mensCycle.getLastday(), mensCycle.getRemindswitch(), mensCycle.getMensremind(), mensCycle.getOvulationremind(), mensCycle.getRemindhour(), mensCycle.getRemindminute()});
    }

    public void command_a2d_setMetricSystem(boolean z10) {
        sendCommandData((byte) 19, new byte[]{(byte) (!z10 ? 1 : 0)});
    }

    public void command_a2d_setNotifySwitch(int i10) {
        if (this.pactVersion < 23) {
            sendCommandData(CommandCode.COMMAND_SET_NOTIFY, new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255)});
        } else {
            sendCommandData(CommandCode.COMMAND_SET_NOTIFY, new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)});
        }
    }

    public void command_a2d_setNotifySwitch1(int i10) {
        if (this.pactVersion < 23) {
            sendCommandData(CommandCode.COMMAND_GET_NOTIFY_STATE, new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255)});
        } else {
            sendCommandData(CommandCode.COMMAND_GET_NOTIFY_STATE, new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255), 0, 0, 0, 0});
        }
    }

    public void command_a2d_setPushDialInfo(MoreDial moreDial) {
        sendCommandData(CommandCode.COMMAND_SET_PUSH_DIAL, new byte[]{(byte) (moreDial.getType() & 255), (byte) (moreDial.getTotalDial() & 255), (byte) (moreDial.getIsShow() & 255), (byte) (moreDial.getShowDial() & 255)});
    }

    public void command_a2d_setRaiseHand(boolean z10) {
        sendCommandData((byte) 8, new byte[]{z10 ? (byte) 3 : (byte) 0});
    }

    public void command_a2d_setSedentary(SedentaryReturn sedentaryReturn) {
        if (sedentaryReturn != null) {
            sendCommandData((byte) 4, new byte[]{sedentaryReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (sedentaryReturn.getStartHour() & 255), (byte) (sedentaryReturn.getStartMinute() & 255), (byte) (sedentaryReturn.getEndHour() & 255), (byte) (sedentaryReturn.getEndMinute() & 255), (byte) (sedentaryReturn.getRepeat() & 255), (byte) (sedentaryReturn.getTime() & 255), (byte) ((sedentaryReturn.getTime() >> 8) & 255)});
        }
    }

    public void command_a2d_setSendFileSt(byte b10) {
        sendCommandData(CommandCode.COMMAND_CON_SendFileSt, new byte[]{b10});
    }

    public void command_a2d_setSendFileType(byte b10) {
        sendCommandData((byte) -36, new byte[]{b10});
    }

    public void command_a2d_setSosContactsSwitchState(boolean z10) {
        sendCommandData(CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, new byte[]{z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_setSportGoal(int i10) {
        sendCommandData((byte) 1, TypeConversion.intToBytes(i10));
    }

    public void command_a2d_setSynchRealData(int i10) {
        sendCommandData(CommandCode.COMMAND_SET_REAL_SYNCH, this.pactVersion >= 28 ? new byte[]{0, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)} : new byte[]{0, (byte) (i10 & 255)});
    }

    public void command_a2d_setSystem(int i10) {
        sendCommandData((byte) 9, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_setTempDetect(TempDetectReturn tempDetectReturn) {
        if (tempDetectReturn != null) {
            sendCommandData(CommandCode.COMMAND_SET_TEMP_DETECT, new byte[]{tempDetectReturn.isEnable() ? (byte) 1 : (byte) 0, (byte) (tempDetectReturn.getInterval() & 255)});
        }
    }

    public void command_a2d_setThemeData(Theme theme) {
        sendCommandData((byte) 25, new byte[]{(byte) (theme.getCount() & 255), (byte) (theme.getDialIndex() & 255)});
    }

    public void command_a2d_setTime() {
        Date dateNow = DateTools.now();
        int year = DateTools.getYear(dateNow);
        byte month = (byte) DateTools.getMonth(dateNow);
        byte day = (byte) DateTools.getDay(dateNow);
        DateTools.getWeek(dateNow);
        sendCommandData((byte) 2, new byte[]{(byte) (year & 255), (byte) ((year >> 8) & 255), month, day, (byte) DateTools.getHour(dateNow), (byte) DateTools.getMinute(dateNow), (byte) DateTools.getSecond(dateNow)});
    }

    public void command_a2d_setUserInfo(UserReturn userReturn) {
        sendCommandData((byte) 0, new byte[]{(byte) (userReturn.getSex() & 255), (byte) (userReturn.getAge() & 255), (byte) (userReturn.getStepSize() & 255), (byte) (userReturn.getHeight() & 255), (byte) (userReturn.getWeight() & 255), (byte) ((userReturn.getWeight() >> 8) & 255)});
    }

    public void command_a2d_set_pay(byte[] bArr) {
        BTBluetoothManager bTBluetoothManager = this.mBluetoothManager;
        if (bTBluetoothManager == null) {
            Log.d(TAG, "mBluetoothManager is null ");
        } else if (this.updating) {
            Log.d(TAG, "sendCommandData: Updating firmware.");
        } else {
            bTBluetoothManager.sendCommand_a2d_pay(bArr);
        }
    }

    public void command_a2d_set_shave_switch_status(int i10) {
        sendCommandData(CommandCode.COMMAND_SHAVE_SWITCH, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_startTempTest(boolean z10) {
        sendCommandData(CommandCode.COMMAND_REQ_TEMP_TEST, new byte[]{z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_stock_content(List<StockBean> list) {
        if (list.isEmpty()) {
            return;
        }
        byte[] bArr = {(byte) list.size()};
        for (StockBean stockBean : list) {
            byte[] bytes = stockBean.getCode().getBytes();
            int length = bytes.length;
            byte[] bytes2 = stockBean.getName().getBytes();
            int length2 = bytes2.length;
            int i10 = length + 23 + length2;
            byte[] bArr2 = new byte[i10];
            System.arraycopy(TypeConversion.longToBytes(stockBean.getTime()), 0, bArr2, 0, 4);
            bArr2[4] = (byte) length;
            System.arraycopy(bytes, 0, bArr2, 5, length);
            bArr2[length + 5] = (byte) length2;
            System.arraycopy(bytes2, 0, bArr2, length + 6, length2);
            int i11 = length + 6 + length2;
            int currentPrice = (int) (stockBean.getCurrentPrice() * 100.0d);
            int todayHighPrice = (int) (stockBean.getTodayHighPrice() * 100.0d);
            int todayLowPrice = (int) (stockBean.getTodayLowPrice() * 100.0d);
            int increase = (int) (stockBean.getIncrease() * 100.0d);
            System.arraycopy(TypeConversion.intToBytes(currentPrice), 0, bArr2, i11, 4);
            System.arraycopy(TypeConversion.intToBytes(todayHighPrice), 0, bArr2, i11 + 4, 4);
            System.arraycopy(TypeConversion.intToBytes(todayLowPrice), 0, bArr2, i11 + 8, 4);
            if (stockBean.getIncrease() >= 0.0d) {
                bArr2[i11 + 12] = 0;
            } else {
                bArr2[i11 + 12] = 1;
            }
            System.arraycopy(TypeConversion.intToBytes(Math.abs(increase)), 0, bArr2, i11 + 13, 4);
            byte[] bArr3 = new byte[bArr.length + i10];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, i10);
            bArr = bArr3;
        }
        sendCommandData(CommandCode.COMMAND_SEND_STOCK_CONTENT, bArr, false, false);
    }

    public void command_a2d_switch_interpretation(boolean z10) {
        sendCommandData(CommandCode.COMMAND_CON_INTERPRETATION, new byte[]{6, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_switch_record(boolean z10, boolean z11) {
        sendCommandData(z11 ? CommandCode.COMMAND_CON_NEW_AI_RECORD : CommandCode.COMMAND_CON_AI_RECORD, new byte[]{6, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_switch_schedule(boolean z10) {
        sendCommandData(CommandCode.COMMAND_CON_AI_SCHEDULE, new byte[]{6, z10 ? (byte) 1 : (byte) 0});
    }

    public void command_a2d_sync_msg_2_device(WCAppSendMsgBean wCAppSendMsgBean, int i10, long j10) {
        byte[] bytes;
        int length;
        int i11;
        int i12;
        byte[] bytes2 = wCAppSendMsgBean.getContactId().getBytes();
        int length2 = bytes2.length;
        long msgSerNum = wCAppSendMsgBean.getMsgSerNum();
        byte[] bArrLongTo8Bytes = TypeConversion.longTo8Bytes(msgSerNum);
        int length3 = bArrLongTo8Bytes.length;
        byte[] bytes3 = wCAppSendMsgBean.getContact().getBytes();
        int length4 = bytes3.length;
        if (wCAppSendMsgBean.getMsgContent() != null) {
            bytes = wCAppSendMsgBean.getMsgContent().getBytes();
            length = bytes.length;
        } else {
            bytes = new byte[0];
            length = 0;
        }
        boolean z10 = (i10 & 15) == WeChatMsgType.VOICE.getValue();
        int i13 = (!z10 || j10 <= 0) ? 0 : 8;
        byte[] bArr = new byte[length4 + 20 + length + length2 + i13];
        boolean z11 = z10;
        bArr[0] = (byte) wCAppSendMsgBean.getChatAppType();
        bArr[1] = (byte) i10;
        bArr[2] = (byte) (length2 & 255);
        bArr[3] = (byte) ((length2 >> 8) & 255);
        System.arraycopy(bytes2, 0, bArr, 4, length2);
        int i14 = length2 + 4;
        System.arraycopy(bArrLongTo8Bytes, 0, bArr, i14, length3);
        byte[] bArrLongTo4Bytes = TypeConversion.longTo4Bytes(toDeviceLocalEpoch(wCAppSendMsgBean.getTime()));
        int i15 = i14 + length3;
        System.arraycopy(bArrLongTo4Bytes, 0, bArr, i15, bArrLongTo4Bytes.length);
        int length5 = i15 + bArrLongTo4Bytes.length;
        bArr[length5] = (byte) (length4 & 255);
        int i16 = length5 + 2;
        bArr[length5 + 1] = (byte) ((length4 >> 8) & 255);
        if (z11) {
            int voiceDuration = wCAppSendMsgBean.getVoiceDuration();
            int i17 = length5 + 3;
            bArr[i16] = (byte) (voiceDuration & 255);
            i11 = length5 + 4;
            bArr[i17] = (byte) ((voiceDuration >> 8) & 255);
            i12 = 0;
            System.arraycopy(bytes3, 0, bArr, i11, bytes3.length);
        } else {
            int i18 = length5 + 3;
            bArr[i16] = (byte) (length & 255);
            i11 = length5 + 4;
            bArr[i18] = (byte) ((length >> 8) & 255);
            i12 = 0;
            System.arraycopy(bytes3, 0, bArr, i11, bytes3.length);
        }
        System.arraycopy(bytes, i12, bArr, bytes3.length + i11, bytes.length);
        if (i13 == 8) {
            System.arraycopy(TypeConversion.longTo8Bytes(j10), i12, bArr, i11 + bytes3.length + bytes.length, 8);
            Log.d(TAG, "sync voice msg: msgType=" + i10 + ", msgSerNum=" + msgSerNum + ", duration=" + wCAppSendMsgBean.getVoiceDuration() + "s, voiceId=" + j10);
        }
        sendCommandData(CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, bArr, false, false);
    }

    public void command_a2d_testMotor() {
        sendCommandData(CommandCode.COMMAND_TEST_MOTOR, new byte[0]);
    }

    public void command_a2d_testOLED() {
        sendCommandData(CommandCode.COMMAND_TEST_LOED, new byte[]{1});
    }

    public void command_a2d_testRequest(int i10) {
        sendCommandData(CommandCode.COMMAND_TEST_REQUEST, new byte[]{(byte) (i10 & 255), 0});
    }

    public void command_a2d_testTempCalibrate(int i10) {
        sendCommandData((byte) -70, new byte[]{(byte) (i10 & 31)});
    }

    public void command_a2d_unbindRequest() {
        sendCommandData(CommandCode.COMMAND_REQ_UNBIND, new byte[]{1});
    }

    public void command_a2d_video_info(CustomTheme customTheme) {
        sendCommandData(CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, new byte[]{(byte) (customTheme.getWidth() & 255), (byte) ((customTheme.getWidth() >> 8) & 255), (byte) (customTheme.getHeight() & 255), (byte) ((customTheme.getHeight() >> 8) & 255), (byte) (customTheme.getSupportCustom() & 255), (byte) ((customTheme.getSupportCustom() >> 8) & 255), (byte) (customTheme.getCustomState() & 255), (byte) ((customTheme.getCustomState() >> 8) & 255)});
    }

    public void command_d2a_parse(Context context, byte[] bArr, IReceiveListener iReceiveListener) {
        if (this.updating) {
            Log.d(TAG, "command_d2a_parse: Updating firmware.");
            return;
        }
        if (context == null || bArr == null || iReceiveListener == null) {
            return;
        }
        if (this.receiveCommandParse == null) {
            this.receiveCommandParse = new ReceiveCommandParse(context);
        }
        this.receiveCommandParse.commandParse(bArr, iReceiveListener);
    }

    public void dispatchA2dFrame(byte[] bArr, boolean z10) {
        A2dFrameCapturer a2dFrameCapturer = this.a2dFrameCapturerForTest;
        if (a2dFrameCapturer != null) {
            a2dFrameCapturer.onFrame(bArr, z10);
            return;
        }
        BTBluetoothManager bTBluetoothManager = this.mBluetoothManager;
        if (z10) {
            bTBluetoothManager.sendCommand_a2d_Request(bArr);
        } else {
            bTBluetoothManager.sendCommand_a2d(bArr);
        }
    }

    public byte[] getHeadCommand(byte b10, byte[] bArr, boolean z10, boolean z11) {
        boolean z12 = bArr.length + 6 > 20;
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = getFlagStatus(false, z12, z10, z11);
        bArr2[1] = b10;
        bArr2[2] = (byte) (bArr.length & 255);
        bArr2[3] = (byte) ((bArr.length >> 8) & 255);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArr3 = new byte[bArr.length + 6];
        bArr3[0] = CommandCode.COMMAND_MARK;
        bArr3[1] = getCheck(bArr2);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        Log.d(TAG, "getHeadCommand: data = " + TypeConversion.bin2HexStr(bArr3));
        return bArr3;
    }

    public void setFirmwareUpdateMode(boolean z10) {
        this.updating = z10;
    }

    public void setPactVersion(int i10) {
        this.pactVersion = i10;
    }

    public void command_a2d_sendChatAI_OPST(byte b10) {
        sendCommandData(CommandCode.COMMAND_SEND_CHATAI_OPST, new byte[]{b10});
    }

    public void command_a2d_healthDetect() {
        sendCommandData(CommandCode.COMMAND_SEND_HEALTH_DETECT, new byte[1]);
    }

    public void command_a2d_requestData(int i10) {
        if (this.pactVersion < 25) {
            i10 = (i10 | ((i10 & 128) >> 2)) & ErrorCode.ERR_ENC_FAILURE;
        }
        sendCommandData(CommandCode.COMMAND_REQ_DATA, new byte[]{(byte) (i10 & 255)});
    }

    public void command_a2d_send_msg_state(int i10, int i11, long j10, int i12) {
        byte[] bArr = new byte[11];
        bArr[0] = (byte) i10;
        bArr[1] = (byte) i11;
        System.arraycopy(TypeConversion.longTo8Bytes(j10), 0, bArr, 2, 8);
        bArr[10] = (byte) i12;
        sendCommandData(CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, bArr, false, false);
    }

    @Deprecated
    public void command_a2d_sendgeoaddr(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "command_a2d_sendgeoaddr: 消息内容为空");
            return;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = (byte) (bytes.length & 255);
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        sendCommandData(CommandCode.COMMAND_SET_GeoInfo, bArr, false, false);
    }

    public void command_a2d_video_info() {
        sendRequestConfigCommandData(CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, new byte[0]);
    }

    public void sendCommandData(byte b10, byte[] bArr, boolean z10, boolean z11) {
        if (this.mBluetoothManager == null) {
            Log.d(TAG, "mBluetoothManager is null ");
            return;
        }
        if (this.updating) {
            Log.d(TAG, "sendCommandData: Updating firmware.");
            return;
        }
        boolean z12 = bArr.length + 6 > 20;
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = getFlagStatus(false, z12, z10, z11);
        bArr2[1] = b10;
        bArr2[2] = (byte) (bArr.length & 255);
        bArr2[3] = (byte) ((bArr.length >> 8) & 255);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArr3 = new byte[bArr.length + 6];
        bArr3[0] = CommandCode.COMMAND_MARK;
        bArr3[1] = getCheck(bArr2);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        dispatchA2dFrame(bArr3, false);
        Log.d(TAG, "sendCommandData: sendValue = " + TypeConversion.bin2HexStr(bArr3));
    }

    public void command_a2d_sync_msg_2_device(WCAppSendMsgBean wCAppSendMsgBean, int i10) {
        command_a2d_sync_msg_2_device(wCAppSendMsgBean, i10, 0L);
    }

    public void command_a2d_sync_msg_2_device(WCAppSendMsgBean wCAppSendMsgBean) {
        byte[] bytes;
        int length;
        int i10;
        byte[] bytes2 = wCAppSendMsgBean.getContactId().getBytes();
        int length2 = bytes2.length;
        byte[] bArrLongTo8Bytes = TypeConversion.longTo8Bytes(wCAppSendMsgBean.getMsgSerNum());
        int length3 = bArrLongTo8Bytes.length;
        byte[] bytes3 = wCAppSendMsgBean.getContact().getBytes();
        int length4 = bytes3.length;
        if (wCAppSendMsgBean.getMsgContent() != null) {
            bytes = wCAppSendMsgBean.getMsgContent().getBytes();
            length = bytes.length;
        } else {
            bytes = new byte[0];
            length = 0;
        }
        byte[] bArr = new byte[length4 + 20 + length + length2];
        bArr[0] = 0;
        bArr[1] = wCAppSendMsgBean.getMsgType().getValue();
        bArr[2] = (byte) (length2 & 255);
        bArr[3] = (byte) ((length2 >> 8) & 255);
        System.arraycopy(bytes2, 0, bArr, 4, length2);
        int i11 = length2 + 4;
        System.arraycopy(bArrLongTo8Bytes, 0, bArr, i11, length3);
        byte[] bArrLongTo4Bytes = TypeConversion.longTo4Bytes(wCAppSendMsgBean.getTime());
        int i12 = i11 + length3;
        System.arraycopy(bArrLongTo4Bytes, 0, bArr, i12, bArrLongTo4Bytes.length);
        int length5 = i12 + bArrLongTo4Bytes.length;
        bArr[length5] = (byte) (length4 & 255);
        int i13 = length5 + 2;
        bArr[length5 + 1] = (byte) ((length4 >> 8) & 255);
        if (wCAppSendMsgBean.getMsgType() == WeChatMsgType.VOICE) {
            int voiceDuration = wCAppSendMsgBean.getVoiceDuration();
            int i14 = length5 + 3;
            bArr[i13] = (byte) (voiceDuration & 255);
            i10 = length5 + 4;
            bArr[i14] = (byte) ((voiceDuration >> 8) & 255);
            System.arraycopy(bytes3, 0, bArr, i10, bytes3.length);
        } else {
            int i15 = length5 + 3;
            bArr[i13] = (byte) (length & 255);
            i10 = length5 + 4;
            bArr[i15] = (byte) ((length >> 8) & 255);
            System.arraycopy(bytes3, 0, bArr, i10, bytes3.length);
        }
        System.arraycopy(bytes, 0, bArr, i10 + bytes3.length, bytes.length);
        sendCommandData(CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, bArr, false, false);
    }
}
