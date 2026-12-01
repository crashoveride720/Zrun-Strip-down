package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import java.util.Set;
import p022b0.AbstractC1400o0;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1359e0;
import p022b0.InterfaceC1362e3;
import p590r.C17835f2;
import p590r.C17869k2;
import p590r.C17944x;
import p742y.C20278b0;
import p742y.C20295f1;
import p742y.C20345u;
import p742y.C20351w;

/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements C20278b0.b {
        @Override // p742y.C20278b0.b
        public C20278b0 getCameraXConfig() {
            return Camera2Config.m2869c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC1362e3 m2867a(Context context) {
        return new C17869k2(context);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1354d0 m2868b(Context context, Object obj, Set set) throws C20295f1 {
        try {
            return new C17835f2(context, obj, set);
        } catch (C20351w e10) {
            throw new C20295f1(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C20278b0 m2869c() {
        InterfaceC1359e0.a aVar = new InterfaceC1359e0.a() { // from class: p.a
            @Override // p022b0.InterfaceC1359e0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC1359e0 mo7266a(Context context, AbstractC1400o0 abstractC1400o0, C20345u c20345u, long j10) {
                return new C17944x(context, abstractC1400o0, c20345u, j10);
            }
        };
        InterfaceC1354d0.a aVar2 = new InterfaceC1354d0.a() { // from class: p.b
            @Override // p022b0.InterfaceC1354d0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC1354d0 mo7247a(Context context, Object obj, Set set) {
                return Camera2Config.m2868b(context, obj, set);
            }
        };
        return new C20278b0.a().m95741c(aVar).m95742d(aVar2).m95745g(new InterfaceC1362e3.c() { // from class: p.c
            @Override // p022b0.InterfaceC1362e3.c
            /* JADX INFO: renamed from: a */
            public final InterfaceC1362e3 mo7275a(Context context) {
                return Camera2Config.m2867a(context);
            }
        }).m95739a();
    }
}
