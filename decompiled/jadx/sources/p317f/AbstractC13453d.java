package p317f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16556a;
import p340g.AbstractC13799a;
import p378hp.C14404a;
import p382i1.C14439e;
import p566q1.C17533c;
import p666uo.C19134r;
import ro.AbstractC18202c;

/* JADX INFO: renamed from: f.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13453d {

    /* JADX INFO: renamed from: h */
    public static final b f75366h = new b(null);

    /* JADX INFO: renamed from: a */
    public final Map<Integer, String> f75367a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final Map<String, Integer> f75368b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final Map<String, c> f75369c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final List<String> f75370d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient Map<String, a<?>> f75371e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final Map<String, Object> f75372f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f75373g = new Bundle();

    /* JADX INFO: renamed from: f.d$a */
    public static final class a<O> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13450a<O> f75374a;

        /* JADX INFO: renamed from: b */
        public final AbstractC13799a<?, O> f75375b;

        public a(InterfaceC13450a<O> interfaceC13450a, AbstractC13799a<?, O> abstractC13799a) {
            interfaceC13450a.getClass();
            abstractC13799a.getClass();
            this.f75374a = interfaceC13450a;
            this.f75375b = abstractC13799a;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC13450a<O> m72004a() {
            return this.f75374a;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC13799a<?, O> m72005b() {
            return this.f75375b;
        }
    }

    /* JADX INFO: renamed from: f.d$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final AbstractC1035j f75376a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC1043n> f75377b;

        public c(AbstractC1035j abstractC1035j) {
            abstractC1035j.getClass();
            this.f75376a = abstractC1035j;
            this.f75377b = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public final void m72006a(InterfaceC1043n interfaceC1043n) {
            interfaceC1043n.getClass();
            this.f75376a.mo5293a(interfaceC1043n);
            this.f75377b.add(interfaceC1043n);
        }

        /* JADX INFO: renamed from: b */
        public final void m72007b() {
            Iterator<T> it = this.f75377b.iterator();
            while (it.hasNext()) {
                this.f75376a.mo5296d((InterfaceC1043n) it.next());
            }
            this.f75377b.clear();
        }
    }

    /* JADX INFO: renamed from: f.d$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: f */
        public static final d f75378f = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(AbstractC18202c.f93315a.mo88499e(2147418112) + 65536);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: f.d$e */
    public static final class e<I> extends AbstractC13451b<I> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f75380b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC13799a<I, O> f75381c;

        public e(String str, AbstractC13799a<I, O> abstractC13799a) {
            this.f75380b = str;
            this.f75381c = abstractC13799a;
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: b */
        public void mo4754b(I i10, C14439e c14439e) throws Exception {
            Object obj = AbstractC13453d.this.f75368b.get(this.f75380b);
            Object obj2 = this.f75381c;
            if (obj == null) {
                C14404a.m75264a("Attempting to launch an unregistered ActivityResultLauncher with contract ", obj2, " and input ", i10, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            int iIntValue = ((Number) obj).intValue();
            AbstractC13453d.this.f75370d.add(this.f75380b);
            try {
                AbstractC13453d.this.mo69772i(iIntValue, this.f75381c, i10, c14439e);
            } catch (Exception e10) {
                AbstractC13453d.this.f75370d.remove(this.f75380b);
                throw e10;
            }
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: c */
        public void mo4755c() {
            AbstractC13453d.this.m72003o(this.f75380b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: f.d$f */
    public static final class f<I> extends AbstractC13451b<I> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f75383b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC13799a<I, O> f75384c;

        public f(String str, AbstractC13799a<I, O> abstractC13799a) {
            this.f75383b = str;
            this.f75384c = abstractC13799a;
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: b */
        public void mo4754b(I i10, C14439e c14439e) throws Exception {
            Object obj = AbstractC13453d.this.f75368b.get(this.f75383b);
            Object obj2 = this.f75384c;
            if (obj == null) {
                C14404a.m75264a("Attempting to launch an unregistered ActivityResultLauncher with contract ", obj2, " and input ", i10, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            int iIntValue = ((Number) obj).intValue();
            AbstractC13453d.this.f75370d.add(this.f75383b);
            try {
                AbstractC13453d.this.mo69772i(iIntValue, this.f75384c, i10, c14439e);
            } catch (Exception e10) {
                AbstractC13453d.this.f75370d.remove(this.f75383b);
                throw e10;
            }
        }

        @Override // p317f.AbstractC13451b
        /* JADX INFO: renamed from: c */
        public void mo4755c() {
            AbstractC13453d.this.m72003o(this.f75383b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71990a(AbstractC13453d abstractC13453d, String str, InterfaceC13450a interfaceC13450a, AbstractC13799a abstractC13799a, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (AbstractC1035j.a.ON_START != aVar) {
            if (AbstractC1035j.a.ON_STOP == aVar) {
                abstractC13453d.f75371e.remove(str);
                return;
            } else {
                if (AbstractC1035j.a.ON_DESTROY == aVar) {
                    abstractC13453d.m72003o(str);
                    return;
                }
                return;
            }
        }
        abstractC13453d.f75371e.put(str, new a<>(interfaceC13450a, abstractC13799a));
        if (abstractC13453d.f75372f.containsKey(str)) {
            Object obj = abstractC13453d.f75372f.get(str);
            abstractC13453d.f75372f.remove(str);
            interfaceC13450a.mo4908a(obj);
        }
        ActivityResult activityResult = (ActivityResult) C17533c.m85569a(abstractC13453d.f75373g, str, ActivityResult.class);
        if (activityResult != null) {
            abstractC13453d.f75373g.remove(str);
            interfaceC13450a.mo4908a(abstractC13799a.mo4919c(activityResult.getResultCode(), activityResult.getData()));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m71993d(int i10, String str) {
        this.f75367a.put(Integer.valueOf(i10), str);
        this.f75368b.put(str, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m71994e(int i10, int i11, Intent intent) {
        String str = this.f75367a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        m71996g(str, i11, intent, this.f75371e.get(str));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final <O> boolean m71995f(int i10, O o10) {
        String str = this.f75367a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a<?> aVar = this.f75371e.get(str);
        if ((aVar != null ? aVar.m72004a() : null) == null) {
            this.f75373g.remove(str);
            this.f75372f.put(str, o10);
            return true;
        }
        InterfaceC13450a<?> interfaceC13450aM72004a = aVar.m72004a();
        interfaceC13450aM72004a.getClass();
        if (!this.f75370d.remove(str)) {
            return true;
        }
        interfaceC13450aM72004a.mo4908a(o10);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final <O> void m71996g(String str, int i10, Intent intent, a<O> aVar) {
        if ((aVar != null ? aVar.m72004a() : null) == null || !this.f75370d.contains(str)) {
            this.f75372f.remove(str);
            this.f75373g.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            aVar.m72004a().mo4908a(aVar.m72005b().mo4919c(i10, intent));
            this.f75370d.remove(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m71997h() {
        for (Number number : C19134r.m92589o(d.f75378f)) {
            if (!this.f75367a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: i */
    public abstract <I, O> void mo69772i(int i10, AbstractC13799a<I, O> abstractC13799a, I i11, C14439e c14439e);

    /* JADX INFO: renamed from: j */
    public final void m71998j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f75370d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f75373g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f75368b.containsKey(str)) {
                Integer numRemove = this.f75368b.remove(str);
                if (!this.f75373g.containsKey(str)) {
                    C15520o0.m79915d(this.f75367a).remove(numRemove);
                }
            }
            Integer num = integerArrayList.get(i10);
            num.getClass();
            int iIntValue = num.intValue();
            String str2 = stringArrayList.get(i10);
            str2.getClass();
            m71993d(iIntValue, str2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m71999k(Bundle bundle) {
        bundle.getClass();
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f75368b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f75368b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f75370d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f75373g));
    }

    /* JADX INFO: renamed from: l */
    public final <I, O> AbstractC13451b<I> m72000l(final String str, LifecycleOwner lifecycleOwner, final AbstractC13799a<I, O> abstractC13799a, final InterfaceC13450a<O> interfaceC13450a) {
        str.getClass();
        lifecycleOwner.getClass();
        abstractC13799a.getClass();
        interfaceC13450a.getClass();
        AbstractC1035j lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            StringBuilder sb2 = new StringBuilder("LifecycleOwner ");
            sb2.append(lifecycleOwner);
            AbstractC1035j.b bVarMo5294b = lifecycle.mo5294b();
            sb2.append(" is attempting to register while current state is ");
            sb2.append(bVarMo5294b);
            sb2.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb2.toString().toString());
        }
        m72002n(str);
        c cVar = this.f75369c.get(str);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.m72006a(new InterfaceC1043n() { // from class: f.c
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, AbstractC1035j.a aVar) {
                AbstractC13453d.m71990a(this.f75362a, str, interfaceC13450a, abstractC13799a, lifecycleOwner2, aVar);
            }
        });
        this.f75369c.put(str, cVar);
        return new e(str, abstractC13799a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final <I, O> AbstractC13451b<I> m72001m(String str, AbstractC13799a<I, O> abstractC13799a, InterfaceC13450a<O> interfaceC13450a) {
        str.getClass();
        abstractC13799a.getClass();
        interfaceC13450a.getClass();
        m72002n(str);
        this.f75371e.put(str, new a<>(interfaceC13450a, abstractC13799a));
        if (this.f75372f.containsKey(str)) {
            Object obj = this.f75372f.get(str);
            this.f75372f.remove(str);
            interfaceC13450a.mo4908a(obj);
        }
        ActivityResult activityResult = (ActivityResult) C17533c.m85569a(this.f75373g, str, ActivityResult.class);
        if (activityResult != null) {
            this.f75373g.remove(str);
            interfaceC13450a.mo4908a(abstractC13799a.mo4919c(activityResult.getResultCode(), activityResult.getData()));
        }
        return new f(str, abstractC13799a);
    }

    /* JADX INFO: renamed from: n */
    public final void m72002n(String str) {
        if (this.f75368b.get(str) != null) {
            return;
        }
        m71993d(m71997h(), str);
    }

    /* JADX INFO: renamed from: o */
    public final void m72003o(String str) {
        Integer numRemove;
        str.getClass();
        if (!this.f75370d.contains(str) && (numRemove = this.f75368b.remove(str)) != null) {
            this.f75367a.remove(numRemove);
        }
        this.f75371e.remove(str);
        if (this.f75372f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f75372f.get(str));
            this.f75372f.remove(str);
        }
        if (this.f75373g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) C17533c.m85569a(this.f75373g, str, ActivityResult.class)));
            this.f75373g.remove(str);
        }
        c cVar = this.f75369c.get(str);
        if (cVar != null) {
            cVar.m72007b();
            this.f75369c.remove(str);
        }
    }

    /* JADX INFO: renamed from: f.d$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }
}
