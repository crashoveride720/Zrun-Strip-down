package p601ra;

import android.webkit.MimeTypeMap;
import ca.C2158a;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import jo.C15099c;
import okhttp3.MediaType;
import p614rp.C18241o;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ra.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C18026a {
    /* JADX INFO: renamed from: a */
    public static final String m87896a(File file, boolean z10) throws IllegalAccessException, InvocationTargetException {
        file.getClass();
        try {
            DigestInputStream digestInputStream = new DigestInputStream(new FileInputStream(file), MessageDigest.getInstance("MD5"));
            do {
                try {
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(digestInputStream, th2);
                        throw th3;
                    }
                }
            } while (digestInputStream.read(new byte[RouteGuideParams.EnlargeMapHideType.HIDE_FRONT]) > 0);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(digestInputStream, null);
            byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
            if (z10) {
                C18241o.a aVar = C18241o.f93358d;
                bArrDigest.getClass();
                return C18241o.a.m88744f(aVar, bArrDigest, 0, 0, 3, null).mo88726a();
            }
            C18241o.a aVar2 = C18241o.f93358d;
            bArrDigest.getClass();
            return C18241o.a.m88744f(aVar2, bArrDigest, 0, 0, 3, null).mo88735n();
        } catch (IOException e10) {
            C2158a.m9159b(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final MediaType m87897b(File file) {
        file.getClass();
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getAbsolutePath()));
        if (mimeTypeFromExtension != null) {
            return MediaType.Companion.parse(mimeTypeFromExtension);
        }
        return null;
    }
}
