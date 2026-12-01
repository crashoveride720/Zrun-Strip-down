package p298e5;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.qix.library.command.CommandCode;
import java.util.Arrays;

/* JADX INFO: renamed from: e5.j */
/* JADX INFO: loaded from: classes.dex */
public class C13280j {

    /* JADX INFO: renamed from: a */
    public static final byte[] f74884a = {48, 49, CommandCode.COMMAND_SET_PAYMENT_INFO, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f74885b = {48, 49, 48, 0};

    /* JADX INFO: renamed from: c */
    public static final byte[] f74886c = {48, 48, 57, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f74887d = {48, 48, CommandCode.COMMAND_SET_PAYMENT_INFO, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f74888e = {48, 48, 49, 0};

    /* JADX INFO: renamed from: f */
    public static final byte[] f74889f = {48, 48, 49, 0};

    /* JADX INFO: renamed from: g */
    public static final byte[] f74890g = {48, 48, 50, 0};

    /* JADX INFO: renamed from: a */
    public static String m71541a(byte[] bArr) {
        return (Arrays.equals(bArr, f74888e) || Arrays.equals(bArr, f74887d)) ? SystemInfoUtil.COLON : "!";
    }
}
