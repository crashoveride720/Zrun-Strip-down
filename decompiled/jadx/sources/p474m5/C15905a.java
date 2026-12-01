package p474m5;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: m5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15905a implements InterfaceC15910f {

    /* JADX INFO: renamed from: c */
    public static final a f84384c = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f84385a;

    /* JADX INFO: renamed from: b */
    public final Object[] f84386b;

    public C15905a(String str, Object[] objArr) {
        str.getClass();
        this.f84385a = str;
        this.f84386b = objArr;
    }

    @Override // p474m5.InterfaceC15910f
    /* JADX INFO: renamed from: c */
    public void mo6538c(InterfaceC15909e interfaceC15909e) {
        interfaceC15909e.getClass();
        f84384c.m81343b(interfaceC15909e, this.f84386b);
    }

    @Override // p474m5.InterfaceC15910f
    /* JADX INFO: renamed from: g */
    public String mo6539g() {
        return this.f84385a;
    }

    /* JADX INFO: renamed from: m5.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m81342a(InterfaceC15909e interfaceC15909e, int i10, Object obj) {
            if (obj == null) {
                interfaceC15909e.mo6544s(i10);
                return;
            }
            if (obj instanceof byte[]) {
                interfaceC15909e.mo6536S0(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                interfaceC15909e.mo6537b(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                interfaceC15909e.mo6537b(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                interfaceC15909e.mo6540i(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                interfaceC15909e.mo6540i(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                interfaceC15909e.mo6540i(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                interfaceC15909e.mo6540i(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                interfaceC15909e.mo6535C0(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                interfaceC15909e.mo6540i(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        /* JADX INFO: renamed from: b */
        public final void m81343b(InterfaceC15909e interfaceC15909e, Object[] objArr) {
            interfaceC15909e.getClass();
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                m81342a(interfaceC15909e, i10, obj);
            }
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C15905a(String str) {
        this(str, null);
        str.getClass();
    }
}
