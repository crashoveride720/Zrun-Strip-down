package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.List;
import kotlin.jvm.internal.C15526s;
import p666uo.C19138v;
import p765yn.C20771a0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.al */
/* JADX INFO: loaded from: classes3.dex */
public final class C8359al extends AbstractC8381bf {

    /* JADX INFO: renamed from: a */
    public static final a f40529a = new a(0);
    private static final long serialVersionUID = 524928276700576863L;

    /* JADX INFO: renamed from: c */
    private final List<C8382bg> f40530c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8359al(List<C8382bg> list) {
        super((byte) 0);
        list.getClass();
        this.f40530c = list;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    /* JADX INFO: renamed from: a */
    public String mo44219a() {
        return ((C8382bg) C20771a0.m97532X(mo44221c())).m44403c();
    }

    /* JADX INFO: renamed from: b */
    public String m44220b() {
        C8382bg c8382bg = (C8382bg) C20771a0.m97532X(mo44221c());
        C8386bk c8386bk = (C8386bk) C19138v.m92594B(c8382bg.m44402b());
        if (c8386bk == null) {
            return c8382bg.f40769c.f40787b;
        }
        return c8386bk.f40804a.m44410a() + "." + c8386bk.m44417c();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    /* JADX INFO: renamed from: c */
    public List<C8382bg> mo44221c() {
        return this.f40530c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C8359al) && C15526s.m79938b(mo44221c(), ((C8359al) obj).mo44221c());
        }
        return true;
    }

    public int hashCode() {
        List<C8382bg> listMo44221c = mo44221c();
        if (listMo44221c != null) {
            return listMo44221c.hashCode();
        }
        return 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.al$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
