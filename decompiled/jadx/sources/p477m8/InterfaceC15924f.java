package p477m8;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: renamed from: m8.f */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15924f {

    /* JADX INFO: renamed from: a */
    public static final Charset f84420a = Charset.forName("UTF-8");

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(MessageDigest messageDigest);
}
