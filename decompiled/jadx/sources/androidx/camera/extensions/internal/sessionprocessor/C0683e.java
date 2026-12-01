package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import java.nio.BufferUnderflowException;
import java.util.Map;
import p022b0.C1434w2;
import p022b0.EnumC1403p;
import p022b0.EnumC1407q;
import p022b0.EnumC1411r;
import p022b0.EnumC1415s;
import p022b0.EnumC1419t;
import p022b0.EnumC1423u;
import p022b0.EnumC1427v;
import p022b0.InterfaceC1431w;
import p038c0.C2074h;
import p742y.C20303h1;

/* JADX INFO: renamed from: androidx.camera.extensions.internal.sessionprocessor.e */
/* JADX INFO: loaded from: classes.dex */
public class C0683e implements InterfaceC1431w {

    /* JADX INFO: renamed from: a */
    public final Map<CaptureResult.Key, Object> f2930a;

    /* JADX INFO: renamed from: b */
    public C1434w2 f2931b;

    /* JADX INFO: renamed from: c */
    public final long f2932c;

    public C0683e(long j10, C1434w2 c1434w2, Map<CaptureResult.Key, Object> map) {
        this.f2930a = map;
        this.f2931b = c1434w2;
        this.f2932c = j10;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: a */
    public void mo3165a(C2074h.b bVar) {
        super.mo3165a(bVar);
        try {
            Integer num = (Integer) this.f2930a.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m8915m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            C20303h1.m95795l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f2930a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.m8908f(l10.longValue());
        }
        Float f10 = (Float) this.f2930a.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.m8914l(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f2930a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f2930a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.m8913k(numValueOf.intValue());
        }
        Float f11 = (Float) this.f2930a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.m8910h(f11.floatValue());
        }
        Integer num3 = (Integer) this.f2930a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            C2074h.c cVar = C2074h.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = C2074h.c.MANUAL;
            }
            bVar.m8916n(cVar);
        }
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: b */
    public C1434w2 mo3166b() {
        return this.f2931b;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: c */
    public EnumC1427v mo3167c() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC1427v.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return EnumC1427v.NONE;
        }
        if (iIntValue == 2) {
            return EnumC1427v.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return EnumC1427v.FIRED;
        }
        C20303h1.m95786c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
        return EnumC1427v.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: d */
    public EnumC1419t mo3168d() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return EnumC1419t.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC1419t.OFF;
            case 1:
                return EnumC1419t.AUTO;
            case 2:
                return EnumC1419t.INCANDESCENT;
            case 3:
                return EnumC1419t.FLUORESCENT;
            case 4:
                return EnumC1419t.WARM_FLUORESCENT;
            case 5:
                return EnumC1419t.DAYLIGHT;
            case 6:
                return EnumC1419t.CLOUDY_DAYLIGHT;
            case 7:
                return EnumC1419t.TWILIGHT;
            case 8:
                return EnumC1419t.SHADE;
            default:
                return EnumC1419t.UNKNOWN;
        }
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: e */
    public CaptureResult mo3169e() {
        return null;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: f */
    public EnumC1403p mo3170f() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return EnumC1403p.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1403p.OFF;
        }
        if (iIntValue == 1) {
            return EnumC1403p.ON;
        }
        if (iIntValue == 2) {
            return EnumC1403p.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return EnumC1403p.ON_ALWAYS_FLASH;
        }
        if (iIntValue != 4) {
            return iIntValue != 5 ? EnumC1403p.UNKNOWN : EnumC1403p.ON_EXTERNAL_FLASH;
        }
        return EnumC1403p.ON_AUTO_FLASH_REDEYE;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: g */
    public EnumC1415s mo3171g() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC1415s.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC1415s.INACTIVE;
            case 1:
            case 3:
                return EnumC1415s.SCANNING;
            case 2:
                return EnumC1415s.PASSIVE_FOCUSED;
            case 4:
                return EnumC1415s.LOCKED_FOCUSED;
            case 5:
                return EnumC1415s.LOCKED_NOT_FOCUSED;
            case 6:
                return EnumC1415s.PASSIVE_NOT_FOCUSED;
            default:
                C20303h1.m95786c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                return EnumC1415s.UNKNOWN;
        }
    }

    @Override // p022b0.InterfaceC1431w
    public long getTimestamp() {
        return this.f2932c;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: h */
    public EnumC1423u mo3172h() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC1423u.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1423u.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC1423u.METERING;
        }
        if (iIntValue == 2) {
            return EnumC1423u.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC1423u.LOCKED;
        }
        C20303h1.m95786c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
        return EnumC1423u.UNKNOWN;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: i */
    public EnumC1411r mo3173i() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return EnumC1411r.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return EnumC1411r.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return EnumC1411r.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                C20303h1.m95786c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
                return EnumC1411r.UNKNOWN;
            }
        }
        return EnumC1411r.OFF;
    }

    @Override // p022b0.InterfaceC1431w
    /* JADX INFO: renamed from: j */
    public EnumC1407q mo3174j() {
        Integer num = (Integer) this.f2930a.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return EnumC1407q.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC1407q.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC1407q.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC1407q.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC1407q.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                C20303h1.m95786c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
                return EnumC1407q.UNKNOWN;
            }
        }
        return EnumC1407q.SEARCHING;
    }
}
