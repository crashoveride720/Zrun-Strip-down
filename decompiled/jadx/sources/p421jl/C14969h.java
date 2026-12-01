package p421jl;

import com.qix.library.bean.WCAppRepEvent;
import com.qix.library.bean.WCAppSendMsgBean;
import com.qix.library.bean.WeChatMsgType;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTCommandManager;
import java.nio.charset.StandardCharsets;
import java.util.TimeZone;

/* JADX INFO: renamed from: jl.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14969h {
    /* JADX INFO: renamed from: a */
    public static byte[] m77467a(long j10) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i10] = (byte) ((j10 >> (i10 * 8)) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m77468b(long j10) {
        byte[] bArr = new byte[8];
        for (int i10 = 0; i10 < 8; i10++) {
            bArr[i10] = (byte) ((j10 >> (i10 * 8)) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static void m77469c(byte b10, byte[] bArr) {
        try {
            BTCommandManager.getInstance().sendCommandData(b10, bArr, false, false);
        } catch (Exception e10) {
            C14997m.m77532b("ChatBleBridge", "send key=" + (b10 & 255) + " fail: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m77470d(int i10, boolean z10, long j10, long j11) {
        byte[] bArr = new byte[15];
        bArr[0] = 13;
        bArr[1] = (byte) i10;
        bArr[2] = (byte) (!z10 ? 1 : 0);
        System.arraycopy(m77468b(j10), 0, bArr, 3, 8);
        System.arraycopy(m77467a(j11), 0, bArr, 11, 4);
        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m77471e(int i10, int i11, String str, String str2, long j10, long j11, long j12, long j13) {
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        byte[] bArr = new byte[bytes.length + 30 + bytes2.length];
        bArr[0] = (byte) i10;
        bArr[1] = (byte) i11;
        bArr[2] = (byte) (bytes.length & 255);
        bArr[3] = (byte) ((bytes.length >> 8) & 255);
        System.arraycopy(bytes, 0, bArr, 4, bytes.length);
        int length = bytes.length;
        System.arraycopy(m77468b(j10), 0, bArr, length + 4, 8);
        System.arraycopy(m77467a(m77478l(j11)), 0, bArr, length + 12, 4);
        bArr[length + 16] = (byte) (bytes2.length & 255);
        bArr[length + 17] = (byte) ((bytes2.length >> 8) & 255);
        System.arraycopy(m77467a(j12), 0, bArr, length + 18, 4);
        int i12 = length + 22;
        System.arraycopy(bytes2, 0, bArr, i12, bytes2.length);
        System.arraycopy(m77468b(j13), 0, bArr, i12 + bytes2.length, 8);
        C14997m.m77531a("ChatBleBridge", "sendImageMsg: 图片帧发出 msgType=0x" + Integer.toHexString(i11) + ", contactId=" + str + ", msgSerNum=" + j10 + ", imageSize=" + j12 + ", imageId=" + j13);
        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, bArr);
    }

    /* JADX INFO: renamed from: f */
    public static void m77472f(int i10, boolean z10, long j10, long j11) {
        byte[] bArr = new byte[15];
        bArr[0] = 12;
        bArr[1] = (byte) i10;
        bArr[2] = z10 ? (byte) 1 : (byte) 0;
        System.arraycopy(m77468b(j10), 0, bArr, 3, 8);
        System.arraycopy(m77467a(j11), 0, bArr, 11, 4);
        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr);
    }

    /* JADX INFO: renamed from: g */
    public static void m77473g(int i10, int i11, long j10, int i12) {
        byte[] bArr = new byte[11];
        bArr[0] = (byte) i10;
        bArr[1] = (byte) i11;
        System.arraycopy(m77468b(j10), 0, bArr, 2, 8);
        bArr[10] = (byte) i12;
        m77469c(CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static void m77474h(int i10) {
        C14997m.m77533c("ChatBleBridge", "sendQueryImageInfo: 0x71 0x0E 查询设备图片信息, chatAppType=" + i10);
        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, new byte[]{14, (byte) i10});
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static void m77475i(WCAppRepEvent wCAppRepEvent) {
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
                        byte[] bytes = wCAppRepEvent.getUserId().getBytes(StandardCharsets.UTF_8);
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
                        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2);
                    }
                }
                byte[] bytes2 = wCAppRepEvent.getLoginCode().getBytes();
                bArr3 = new byte[bytes2.length + 2];
                bArr3[0] = 2;
                bArr3[1] = (byte) wCAppRepEvent.getChatAppType();
                System.arraycopy(bytes2, 0, bArr3, 2, bytes2.length);
                bArr2 = bArr3;
                if (bArr2 != null) {
                    m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2);
                }
            }
            bArr = new byte[]{1, (byte) wCAppRepEvent.getChatAppType(), (byte) wCAppRepEvent.getLoginState()};
        }
        bArr2 = bArr;
        if (bArr2 != null) {
            m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, bArr2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m77476j(WCAppSendMsgBean wCAppSendMsgBean, int i10) {
        m77477k(wCAppSendMsgBean, i10, 0L);
    }

    /* JADX INFO: renamed from: k */
    public static void m77477k(WCAppSendMsgBean wCAppSendMsgBean, int i10, long j10) {
        byte[] bytes;
        int length;
        int i11;
        String contactId = wCAppSendMsgBean.getContactId();
        byte[] bytes2 = contactId.getBytes();
        int length2 = bytes2.length;
        byte[] bArrM77468b = m77468b(wCAppSendMsgBean.getMsgSerNum());
        int length3 = bArrM77468b.length;
        byte[] bytes3 = wCAppSendMsgBean.getContact().getBytes();
        int length4 = bytes3.length;
        boolean z10 = (i10 & 15) == WeChatMsgType.VOICE.getValue();
        if (wCAppSendMsgBean.getMsgContent() != null) {
            bytes = wCAppSendMsgBean.getMsgContent().getBytes();
            length = bytes.length;
        } else {
            bytes = new byte[0];
            length = 0;
        }
        byte[] bArr = new byte[length4 + 20 + length + length2 + (z10 ? 8 : 0)];
        bArr[0] = (byte) wCAppSendMsgBean.getChatAppType();
        bArr[1] = (byte) i10;
        bArr[2] = (byte) (length2 & 255);
        bArr[3] = (byte) ((length2 >> 8) & 255);
        System.arraycopy(bytes2, 0, bArr, 4, length2);
        int i12 = length2 + 4;
        System.arraycopy(bArrM77468b, 0, bArr, i12, length3);
        byte[] bArrM77467a = m77467a(m77478l(wCAppSendMsgBean.getTime()));
        int i13 = i12 + length3;
        System.arraycopy(bArrM77467a, 0, bArr, i13, bArrM77467a.length);
        int length5 = i13 + bArrM77467a.length;
        bArr[length5] = (byte) (length4 & 255);
        int i14 = length5 + 2;
        bArr[length5 + 1] = (byte) ((length4 >> 8) & 255);
        if (z10) {
            int voiceDuration = wCAppSendMsgBean.getVoiceDuration();
            int i15 = length5 + 3;
            bArr[i14] = (byte) (voiceDuration & 255);
            i11 = length5 + 4;
            bArr[i15] = (byte) ((voiceDuration >> 8) & 255);
            System.arraycopy(bytes3, 0, bArr, i11, bytes3.length);
        } else {
            int i16 = length5 + 3;
            bArr[i14] = (byte) (length & 255);
            i11 = length5 + 4;
            bArr[i16] = (byte) ((length >> 8) & 255);
            System.arraycopy(bytes3, 0, bArr, i11, bytes3.length);
        }
        System.arraycopy(bytes, 0, bArr, bytes3.length + i11, bytes.length);
        if (z10) {
            long jM77480n = j10 > 0 ? j10 : m77480n(wCAppSendMsgBean.getTime());
            System.arraycopy(m77468b(jM77480n), 0, bArr, i11 + bytes3.length + bytes.length, 8);
            C14997m.m77531a("ChatBleBridge", "sendSyncMsg: 语音帧发出 msgType=0x" + Integer.toHexString(i10) + ", contactId=" + contactId + ", contact=" + wCAppSendMsgBean.getContact() + ", msgSerNum=" + wCAppSendMsgBean.getMsgSerNum() + ", time=" + wCAppSendMsgBean.getTime() + ", duration=" + wCAppSendMsgBean.getVoiceDuration() + "s, voiceId=" + jM77480n);
            C15002n.f81319a.m77560z(jM77480n);
        }
        m77469c(CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, bArr);
    }

    /* JADX INFO: renamed from: l */
    public static long m77478l(long j10) {
        return j10 + ((long) (TimeZone.getDefault().getOffset(1000 * j10) / 1000));
    }

    /* JADX INFO: renamed from: m */
    public static long m77479m(long j10) {
        return j10 + ((long) TimeZone.getDefault().getOffset(j10));
    }

    /* JADX INFO: renamed from: n */
    public static long m77480n(long j10) {
        return m77478l(j10) * 1000;
    }
}
