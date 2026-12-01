package com.google.android.gms.internal.ads;

import android.os.Build;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11791bd;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class oj3 {

    /* JADX INFO: renamed from: c */
    public static final byte[] f53921c = {61, 122, 18, CommandCode.COMMAND_RET_SLEEP_DATA, 1, -102, CommandCode.COMMAND_TEST_GSENSOR, -99, CommandCode.COMMAND_MARK, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_GET_NOTIFY_STATE, 106, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_UPDATE, -119, 107, -5, 79, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 121, -12, -34, 95, -25, -62, 63, 50, 108, CommandCode.COMMAND_CON_AI_SCHEDULE, -103, CommandCode.COMMAND_GET_VIDEO_ALTITUDE};

    /* JADX INFO: renamed from: d */
    public static final byte[] f53922d = {-110, -13, -34, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_RET_BIND, 21, -44, 16, -54, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_CON_CALL, -127, -7, 17, 102, -69, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_CON_SendFileSt, -79, CommandCode.COMMAND_SEND_WEATHER, -13, 120, 58, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, -108, 95, CommandCode.COMMAND_SHAVE_SWITCH};

    /* JADX INFO: renamed from: a */
    public final byte[] f53923a = f53922d;

    /* JADX INFO: renamed from: b */
    public final byte[] f53924b = f53921c;

    /* JADX INFO: renamed from: a */
    public final boolean m53907a(File file) throws GeneralSecurityException {
        try {
            X509Certificate[][] x509CertificateArrM51824a = C9155kj.m51824a(file.getAbsolutePath());
            if (x509CertificateArrM51824a.length != 1) {
                C3558d.m15416a("APK has more than one signature.");
                return false;
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(x509CertificateArrM51824a[0][0].getEncoded());
            if (Arrays.equals(this.f53924b, bArrDigest)) {
                return true;
            }
            return !C11791bd.f66940m.equals(Build.TYPE) && Arrays.equals(this.f53923a, bArrDigest);
        } catch (C9045hj e10) {
            throw new GeneralSecurityException("Package is not signed", e10);
        } catch (IOException e11) {
            e = e11;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        } catch (RuntimeException e12) {
            e = e12;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        }
    }
}
