package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bm */
/* JADX INFO: loaded from: classes3.dex */
public final class C8388bm extends AbstractC8381bf {

    /* JADX INFO: renamed from: a */
    public static final a f40815a = new a(0);
    private static final long serialVersionUID = 3943636164568681903L;

    /* JADX INFO: renamed from: c */
    private final List<C8382bg> f40816c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8399bx f40817d;

    /* JADX INFO: renamed from: e */
    private final String f40818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8388bm(List<C8382bg> list, AbstractC8399bx abstractC8399bx, String str) {
        super((byte) 0);
        list.getClass();
        abstractC8399bx.getClass();
        str.getClass();
        this.f40816c = list;
        this.f40817d = abstractC8399bx;
        this.f40818e = str;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    /* JADX INFO: renamed from: a */
    public String mo44219a() {
        return C8422ct.m44533a(this.f40817d.toString());
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    /* JADX INFO: renamed from: c */
    public List<C8382bg> mo44221c() {
        return this.f40816c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8388bm)) {
            return false;
        }
        C8388bm c8388bm = (C8388bm) obj;
        return C15526s.m79938b(mo44221c(), c8388bm.mo44221c()) && C15526s.m79938b(this.f40817d, c8388bm.f40817d) && C15526s.m79938b(this.f40818e, c8388bm.f40818e);
    }

    public int hashCode() {
        List<C8382bg> listMo44221c = mo44221c();
        int iHashCode = (listMo44221c != null ? listMo44221c.hashCode() : 0) * 31;
        AbstractC8399bx abstractC8399bx = this.f40817d;
        int iHashCode2 = (iHashCode + (abstractC8399bx != null ? abstractC8399bx.hashCode() : 0)) * 31;
        String str = this.f40818e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8381bf
    public String toString() {
        return "Leak pattern: " + this.f40817d + "\nDescription: " + this.f40818e + '\n' + super.toString() + '\n';
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bm$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
