package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p057b.C3582i;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import no.InterfaceC16567l;
import okhttp3.HttpUrl;
import p508o6.C16666h;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay */
/* JADX INFO: loaded from: classes3.dex */
public final class C8372ay implements InterfaceC8360am {

    /* JADX INFO: renamed from: a */
    public static final a f40629a = new a(0);

    /* JADX INFO: renamed from: i */
    private static int f40630i = 3000;

    /* JADX INFO: renamed from: b */
    private final C8364aq f40631b;

    /* JADX INFO: renamed from: c */
    private final C8416cn<Long, AbstractC8376ba.a.AbstractC21549a> f40632c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8369av.b f40633d;

    /* JADX INFO: renamed from: e */
    private Map<Long, AbstractC8376ba.a.AbstractC21549a.C21550a> f40634e;

    /* JADX INFO: renamed from: f */
    private final C8371ax f40635f;

    /* JADX INFO: renamed from: g */
    private final C8395bt f40636g;

    /* JADX INFO: renamed from: h */
    private final C8412cj f40637h;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$b */
    public static final class b extends AbstractC15528u implements InterfaceC16567l<C8431db<? extends AbstractC8415cm.b>, AbstractC8369av.c> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C15506h0 f40639b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C15506h0 c15506h0) {
            super(1);
            this.f40639b = c15506h0;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8369av.c invoke(C8431db<AbstractC8415cm.b> c8431db) {
            c8431db.getClass();
            long j10 = c8431db.f41100a;
            AbstractC8415cm.b bVar = c8431db.f41101b;
            C8372ay c8372ay = C8372ay.this;
            C15506h0 c15506h0 = this.f40639b;
            int i10 = c15506h0.f83332a;
            c15506h0.f83332a = i10 + 1;
            return new AbstractC8369av.c(c8372ay, bVar, j10, i10);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l<C8377bb, AbstractC8376ba.a.AbstractC21549a.C21550a> {

        /* JADX INFO: renamed from: a */
        public static final c f40640a = new c();

        public c() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8376ba.a.AbstractC21549a.C21550a invoke(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44387r();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$d */
    public static final class d extends AbstractC15528u implements InterfaceC16567l<C8377bb, AbstractC8376ba.a.AbstractC21549a.b> {

        /* JADX INFO: renamed from: a */
        public static final d f40641a = new d();

        public d() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8376ba.a.AbstractC21549a.b invoke(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44386q();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$e */
    public static final class e extends AbstractC15528u implements InterfaceC16567l<C8377bb, Integer> {

        /* JADX INFO: renamed from: a */
        public static final e f40642a = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final int m44331a(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44347G();
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Integer invoke(C8377bb c8377bb) {
            return Integer.valueOf(m44331a(c8377bb));
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$f */
    public static final class f extends AbstractC15528u implements InterfaceC16567l<C8377bb, AbstractC8376ba.a.AbstractC21549a.c> {

        /* JADX INFO: renamed from: a */
        public static final f f40643a = new f();

        public f() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8376ba.a.AbstractC21549a.c invoke(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44389t();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$g */
    public static final class g<T> extends AbstractC15528u implements InterfaceC16567l<C8377bb, T> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC16567l f40644a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC16567l interfaceC16567l) {
            super(1);
            this.f40644a = interfaceC16567l;
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/efs/sdk/memleaksdk/monitor/internal/bb;)TT; */
        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8376ba.a.AbstractC21549a invoke(C8377bb c8377bb) {
            c8377bb.getClass();
            return (AbstractC8376ba.a.AbstractC21549a) this.f40644a.invoke(c8377bb);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$h */
    public static final class h extends AbstractC15528u implements InterfaceC16567l<C8377bb, Integer> {

        /* JADX INFO: renamed from: a */
        public static final h f40645a = new h();

        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final int m44334a(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44347G();
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Integer invoke(C8377bb c8377bb) {
            return Integer.valueOf(m44334a(c8377bb));
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$i */
    public static final class i extends AbstractC15528u implements InterfaceC16567l<C8377bb, AbstractC8376ba.a.AbstractC21549a.d> {

        /* JADX INFO: renamed from: a */
        public static final i f40646a = new i();

        public i() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC8376ba.a.AbstractC21549a.d invoke(C8377bb c8377bb) {
            c8377bb.getClass();
            return c8377bb.m44388s();
        }
    }

    public C8372ay(C8371ax c8371ax, C8395bt c8395bt, C8412cj c8412cj) {
        c8371ax.getClass();
        c8395bt.getClass();
        c8412cj.getClass();
        this.f40635f = c8371ax;
        this.f40636g = c8395bt;
        this.f40637h = c8412cj;
        this.f40631b = new C8364aq();
        this.f40632c = new C8416cn<>(f40630i);
        this.f40633d = mo44247a("java.lang.Object");
        this.f40634e = new LinkedHashMap();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00a6, please report this as an issue */
    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: a */
    public AbstractC8369av.b mo44247a(String str) {
        String str2;
        String string;
        Long lM44477a;
        AbstractC8369av abstractC8369avMo44248a;
        Object obj;
        str.getClass();
        if (this.f40635f.f40626b != EnumC8379bd.ANDROID) {
            str2 = str;
            int iM93917l0 = C19614g0.m93917l0(str2, '[', 0, false, 6, null);
            if (iM93917l0 != -1) {
                int length = (str2.length() - iM93917l0) / 2;
                String strSubstring = str2.substring(0, iM93917l0);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C19606c0.m93820M("[", length));
                switch (strSubstring) {
                    case "double":
                        obj = 'D';
                        break;
                    case "int":
                        obj = 'I';
                        break;
                    case "byte":
                        obj = 'B';
                        break;
                    case "char":
                        obj = 'C';
                        break;
                    case "long":
                        obj = 'J';
                        break;
                    case "float":
                        obj = 'F';
                        break;
                    case "short":
                        obj = 'S';
                        break;
                    default:
                        obj = "L" + strSubstring + ';';
                        break;
                }
                sb2.append(obj);
                string = sb2.toString();
            }
            lM44477a = this.f40637h.m44477a(string);
            if (lM44477a == null) {
                return null;
            }
            abstractC8369avMo44248a = mo44248a(lM44477a.longValue());
            if (abstractC8369avMo44248a != null) {
                return (AbstractC8369av.b) abstractC8369avMo44248a;
            }
            C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
            return null;
        }
        str2 = str;
        string = str2;
        lM44477a = this.f40637h.m44477a(string);
        if (lM44477a == null) {
            return null;
        }
        abstractC8369avMo44248a = mo44248a(lM44477a.longValue());
        if (abstractC8369avMo44248a != null) {
            return (AbstractC8369av.b) abstractC8369avMo44248a;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final int m44321b(long j10, AbstractC8415cm.d dVar) {
        dVar.getClass();
        AbstractC8376ba.a.AbstractC21549a.d dVar2 = (AbstractC8376ba.a.AbstractC21549a.d) this.f40632c.m44492a(Long.valueOf(j10));
        if (dVar2 == null) {
            long jMo44489a = dVar.mo44489a() + ((long) mo44246a());
            int i10 = EnumC8393br.INT.f40856j;
            return ((Number) this.f40636g.m44423a(jMo44489a + ((long) i10), i10, h.f40645a)).intValue() * dVar.m44491c().f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.C21552a) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.C21552a) dVar2).f40675a.length * EnumC8393br.BOOLEAN.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.c) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.c) dVar2).f40681a.length * EnumC8393br.CHAR.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.e) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.e) dVar2).f40687a.length * EnumC8393br.FLOAT.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.C21553d) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.C21553d) dVar2).f40684a.length * EnumC8393br.DOUBLE.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.b) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.b) dVar2).f40678a.length * EnumC8393br.BYTE.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.h) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.h) dVar2).f40696a.length * EnumC8393br.SHORT.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.f) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.f) dVar2).f40690a.length * EnumC8393br.INT.f40856j;
        }
        if (dVar2 instanceof AbstractC8376ba.a.AbstractC21549a.d.g) {
            return ((AbstractC8376ba.a.AbstractC21549a.d.g) dVar2).f40693a.length * EnumC8393br.LONG.f40856j;
        }
        C16666h.m83504a();
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44323c(AbstractC8415cm.a aVar) {
        aVar.getClass();
        return this.f40637h.f40935d.m44454c(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f40636g.close();
    }

    /* JADX INFO: renamed from: d */
    public final String m44324d(long j10) {
        String strM44478a = this.f40637h.m44478a(j10);
        if (this.f40635f.f40626b == EnumC8379bd.ANDROID || !C19614g0.m93882S0(strM44478a, '[', false, 2, null)) {
            return strM44478a;
        }
        int iM93927r0 = C19614g0.m93927r0(strM44478a, '[', 0, false, 6, null);
        int i10 = iM93927r0 + 1;
        String strM93820M = C19606c0.m93820M(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, i10);
        char cCharAt = strM44478a.charAt(i10);
        if (cCharAt == 'F') {
            return "float" + strM93820M;
        }
        if (cCharAt == 'L') {
            return strM44478a.substring(iM93927r0 + 2, strM44478a.length() - 1) + strM93820M;
        }
        if (cCharAt == 'S') {
            return "short" + strM93820M;
        }
        if (cCharAt == 'Z') {
            return "boolean" + strM93820M;
        }
        if (cCharAt == 'I') {
            return "int" + strM93820M;
        }
        if (cCharAt == 'J') {
            return "long" + strM93820M;
        }
        switch (cCharAt) {
            case 'B':
                return "byte" + strM93820M;
            case 'C':
                return "char" + strM93820M;
            case 'D':
                return "double" + strM93820M;
            default:
                throw new IllegalStateException(("Unexpected type char " + cCharAt).toString());
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: e */
    public InterfaceC19125i<AbstractC8369av.c> mo44254e() {
        C15506h0 c15506h0 = new C15506h0();
        c15506h0.f83332a = m44325f();
        return C19138v.m92599G(this.f40637h.m44480a(), new b(c15506h0));
    }

    /* JADX INFO: renamed from: f */
    public int m44325f() {
        return this.f40637h.f40932a.f41050c;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ay$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC8360am m44326a(InterfaceC8361an interfaceC8361an, C8394bs c8394bs, Set<? extends EnumC8378bc> set) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC8361an.getClass();
            set.getClass();
            InterfaceC8445n interfaceC8445nMo44222a = interfaceC8361an.mo44222a();
            try {
                C8371ax c8371axM44309a = C8371ax.f40623d.m44309a(interfaceC8445nMo44222a);
                C15099c.m78093a(interfaceC8445nMo44222a, null);
                return C8373az.f40647a.m44337a(interfaceC8361an, c8371axM44309a, c8394bs, set).m44336a();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(interfaceC8445nMo44222a, th2);
                    throw th3;
                }
            }
        }

        public /* synthetic */ a(byte b10) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC8360am m44327a(File file, C8394bs c8394bs, Set<? extends EnumC8378bc> set) {
            file.getClass();
            set.getClass();
            return m44326a(new C8362ao(file), c8394bs, set);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: c */
    public boolean mo44252c(long j10) {
        return this.f40637h.m44482c(j10);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: c */
    public int mo44251c() {
        return this.f40637h.f40933b.f41050c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: b */
    public AbstractC8369av mo44250b(long j10) {
        AbstractC8369av.b bVar = this.f40633d;
        if (bVar != null && j10 == bVar.mo44255a()) {
            return this.f40633d;
        }
        C8427cy<AbstractC8415cm> c8427cyM44481b = this.f40637h.m44481b(j10);
        if (c8427cyM44481b != null) {
            return m44310a(c8427cyM44481b.f41082a, c8427cyM44481b.f41083b, j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a> m44322b(AbstractC8415cm.a aVar) {
        aVar.getClass();
        return this.f40637h.f40935d.m44453b(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final int m44320b(long j10, AbstractC8415cm.c cVar) {
        int iIntValue;
        int iMo44246a;
        cVar.getClass();
        AbstractC8376ba.a.AbstractC21549a.c cVar2 = (AbstractC8376ba.a.AbstractC21549a.c) this.f40632c.m44492a(Long.valueOf(j10));
        if (cVar2 != null) {
            iIntValue = cVar2.f40671a.length;
            iMo44246a = mo44246a();
        } else {
            long jMo44489a = cVar.mo44489a() + ((long) mo44246a());
            int i10 = EnumC8393br.INT.f40856j;
            iIntValue = ((Number) this.f40636g.m44423a(jMo44489a + ((long) i10), i10, e.f40642a)).intValue();
            iMo44246a = mo44246a();
        }
        return iIntValue * iMo44246a;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: b */
    public C8364aq mo44249b() {
        return this.f40631b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: a */
    public AbstractC8369av mo44248a(long j10) {
        AbstractC8369av abstractC8369avMo44250b = mo44250b(j10);
        if (abstractC8369avMo44250b != null) {
            return abstractC8369avMo44250b;
        }
        throw new IllegalArgumentException("Object id " + j10 + " not found in heap dump.");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: a */
    public int mo44246a() {
        return this.f40635f.f40627c;
    }

    /* JADX INFO: renamed from: a */
    public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.b> m44319a(AbstractC8415cm.a aVar) {
        aVar.getClass();
        return this.f40637h.f40935d.m44452a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final String m44317a(long j10, AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a) {
        c21551a.getClass();
        return this.f40637h.m44479a(j10, c21551a.f40662a);
    }

    /* JADX INFO: renamed from: a */
    public final String m44318a(long j10, AbstractC8376ba.a.AbstractC21549a.C21550a.b bVar) {
        bVar.getClass();
        return this.f40637h.m44479a(j10, bVar.f40664a);
    }

    /* JADX INFO: renamed from: a */
    public final C8411ci m44316a(AbstractC8376ba.a.AbstractC21549a.b bVar) {
        bVar.getClass();
        return new C8411ci(bVar, mo44246a());
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8376ba.a.AbstractC21549a.c m44314a(long j10, AbstractC8415cm.c cVar) {
        cVar.getClass();
        return (AbstractC8376ba.a.AbstractC21549a.c) m44311a(j10, cVar, f.f40643a);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8376ba.a.AbstractC21549a.d m44315a(long j10, AbstractC8415cm.d dVar) {
        dVar.getClass();
        return (AbstractC8376ba.a.AbstractC21549a.d) m44311a(j10, dVar, i.f40646a);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8376ba.a.AbstractC21549a.C21550a m44312a(long j10, AbstractC8415cm.a aVar) {
        aVar.getClass();
        AbstractC8376ba.a.AbstractC21549a.C21550a c21550a = this.f40634e.get(Long.valueOf(j10));
        if (c21550a != null) {
            return c21550a;
        }
        AbstractC8376ba.a.AbstractC21549a.C21550a c21550a2 = (AbstractC8376ba.a.AbstractC21549a.C21550a) m44311a(j10, aVar, c.f40640a);
        this.f40634e.put(Long.valueOf(j10), c21550a2);
        return c21550a2;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8376ba.a.AbstractC21549a.b m44313a(long j10, AbstractC8415cm.b bVar) {
        bVar.getClass();
        return (AbstractC8376ba.a.AbstractC21549a.b) m44311a(j10, bVar, d.f40641a);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au
    /* JADX INFO: renamed from: d */
    public List<AbstractC8363ap> mo44253d() {
        return this.f40637h.f40934c;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    private final <T extends AbstractC8376ba.a.AbstractC21549a> T m44311a(long j10, AbstractC8415cm abstractC8415cm, InterfaceC16567l<? super C8377bb, ? extends T> interfaceC16567l) {
        T t10 = (T) this.f40632c.m44492a(Long.valueOf(j10));
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) this.f40636g.m44423a(abstractC8415cm.mo44489a(), abstractC8415cm.mo44490b(), new g(interfaceC16567l));
        this.f40632c.m44493a(Long.valueOf(j10), t11);
        return t11;
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC8369av m44310a(int i10, AbstractC8415cm abstractC8415cm, long j10) {
        if (abstractC8415cm instanceof AbstractC8415cm.a) {
            return new AbstractC8369av.b(this, (AbstractC8415cm.a) abstractC8415cm, j10, i10);
        }
        if (abstractC8415cm instanceof AbstractC8415cm.b) {
            return new AbstractC8369av.c(this, (AbstractC8415cm.b) abstractC8415cm, j10, i10);
        }
        if (abstractC8415cm instanceof AbstractC8415cm.c) {
            return new AbstractC8369av.d(this, (AbstractC8415cm.c) abstractC8415cm, j10, i10);
        }
        if (abstractC8415cm instanceof AbstractC8415cm.d) {
            return new AbstractC8369av.e(this, (AbstractC8415cm.d) abstractC8415cm, j10, i10);
        }
        C16666h.m83504a();
        return null;
    }
}
