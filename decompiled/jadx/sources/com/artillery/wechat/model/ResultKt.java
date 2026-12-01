package com.artillery.wechat.model;

import com.artillery.wechat.exts.SerializationExtsKt;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16581b;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes.dex */
public final class ResultKt {
    public static final int FAIL_CODE_13 = -13;
    public static final int FAIL_CODE_3 = 3;
    public static final int FAIL_CODE_4 = 4;
    public static final int FAIL_CODE_5 = 5;
    public static final int FAIL_CODE_8 = -8;
    public static final String QUERY_DEVICE_TYPE = "8";
    public static final int SUCCEED = 0;
    public static final int SUCCEED_CODE = 1;
    public static final int SUCCESS_CODE_2 = 2;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractSenderDisplayName(String str) {
        String string = str != null ? C19614g0.m93920m1(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = string;
        int iM93919m0 = C19614g0.m93919m0(str2, " : ", 0, false, 6, null);
        if (iM93919m0 <= 0) {
            return null;
        }
        String string2 = C19614g0.m93920m1(str2.substring(0, iM93919m0)).toString();
        if (string2.length() > 0) {
            return string2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[PHI: r1
      0x0028: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:9:0x001d, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String extractSenderId(String str) {
        String string;
        String strM93824Q = str != null ? C19606c0.m93824Q(str, "\r\n", "\n", false, 4, null) : null;
        if (strM93824Q == null) {
            strM93824Q = "";
        }
        String str2 = ":\n";
        if (C19614g0.m93895a0(strM93824Q, ":\n", false, 2, null)) {
            string = C19614g0.m93920m1(C19614g0.m93908g1(strM93824Q, str2, null, 2, null)).toString();
            if (string.length() <= 0 && !C19606c0.m93814G(string, "@chatroom", false, 2, null)) {
                return string;
            }
        } else {
            str2 = " : ";
            if (C19614g0.m93895a0(strM93824Q, " : ", false, 2, null)) {
                string = C19614g0.m93920m1(C19614g0.m93908g1(strM93824Q, str2, null, 2, null)).toString();
                if (string.length() <= 0) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String messageDisplayText(MessageType messageType, String str, String str2) {
        if (C15526s.m79938b(messageType, MessageType.AnimatedEmoticons.INSTANCE)) {
            return "[动画表情]";
        }
        if (C15526s.m79938b(messageType, MessageType.Video.INSTANCE)) {
            return "[视频]";
        }
        if (C15526s.m79938b(messageType, MessageType.Image.INSTANCE)) {
            return "[图片]";
        }
        if (C15526s.m79938b(messageType, MessageType.Audio.INSTANCE)) {
            return "[语音]";
        }
        if (C15526s.m79938b(messageType, MessageType.Location.INSTANCE)) {
            return "[位置]";
        }
        return C15526s.m79938b(messageType, MessageType.Document.INSTANCE) ? "[文档]" : stripSenderPrefix(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    public static final Integer resolvedStatus(LoginCheckData loginCheckData) {
        Object objM95611b;
        Integer status;
        Integer status2 = loginCheckData.getStatus();
        if (status2 != null) {
            return status2;
        }
        String detail = loginCheckData.getDetail();
        if (detail == null) {
            return null;
        }
        if (C19614g0.m93923o0(detail)) {
            detail = null;
        }
        if (detail == null) {
            return null;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            LoginCheckDetailData data = ((LoginCheckDetailResult) defaultJson.m83163a(LoginCheckDetailResult.Companion.serializer(), detail)).getData();
            if (data == null) {
                status = null;
            } else {
                status = data.getStatus();
                if (status == null) {
                    LoginCheckStatusInfo statusInfo = data.getStatusInfo();
                    if (statusInfo != null) {
                        status = statusInfo.getStatus();
                    } else {
                        status = null;
                    }
                }
            }
            objM95611b = C20233o.m95611b(status);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        return (Integer) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }

    private static final String stripSenderPrefix(String str, String str2) {
        Object obj = null;
        String strM93824Q = str != null ? C19606c0.m93824Q(str, "\r\n", "\n", false, 4, null) : null;
        if (strM93824Q == null) {
            strM93824Q = "";
        }
        if (str2 == null || str2.length() == 0) {
            return strM93824Q;
        }
        for (Object obj2 : C20803r.m97728o(str2.concat(":\n"), str2.concat(" : "))) {
            if (C19606c0.m93828U(strM93824Q, (String) obj2, false, 2, null)) {
                obj = obj2;
                break;
            }
        }
        String str3 = (String) obj;
        return str3 == null ? strM93824Q : C19614g0.m93920m1(C19614g0.m93869F0(strM93824Q, str3)).toString();
    }
}
