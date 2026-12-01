package p590r;

import java.util.HashMap;
import java.util.Map;
import p022b0.C1374h2;
import p022b0.InterfaceC1350c1;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.g2 */
/* JADX INFO: loaded from: classes.dex */
public class C17842g2 implements InterfaceC1350c1 {

    /* JADX INFO: renamed from: a */
    public final boolean f91747a;

    /* JADX INFO: renamed from: b */
    public final String f91748b;

    /* JADX INFO: renamed from: c */
    public final int f91749c;

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Object> f91750d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final C1374h2 f91751e;

    public C17842g2(String str, C1374h2 c1374h2) {
        boolean z10;
        int i10;
        this.f91748b = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            C20303h1.m95795l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f91747a = z10;
        this.f91749c = i10;
        this.f91751e = c1374h2;
    }
}
