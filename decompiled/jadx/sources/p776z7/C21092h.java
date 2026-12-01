package p776z7;

import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: renamed from: z7.h */
/* JADX INFO: loaded from: classes.dex */
public class C21092h {
    static {
        Security.addProvider(new BouncyCastleProvider());
    }
}
