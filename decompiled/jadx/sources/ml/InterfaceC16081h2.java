package ml;

import bo.InterfaceC2014e;
import java.util.List;
import nl.C16514m;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ml.h2 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16081h2 {

    /* JADX INFO: renamed from: ml.h2$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.DrinkRemindDao", m71961f = "DrinkRemindDao.kt", m71962l = {28, 30}, m71963m = "upsertAll$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f84931h;

        /* JADX INFO: renamed from: i */
        public Object f84932i;

        /* JADX INFO: renamed from: j */
        public Object f84933j;

        /* JADX INFO: renamed from: k */
        public Object f84934k;

        /* JADX INFO: renamed from: l */
        public Object f84935l;

        /* JADX INFO: renamed from: m */
        public Object f84936m;

        /* JADX INFO: renamed from: n */
        public int f84937n;

        /* JADX INFO: renamed from: o */
        public int f84938o;

        /* JADX INFO: renamed from: p */
        public int f84939p;

        /* JADX INFO: renamed from: q */
        public /* synthetic */ Object f84940q;

        /* JADX INFO: renamed from: s */
        public int f84942s;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f84940q = obj;
            this.f84942s |= Integer.MIN_VALUE;
            return InterfaceC16081h2.m81860e(InterfaceC16081h2.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e7 -> B:29:0x00eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00f1 -> B:17:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: e */
    static /* synthetic */ java.lang.Object m81860e(ml.InterfaceC16081h2 r13, java.util.List<nl.C16514m> r14, bo.InterfaceC2014e<? super p739xn.C20221e0> r15) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml.InterfaceC16081h2.m81860e(ml.h2, java.util.List, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: a */
    default Object mo81861a(List<C16514m> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m81860e(this, list, interfaceC2014e);
    }

    /* JADX INFO: renamed from: b */
    Object mo81862b(InterfaceC2014e<? super List<C16514m>> interfaceC2014e);

    /* JADX INFO: renamed from: c */
    Object mo81863c(C16514m c16514m, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: d */
    Object mo81864d(C16514m c16514m, InterfaceC2014e<? super Integer> interfaceC2014e);
}
