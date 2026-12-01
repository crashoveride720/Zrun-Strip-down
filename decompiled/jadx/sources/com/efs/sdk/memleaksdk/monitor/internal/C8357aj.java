package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj */
/* JADX INFO: loaded from: classes3.dex */
public final class C8357aj {

    /* JADX INFO: renamed from: c */
    public static final a f40387c = new a(0);

    /* JADX INFO: renamed from: a */
    final String f40388a;

    /* JADX INFO: renamed from: b */
    final int f40389b;

    public C8357aj(String str, int i10) {
        str.getClass();
        this.f40388a = str;
        this.f40389b = i10;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj$a */
    public static final class a {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj$a$a, reason: collision with other inner class name */
        public static final class C21546a extends AbstractC15528u implements InterfaceC16556a<C8357aj> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC8368au f40390a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21546a(InterfaceC8368au interfaceC8368au) {
                super(0);
                this.f40390a = interfaceC8368au;
            }

            @Override // no.InterfaceC16556a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C8357aj invoke() {
                AbstractC8369av.b bVarMo44247a = this.f40390a.mo44247a("android.os.Build");
                bVarMo44247a.getClass();
                AbstractC8369av.b bVarMo44247a2 = this.f40390a.mo44247a("android.os.Build$VERSION");
                bVarMo44247a2.getClass();
                C8367at c8367atM44263b = bVarMo44247a.m44263b("MANUFACTURER");
                c8367atM44263b.getClass();
                String strM44307g = c8367atM44263b.f40591c.m44307g();
                strM44307g.getClass();
                C8367at c8367atM44263b2 = bVarMo44247a2.m44263b("SDK_INT");
                c8367atM44263b2.getClass();
                Integer numM44302b = c8367atM44263b2.f40591c.m44302b();
                numM44302b.getClass();
                return new C8357aj(strM44307g, numM44302b.intValue());
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C8357aj m44135a(InterfaceC8368au interfaceC8368au) {
            interfaceC8368au.getClass();
            return (C8357aj) interfaceC8368au.mo44249b().m44226a(C8357aj.class.getName(), new C21546a(interfaceC8368au));
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
