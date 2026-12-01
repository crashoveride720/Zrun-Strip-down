package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.C8536b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kg.AbstractC15357e0;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import kg.C15361f1;
import p438kd.C15329z;
import p438kd.InterfaceC15299d0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p640tb.C18795j;
import p640tb.C18822o1;
import p655ub.C19027o1;
import p727xb.C20125r;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8536b implements InterfaceC8540f {

    /* JADX INFO: renamed from: c */
    public final UUID f41796c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8544j.c f41797d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8547m f41798e;

    /* JADX INFO: renamed from: f */
    public final HashMap<String, String> f41799f;

    /* JADX INFO: renamed from: g */
    public final boolean f41800g;

    /* JADX INFO: renamed from: h */
    public final int[] f41801h;

    /* JADX INFO: renamed from: i */
    public final boolean f41802i;

    /* JADX INFO: renamed from: j */
    public final g f41803j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC15299d0 f41804k;

    /* JADX INFO: renamed from: l */
    public final h f41805l;

    /* JADX INFO: renamed from: m */
    public final long f41806m;

    /* JADX INFO: renamed from: n */
    public final List<C8535a> f41807n;

    /* JADX INFO: renamed from: o */
    public final Set<f> f41808o;

    /* JADX INFO: renamed from: p */
    public final Set<C8535a> f41809p;

    /* JADX INFO: renamed from: q */
    public int f41810q;

    /* JADX INFO: renamed from: r */
    public InterfaceC8544j f41811r;

    /* JADX INFO: renamed from: s */
    public C8535a f41812s;

    /* JADX INFO: renamed from: t */
    public C8535a f41813t;

    /* JADX INFO: renamed from: u */
    public Looper f41814u;

    /* JADX INFO: renamed from: v */
    public Handler f41815v;

    /* JADX INFO: renamed from: w */
    public int f41816w;

    /* JADX INFO: renamed from: x */
    public byte[] f41817x;

    /* JADX INFO: renamed from: y */
    public C19027o1 f41818y;

    /* JADX INFO: renamed from: z */
    public volatile d f41819z;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$b */
    public static final class b {

        /* JADX INFO: renamed from: d */
        public boolean f41823d;

        /* JADX INFO: renamed from: f */
        public boolean f41825f;

        /* JADX INFO: renamed from: a */
        public final HashMap<String, String> f41820a = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public UUID f41821b = C18795j.f95412d;

        /* JADX INFO: renamed from: c */
        public InterfaceC8544j.c f41822c = C8545k.f41857d;

        /* JADX INFO: renamed from: g */
        public InterfaceC15299d0 f41826g = new C15329z();

        /* JADX INFO: renamed from: e */
        public int[] f41824e = new int[0];

        /* JADX INFO: renamed from: h */
        public long f41827h = 300000;

        /* JADX INFO: renamed from: a */
        public C8536b m45144a(InterfaceC8547m interfaceC8547m) {
            return new C8536b(this.f41821b, this.f41822c, interfaceC8547m, this.f41820a, this.f41823d, this.f41824e, this.f41825f, this.f41826g, this.f41827h);
        }

        /* JADX INFO: renamed from: b */
        public b m45145b(boolean z10) {
            this.f41823d = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m45146c(boolean z10) {
            this.f41825f = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m45147d(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                C15678a.m80389a(z10);
            }
            this.f41824e = (int[]) iArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m45148e(UUID uuid, InterfaceC8544j.c cVar) {
            this.f41821b = (UUID) C15678a.m80393e(uuid);
            this.f41822c = (InterfaceC8544j.c) C15678a.m80393e(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$c */
    public class c implements InterfaceC8544j.b {
        public c() {
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8544j.b
        /* JADX INFO: renamed from: a */
        public void mo45149a(InterfaceC8544j interfaceC8544j, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) C15678a.m80393e(C8536b.this.f41819z)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$d */
    @SuppressLint({"HandlerLeak"})
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C8535a c8535a : C8536b.this.f41807n) {
                if (c8535a.m45093q(bArr)) {
                    c8535a.m45099w(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$e */
    public static final class e extends Exception {
        public e(UUID uuid) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
            sb2.append("Media does not support uuid: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$f */
    public class f implements InterfaceC8540f.b {

        /* JADX INFO: renamed from: b */
        public final InterfaceC8539e.a f41830b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8538d f41831c;

        /* JADX INFO: renamed from: d */
        public boolean f41832d;

        public f(InterfaceC8539e.a aVar) {
            this.f41830b = aVar;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m45150b(f fVar, C18822o1 c18822o1) {
            if (C8536b.this.f41810q == 0 || fVar.f41832d) {
                return;
            }
            C8536b c8536b = C8536b.this;
            fVar.f41831c = c8536b.m45139t((Looper) C15678a.m80393e(c8536b.f41814u), fVar.f41830b, c18822o1, false);
            C8536b.this.f41808o.add(fVar);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m45151c(f fVar) {
            if (fVar.f41832d) {
                return;
            }
            InterfaceC8538d interfaceC8538d = fVar.f41831c;
            if (interfaceC8538d != null) {
                interfaceC8538d.mo45089g(fVar.f41830b);
            }
            C8536b.this.f41808o.remove(fVar);
            fVar.f41832d = true;
        }

        /* JADX INFO: renamed from: d */
        public void m45152d(final C18822o1 c18822o1) {
            ((Handler) C15678a.m80393e(C8536b.this.f41815v)).post(new Runnable() { // from class: xb.h
                @Override // java.lang.Runnable
                public final void run() {
                    C8536b.f.m45150b(this.f99723a, c18822o1);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8540f.b
        public void release() {
            C15703m0.m80578B0((Handler) C15678a.m80393e(C8536b.this.f41815v), new Runnable() { // from class: xb.g
                @Override // java.lang.Runnable
                public final void run() {
                    C8536b.f.m45151c(this.f99722a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$g */
    public class g implements C8535a.a {

        /* JADX INFO: renamed from: a */
        public final Set<C8535a> f41834a = new HashSet();

        /* JADX INFO: renamed from: b */
        public C8535a f41835b;

        public g(C8536b c8536b) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.C8535a.a
        /* JADX INFO: renamed from: a */
        public void mo45103a(Exception exc, boolean z10) {
            this.f41835b = null;
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(this.f41834a);
            this.f41834a.clear();
            AbstractC15379l1 it = abstractC15407zM79735w.iterator();
            while (it.hasNext()) {
                ((C8535a) it.next()).m45101y(exc, z10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.C8535a.a
        /* JADX INFO: renamed from: b */
        public void mo45104b() {
            this.f41835b = null;
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(this.f41834a);
            this.f41834a.clear();
            AbstractC15379l1 it = abstractC15407zM79735w.iterator();
            while (it.hasNext()) {
                ((C8535a) it.next()).m45100x();
            }
        }

        @Override // com.google.android.exoplayer2.drm.C8535a.a
        /* JADX INFO: renamed from: c */
        public void mo45105c(C8535a c8535a) {
            this.f41834a.add(c8535a);
            if (this.f41835b != null) {
                return;
            }
            this.f41835b = c8535a;
            c8535a.m45081C();
        }

        /* JADX INFO: renamed from: d */
        public void m45153d(C8535a c8535a) {
            this.f41834a.remove(c8535a);
            if (this.f41835b == c8535a) {
                this.f41835b = null;
                if (this.f41834a.isEmpty()) {
                    return;
                }
                C8535a next = this.f41834a.iterator().next();
                this.f41835b = next;
                next.m45081C();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$h */
    public class h implements C8535a.b {
        public h() {
        }

        @Override // com.google.android.exoplayer2.drm.C8535a.b
        /* JADX INFO: renamed from: a */
        public void mo45106a(C8535a c8535a, int i10) {
            if (C8536b.this.f41806m != -9223372036854775807L) {
                C8536b.this.f41809p.remove(c8535a);
                ((Handler) C15678a.m80393e(C8536b.this.f41815v)).removeCallbacksAndMessages(c8535a);
            }
        }

        @Override // com.google.android.exoplayer2.drm.C8535a.b
        /* JADX INFO: renamed from: b */
        public void mo45107b(final C8535a c8535a, int i10) {
            if (i10 == 1 && C8536b.this.f41810q > 0 && C8536b.this.f41806m != -9223372036854775807L) {
                C8536b.this.f41809p.add(c8535a);
                ((Handler) C15678a.m80393e(C8536b.this.f41815v)).postAtTime(new Runnable() { // from class: xb.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        c8535a.mo45089g(null);
                    }
                }, c8535a, SystemClock.uptimeMillis() + C8536b.this.f41806m);
            } else if (i10 == 0) {
                C8536b.this.f41807n.remove(c8535a);
                if (C8536b.this.f41812s == c8535a) {
                    C8536b.this.f41812s = null;
                }
                if (C8536b.this.f41813t == c8535a) {
                    C8536b.this.f41813t = null;
                }
                C8536b.this.f41803j.m45153d(c8535a);
                if (C8536b.this.f41806m != -9223372036854775807L) {
                    ((Handler) C15678a.m80393e(C8536b.this.f41815v)).removeCallbacksAndMessages(c8535a);
                    C8536b.this.f41809p.remove(c8535a);
                }
            }
            C8536b.this.m45129C();
        }
    }

    public C8536b(UUID uuid, InterfaceC8544j.c cVar, InterfaceC8547m interfaceC8547m, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, InterfaceC15299d0 interfaceC15299d0, long j10) {
        C15678a.m80393e(uuid);
        C15678a.m80390b(!C18795j.f95410b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41796c = uuid;
        this.f41797d = cVar;
        this.f41798e = interfaceC8547m;
        this.f41799f = map;
        this.f41800g = z10;
        this.f41801h = iArr;
        this.f41802i = z11;
        this.f41804k = interfaceC15299d0;
        this.f41803j = new g(this);
        this.f41805l = new h();
        this.f41816w = 0;
        this.f41807n = new ArrayList();
        this.f41808o = C15361f1.m79470h();
        this.f41809p = C15361f1.m79470h();
        this.f41806m = j10;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m45125u(InterfaceC8538d interfaceC8538d) {
        if (interfaceC8538d.getState() == 1) {
            return C15703m0.f83822a < 19 || (((InterfaceC8538d.a) C15678a.m80393e(interfaceC8538d.getError())).getCause() instanceof ResourceBusyException);
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static List<DrmInitData.SchemeData> m45126y(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.schemeDataCount);
        for (int i10 = 0; i10 < drmInitData.schemeDataCount; i10++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i10);
            if ((schemeData.matches(uuid) || (C18795j.f95411c.equals(uuid) && schemeData.matches(C18795j.f95410b))) && (schemeData.data != null || z10)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC8538d m45127A(int i10, boolean z10) {
        InterfaceC8544j interfaceC8544j = (InterfaceC8544j) C15678a.m80393e(this.f41811r);
        if ((interfaceC8544j.mo45192f() == 2 && C20125r.f99740d) || C15703m0.m80653s0(this.f41801h, i10) == -1 || interfaceC8544j.mo45192f() == 1) {
            return null;
        }
        C8535a c8535a = this.f41812s;
        if (c8535a == null) {
            C8535a c8535aM45142x = m45142x(AbstractC15407z.m79719C(), true, null, z10);
            this.f41807n.add(c8535aM45142x);
            this.f41812s = c8535aM45142x;
        } else {
            c8535a.mo45088f(null);
        }
        return this.f41812s;
    }

    /* JADX INFO: renamed from: B */
    public final void m45128B(Looper looper) {
        if (this.f41819z == null) {
            this.f41819z = new d(looper);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m45129C() {
        if (this.f41811r != null && this.f41810q == 0 && this.f41807n.isEmpty() && this.f41808o.isEmpty()) {
            ((InterfaceC8544j) C15678a.m80393e(this.f41811r)).release();
            this.f41811r = null;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m45130D() {
        AbstractC15379l1 it = AbstractC15357e0.m79450u(this.f41809p).iterator();
        while (it.hasNext()) {
            ((InterfaceC8538d) it.next()).mo45089g(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final void m45131E() {
        AbstractC15379l1 it = AbstractC15357e0.m79450u(this.f41808o).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    /* JADX INFO: renamed from: F */
    public void m45132F(int i10, byte[] bArr) {
        C15678a.m80394f(this.f41807n.isEmpty());
        if (i10 == 1 || i10 == 3) {
            C15678a.m80393e(bArr);
        }
        this.f41816w = i10;
        this.f41817x = bArr;
    }

    /* JADX INFO: renamed from: G */
    public final void m45133G(InterfaceC8538d interfaceC8538d, InterfaceC8539e.a aVar) {
        interfaceC8538d.mo45089g(aVar);
        if (this.f41806m != -9223372036854775807L) {
            interfaceC8538d.mo45089g(null);
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    /* JADX INFO: renamed from: a */
    public final void mo45134a() {
        int i10 = this.f41810q;
        this.f41810q = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f41811r == null) {
            InterfaceC8544j interfaceC8544jMo45202a = this.f41797d.mo45202a(this.f41796c);
            this.f41811r = interfaceC8544jMo45202a;
            interfaceC8544jMo45202a.mo45198l(new c());
        } else if (this.f41806m != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f41807n.size(); i11++) {
                this.f41807n.get(i11).mo45088f(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    /* JADX INFO: renamed from: b */
    public InterfaceC8540f.b mo45135b(InterfaceC8539e.a aVar, C18822o1 c18822o1) {
        C15678a.m80394f(this.f41810q > 0);
        C15678a.m80396h(this.f41814u);
        f fVar = new f(aVar);
        fVar.m45152d(c18822o1);
        return fVar;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    /* JADX INFO: renamed from: c */
    public void mo45136c(Looper looper, C19027o1 c19027o1) {
        m45143z(looper);
        this.f41818y = c19027o1;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    /* JADX INFO: renamed from: d */
    public InterfaceC8538d mo45137d(InterfaceC8539e.a aVar, C18822o1 c18822o1) {
        C15678a.m80394f(this.f41810q > 0);
        C15678a.m80396h(this.f41814u);
        return m45139t(this.f41814u, aVar, c18822o1, true);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    /* JADX INFO: renamed from: e */
    public int mo45138e(C18822o1 c18822o1) {
        int iMo45192f = ((InterfaceC8544j) C15678a.m80393e(this.f41811r)).mo45192f();
        DrmInitData drmInitData = c18822o1.f95617o;
        if (drmInitData == null) {
            if (C15703m0.m80653s0(this.f41801h, C15714w.m80736i(c18822o1.f95614l)) == -1) {
                return 0;
            }
        } else if (!m45140v(drmInitData)) {
            return 1;
        }
        return iMo45192f;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8540f
    public final void release() {
        int i10 = this.f41810q - 1;
        this.f41810q = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f41806m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f41807n);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C8535a) arrayList.get(i11)).mo45089g(null);
            }
        }
        m45131E();
        m45129C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final InterfaceC8538d m45139t(Looper looper, InterfaceC8539e.a aVar, C18822o1 c18822o1, boolean z10) {
        List<DrmInitData.SchemeData> listM45126y;
        m45128B(looper);
        DrmInitData drmInitData = c18822o1.f95617o;
        if (drmInitData == null) {
            return m45127A(C15714w.m80736i(c18822o1.f95614l), z10);
        }
        C8535a c8535a = null;
        Object[] objArr = 0;
        if (this.f41817x == null) {
            listM45126y = m45126y((DrmInitData) C15678a.m80393e(drmInitData), this.f41796c, false);
            if (listM45126y.isEmpty()) {
                e eVar = new e(this.f41796c);
                C15710s.m80712d("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.m45176l(eVar);
                }
                return new C8543i(new InterfaceC8538d.a(eVar, 6003));
            }
        } else {
            listM45126y = null;
        }
        if (this.f41800g) {
            for (C8535a c8535a2 : this.f41807n) {
                if (C15703m0.m80620c(c8535a2.f41764a, listM45126y)) {
                    c8535a = c8535a2;
                    break;
                }
            }
        } else {
            c8535a = this.f41813t;
        }
        if (c8535a != null) {
            c8535a.mo45088f(aVar);
            return c8535a;
        }
        C8535a c8535aM45142x = m45142x(listM45126y, false, aVar, z10);
        if (!this.f41800g) {
            this.f41813t = c8535aM45142x;
        }
        this.f41807n.add(c8535aM45142x);
        return c8535aM45142x;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m45140v(DrmInitData drmInitData) {
        if (this.f41817x != null) {
            return true;
        }
        if (m45126y(drmInitData, this.f41796c, true).isEmpty()) {
            if (drmInitData.schemeDataCount != 1 || !drmInitData.get(0).matches(C18795j.f95410b)) {
                return false;
            }
            String strValueOf = String.valueOf(this.f41796c);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 72);
            sb2.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb2.append(strValueOf);
            C15710s.m80717i("DefaultDrmSessionMgr", sb2.toString());
        }
        String str = drmInitData.schemeType;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return C15703m0.f83822a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public final C8535a m45141w(List<DrmInitData.SchemeData> list, boolean z10, InterfaceC8539e.a aVar) {
        C15678a.m80393e(this.f41811r);
        C8535a c8535a = new C8535a(this.f41796c, this.f41811r, this.f41803j, this.f41805l, list, this.f41816w, this.f41802i | z10, z10, this.f41817x, this.f41799f, this.f41798e, (Looper) C15678a.m80393e(this.f41814u), this.f41804k, (C19027o1) C15678a.m80393e(this.f41818y));
        c8535a.mo45088f(aVar);
        if (this.f41806m != -9223372036854775807L) {
            c8535a.mo45088f(null);
        }
        return c8535a;
    }

    /* JADX INFO: renamed from: x */
    public final C8535a m45142x(List<DrmInitData.SchemeData> list, boolean z10, InterfaceC8539e.a aVar, boolean z11) {
        C8535a c8535aM45141w = m45141w(list, z10, aVar);
        if (m45125u(c8535aM45141w) && !this.f41809p.isEmpty()) {
            m45130D();
            m45133G(c8535aM45141w, aVar);
            c8535aM45141w = m45141w(list, z10, aVar);
        }
        if (!m45125u(c8535aM45141w) || !z11 || this.f41808o.isEmpty()) {
            return c8535aM45141w;
        }
        m45131E();
        if (!this.f41809p.isEmpty()) {
            m45130D();
        }
        m45133G(c8535aM45141w, aVar);
        return m45141w(list, z10, aVar);
    }

    /* JADX INFO: renamed from: z */
    public final synchronized void m45143z(Looper looper) {
        try {
            Looper looper2 = this.f41814u;
            if (looper2 == null) {
                this.f41814u = looper;
                this.f41815v = new Handler(looper);
            } else {
                C15678a.m80394f(looper2 == looper);
                C15678a.m80393e(this.f41815v);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
