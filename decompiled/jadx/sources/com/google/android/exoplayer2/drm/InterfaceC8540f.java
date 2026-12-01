package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.google.android.exoplayer2.drm.InterfaceC8540f;
import p640tb.C18822o1;
import p655ub.C19027o1;
import p727xb.C20131x;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.f */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8540f {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8540f f41848a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final InterfaceC8540f f41849b;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.f$a */
    public class a implements InterfaceC8540f {
        @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
        /* JADX INFO: renamed from: c */
        public void mo45136c(Looper looper, C19027o1 c19027o1) {
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
        /* JADX INFO: renamed from: d */
        public InterfaceC8538d mo45137d(InterfaceC8539e.a aVar, C18822o1 c18822o1) {
            if (c18822o1.f95617o == null) {
                return null;
            }
            return new C8543i(new InterfaceC8538d.a(new C20131x(1), ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS));
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
        /* JADX INFO: renamed from: e */
        public int mo45138e(C18822o1 c18822o1) {
            return c18822o1.f95617o != null ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.f$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f41850a = new b() { // from class: xb.p
            @Override // com.google.android.exoplayer2.drm.InterfaceC8540f.b
            public final void release() {
                InterfaceC8540f.b.m45180a();
            }
        };

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m45180a() {
        }

        void release();
    }

    static {
        a aVar = new a();
        f41848a = aVar;
        f41849b = aVar;
    }

    /* JADX INFO: renamed from: a */
    default void mo45134a() {
    }

    /* JADX INFO: renamed from: b */
    default b mo45135b(InterfaceC8539e.a aVar, C18822o1 c18822o1) {
        return b.f41850a;
    }

    /* JADX INFO: renamed from: c */
    void mo45136c(Looper looper, C19027o1 c19027o1);

    /* JADX INFO: renamed from: d */
    InterfaceC8538d mo45137d(InterfaceC8539e.a aVar, C18822o1 c18822o1);

    /* JADX INFO: renamed from: e */
    int mo45138e(C18822o1 c18822o1);

    default void release() {
    }
}
