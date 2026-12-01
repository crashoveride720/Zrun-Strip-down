package com.umeng.analytics.pro;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.AbstractC11833cr;
import com.umeng.analytics.pro.InterfaceC11830co;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import retrofit2.C18111b0;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cr */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC11833cr<T extends AbstractC11833cr<?, ?>, F extends InterfaceC11830co> implements InterfaceC11823ch<T, F> {

    /* JADX INFO: renamed from: c */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f67248c;

    /* JADX INFO: renamed from: a */
    protected Object f67249a;

    /* JADX INFO: renamed from: b */
    protected F f67250b;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cr$a */
    public static class a extends AbstractC11860dq<AbstractC11833cr> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, AbstractC11833cr abstractC11833cr) throws C11829cn {
            abstractC11833cr.f67250b = null;
            abstractC11833cr.f67249a = null;
            abstractC11850dg.mo64969j();
            C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
            Object objM64915a = abstractC11833cr.m64915a(abstractC11850dg, c11845dbMo64971l);
            abstractC11833cr.f67249a = objM64915a;
            if (objM64915a != null) {
                abstractC11833cr.f67250b = (F) abstractC11833cr.m64912a(c11845dbMo64971l.f67321c);
            }
            abstractC11850dg.mo64972m();
            abstractC11850dg.mo64971l();
            abstractC11850dg.mo64970k();
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, AbstractC11833cr abstractC11833cr) throws C11829cn {
            if (abstractC11833cr.m64911a() == null || abstractC11833cr.m64920b() == null) {
                throw new C11851dh("Cannot write a TUnion with no set value!");
            }
            abstractC11850dg.mo64953a(abstractC11833cr.m64927d());
            abstractC11850dg.mo64948a(abstractC11833cr.m64925c(abstractC11833cr.f67250b));
            abstractC11833cr.m64919a(abstractC11850dg);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cr$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cr$c */
    public static class c extends AbstractC11861dr<AbstractC11833cr> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, AbstractC11833cr abstractC11833cr) throws C11829cn {
            abstractC11833cr.f67250b = null;
            abstractC11833cr.f67249a = null;
            short sMo64981v = abstractC11850dg.mo64981v();
            Object objM64916a = abstractC11833cr.m64916a(abstractC11850dg, sMo64981v);
            abstractC11833cr.f67249a = objM64916a;
            if (objM64916a != null) {
                abstractC11833cr.f67250b = (F) abstractC11833cr.m64912a(sMo64981v);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, AbstractC11833cr abstractC11833cr) throws C11829cn {
            if (abstractC11833cr.m64911a() == null || abstractC11833cr.m64920b() == null) {
                throw new C11851dh("Cannot write a TUnion with no set value!");
            }
            abstractC11850dg.mo64956a(abstractC11833cr.f67250b.mo64790a());
            abstractC11833cr.m64922b(abstractC11850dg);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cr$d */
    public static class d implements InterfaceC11859dp {
        private d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo64783b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f67248c = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
    }

    public AbstractC11833cr(AbstractC11833cr<T, F> abstractC11833cr) {
        if (!abstractC11833cr.getClass().equals(getClass())) {
            throw new ClassCastException();
        }
        this.f67250b = abstractC11833cr.f67250b;
        this.f67249a = m64907a(abstractC11833cr.f67249a);
    }

    /* JADX INFO: renamed from: a */
    private static Object m64907a(Object obj) {
        if (obj instanceof InterfaceC11823ch) {
            return ((InterfaceC11823ch) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return C11824ci.m64885d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return m64908a((List) obj);
        }
        if (obj instanceof Set) {
            return m64910a((Set) obj);
        }
        return obj instanceof Map ? m64909a((Map<Object, Object>) obj) : obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract F m64912a(short s10);

    /* JADX INFO: renamed from: a */
    public abstract Object m64915a(AbstractC11850dg abstractC11850dg, C11845db c11845db) throws C11829cn;

    /* JADX INFO: renamed from: a */
    public abstract Object m64916a(AbstractC11850dg abstractC11850dg, short s10) throws C11829cn;

    /* JADX INFO: renamed from: a */
    public abstract void m64919a(AbstractC11850dg abstractC11850dg) throws C11829cn;

    /* JADX INFO: renamed from: b */
    public abstract void m64921b(F f10, Object obj) throws ClassCastException;

    /* JADX INFO: renamed from: b */
    public abstract void m64922b(AbstractC11850dg abstractC11850dg) throws C11829cn;

    /* JADX INFO: renamed from: b */
    public boolean m64923b(int i10) {
        return m64924b(m64912a((short) i10));
    }

    /* JADX INFO: renamed from: c */
    public abstract C11845db m64925c(F f10);

    /* JADX INFO: renamed from: c */
    public boolean m64926c() {
        return this.f67250b != null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public final void clear() {
        this.f67250b = null;
        this.f67249a = null;
    }

    /* JADX INFO: renamed from: d */
    public abstract C11855dl m64927d();

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f67248c.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(getClass().getSimpleName());
        sb2.append(" ");
        if (m64911a() != null) {
            Object objM64920b = m64920b();
            sb2.append(m64925c(m64911a()).f67319a);
            sb2.append(SystemInfoUtil.COLON);
            if (objM64920b instanceof ByteBuffer) {
                C11824ci.m64880a((ByteBuffer) objM64920b, sb2);
            } else {
                sb2.append(objM64920b.toString());
            }
        }
        sb2.append(">");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f67248c.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: b */
    public Object m64920b() {
        return this.f67249a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m64924b(F f10) {
        return this.f67250b == f10;
    }

    public AbstractC11833cr(F f10, Object obj) {
        m64918a(f10, obj);
    }

    public AbstractC11833cr() {
        this.f67250b = null;
        this.f67249a = null;
    }

    /* JADX INFO: renamed from: a */
    private static Map m64909a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(m64907a(entry.getKey()), m64907a(entry.getValue()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    private static Set m64910a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(m64907a(it.next()));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    private static List m64908a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m64907a(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public F m64911a() {
        return this.f67250b;
    }

    /* JADX INFO: renamed from: a */
    public Object m64914a(F f10) {
        if (f10 == this.f67250b) {
            return m64920b();
        }
        StringBuilder sb2 = new StringBuilder("Cannot get the value of field ");
        sb2.append(f10);
        C18111b0.m88302a(sb2, " because union's set field is ", this.f67250b);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Object m64913a(int i10) {
        return m64914a(m64912a((short) i10));
    }

    /* JADX INFO: renamed from: a */
    public void m64918a(F f10, Object obj) {
        m64921b(f10, obj);
        this.f67250b = f10;
        this.f67249a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m64917a(int i10, Object obj) {
        m64918a(m64912a((short) i10), obj);
    }
}
