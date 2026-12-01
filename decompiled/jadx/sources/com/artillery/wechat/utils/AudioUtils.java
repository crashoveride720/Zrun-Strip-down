package com.artillery.wechat.utils;

import android.media.MediaMetadataRetriever;
import android.util.Base64;
import androidx.annotation.Keep;
import com.qix.library.command.CommandCode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import jo.C15098b;
import jo.C15099c;
import jo.C15108l;
import mq.C16369a;
import p409j8.C14792n;
import p687vo.C19604b0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.AbstractC20787i0;
import p765yn.C20796n;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AudioUtils {
    public static final AudioUtils INSTANCE = new AudioUtils();

    private AudioUtils() {
    }

    public final long audioDurationFromSilk(String str) {
        str.getClass();
        String strM76671g = C14792n.m76671g(C14792n.m76668d(), "temp.mp3");
        C16369a.m82461a(str, strM76671g);
        strM76671g.getClass();
        return audioDurationMillis(strM76671g);
    }

    public final long audioDurationMillis(File file) throws IOException {
        Long lM93804x;
        file.getClass();
        long jLongValue = 0;
        if (!file.exists()) {
            return 0L;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null && (lM93804x = C19604b0.m93804x(strExtractMetadata)) != null) {
                jLongValue = lM93804x.longValue();
            }
            return jLongValue;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    public final String audioToBase64(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        if (!file.exists()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String strEncodeToString = Base64.encodeToString(C15098b.m78092c(fileInputStream), 0);
            C15099c.m78093a(fileInputStream, null);
            return strEncodeToString;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public final long silkDurationMillis(File file) {
        Object objM95611b;
        file.getClass();
        if (!file.isFile()) {
            return 0L;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C15108l.m78117i(file));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        byte[] bArr = (byte[]) objM95611b;
        if (bArr == null) {
            return 0L;
        }
        int i10 = 10;
        byte[] bArr2 = {2, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 95, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_REQ_TEMP_TEST};
        if (bArr.length < 10) {
            return 0L;
        }
        Iterable iterableM97666H = C20796n.m97666H(bArr2);
        if (!(iterableM97666H instanceof Collection) || !((Collection) iterableM97666H).isEmpty()) {
            Iterator it = iterableM97666H.iterator();
            while (it.hasNext()) {
                int iNextInt = ((AbstractC20787i0) it).nextInt();
                if (bArr[iNextInt] != bArr2[iNextInt]) {
                    return 0L;
                }
            }
        }
        long j10 = 0;
        while (true) {
            int i11 = i10 + 2;
            if (i11 > bArr.length) {
                if (i10 == bArr.length) {
                    return j10 * 20;
                }
                return 0L;
            }
            i10 = (((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255)) + i11;
            if (i10 > bArr.length) {
                return 0L;
            }
            j10++;
        }
    }

    public final String audioToBase64(String str) {
        str.getClass();
        if (str.length() == 0) {
            return null;
        }
        return audioToBase64(new File(str));
    }

    public final long audioDurationMillis(String str) {
        str.getClass();
        if (str.length() == 0) {
            return 0L;
        }
        return audioDurationMillis(new File(str));
    }
}
