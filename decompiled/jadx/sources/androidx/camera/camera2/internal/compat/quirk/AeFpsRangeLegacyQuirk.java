package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import p022b0.InterfaceC1356d2;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class AeFpsRangeLegacyQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public final Range<Integer> f2802a;

    public AeFpsRangeLegacyQuirk(C18268b0 c18268b0) {
        this.f2802a = m2876f((Range[]) c18268b0.m88811a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2873e(C18268b0 c18268b0) {
        Integer num = (Integer) c18268b0.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* JADX INFO: renamed from: c */
    public final Range<Integer> m2874c(Range<Integer> range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / 1000;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / 1000;
        }
        return new Range<>(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    /* JADX INFO: renamed from: d */
    public Range<Integer> m2875d() {
        return this.f2802a;
    }

    /* JADX INFO: renamed from: f */
    public final Range<Integer> m2876f(Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range<Integer> range2 : rangeArr) {
                Range<Integer> rangeM2874c = m2874c(range2);
                if (((Integer) rangeM2874c.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeM2874c.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeM2874c;
                }
            }
        }
        return range;
    }
}
