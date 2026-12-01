package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8391bp {

    /* JADX INFO: renamed from: b */
    public static final a f40826b = a.f40827a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f40827a = new a();

        /* JADX INFO: renamed from: b */
        private static final InterfaceC8391bp f40828b = C21554a.f40829a;

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$a$a, reason: collision with other inner class name */
        public static final class C21554a implements InterfaceC8391bp {

            /* JADX INFO: renamed from: a */
            public static final C21554a f40829a = new C21554a();

            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8391bp
            /* JADX INFO: renamed from: a */
            public final void mo44113a(b bVar) {
                bVar.getClass();
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$b */
    public enum b {
        PARSING_HEAP_DUMP,
        EXTRACTING_METADATA,
        FINDING_RETAINED_OBJECTS,
        FINDING_PATHS_TO_RETAINED_OBJECTS,
        FINDING_DOMINATORS,
        INSPECTING_OBJECTS,
        COMPUTING_NATIVE_RETAINED_SIZE,
        COMPUTING_RETAINED_SIZE,
        BUILDING_LEAK_TRACES,
        REPORTING_HEAP_ANALYSIS
    }

    /* JADX INFO: renamed from: a */
    void mo44113a(b bVar);
}
