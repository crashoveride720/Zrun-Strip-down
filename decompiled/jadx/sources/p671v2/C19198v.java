package p671v2;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: v2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C19198v extends C19196t {

    /* JADX INFO: renamed from: d */
    public final int f97090d;

    /* JADX INFO: renamed from: e */
    public final String f97091e;

    /* JADX INFO: renamed from: f */
    public final Map<String, List<String>> f97092f;

    /* JADX INFO: renamed from: g */
    public final byte[] f97093g;

    public C19198v(int i10, String str, IOException iOException, Map<String, List<String>> map, C19189m c19189m, byte[] bArr) {
        super("Response code: " + i10, iOException, c19189m, 2004, 1);
        this.f97090d = i10;
        this.f97091e = str;
        this.f97092f = map;
        this.f97093g = bArr;
    }
}
