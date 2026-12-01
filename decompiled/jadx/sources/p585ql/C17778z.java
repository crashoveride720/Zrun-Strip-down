package p585ql;

import bo.InterfaceC2014e;
import com.baidu.entity.p068pb.PoiResult;
import kotlin.jvm.internal.C15526s;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;

/* JADX INFO: renamed from: ql.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C17778z {

    /* JADX INFO: renamed from: b */
    public static volatile boolean f91520b;

    /* JADX INFO: renamed from: a */
    public static final C17778z f91519a = new C17778z();

    /* JADX INFO: renamed from: c */
    public static volatile String f91521c = "";

    /* JADX INFO: renamed from: ql.z$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.BleUpgradeChannel", m71961f = "BleUpgradeChannel.kt", m71962l = {PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER}, m71963m = "acquireWithRetry")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f91522h;

        /* JADX INFO: renamed from: i */
        public int f91523i;

        /* JADX INFO: renamed from: j */
        public int f91524j;

        /* JADX INFO: renamed from: k */
        public int f91525k;

        /* JADX INFO: renamed from: l */
        public int f91526l;

        /* JADX INFO: renamed from: m */
        public long f91527m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f91528n;

        /* JADX INFO: renamed from: p */
        public int f91530p;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f91528n = obj;
            this.f91530p |= Integer.MIN_VALUE;
            return C17778z.this.m86990a(null, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m86989b(C17778z c17778z, String str, int i10, long j10, InterfaceC2014e interfaceC2014e, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 12;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            j10 = 5000;
        }
        return c17778z.m86990a(str, i12, j10, interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:23:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m86990a(java.lang.String r8, int r9, long r10, bo.InterfaceC2014e<? super java.lang.Boolean> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof p585ql.C17778z.a
            if (r0 == 0) goto L13
            r0 = r12
            ql.z$a r0 = (p585ql.C17778z.a) r0
            int r1 = r0.f91530p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f91530p = r1
            goto L18
        L13:
            ql.z$a r0 = new ql.z$a
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f91528n
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f91530p
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 != r4) goto L38
            int r8 = r0.f91524j
            long r9 = r0.f91527m
            int r11 = r0.f91523i
            java.lang.Object r2 = r0.f91522h
            java.lang.String r2 = (java.lang.String) r2
            p739xn.C20234p.m95621b(r12)
            r5 = r9
            r10 = r11
            r11 = r5
            r9 = r2
            goto L6a
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r8)
            r8 = 0
            return r8
        L3f:
            p739xn.C20234p.m95621b(r12)
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r3
        L46:
            if (r8 >= r10) goto L6c
            ql.z r2 = p585ql.C17778z.f91519a
            boolean r2 = r2.m86992d(r9)
            if (r2 == 0) goto L55
            java.lang.Boolean r8 = p314eo.C13431b.m71954a(r4)
            return r8
        L55:
            r0.f91522h = r9
            r0.f91523i = r10
            r0.f91527m = r11
            r0.f91524j = r8
            r0.f91525k = r8
            r0.f91526l = r3
            r0.f91530p = r4
            java.lang.Object r2 = p766yo.C20917x0.m98062a(r11, r0)
            if (r2 != r1) goto L6a
            return r1
        L6a:
            int r8 = r8 + r4
            goto L46
        L6c:
            lq.a$a r8 = p467lq.C15836a.f84054a
            java.lang.String r10 = "BleUpgradeChannel"
            lq.a$b r8 = r8.m80962q(r10)
            java.lang.String r10 = p585ql.C17778z.f91521c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "通道排队超时放弃: "
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r9 = "(被 "
            r11.append(r9)
            r11.append(r10)
            java.lang.String r9 = " 占用)"
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r8.mo80959n(r9, r10)
            java.lang.Boolean r8 = p314eo.C13431b.m71954a(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p585ql.C17778z.m86990a(java.lang.String, int, long, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m86991c(String str) {
        str.getClass();
        if (f91520b && C15526s.m79938b(f91521c, str)) {
            f91520b = false;
            C15836a.f84054a.m80962q("BleUpgradeChannel").mo80953a("通道释放: " + str, new Object[0]);
            f91521c = "";
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m86992d(String str) {
        str.getClass();
        if (!f91520b) {
            f91520b = true;
            f91521c = str;
            C15836a.f84054a.m80962q("BleUpgradeChannel").mo80953a("通道占用: " + str, new Object[0]);
            return true;
        }
        C15836a.f84054a.m80962q("BleUpgradeChannel").mo80953a("通道忙(" + f91521c + ")，" + str + " 等待", new Object[0]);
        return false;
    }
}
