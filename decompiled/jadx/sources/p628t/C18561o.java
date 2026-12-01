package p628t;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import p630t1.C18595i;

/* JADX INFO: renamed from: t.o */
/* JADX INFO: loaded from: classes.dex */
public class C18561o extends C18560n {
    public C18561o(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    /* JADX INFO: renamed from: k */
    public static C18561o m89964k(OutputConfiguration outputConfiguration) {
        return new C18561o(outputConfiguration);
    }

    @Override // p628t.C18562p, p628t.C18557k.a
    /* JADX INFO: renamed from: a */
    public void mo89954a(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) mo89961h()).setStreamUseCase(j10);
    }

    @Override // p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo89955b(Surface surface) {
        super.mo89955b(surface);
    }

    @Override // p628t.C18560n, p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: c */
    public void mo89956c(long j10) {
        ((OutputConfiguration) mo89961h()).setDynamicRangeProfile(j10);
    }

    @Override // p628t.C18560n, p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo89957d(String str) {
        super.mo89957d(str);
    }

    @Override // p628t.C18560n, p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ String mo89958e() {
        return super.mo89958e();
    }

    @Override // p628t.C18562p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ void mo89959f() {
        super.mo89959f();
    }

    @Override // p628t.C18562p, p628t.C18557k.a
    /* JADX INFO: renamed from: g */
    public void mo89960g(int i10) {
        ((OutputConfiguration) mo89961h()).setMirrorMode(i10);
    }

    @Override // p628t.C18558l, p628t.C18557k.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // p628t.C18560n, p628t.C18559m, p628t.C18558l, p628t.C18557k.a
    /* JADX INFO: renamed from: h */
    public Object mo89961h() {
        C18595i.m90001a(this.f94359a instanceof OutputConfiguration);
        return this.f94359a;
    }

    @Override // p628t.C18562p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public C18561o(Object obj) {
        super(obj);
    }
}
