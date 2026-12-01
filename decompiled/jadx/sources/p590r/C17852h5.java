package p590r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.C0668e;
import androidx.camera.core.C0669f;
import androidx.camera.core.InterfaceC0667d;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1393m1;
import p022b0.C1398n2;
import p022b0.InterfaceC1389l1;
import p038c0.C2070d;
import p270d0.C12936a;
import p341g0.C13805a;
import p401j0.C14714e;
import p401j0.InterfaceC14712c;
import p518og.InterfaceFutureC16850n;
import p615s.C18268b0;
import p644u.C18916c;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.h5 */
/* JADX INFO: loaded from: classes.dex */
public final class C17852h5 implements InterfaceC17824d5 {

    /* JADX INFO: renamed from: a */
    public final C18268b0 f91797a;

    /* JADX INFO: renamed from: b */
    public final C14714e f91798b;

    /* JADX INFO: renamed from: c */
    public boolean f91799c = false;

    /* JADX INFO: renamed from: d */
    public boolean f91800d = false;

    /* JADX INFO: renamed from: e */
    public boolean f91801e;

    /* JADX INFO: renamed from: f */
    public boolean f91802f;

    /* JADX INFO: renamed from: g */
    public C0669f f91803g;

    /* JADX INFO: renamed from: h */
    public AbstractC1391m f91804h;

    /* JADX INFO: renamed from: i */
    public AbstractC1440y0 f91805i;

    /* JADX INFO: renamed from: j */
    public ImageWriter f91806j;

    /* JADX INFO: renamed from: r.h5$a */
    public class a extends CameraCaptureSession.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                C17852h5.this.f91806j = C13805a.m73265c(inputSurface, 1);
            }
        }
    }

    public C17852h5(C18268b0 c18268b0) {
        this.f91801e = false;
        this.f91802f = false;
        this.f91797a = c18268b0;
        this.f91801e = C17859i5.m87303a(c18268b0, 4);
        this.f91802f = C18916c.m91908b(ZslDisablerQuirk.class) != null;
        this.f91798b = new C14714e(3, new InterfaceC14712c() { // from class: r.e5
            @Override // p401j0.InterfaceC14712c
            /* JADX INFO: renamed from: a */
            public final void mo76414a(Object obj) {
                ((InterfaceC0667d) obj).close();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m87262h(C17852h5 c17852h5, InterfaceC1389l1 interfaceC1389l1) {
        c17852h5.getClass();
        try {
            InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
            if (interfaceC0667dMo51a != null) {
                c17852h5.f91798b.m76418d(interfaceC0667dMo51a);
            }
        } catch (IllegalStateException e10) {
            C20303h1.m95786c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: a */
    public void mo87154a(C1398n2.b bVar) {
        m87264j();
        if (this.f91799c) {
            bVar.m7470x(1);
            return;
        }
        if (this.f91802f) {
            bVar.m7470x(1);
            return;
        }
        Map<Integer, Size> mapM87265k = m87265k(this.f91797a);
        if (!this.f91801e || mapM87265k.isEmpty() || !mapM87265k.containsKey(34) || !m87266l(this.f91797a, 34)) {
            bVar.m7470x(1);
            return;
        }
        Size size = mapM87265k.get(34);
        C0668e c0668e = new C0668e(size.getWidth(), size.getHeight(), 34, 9);
        this.f91804h = c0668e.m3104m();
        this.f91803g = new C0669f(c0668e);
        c0668e.mo54e(new InterfaceC1389l1.a() { // from class: r.f5
            @Override // p022b0.InterfaceC1389l1.a
            /* JADX INFO: renamed from: a */
            public final void mo47a(InterfaceC1389l1 interfaceC1389l1) {
                C17852h5.m87262h(this.f91743a, interfaceC1389l1);
            }
        }, C12936a.m69826c());
        C1393m1 c1393m1 = new C1393m1(this.f91803g.getSurface(), new Size(this.f91803g.getWidth(), this.f91803g.getHeight()), 34);
        this.f91805i = c1393m1;
        C0669f c0669f = this.f91803g;
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM7638k = c1393m1.m7638k();
        Objects.requireNonNull(c0669f);
        interfaceFutureC16850nM7638k.mo245e(new RunnableC17845g5(c0669f), C12936a.m69827d());
        bVar.m7459l(this.f91805i);
        bVar.m7452e(this.f91804h);
        bVar.m7458k(new a());
        bVar.m7467u(new InputConfiguration(this.f91803g.getWidth(), this.f91803g.getHeight(), this.f91803g.mo52c()));
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: b */
    public boolean mo87155b() {
        return this.f91799c;
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: c */
    public void mo87156c(boolean z10) {
        this.f91800d = z10;
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: d */
    public void mo87157d(boolean z10) {
        this.f91799c = z10;
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: e */
    public InterfaceC0667d mo87158e() {
        try {
            return this.f91798b.m76396a();
        } catch (NoSuchElementException unused) {
            C20303h1.m95786c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: f */
    public boolean mo87159f(InterfaceC0667d interfaceC0667d) {
        Image image = interfaceC0667d.getImage();
        ImageWriter imageWriter = this.f91806j;
        if (imageWriter != null && image != null) {
            try {
                C13805a.m73266d(imageWriter, image);
                return true;
            } catch (IllegalStateException e10) {
                C20303h1.m95786c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    @Override // p590r.InterfaceC17824d5
    /* JADX INFO: renamed from: g */
    public boolean mo87160g() {
        return this.f91800d;
    }

    /* JADX INFO: renamed from: j */
    public final void m87264j() {
        C14714e c14714e = this.f91798b;
        while (!c14714e.m76398c()) {
            c14714e.m76396a().close();
        }
        AbstractC1440y0 abstractC1440y0 = this.f91805i;
        if (abstractC1440y0 != null) {
            C0669f c0669f = this.f91803g;
            if (c0669f != null) {
                abstractC1440y0.m7638k().mo245e(new RunnableC17845g5(c0669f), C12936a.m69827d());
                this.f91803g = null;
            }
            abstractC1440y0.mo7631d();
            this.f91805i = null;
        }
        ImageWriter imageWriter = this.f91806j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f91806j = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Map<Integer, Size> m87265k(C18268b0 c18268b0) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) c18268b0.m88811a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            C20303h1.m95786c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new C2070d(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m87266l(C18268b0 c18268b0, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c18268b0.m88811a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }
}
