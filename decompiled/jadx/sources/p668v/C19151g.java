package p668v;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import java.nio.BufferUnderflowException;
import p644u.C18916c;
import p742y.C20303h1;

/* JADX INFO: renamed from: v.g */
/* JADX INFO: loaded from: classes.dex */
public final class C19151g {
    /* JADX INFO: renamed from: a */
    public static boolean m92632a(InterfaceC19147c interfaceC19147c) {
        return m92633b(false, interfaceC19147c);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m92633b(boolean z10, InterfaceC19147c interfaceC19147c) {
        Boolean bool;
        try {
            bool = (Boolean) interfaceC19147c.mo87453a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e10) {
            if (C18916c.m91908b(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                C20303h1.m95784a("FlashAvailability", String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)));
            } else {
                C20303h1.m95787d("FlashAvailability", String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)), e10);
            }
            if (z10) {
                throw e10;
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            C20303h1.m95795l("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
