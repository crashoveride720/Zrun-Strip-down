package p742y;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: y.k */
/* JADX INFO: loaded from: classes.dex */
public final class C20313k extends C20308i2.h {

    /* JADX INFO: renamed from: a */
    public final Rect f100205a;

    /* JADX INFO: renamed from: b */
    public final int f100206b;

    /* JADX INFO: renamed from: c */
    public final int f100207c;

    /* JADX INFO: renamed from: d */
    public final boolean f100208d;

    /* JADX INFO: renamed from: e */
    public final Matrix f100209e;

    /* JADX INFO: renamed from: f */
    public final boolean f100210f;

    public C20313k(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            C3582i.m15514a("Null getCropRect");
            throw null;
        }
        this.f100205a = rect;
        this.f100206b = i10;
        this.f100207c = i11;
        this.f100208d = z10;
        if (matrix == null) {
            C3582i.m15514a("Null getSensorToBufferTransform");
            throw null;
        }
        this.f100209e = matrix;
        this.f100210f = z11;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: a */
    public Rect mo95829a() {
        return this.f100205a;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: b */
    public int mo95830b() {
        return this.f100206b;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: c */
    public Matrix mo95831c() {
        return this.f100209e;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: d */
    public int mo95832d() {
        return this.f100207c;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: e */
    public boolean mo95833e() {
        return this.f100208d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C20308i2.h) {
            C20308i2.h hVar = (C20308i2.h) obj;
            if (this.f100205a.equals(hVar.mo95829a()) && this.f100206b == hVar.mo95830b() && this.f100207c == hVar.mo95832d() && this.f100208d == hVar.mo95833e() && this.f100209e.equals(hVar.mo95831c()) && this.f100210f == hVar.mo95834f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p742y.C20308i2.h
    /* JADX INFO: renamed from: f */
    public boolean mo95834f() {
        return this.f100210f;
    }

    public int hashCode() {
        return ((((((((((this.f100205a.hashCode() ^ 1000003) * 1000003) ^ this.f100206b) * 1000003) ^ this.f100207c) * 1000003) ^ (this.f100208d ? 1231 : 1237)) * 1000003) ^ this.f100209e.hashCode()) * 1000003) ^ (this.f100210f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f100205a + ", getRotationDegrees=" + this.f100206b + ", getTargetRotation=" + this.f100207c + ", hasCameraTransform=" + this.f100208d + ", getSensorToBufferTransform=" + this.f100209e + ", isMirroring=" + this.f100210f + "}";
    }
}
