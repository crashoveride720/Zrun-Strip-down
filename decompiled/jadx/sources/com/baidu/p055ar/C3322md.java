package com.baidu.p055ar;

import android.app.Activity;
import android.util.Log;
import com.baidu.p055ar.arrender.Texture;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.Camera;
import com.google.ar.core.CameraIntrinsics;
import com.google.ar.core.Config;
import com.google.ar.core.Session;
import com.google.ar.core.TrackingState;
import com.google.ar.core.exceptions.CameraNotAvailableException;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.md */
/* JADX INFO: loaded from: classes.dex */
public class C3322md extends AbstractC3321mc {

    /* JADX INFO: renamed from: Fm */
    private Activity f15709Fm;
    private Session session;

    /* JADX INFO: renamed from: com.baidu.ar.md$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: Fn */
        static final /* synthetic */ int[] f15710Fn;

        static {
            int[] iArr = new int[ArCoreApk.InstallStatus.values().length];
            f15710Fn = iArr;
            try {
                iArr[ArCoreApk.InstallStatus.INSTALL_REQUESTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15710Fn[ArCoreApk.InstallStatus.INSTALLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C3322md(Activity activity) {
        this.f15709Fm = activity;
    }

    /* JADX INFO: renamed from: ai */
    private void m14690ai(boolean z10) {
        Config config = this.session.getConfig();
        config.setFocusMode(z10 ? Config.FocusMode.AUTO : Config.FocusMode.FIXED);
        this.session.configure(config);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:16:0x002c, B:18:0x0031, B:20:0x0045), top: B:30:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0045 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:16:0x002c, B:18:0x0031, B:20:0x0045), top: B:30:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[RETURN] */
    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ah */
    public boolean mo14687ah(boolean z10) {
        String str;
        ArCoreApk.Availability availabilityCheckAvailability = ArCoreApk.getInstance().checkAvailability(this.f15709Fm);
        try {
            if (availabilityCheckAvailability == ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD) {
                str = "SUPPORTED_APK_TOO_OLD";
            } else if (availabilityCheckAvailability == ArCoreApk.Availability.SUPPORTED_INSTALLED) {
                str = "SUPPORTED_INSTALLED";
            } else {
                if (availabilityCheckAvailability != ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED) {
                    if (availabilityCheckAvailability == ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE) {
                        str = "UNSUPPORTED_DEVICE_NOT_CAPABLE";
                    }
                    if (this.session == null) {
                        if (AnonymousClass1.f15710Fn[ArCoreApk.getInstance().requestInstall(this.f15709Fm, false).ordinal()] != 1) {
                            return false;
                        }
                        this.session = new Session(this.f15709Fm);
                        m14690ai(z10);
                    }
                    return true;
                }
                str = "SUPPORTED_NOT_INSTALLED";
            }
            if (this.session == null) {
                if (AnonymousClass1.f15710Fn[ArCoreApk.getInstance().requestInstall(this.f15709Fm, false).ordinal()] != 1) {
                    return false;
                }
                this.session = new Session(this.f15709Fm);
                m14690ai(z10);
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Session session = this.session;
            if (session != null) {
                session.close();
                this.session = null;
            }
            return false;
        }
        Log.e("ARCoreAbility", str);
    }

    @Override // com.baidu.p055ar.InterfaceC3338mt
    /* JADX INFO: renamed from: b */
    public void mo14691b(Texture texture) {
        Session session = this.session;
        if (session == null || texture == null) {
            return;
        }
        session.setCameraTextureName(texture.getId());
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ij */
    public boolean mo14688ij() {
        Session session = this.session;
        if (session == null) {
            return true;
        }
        try {
            session.resume();
            return true;
        } catch (CameraNotAvailableException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    /* JADX INFO: renamed from: ik */
    public void mo14689ik() {
        super.mo14689ik();
        Session session = this.session;
        if (session == null) {
            return;
        }
        try {
            Camera camera = session.update().getCamera();
            CameraIntrinsics imageIntrinsics = camera.getImageIntrinsics();
            float[] principalPoint = imageIntrinsics.getPrincipalPoint();
            float[] focalLength = imageIntrinsics.getFocalLength();
            float[] fArr = {focalLength[0], LlmConfig.TEMPERATURE_MIN, principalPoint[0], LlmConfig.TEMPERATURE_MIN, focalLength[1], principalPoint[1], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
            float[] fArr2 = new float[16];
            camera.getPose().toMatrix(fArr2, 0);
            float fAtan = (float) (((Math.atan(principalPoint[0] / focalLength[0]) * 2.0d) / 3.141592653589793d) * 180.0d);
            int i10 = camera.getTrackingState() == TrackingState.TRACKING ? 0 : 1;
            float[] fArr3 = {fArr2[0], fArr2[r12], fArr2[8], fArr2[1], fArr2[5], fArr2[9], fArr2[2], fArr2[6], fArr2[10], fArr2[12], fArr2[13], fArr2[14]};
            AbstractC3321mc.a aVar = this.f15708Fl;
            if (aVar != null) {
                aVar.mo12810a(i10, fArr, fAtan, fArr3, fArr2);
            }
        } catch (Exception e10) {
            Log.e("ARCoreAbility", "onFrameUpdate: arcore update error.");
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    public boolean pause() {
        Session session = this.session;
        if (session != null) {
            session.pause();
        }
        return super.pause();
    }

    @Override // com.baidu.p055ar.AbstractC3321mc
    public void release() {
        this.f15708Fl = null;
        Session session = this.session;
        if (session != null) {
            session.close();
            this.session = null;
        }
    }
}
