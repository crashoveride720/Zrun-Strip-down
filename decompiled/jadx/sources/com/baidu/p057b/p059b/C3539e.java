package com.baidu.p057b.p059b;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.baidu.android.common.util.DeviceId;
import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.C3581h;
import com.baidu.p057b.p058a.C3522d;
import com.baidu.p057b.p058a.C3523e;
import com.baidu.p057b.p065d.C3571b;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.b.b.e */
/* JADX INFO: loaded from: classes.dex */
public class C3539e extends AbstractC3535a {

    /* JADX INFO: renamed from: d */
    private Context f16326d;

    /* JADX INFO: renamed from: e */
    private f f16327e;

    /* JADX INFO: renamed from: com.baidu.b.b.e$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        byte[] f16337a;

        /* JADX INFO: renamed from: b */
        byte f16338b;

        /* JADX INFO: renamed from: c */
        byte[] f16339c;

        public d(byte[] bArr, byte b10, byte[] bArr2) {
            this.f16337a = bArr;
            this.f16338b = b10;
            this.f16339c = bArr2;
        }

        /* JADX INFO: renamed from: a */
        public C3581h.a m15353a() {
            try {
                String strM15453a = C3571b.m15453a(this.f16337a, "", true);
                String str = new String(new byte[]{this.f16338b}, "UTF-8");
                byte[] bArr = this.f16339c;
                return C3581h.m15497a(strM15453a, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public int f16340a;

        /* JADX INFO: renamed from: b */
        public int f16341b;

        /* JADX INFO: renamed from: c */
        public int f16342c = 16;

        public String toString() {
            return "";
        }
    }

    public C3539e() {
        super("upc", 9000000L);
        f fVar = new f();
        this.f16327e = fVar;
        fVar.m15355a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v6 */
    @Override // com.baidu.p057b.p059b.AbstractC3535a
    /* JADX INFO: renamed from: a */
    public AbstractC3535a.e mo15303a(String str, AbstractC3535a.d dVar) {
        int packageUid;
        byte[] bArrM15347b;
        C3539e c3539e;
        ?? r18;
        Byte bValueOf;
        C3539e c3539e2 = this;
        String str2 = str;
        boolean z10 = false;
        try {
            packageUid = c3539e2.f16326d.getPackageManager().getPackageUid(str2, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageUid = -1;
        }
        int i10 = packageUid;
        if (i10 < 0) {
            return AbstractC3535a.e.m15313a();
        }
        e eVar = new e();
        b bVar = c3539e2.new b();
        c cVar = new c();
        c cVar2 = new c();
        for (int i11 = 0; i11 < 16; i11++) {
            a aVarM15339a = a.m15339a(i11);
            if (c3539e2.m15337a(str2, aVarM15339a, i10)) {
                cVar.m15349a(aVarM15339a);
            } else {
                cVar2.m15349a(aVarM15339a);
            }
        }
        int i12 = 0;
        while (i12 < 32) {
            a aVarM15332a = c3539e2.m15332a(str2, i12, cVar.m15348a(), i10, eVar);
            if (aVarM15332a == null) {
                aVarM15332a = m15332a(str, i12, cVar2.m15348a(), i10, eVar);
            }
            if (aVarM15332a == null) {
                return AbstractC3535a.e.m15313a();
            }
            bVar.m15346a(aVarM15332a);
            i12++;
            c3539e2 = this;
            str2 = str;
        }
        byte[] bArrM15347b2 = bVar.m15347b();
        ?? r13 = 1;
        byte[] bArr = {"0".getBytes()[0], DeviceId.CUIDInfo.I_FIXED.getBytes()[0], "V".getBytes()[0]};
        int i13 = 0;
        while (true) {
            bArrM15347b = null;
            if (i13 >= 3) {
                c3539e = this;
                r18 = z10;
                bValueOf = null;
                break;
            }
            byte b10 = bArr[i13];
            a aVarM15338a = a.m15338a(b10, z10);
            boolean z11 = z10;
            if (m15336a(str, 32, aVarM15338a, i10, eVar)) {
                a aVarM15338a2 = a.m15338a(b10, true);
                c3539e = this;
                if (c3539e.m15336a(str, 33, aVarM15338a2, i10, eVar)) {
                    b bVar2 = c3539e.new b();
                    bVar2.m15346a(aVarM15338a);
                    bVar2.m15346a(aVarM15338a2);
                    bValueOf = Byte.valueOf(bVar2.m15347b()[z11 ? 1 : 0]);
                    r18 = z11;
                    break;
                }
            }
            i13++;
            z10 = z11 ? 1 : 0;
        }
        if (bValueOf == null) {
            b bVar3 = c3539e.new b();
            for (int i14 = 32; i14 < 34; i14++) {
                a aVarM15332a2 = c3539e.m15332a(str, i14, cVar.m15348a(), i10, eVar);
                if (aVarM15332a2 == null) {
                    c3539e = this;
                    aVarM15332a2 = c3539e.m15332a(str, i14, cVar2.m15348a(), i10, eVar);
                } else {
                    c3539e = this;
                }
                if (aVarM15332a2 == null) {
                    return AbstractC3535a.e.m15313a();
                }
                bVar3.m15346a(aVarM15332a2);
            }
            bValueOf = Byte.valueOf(bVar3.m15347b()[r18]);
        } else {
            r13 = r18;
        }
        Byte b11 = bValueOf;
        if (r13 != 0) {
            b bVar4 = c3539e.new b();
            int i15 = 34;
            while (i15 < 94) {
                a aVarM15332a3 = c3539e.m15332a(str, i15, cVar.m15348a(), i10, eVar);
                if (aVarM15332a3 == null) {
                    aVarM15332a3 = m15332a(str, i15, cVar2.m15348a(), i10, eVar);
                }
                if (aVarM15332a3 == null) {
                    break;
                }
                bVar4.m15346a(aVarM15332a3);
                i15++;
                c3539e = this;
            }
            if (bVar4.m15344a() > 0) {
                bArrM15347b = bVar4.m15347b();
            }
        }
        return AbstractC3535a.e.m15315a(new d(bArrM15347b2, b11.byteValue(), bArrM15347b).m15353a());
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private List f16334a = new ArrayList();

        /* JADX INFO: renamed from: a */
        public List m15348a() {
            ArrayList arrayList = new ArrayList(this.f16334a);
            Collections.sort(arrayList, new C3540f(this));
            return arrayList;
        }

        /* JADX INFO: renamed from: com.baidu.b.b.e$c$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            private int f16335a;

            /* JADX INFO: renamed from: b */
            private a f16336b;

            public a(a aVar) {
                this.f16336b = aVar;
            }

            /* JADX INFO: renamed from: a */
            public void m15352a() {
                this.f16335a++;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15349a(a aVar) {
            this.f16334a.add(new a(aVar));
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$a */
    public static final class a implements Comparable {

        /* JADX INFO: renamed from: a */
        private static final String[] f16328a = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* JADX INFO: renamed from: b */
        private final int f16329b;

        private a(int i10) {
            this.f16329b = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m15339a(int i10) {
            if (i10 >= 0 && i10 < 16) {
                return new a(i10);
            }
            C3091e0.m13616a("invalid idx ", i10);
            return null;
        }

        /* JADX INFO: renamed from: b */
        public byte m15342b() {
            return (byte) this.f16329b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f16329b == ((a) obj).f16329b;
        }

        public int hashCode() {
            return this.f16329b;
        }

        /* JADX INFO: renamed from: a */
        public static a m15338a(byte b10, boolean z10) {
            return m15339a(z10 ? (b10 & 255) >> 4 : b10 & 15);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f16329b - aVar.f16329b;
        }

        /* JADX INFO: renamed from: a */
        public String m15341a() {
            return f16328a[this.f16329b];
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$b */
    public class b {

        /* JADX INFO: renamed from: b */
        private int f16331b = 33;

        /* JADX INFO: renamed from: c */
        private a[] f16332c = new a[33];

        /* JADX INFO: renamed from: d */
        private int f16333d;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public a m15345a(int i10) {
            if (i10 < this.f16333d) {
                return this.f16332c[i10];
            }
            C3541g.m15357a("idx ", i10, " size ", this.f16333d);
            return null;
        }

        /* JADX INFO: renamed from: b */
        public byte[] m15347b() {
            int i10;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i11 = 0;
            while (true) {
                i10 = this.f16333d;
                if (i11 >= i10 / 2) {
                    break;
                }
                int i12 = i11 * 2;
                byteArrayOutputStream.write((byte) (((m15345a(i12 + 1).m15342b() & 255) << 4) | (m15345a(i12).m15342b() & 255)));
                i11++;
            }
            if (i10 % 2 != 0) {
                byteArrayOutputStream.write((byte) (m15345a(i10 - 1).m15342b() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: renamed from: a */
        public int m15344a() {
            return this.f16333d;
        }

        /* JADX INFO: renamed from: a */
        public void m15346a(a aVar) {
            m15343b(this.f16333d + 1);
            a[] aVarArr = this.f16332c;
            int i10 = this.f16333d;
            this.f16333d = i10 + 1;
            aVarArr[i10] = aVar;
        }

        /* JADX INFO: renamed from: b */
        private void m15343b(int i10) {
            a[] aVarArr = this.f16332c;
            if (i10 - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i11 = length + (length >> 1);
                if (i11 - i10 >= 0) {
                    i10 = i11;
                }
                this.f16332c = (a[]) Arrays.copyOf(aVarArr, i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        private Method f16343a;

        /* JADX INFO: renamed from: b */
        private Method f16344b;

        /* JADX INFO: renamed from: c */
        private Method f16345c;

        /* JADX INFO: renamed from: d */
        private Method f16346d;

        /* JADX INFO: renamed from: e */
        private Method f16347e;

        /* JADX INFO: renamed from: a */
        public void m15355a() {
            try {
                String strM15278a = C3523e.m15278a(C3522d.m15273d());
                Class cls = Integer.TYPE;
                this.f16343a = C3523e.m15279a(Context.class, strM15278a, new Class[]{Uri.class, cls, cls, cls});
                this.f16344b = C3523e.m15279a(Context.class, C3523e.m15278a(C3522d.m15274e()), new Class[]{String.class, Uri.class, cls});
                this.f16345c = C3523e.m15279a(ContentResolver.class, C3523e.m15278a(C3522d.m15275f()), new Class[]{Uri.class, cls});
                this.f16346d = C3523e.m15279a(Context.class, C3523e.m15278a(C3522d.m15276g()), new Class[]{Uri.class, cls});
                this.f16347e = C3523e.m15279a(ContentResolver.class, C3523e.m15278a(C3522d.m15277h()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public int m15354a(Context context, Uri uri, int i10, int i11, int i12) throws C3523e.a {
            try {
                return ((Integer) this.f16343a.invoke(context, uri, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12))).intValue();
            } catch (Exception e10) {
                throw new C3523e.a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private a m15332a(String str, int i10, List list, int i11, e eVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c.a aVar = (c.a) it.next();
            String str2 = str;
            int i12 = i10;
            int i13 = i11;
            e eVar2 = eVar;
            if (m15336a(str2, i12, aVar.f16336b, i13, eVar2)) {
                aVar.m15352a();
                return aVar.f16336b;
            }
            str = str2;
            i10 = i12;
            i11 = i13;
            eVar = eVar2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m15333a(String str) {
        return str + ".cesium";
    }

    /* JADX INFO: renamed from: a */
    private String m15334a(String str, int i10, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", m15333a(str), Integer.valueOf(i10), aVar.m15341a());
    }

    /* JADX INFO: renamed from: a */
    private String m15335a(String str, a aVar) {
        return String.format("content://%s/dic/v1/%s", m15333a(str), aVar.m15341a());
    }

    @Override // com.baidu.p057b.p059b.AbstractC3535a
    /* JADX INFO: renamed from: a */
    public void mo15306a(AbstractC3535a.c cVar) {
        this.f16326d = this.f16294b.f16298a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15336a(String str, int i10, a aVar, int i11, e eVar) {
        int iM15354a;
        int i12;
        Uri uri = Uri.parse(m15334a(str, i10, aVar));
        int i13 = 0;
        while (true) {
            if (i13 >= 2) {
                iM15354a = -1;
                break;
            }
            if (eVar != null) {
                try {
                    eVar.f16340a++;
                } catch (Throwable unused) {
                    i12 = i11;
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i13++;
                    i11 = i12;
                }
            }
            i12 = i11;
            try {
                iM15354a = this.f16327e.m15354a(this.f16326d, uri, 0, i12, 1);
                break;
            } catch (Throwable unused3) {
                Thread.sleep(5L);
                i13++;
                i11 = i12;
            }
            i13++;
            i11 = i12;
        }
        if (iM15354a == 0) {
            return true;
        }
        if (eVar != null) {
            eVar.f16341b++;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private boolean m15337a(String str, a aVar, int i10) {
        int iM15354a;
        int i11;
        Uri uri = Uri.parse(m15335a(str, aVar));
        int i12 = 0;
        while (i12 < 2) {
            try {
                i11 = i10;
                try {
                    iM15354a = this.f16327e.m15354a(this.f16326d, uri, 0, i11, 1);
                    if (iM15354a == 0) {
                        return true;
                    }
                    return false;
                } catch (Throwable unused) {
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i12++;
                    i10 = i11;
                }
            } catch (Throwable unused3) {
                i11 = i10;
            }
        }
        iM15354a = -1;
        if (iM15354a == 0) {
            return true;
        }
        return false;
    }
}
