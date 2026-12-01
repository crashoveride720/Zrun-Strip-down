package p038c0;

import com.baidu.p055ar.C3091e0;
import p742y.C20303h1;

/* JADX INFO: renamed from: c0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2069c {
    /* JADX INFO: renamed from: a */
    public static int m8846a(int i10, int i11, boolean z10) {
        int i12 = z10 ? ((i11 - i10) + 360) % 360 : (i11 + i10) % 360;
        if (C20303h1.m95791h("CameraOrientationUtil")) {
            C20303h1.m95784a("CameraOrientationUtil", String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Integer.valueOf(i12)));
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m8847b(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 90;
        }
        if (i10 == 2) {
            return 180;
        }
        if (i10 == 3) {
            return 270;
        }
        C3091e0.m13616a("Unsupported surface rotation: ", i10);
        return 0;
    }
}
