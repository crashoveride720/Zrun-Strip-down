package p031b9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AbstractC1035j;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.ComponentCallbacks2C8209k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p365h9.C14197l;

/* JADX INFO: renamed from: b9.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C1563m {

    /* JADX INFO: renamed from: a */
    public final Map<AbstractC1035j, ComponentCallbacks2C8209k> f7173a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final C1565o.b f7174b;

    /* JADX INFO: renamed from: b9.m$a */
    public class a implements InterfaceC1562l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1035j f7175a;

        public a(AbstractC1035j abstractC1035j) {
            this.f7175a = abstractC1035j;
        }

        @Override // p031b9.InterfaceC1562l
        public void onDestroy() {
            C1563m.this.f7173a.remove(this.f7175a);
        }

        @Override // p031b9.InterfaceC1562l
        public void onStart() {
        }

        @Override // p031b9.InterfaceC1562l
        public void onStop() {
        }
    }

    /* JADX INFO: renamed from: b9.m$b */
    public final class b implements InterfaceC1566p {

        /* JADX INFO: renamed from: a */
        public final FragmentManager f7177a;

        public b(FragmentManager fragmentManager) {
            this.f7177a = fragmentManager;
        }

        @Override // p031b9.InterfaceC1566p
        /* JADX INFO: renamed from: a */
        public Set<ComponentCallbacks2C8209k> mo8177a() {
            HashSet hashSet = new HashSet();
            m8181b(this.f7177a, hashSet);
            return hashSet;
        }

        /* JADX INFO: renamed from: b */
        public final void m8181b(FragmentManager fragmentManager, Set<ComponentCallbacks2C8209k> set) {
            List<Fragment> listM4898x0 = fragmentManager.m4898x0();
            int size = listM4898x0.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = listM4898x0.get(i10);
                m8181b(fragment.getChildFragmentManager(), set);
                ComponentCallbacks2C8209k componentCallbacks2C8209kM8179a = C1563m.this.m8179a(fragment.getLifecycle());
                if (componentCallbacks2C8209kM8179a != null) {
                    set.add(componentCallbacks2C8209kM8179a);
                }
            }
        }
    }

    public C1563m(C1565o.b bVar) {
        this.f7174b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacks2C8209k m8179a(AbstractC1035j abstractC1035j) {
        C14197l.m74659b();
        return this.f7173a.get(abstractC1035j);
    }

    /* JADX INFO: renamed from: b */
    public ComponentCallbacks2C8209k m8180b(Context context, ComponentCallbacks2C8200b componentCallbacks2C8200b, AbstractC1035j abstractC1035j, FragmentManager fragmentManager, boolean z10) {
        C14197l.m74659b();
        ComponentCallbacks2C8209k componentCallbacks2C8209kM8179a = m8179a(abstractC1035j);
        if (componentCallbacks2C8209kM8179a != null) {
            return componentCallbacks2C8209kM8179a;
        }
        C1561k c1561k = new C1561k(abstractC1035j);
        ComponentCallbacks2C8209k componentCallbacks2C8209kMo8189a = this.f7174b.mo8189a(componentCallbacks2C8200b, c1561k, new b(fragmentManager), context);
        this.f7173a.put(abstractC1035j, componentCallbacks2C8209kMo8189a);
        c1561k.mo8171b(new a(abstractC1035j));
        if (z10) {
            componentCallbacks2C8209kMo8189a.onStart();
        }
        return componentCallbacks2C8209kMo8189a;
    }
}
