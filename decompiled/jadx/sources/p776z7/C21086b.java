package p776z7;

import com.android.mltcode.paycertification.sm2.SM2Util;
import java.math.BigInteger;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;

/* JADX INFO: renamed from: z7.b */
/* JADX INFO: loaded from: classes.dex */
public class C21086b {

    /* JADX INFO: renamed from: a */
    public static C21086b f102489a;

    /* JADX INFO: renamed from: a */
    public static C21086b m98504a() {
        if (f102489a == null) {
            f102489a = new C21086b();
        }
        return f102489a;
    }

    /* JADX INFO: renamed from: b */
    public ECPrivateKeyParameters m98505b() {
        return new ECPrivateKeyParameters(new BigInteger(1, ByteUtils.fromHexString(new C21102r().m98573a())), SM2Util.DOMAIN_PARAMS);
    }

    /* JADX INFO: renamed from: c */
    public ECPublicKeyParameters m98506c() {
        return new ECPublicKeyParameters(SM2Util.CURVE.decodePoint(ByteUtils.fromHexString(new C21102r().m98576d())), SM2Util.DOMAIN_PARAMS);
    }
}
