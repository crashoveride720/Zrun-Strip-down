package p615s;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import p742y.C20303h1;

/* JADX INFO: renamed from: s.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C18308v0 implements C18304t0.a {

    /* JADX INFO: renamed from: a */
    public final StreamConfigurationMap f93513a;

    /* JADX INFO: renamed from: s.v0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Size[] m88890a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    public C18308v0(StreamConfigurationMap streamConfigurationMap) {
        this.f93513a = streamConfigurationMap;
    }

    @Override // p615s.C18304t0.a
    /* JADX INFO: renamed from: a */
    public StreamConfigurationMap mo88886a() {
        return this.f93513a;
    }

    @Override // p615s.C18304t0.a
    /* JADX INFO: renamed from: c */
    public int[] mo88888c() {
        try {
            return this.f93513a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            C20303h1.m95796m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }

    @Override // p615s.C18304t0.a
    /* JADX INFO: renamed from: d */
    public Size[] mo88889d(int i10) {
        return a.m88890a(this.f93513a, i10);
    }
}
