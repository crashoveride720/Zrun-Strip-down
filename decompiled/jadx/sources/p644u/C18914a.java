package p644u;

import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import java.util.ArrayList;
import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1374h2;
import p615s.C18268b0;
import p742y.C20303h1;

/* JADX INFO: renamed from: u.a */
/* JADX INFO: loaded from: classes.dex */
public class C18914a {
    /* JADX INFO: renamed from: a */
    public static C1374h2 m91906a(String str, C18268b0 c18268b0) {
        C1361e2 c1361e2M7288a = C1366f2.m7287b().m7288a();
        ArrayList arrayList = new ArrayList();
        if (c1361e2M7288a.m7268a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.m2873e(c18268b0))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(c18268b0));
        }
        if (c1361e2M7288a.m7268a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.m2878d(c18268b0))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (c1361e2M7288a.m7268a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.m2954c(c18268b0))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (c1361e2M7288a.m7268a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.m2953c(c18268b0))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (c1361e2M7288a.m7268a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.m2880c(c18268b0))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(c18268b0));
        }
        if (c1361e2M7288a.m7268a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.m2883c(c18268b0))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (c1361e2M7288a.m7268a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.m2955c(c18268b0))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (c1361e2M7288a.m7268a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.m2957d(c18268b0))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.m2936c(c18268b0))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (c1361e2M7288a.m7268a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.m2881c(c18268b0))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (c1361e2M7288a.m7268a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.m2992i(c18268b0))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (c1361e2M7288a.m7268a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.m2921d(c18268b0))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (c1361e2M7288a.m7268a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.m2877c(c18268b0))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (c1361e2M7288a.m7268a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.m2887c(c18268b0))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (c1361e2M7288a.m7268a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.m2962c(c18268b0))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (c1361e2M7288a.m7268a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.m2886c(c18268b0))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.m2934c(c18268b0))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.m2937c(c18268b0))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.m2922c(c18268b0))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (c1361e2M7288a.m7268a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.m2938c(c18268b0))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (c1361e2M7288a.m7268a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.m2983h(c18268b0))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(c18268b0));
        }
        if (c1361e2M7288a.m7268a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.m2970i())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (c1361e2M7288a.m7268a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.m2961c())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.m2933j())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (c1361e2M7288a.m7268a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.m2977d(c18268b0))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (c1361e2M7288a.m7268a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.m2925e())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (c1361e2M7288a.m7268a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.m2871d())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        C1374h2 c1374h2 = new C1374h2(arrayList);
        C20303h1.m95784a("CameraQuirks", "camera2 CameraQuirks = " + C1374h2.m7332d(c1374h2));
        return c1374h2;
    }
}
