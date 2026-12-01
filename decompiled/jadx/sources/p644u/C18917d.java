package p644u;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayList;
import java.util.List;
import p022b0.C1361e2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: renamed from: u.d */
/* JADX INFO: loaded from: classes.dex */
public class C18917d {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC1356d2> m91910a(C1361e2 c1361e2) {
        ArrayList arrayList = new ArrayList();
        if (c1361e2.m7268a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.m2935c())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (c1361e2.m7268a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.m2904e())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        if (c1361e2.m7268a(Nexus4AndroidLTargetAspectRatioQuirk.class, Nexus4AndroidLTargetAspectRatioQuirk.m2958d())) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (c1361e2.m7268a(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.m2895p())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (c1361e2.m7268a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.m2888c())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (c1361e2.m7268a(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.m2963c())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (c1361e2.m7268a(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.m2975c())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (c1361e2.m7268a(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.m2913h())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (c1361e2.m7268a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.m2919d())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (c1361e2.m7268a(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.m2972d())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (c1361e2.m7268a(TextureViewIsClosedQuirk.class, TextureViewIsClosedQuirk.m2978c())) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (c1361e2.m7268a(CaptureSessionOnClosedNotCalledQuirk.class, CaptureSessionOnClosedNotCalledQuirk.m2884c())) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (c1361e2.m7268a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.m2985c())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (c1361e2.m7268a(ZslDisablerQuirk.class, ZslDisablerQuirk.m2996f())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (c1361e2.m7268a(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.m2907f())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (c1361e2.m7268a(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.m2952p())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (c1361e2.m7268a(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.m2960c())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (c1361e2.m7268a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.m2973d())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (c1361e2.m7268a(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.m2885c())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}
