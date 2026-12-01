package com.baidu.navisdk.framework.lifecycle;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p483n.InterfaceC16370a;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4748b extends C1065y<Boolean> {

    /* JADX INFO: renamed from: a */
    private final String f22395a;

    /* JADX INFO: renamed from: b */
    private final Map<String, e> f22396b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final InterfaceC1017b0<Boolean> f22397c = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b$a */
    public class a implements InterfaceC1017b0<Boolean> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            HashMap map;
            synchronized (C4748b.this) {
                map = new HashMap(C4748b.this.f22396b);
            }
            if (map.isEmpty()) {
                C4748b.this.setValue(Boolean.FALSE);
                return;
            }
            Set<Map.Entry> setEntrySet = map.entrySet();
            if (EnumC7268i.COMMON.m38120d()) {
                StringBuilder sb2 = new StringBuilder("MultiOptionJudgement#onChanged --> judge failed, because ");
                boolean z10 = true;
                for (Map.Entry entry : setEntrySet) {
                    e eVar = (e) entry.getValue();
                    if (eVar != null && !eVar.mo21393a()) {
                        if (z10) {
                            z10 = false;
                        }
                        sb2.append("[");
                        sb2.append((String) entry.getKey());
                        sb2.append("] ");
                    }
                }
                sb2.append("is false!");
                if (!z10) {
                    EnumC7268i.COMMON.m38122e(C4748b.this.f22395a, sb2.toString());
                }
            }
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                e eVar2 = (e) ((Map.Entry) it.next()).getValue();
                if (eVar2 != null && !eVar2.mo21393a()) {
                    C4748b.this.setValue(Boolean.FALSE);
                    return;
                }
            }
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4748b.this.f22395a, "MultiOptionJudgement#onChanged --> judge success!");
            }
            C4748b.this.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b$b */
    public class b implements InterfaceC16370a<Boolean, Boolean> {
        public b(C4748b c4748b) {
        }

        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) {
            return bool;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b$c */
    public class c<X> implements InterfaceC1017b0<X> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f22399a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC16370a f22400b;

        public c(C4748b c4748b, d dVar, InterfaceC16370a interfaceC16370a) {
            this.f22399a = dVar;
            this.f22400b = interfaceC16370a;
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        public void onChanged(X x10) {
            this.f22399a.setValue(this.f22400b.apply(x10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo21393a();
    }

    public C4748b(String str) {
        this.f22395a = str + "::MultiOptionJudgement";
    }

    /* JADX INFO: renamed from: a */
    public boolean m21388a() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.f22396b);
        }
        for (Map.Entry entry : map.entrySet()) {
            e eVar = (e) entry.getValue();
            if (eVar != null && !eVar.mo21393a()) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (!enumC7268i.m38120d()) {
                    return false;
                }
                enumC7268i.m38122e(this.f22395a, "MultiOptionJudgement#onChanged --> judge failed, because " + ((String) entry.getKey()) + " is false!");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m21389b() {
        synchronized (this) {
            try {
                for (e eVar : this.f22396b.values()) {
                    if (eVar instanceof d) {
                        removeSource((d) eVar);
                    }
                }
                this.f22396b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f22397c.onChanged(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: c */
    public void m21390c() {
        this.f22397c.onChanged(Boolean.FALSE);
    }

    @Override // androidx.lifecycle.C1065y, androidx.lifecycle.AbstractC1063x
    public void onActive() {
        super.onActive();
    }

    @Override // androidx.lifecycle.C1065y, androidx.lifecycle.AbstractC1063x
    public void onInactive() {
        super.onInactive();
    }

    public String toString() {
        return "MultiOptionJudgement{value=" + getValue() + ", mOptionMap=" + this.f22396b + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.b$d */
    public static class d extends C1065y<Boolean> implements e {

        /* JADX INFO: renamed from: a */
        boolean f22401a;

        private d() {
            this.f22401a = false;
        }

        @Override // com.baidu.navisdk.framework.lifecycle.C4748b.e
        /* JADX INFO: renamed from: a */
        public boolean mo21393a() {
            return getValue() == null ? this.f22401a : getValue().booleanValue();
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21387a(String str, e eVar) {
        if (eVar instanceof d) {
            m21385a(str, (d) eVar, new b(this));
            return;
        }
        synchronized (this) {
            this.f22396b.put(str, eVar);
            this.f22397c.onChanged(Boolean.valueOf(eVar.mo21393a()));
        }
    }

    /* JADX INFO: renamed from: a */
    public <I> void m21385a(String str, AbstractC1063x<I> abstractC1063x, InterfaceC16370a<I, Boolean> interfaceC16370a) {
        d dVarM21382a = m21382a(abstractC1063x, interfaceC16370a);
        synchronized (this) {
            this.f22396b.put(str, dVarM21382a);
        }
        addSource(dVarM21382a, this.f22397c);
    }

    /* JADX INFO: renamed from: a */
    public <I> void m21386a(String str, AbstractC1063x<I> abstractC1063x, boolean z10, InterfaceC16370a<I, Boolean> interfaceC16370a) {
        d dVarM21382a = m21382a(abstractC1063x, interfaceC16370a);
        dVarM21382a.f22401a = z10;
        synchronized (this) {
            this.f22396b.put(str, dVarM21382a);
        }
        addSource(dVarM21382a, this.f22397c);
    }

    /* JADX INFO: renamed from: a */
    private <X> d m21382a(AbstractC1063x<X> abstractC1063x, InterfaceC16370a<X, Boolean> interfaceC16370a) {
        d dVar = new d(null);
        dVar.addSource(abstractC1063x, new c(this, dVar, interfaceC16370a));
        return dVar;
    }
}
