package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.view.InterfaceC0761c0;
import androidx.core.view.InterfaceC0846x;
import androidx.fragment.R$id;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1061w;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.location.LocationConst;
import com.baidu.p055ar.C3091e0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11880q;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p269d.AbstractC12931v;
import p269d.C12910b;
import p269d.C12932w;
import p269d.InterfaceC12935z;
import p317f.AbstractC13451b;
import p317f.AbstractC13453d;
import p317f.InterfaceC13450a;
import p317f.InterfaceC13454e;
import p340g.AbstractC13799a;
import p340g.C13803e;
import p340g.C13804f;
import p382i1.C14445k;
import p382i1.C14457w;
import p382i1.InterfaceC14453s;
import p382i1.InterfaceC14454t;
import p402j1.InterfaceC14716b;
import p402j1.InterfaceC14717c;
import p403j2.C14721c;
import p430k5.C15239d;
import p430k5.InterfaceC15241f;
import p614rp.C18248r0;
import p630t1.InterfaceC18587a;
import retrofit2.C18113c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager {

    /* JADX INFO: renamed from: U */
    public static boolean f4146U = false;

    /* JADX INFO: renamed from: V */
    public static boolean f4147V = true;

    /* JADX INFO: renamed from: A */
    public Fragment f4148A;

    /* JADX INFO: renamed from: F */
    public AbstractC13451b<Intent> f4153F;

    /* JADX INFO: renamed from: G */
    public AbstractC13451b<IntentSenderRequest> f4154G;

    /* JADX INFO: renamed from: H */
    public AbstractC13451b<String[]> f4155H;

    /* JADX INFO: renamed from: J */
    public boolean f4157J;

    /* JADX INFO: renamed from: K */
    public boolean f4158K;

    /* JADX INFO: renamed from: L */
    public boolean f4159L;

    /* JADX INFO: renamed from: M */
    public boolean f4160M;

    /* JADX INFO: renamed from: N */
    public boolean f4161N;

    /* JADX INFO: renamed from: O */
    public ArrayList<C0962b> f4162O;

    /* JADX INFO: renamed from: P */
    public ArrayList<Boolean> f4163P;

    /* JADX INFO: renamed from: Q */
    public ArrayList<Fragment> f4164Q;

    /* JADX INFO: renamed from: R */
    public C0982k0 f4165R;

    /* JADX INFO: renamed from: S */
    public C14721c.c f4166S;

    /* JADX INFO: renamed from: b */
    public boolean f4169b;

    /* JADX INFO: renamed from: e */
    public ArrayList<Fragment> f4172e;

    /* JADX INFO: renamed from: g */
    public C12932w f4174g;

    /* JADX INFO: renamed from: x */
    public AbstractC0960a0<?> f4191x;

    /* JADX INFO: renamed from: y */
    public AbstractC1007x f4192y;

    /* JADX INFO: renamed from: z */
    public Fragment f4193z;

    /* JADX INFO: renamed from: a */
    public final ArrayList<InterfaceC0953m> f4168a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final C0992p0 f4170c = new C0992p0();

    /* JADX INFO: renamed from: d */
    public ArrayList<C0962b> f4171d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final LayoutInflaterFactory2C0963b0 f4173f = new LayoutInflaterFactory2C0963b0(this);

    /* JADX INFO: renamed from: h */
    public C0962b f4175h = null;

    /* JADX INFO: renamed from: i */
    public boolean f4176i = false;

    /* JADX INFO: renamed from: j */
    public final AbstractC12931v f4177j = new C0942b(false);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f4178k = new AtomicInteger();

    /* JADX INFO: renamed from: l */
    public final Map<String, BackStackState> f4179l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m */
    public final Map<String, Bundle> f4180m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    public final Map<String, Object> f4181n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o */
    public ArrayList<InterfaceC0952l> f4182o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    public final C0966c0 f4183p = new C0966c0(this);

    /* JADX INFO: renamed from: q */
    public final CopyOnWriteArrayList<InterfaceC0984l0> f4184q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r */
    public final InterfaceC18587a<Configuration> f4185r = new InterfaceC18587a() { // from class: androidx.fragment.app.d0
        @Override // p630t1.InterfaceC18587a
        public final void accept(Object obj) {
            FragmentManager.m4783f(this.f4256a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s */
    public final InterfaceC18587a<Integer> f4186s = new InterfaceC18587a() { // from class: androidx.fragment.app.e0
        @Override // p630t1.InterfaceC18587a
        public final void accept(Object obj) {
            FragmentManager.m4777a(this.f4304a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t */
    public final InterfaceC18587a<C14445k> f4187t = new InterfaceC18587a() { // from class: androidx.fragment.app.f0
        @Override // p630t1.InterfaceC18587a
        public final void accept(Object obj) {
            FragmentManager.m4781e(this.f4306a, (C14445k) obj);
        }
    };

    /* JADX INFO: renamed from: u */
    public final InterfaceC18587a<C14457w> f4188u = new InterfaceC18587a() { // from class: androidx.fragment.app.g0
        @Override // p630t1.InterfaceC18587a
        public final void accept(Object obj) {
            FragmentManager.m4780d(this.f4309a, (C14457w) obj);
        }
    };

    /* JADX INFO: renamed from: v */
    public final InterfaceC0761c0 f4189v = new C0943c();

    /* JADX INFO: renamed from: w */
    public int f4190w = -1;

    /* JADX INFO: renamed from: B */
    public C1011z f4149B = null;

    /* JADX INFO: renamed from: C */
    public C1011z f4150C = new C0944d();

    /* JADX INFO: renamed from: D */
    public InterfaceC0961a1 f4151D = null;

    /* JADX INFO: renamed from: E */
    public InterfaceC0961a1 f4152E = new C0945e();

    /* JADX INFO: renamed from: I */
    public ArrayDeque<LaunchedFragmentInfo> f4156I = new ArrayDeque<>();

    /* JADX INFO: renamed from: T */
    public Runnable f4167T = new RunnableC0946f();

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$a */
    public class C0941a implements InterfaceC13450a<Map<String, Boolean>> {
        public C0941a() {
        }

        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4908a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.f4156I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f4194a;
            int i11 = launchedFragmentInfoPollFirst.f4195b;
            Fragment fragmentM5094i = FragmentManager.this.f4170c.m5094i(str);
            if (fragmentM5094i != null) {
                fragmentM5094i.onRequestPermissionsResult(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$b */
    public class C0942b extends AbstractC12931v {
        public C0942b(boolean z10) {
            super(z10);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: c */
        public void mo4910c() {
            if (FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.f4147V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f4147V) {
                FragmentManager.this.m4876q();
            }
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            if (FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.f4147V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.m4804H0();
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: e */
        public void mo4912e(C12910b c12910b) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.f4147V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f4175h != null) {
                Iterator<AbstractC1012z0> it = fragmentManager.m4894w(new ArrayList<>(Collections.singletonList(FragmentManager.this.f4175h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().m5216y(c12910b);
                }
                Iterator<InterfaceC0952l> it2 = FragmentManager.this.f4182o.iterator();
                while (it2.hasNext()) {
                    it2.next().m4939d(c12910b);
                }
            }
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: f */
        public void mo4913f(C12910b c12910b) {
            if (FragmentManager.m4776L0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.f4147V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f4147V) {
                FragmentManager.this.m4838Z();
                FragmentManager.this.m4852g1();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$c */
    public class C0943c implements InterfaceC0761c0 {
        public C0943c() {
        }

        @Override // androidx.core.view.InterfaceC0761c0
        /* JADX INFO: renamed from: a */
        public void mo3948a(Menu menu) {
            FragmentManager.this.m4812M(menu);
        }

        @Override // androidx.core.view.InterfaceC0761c0
        /* JADX INFO: renamed from: b */
        public void mo3949b(Menu menu) {
            FragmentManager.this.m4820Q(menu);
        }

        @Override // androidx.core.view.InterfaceC0761c0
        /* JADX INFO: renamed from: c */
        public boolean mo3950c(MenuItem menuItem) {
            return FragmentManager.this.m4811L(menuItem);
        }

        @Override // androidx.core.view.InterfaceC0761c0
        /* JADX INFO: renamed from: d */
        public void mo3951d(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m4798E(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$d */
    public class C0944d extends C1011z {
        public C0944d() {
        }

        @Override // androidx.fragment.app.C1011z
        /* JADX INFO: renamed from: a */
        public Fragment mo4914a(ClassLoader classLoader, String str) {
            return FragmentManager.this.m4901y0().m5173b(FragmentManager.this.m4901y0().m4950f(), str, null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$e */
    public class C0945e implements InterfaceC0961a1 {
        public C0945e() {
        }

        @Override // androidx.fragment.app.InterfaceC0961a1
        /* JADX INFO: renamed from: a */
        public AbstractC1012z0 mo4915a(ViewGroup viewGroup) {
            return new C0969e(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$f */
    public class RunnableC0946f implements Runnable {
        public RunnableC0946f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m4844c0(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$g */
    public class C0947g implements InterfaceC0984l0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Fragment f4202a;

        public C0947g(Fragment fragment) {
            this.f4202a = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC0984l0
        /* JADX INFO: renamed from: a */
        public void mo4765a(FragmentManager fragmentManager, Fragment fragment) {
            this.f4202a.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$h */
    public class C0948h implements InterfaceC13450a<ActivityResult> {
        public C0948h() {
        }

        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4908a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.f4156I.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfoPollLast.f4194a;
            int i10 = launchedFragmentInfoPollLast.f4195b;
            Fragment fragmentM5094i = FragmentManager.this.f4170c.m5094i(str);
            if (fragmentM5094i != null) {
                fragmentM5094i.onActivityResult(i10, activityResult.getResultCode(), activityResult.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$i */
    public class C0949i implements InterfaceC13450a<ActivityResult> {
        public C0949i() {
        }

        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4908a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.f4156I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f4194a;
            int i10 = launchedFragmentInfoPollFirst.f4195b;
            Fragment fragmentM5094i = FragmentManager.this.f4170c.m5094i(str);
            if (fragmentM5094i != null) {
                fragmentM5094i.onActivityResult(i10, activityResult.getResultCode(), activityResult.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$j */
    public static class C0950j extends AbstractC13799a<IntentSenderRequest, ActivityResult> {
        @Override // p340g.AbstractC13799a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo4918a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.C0479a(intentSenderRequest.getIntentSender()).m1756b(null).m1757c(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).m1755a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p340g.AbstractC13799a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult mo4919c(int i10, Intent intent) {
            return new ActivityResult(i10, intent);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$k */
    public static abstract class AbstractC0951k {
        @Deprecated
        /* JADX INFO: renamed from: a */
        public void m4922a(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m4923b(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: c */
        public void m4924c(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: d */
        public void m4925d(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: e */
        public void m4926e(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: f */
        public void m4927f(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: g */
        public void m4928g(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: h */
        public void m4929h(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: i */
        public void m4930i(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: j */
        public void m4931j(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: k */
        public void m4932k(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: l */
        public void m4933l(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: m */
        public abstract void mo4934m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle);

        /* JADX INFO: renamed from: n */
        public void m4935n(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$l */
    public interface InterfaceC0952l {
        /* JADX INFO: renamed from: a */
        default void m4936a(Fragment fragment, boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        default void m4937b(Fragment fragment, boolean z10) {
        }

        /* JADX INFO: renamed from: c */
        default void m4938c() {
        }

        /* JADX INFO: renamed from: d */
        default void m4939d(C12910b c12910b) {
        }

        void onBackStackChanged();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$m */
    public interface InterfaceC0953m {
        /* JADX INFO: renamed from: a */
        boolean mo4940a(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$n */
    public class C0954n implements InterfaceC0953m {

        /* JADX INFO: renamed from: a */
        public final String f4206a;

        /* JADX INFO: renamed from: b */
        public final int f4207b;

        /* JADX INFO: renamed from: c */
        public final int f4208c;

        public C0954n(String str, int i10, int i11) {
            this.f4206a = str;
            this.f4207b = i10;
            this.f4208c = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0953m
        /* JADX INFO: renamed from: a */
        public boolean mo4940a(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f4148A;
            if (fragment == null || this.f4207b >= 0 || this.f4206a != null || !fragment.getChildFragmentManager().m4843b1()) {
                return FragmentManager.this.m4848e1(arrayList, arrayList2, this.f4206a, this.f4207b, this.f4208c);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$o */
    public class C0955o implements InterfaceC0953m {
        public C0955o() {
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0953m
        /* JADX INFO: renamed from: a */
        public boolean mo4940a(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
            boolean zM4850f1 = FragmentManager.this.m4850f1(arrayList, arrayList2);
            if (!FragmentManager.this.f4182o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<C0962b> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.m4874p0(it.next()));
                }
                for (InterfaceC0952l interfaceC0952l : FragmentManager.this.f4182o) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        interfaceC0952l.m4937b((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zM4850f1;
        }
    }

    /* JADX INFO: renamed from: F0 */
    public static Fragment m4775F0(View view) {
        Object tag = view.getTag(R$id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public static boolean m4776L0(int i10) {
        return f4146U || Log.isLoggable("FragmentManager", i10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m4777a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.m4815N0() && num.intValue() == 80) {
            fragmentManager.m4803H(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m4779c(FragmentManager fragmentManager) {
        Iterator<InterfaceC0952l> it = fragmentManager.f4182o.iterator();
        while (it.hasNext()) {
            it.next().m4938c();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m4780d(FragmentManager fragmentManager, C14457w c14457w) {
        if (fragmentManager.m4815N0()) {
            fragmentManager.m4818P(c14457w.m75561a(), false);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m4781e(FragmentManager fragmentManager, C14445k c14445k) {
        if (fragmentManager.m4815N0()) {
            fragmentManager.m4805I(c14445k.m75418a(), false);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static void m4782e0(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C0962b c0962b = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                c0962b.m4973w(-1);
                c0962b.m4958C();
            } else {
                c0962b.m4973w(1);
                c0962b.m4957B();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m4783f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.m4815N0()) {
            fragmentManager.m4792B(configuration, false);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static FragmentManager m4786m0(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM4787n0 = m4787n0(view);
        if (fragmentM4787n0 != null) {
            if (fragmentM4787n0.isAdded()) {
                return fragmentM4787n0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentM4787n0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        C1061w.m5370a("View ", view, " is not within a subclass of FragmentActivity.");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public static Fragment m4787n0(View view) {
        while (view != null) {
            Fragment fragmentM4775F0 = m4775F0(view);
            if (fragmentM4775F0 != null) {
                return fragmentM4775F0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    public static int m4788o1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 == 4099) {
            return 4099;
        }
        if (i10 != 4100) {
            return 0;
        }
        return C11880q.a.f67712v;
    }

    /* JADX INFO: renamed from: A */
    public void m4789A() {
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        m4828U(0);
    }

    /* JADX INFO: renamed from: A0 */
    public C0966c0 m4790A0() {
        return this.f4183p;
    }

    /* JADX INFO: renamed from: A1 */
    public final void m4791A1() {
        synchronized (this.f4168a) {
            try {
                if (!this.f4168a.isEmpty()) {
                    this.f4177j.m69791j(true);
                    if (m4776L0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = m4880r0() > 0 && m4821Q0(this.f4193z);
                if (m4776L0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.f4177j.m69791j(z10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m4792B(Configuration configuration, boolean z10) {
        if (z10 && (this.f4191x instanceof InterfaceC14716b)) {
            m4902y1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.m4792B(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public Fragment m4793B0() {
        return this.f4193z;
    }

    /* JADX INFO: renamed from: C */
    public boolean m4794C(MenuItem menuItem) {
        if (this.f4190w < 1) {
            return false;
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    public Fragment m4795C0() {
        return this.f4148A;
    }

    /* JADX INFO: renamed from: D */
    public void m4796D() {
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        m4828U(1);
    }

    /* JADX INFO: renamed from: D0 */
    public InterfaceC0961a1 m4797D0() {
        InterfaceC0961a1 interfaceC0961a1 = this.f4151D;
        if (interfaceC0961a1 != null) {
            return interfaceC0961a1;
        }
        Fragment fragment = this.f4193z;
        return fragment != null ? fragment.mFragmentManager.m4797D0() : this.f4152E;
    }

    /* JADX INFO: renamed from: E */
    public boolean m4798E(Menu menu, MenuInflater menuInflater) {
        if (this.f4190w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null && m4819P0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f4172e != null) {
            for (int i10 = 0; i10 < this.f4172e.size(); i10++) {
                Fragment fragment2 = this.f4172e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f4172e = arrayList;
        return z10;
    }

    /* JADX INFO: renamed from: E0 */
    public C14721c.c m4799E0() {
        return this.f4166S;
    }

    /* JADX INFO: renamed from: F */
    public void m4800F() {
        this.f4160M = true;
        m4844c0(true);
        m4838Z();
        m4888u();
        m4828U(-1);
        Object obj = this.f4191x;
        if (obj instanceof InterfaceC14717c) {
            ((InterfaceC14717c) obj).removeOnTrimMemoryListener(this.f4186s);
        }
        Object obj2 = this.f4191x;
        if (obj2 instanceof InterfaceC14716b) {
            ((InterfaceC14716b) obj2).removeOnConfigurationChangedListener(this.f4185r);
        }
        Object obj3 = this.f4191x;
        if (obj3 instanceof InterfaceC14453s) {
            ((InterfaceC14453s) obj3).removeOnMultiWindowModeChangedListener(this.f4187t);
        }
        Object obj4 = this.f4191x;
        if (obj4 instanceof InterfaceC14454t) {
            ((InterfaceC14454t) obj4).removeOnPictureInPictureModeChangedListener(this.f4188u);
        }
        Object obj5 = this.f4191x;
        if ((obj5 instanceof InterfaceC0846x) && this.f4193z == null) {
            ((InterfaceC0846x) obj5).removeMenuProvider(this.f4189v);
        }
        this.f4191x = null;
        this.f4192y = null;
        this.f4193z = null;
        if (this.f4174g != null) {
            this.f4177j.m69789h();
            this.f4174g = null;
        }
        AbstractC13451b<Intent> abstractC13451b = this.f4153F;
        if (abstractC13451b != null) {
            abstractC13451b.mo4755c();
            this.f4154G.mo4755c();
            this.f4155H.mo4755c();
        }
    }

    /* JADX INFO: renamed from: G */
    public void m4801G() {
        m4828U(1);
    }

    /* JADX INFO: renamed from: G0 */
    public C1015a1 m4802G0(Fragment fragment) {
        return this.f4165R.m5046P(fragment);
    }

    /* JADX INFO: renamed from: H */
    public void m4803H(boolean z10) {
        if (z10 && (this.f4191x instanceof InterfaceC14717c)) {
            m4902y1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.m4803H(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    public void m4804H0() {
        this.f4176i = true;
        m4844c0(true);
        this.f4176i = false;
        if (!f4147V || this.f4175h == null) {
            if (this.f4177j.m69788g()) {
                if (m4776L0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                m4843b1();
                return;
            } else {
                if (m4776L0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f4174g.m69804l();
                return;
            }
        }
        if (!this.f4182o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(m4874p0(this.f4175h));
            for (InterfaceC0952l interfaceC0952l : this.f4182o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    interfaceC0952l.m4936a((Fragment) it.next(), true);
                }
            }
        }
        Iterator<AbstractC0994q0.a> it2 = this.f4175h.f4352c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().f4370b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<AbstractC1012z0> it3 = m4894w(new ArrayList<>(Collections.singletonList(this.f4175h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().m5199f();
        }
        Iterator<AbstractC0994q0.a> it4 = this.f4175h.f4352c.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = it4.next().f4370b;
            if (fragment2 != null && fragment2.mContainer == null) {
                m4897x(fragment2).m5073m();
            }
        }
        this.f4175h = null;
        m4791A1();
        if (m4776L0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f4177j.m69788g() + " for  FragmentManager " + this);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m4805I(boolean z10, boolean z11) {
        if (z11 && (this.f4191x instanceof InterfaceC14453s)) {
            m4902y1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m4805I(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    public void m4806I0(Fragment fragment) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m4893v1(fragment);
    }

    /* JADX INFO: renamed from: J */
    public void m4807J(Fragment fragment) {
        Iterator<InterfaceC0984l0> it = this.f4184q.iterator();
        while (it.hasNext()) {
            it.next().mo4765a(this, fragment);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public void m4808J0(Fragment fragment) {
        if (fragment.mAdded && m4813M0(fragment)) {
            this.f4157J = true;
        }
    }

    /* JADX INFO: renamed from: K */
    public void m4809K() {
        for (Fragment fragment : this.f4170c.m5097l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.m4809K();
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m4810K0() {
        return this.f4160M;
    }

    /* JADX INFO: renamed from: L */
    public boolean m4811L(MenuItem menuItem) {
        if (this.f4190w < 1) {
            return false;
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public void m4812M(Menu menu) {
        if (this.f4190w < 1) {
            return;
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m4813M0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m4879r();
    }

    /* JADX INFO: renamed from: N */
    public final void m4814N(Fragment fragment) {
        if (fragment == null || !fragment.equals(m4853h0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m4815N0() {
        Fragment fragment = this.f4193z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f4193z.getParentFragmentManager().m4815N0();
    }

    /* JADX INFO: renamed from: O */
    public void m4816O() {
        m4828U(5);
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m4817O0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* JADX INFO: renamed from: P */
    public void m4818P(boolean z10, boolean z11) {
        if (z11 && (this.f4191x instanceof InterfaceC14454t)) {
            m4902y1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m4818P(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public boolean m4819P0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m4820Q(Menu menu) {
        boolean z10 = false;
        if (this.f4190w < 1) {
            return false;
        }
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null && m4819P0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m4821Q0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.m4795C0()) && m4821Q0(fragmentManager.f4193z);
    }

    /* JADX INFO: renamed from: R */
    public void m4822R() {
        m4791A1();
        m4814N(this.f4148A);
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m4823R0(int i10) {
        return this.f4190w >= i10;
    }

    /* JADX INFO: renamed from: S */
    public void m4824S() {
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        m4828U(7);
    }

    /* JADX INFO: renamed from: S0 */
    public boolean m4825S0() {
        return this.f4158K || this.f4159L;
    }

    /* JADX INFO: renamed from: T */
    public void m4826T() {
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        m4828U(5);
    }

    /* JADX INFO: renamed from: T0 */
    public void m4827T0(Fragment fragment, String[] strArr, int i10) {
        if (this.f4155H == null) {
            this.f4191x.m4953l(fragment, strArr, i10);
            return;
        }
        this.f4156I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        this.f4155H.m71989a(strArr);
    }

    /* JADX INFO: renamed from: U */
    public final void m4828U(int i10) {
        try {
            this.f4169b = true;
            this.f4170c.m5089d(i10);
            m4833W0(i10, false);
            Iterator<AbstractC1012z0> it = m4891v().iterator();
            while (it.hasNext()) {
                it.next().m5208o();
            }
            this.f4169b = false;
            m4844c0(true);
        } catch (Throwable th2) {
            this.f4169b = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: U0 */
    public void m4829U0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.f4153F == null) {
            this.f4191x.m4954n(fragment, intent, i10, bundle);
            return;
        }
        this.f4156I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f4153F.m71989a(intent);
    }

    /* JADX INFO: renamed from: V */
    public void m4830V() {
        this.f4159L = true;
        this.f4165R.m5049S(true);
        m4828U(4);
    }

    /* JADX INFO: renamed from: V0 */
    public void m4831V0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.f4154G == null) {
            this.f4191x.m4955o(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (m4776L0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestM1755a = new IntentSenderRequest.C0479a(intentSender).m1756b(intent).m1757c(i12, i11).m1755a();
        this.f4156I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (m4776L0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f4154G.m71989a(intentSenderRequestM1755a);
    }

    /* JADX INFO: renamed from: W */
    public void m4832W() {
        m4828U(2);
    }

    /* JADX INFO: renamed from: W0 */
    public void m4833W0(int i10, boolean z10) {
        AbstractC0960a0<?> abstractC0960a0;
        if (this.f4191x == null && i10 != -1) {
            C18248r0.m88772a("No activity");
            return;
        }
        if (z10 || i10 != this.f4190w) {
            this.f4190w = i10;
            this.f4170c.m5105t();
            m4899x1();
            if (this.f4157J && (abstractC0960a0 = this.f4191x) != null && this.f4190w == 7) {
                abstractC0960a0.mo4770p();
                this.f4157J = false;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m4834X() {
        if (this.f4161N) {
            this.f4161N = false;
            m4899x1();
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m4835X0() {
        if (this.f4191x == null) {
            return;
        }
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        for (Fragment fragment : this.f4170c.m5100o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m4836Y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f4170c.m5090e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f4172e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f4172e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f4171d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                C0962b c0962b = this.f4171d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c0962b.toString());
                c0962b.m4976z(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f4178k.get());
        synchronized (this.f4168a) {
            try {
                int size3 = this.f4168a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        InterfaceC0953m interfaceC0953m = this.f4168a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(interfaceC0953m);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f4191x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f4192y);
        if (this.f4193z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f4193z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f4190w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f4158K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f4159L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f4160M);
        if (this.f4157J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f4157J);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m4837Y0(FragmentContainerView fragmentContainerView) {
        View view;
        for (C0990o0 c0990o0 : this.f4170c.m5096k()) {
            Fragment fragmentM5071k = c0990o0.m5071k();
            if (fragmentM5071k.mContainerId == fragmentContainerView.getId() && (view = fragmentM5071k.mView) != null && view.getParent() == null) {
                fragmentM5071k.mContainer = fragmentContainerView;
                c0990o0.m5062b();
                c0990o0.m5073m();
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m4838Z() {
        Iterator<AbstractC1012z0> it = m4891v().iterator();
        while (it.hasNext()) {
            it.next().m5208o();
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public void m4839Z0(C0990o0 c0990o0) {
        Fragment fragmentM5071k = c0990o0.m5071k();
        if (fragmentM5071k.mDeferStart) {
            if (this.f4169b) {
                this.f4161N = true;
            } else {
                fragmentM5071k.mDeferStart = false;
                c0990o0.m5073m();
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m4840a0(InterfaceC0953m interfaceC0953m, boolean z10) {
        if (!z10) {
            if (this.f4191x == null) {
                if (this.f4160M) {
                    C18248r0.m88772a("FragmentManager has been destroyed");
                    return;
                } else {
                    C18248r0.m88772a("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            m4882s();
        }
        synchronized (this.f4168a) {
            try {
                if (this.f4191x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f4168a.add(interfaceC0953m);
                    m4881r1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a1 */
    public void m4841a1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            m4840a0(new C0954n(null, i10, i11), z10);
        } else {
            C3091e0.m13616a("Bad id: ", i10);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m4842b0(boolean z10) {
        if (this.f4169b) {
            C18248r0.m88772a("FragmentManager is already executing transactions");
            return;
        }
        if (this.f4191x == null) {
            if (this.f4160M) {
                C18248r0.m88772a("FragmentManager has been destroyed");
                return;
            } else {
                C18248r0.m88772a("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.f4191x.m4952h().getLooper()) {
            C18248r0.m88772a("Must be called from main thread of fragment host");
            return;
        }
        if (!z10) {
            m4882s();
        }
        if (this.f4162O == null) {
            this.f4162O = new ArrayList<>();
            this.f4163P = new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: b1 */
    public boolean m4843b1() {
        return m4847d1(null, -1, 0);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m4844c0(boolean z10) {
        C0962b c0962b;
        m4842b0(z10);
        boolean z11 = false;
        if (!this.f4176i && (c0962b = this.f4175h) != null) {
            c0962b.f4241u = false;
            c0962b.m4974x();
            if (m4776L0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f4175h + " as part of execPendingActions for actions " + this.f4168a);
            }
            this.f4175h.m4975y(false, false);
            this.f4168a.add(0, this.f4175h);
            Iterator<AbstractC0994q0.a> it = this.f4175h.f4352c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4370b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f4175h = null;
        }
        while (m4877q0(this.f4162O, this.f4163P)) {
            z11 = true;
            this.f4169b = true;
            try {
                m4863k1(this.f4162O, this.f4163P);
                m4885t();
            } catch (Throwable th2) {
                m4885t();
                throw th2;
            }
        }
        m4791A1();
        m4834X();
        this.f4170c.m5087b();
        return z11;
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m4845c1(int i10, int i11) {
        if (i10 >= 0) {
            return m4847d1(null, i10, i11);
        }
        C3091e0.m13616a("Bad id: ", i10);
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public void m4846d0(InterfaceC0953m interfaceC0953m, boolean z10) {
        if (z10 && (this.f4191x == null || this.f4160M)) {
            return;
        }
        m4842b0(z10);
        C0962b c0962b = this.f4175h;
        boolean z11 = false;
        if (c0962b != null) {
            c0962b.f4241u = false;
            c0962b.m4974x();
            if (m4776L0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f4175h + " as part of execSingleAction for action " + interfaceC0953m);
            }
            this.f4175h.m4975y(false, false);
            boolean zMo4940a = this.f4175h.mo4940a(this.f4162O, this.f4163P);
            Iterator<AbstractC0994q0.a> it = this.f4175h.f4352c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4370b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f4175h = null;
            z11 = zMo4940a;
        }
        boolean zMo4940a2 = interfaceC0953m.mo4940a(this.f4162O, this.f4163P);
        if (z11 || zMo4940a2) {
            this.f4169b = true;
            try {
                m4863k1(this.f4162O, this.f4163P);
                m4885t();
            } catch (Throwable th2) {
                m4885t();
                throw th2;
            }
        }
        m4791A1();
        m4834X();
        this.f4170c.m5087b();
    }

    /* JADX INFO: renamed from: d1 */
    public final boolean m4847d1(String str, int i10, int i11) {
        m4844c0(false);
        m4842b0(true);
        Fragment fragment = this.f4148A;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().m4843b1()) {
            return true;
        }
        boolean zM4848e1 = m4848e1(this.f4162O, this.f4163P, str, i10, i11);
        if (zM4848e1) {
            this.f4169b = true;
            try {
                m4863k1(this.f4162O, this.f4163P);
                m4885t();
            } catch (Throwable th2) {
                m4885t();
                throw th2;
            }
        }
        m4791A1();
        m4834X();
        this.f4170c.m5087b();
        return zM4848e1;
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m4848e1(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iM4856i0 = m4856i0(str, i10, (i11 & 1) != 0);
        if (iM4856i0 < 0) {
            return false;
        }
        for (int size = this.f4171d.size() - 1; size >= iM4856i0; size--) {
            arrayList.add(this.f4171d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4849f0(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f4367r;
        ArrayList<Fragment> arrayList3 = this.f4164Q;
        if (arrayList3 == null) {
            this.f4164Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f4164Q.addAll(this.f4170c.m5100o());
        Fragment fragmentM4795C0 = m4795C0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C0962b c0962b = arrayList.get(i12);
            boolean zBooleanValue = arrayList2.get(i12).booleanValue();
            ArrayList<Fragment> arrayList4 = this.f4164Q;
            fragmentM4795C0 = !zBooleanValue ? c0962b.m4959D(arrayList4, fragmentM4795C0) : c0962b.m4962G(arrayList4, fragmentM4795C0);
            z11 = z11 || c0962b.f4358i;
        }
        this.f4164Q.clear();
        if (!z10 && this.f4190w >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<AbstractC0994q0.a> it = arrayList.get(i13).f4352c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f4370b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f4170c.m5103r(m4897x(fragment));
                    }
                }
            }
        }
        m4782e0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue2 = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && !this.f4182o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C0962b> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(m4874p0(it2.next()));
            }
            if (this.f4175h == null) {
                for (InterfaceC0952l interfaceC0952l : this.f4182o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        interfaceC0952l.m4937b((Fragment) it3.next(), zBooleanValue2);
                    }
                }
                for (InterfaceC0952l interfaceC0952l2 : this.f4182o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        interfaceC0952l2.m4936a((Fragment) it4.next(), zBooleanValue2);
                    }
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            C0962b c0962b2 = arrayList.get(i14);
            if (zBooleanValue2) {
                for (int size = c0962b2.f4352c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = c0962b2.f4352c.get(size).f4370b;
                    if (fragment2 != null) {
                        m4897x(fragment2).m5073m();
                    }
                }
            } else {
                Iterator<AbstractC0994q0.a> it5 = c0962b2.f4352c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f4370b;
                    if (fragment3 != null) {
                        m4897x(fragment3).m5073m();
                    }
                }
            }
        }
        m4833W0(this.f4190w, true);
        for (AbstractC1012z0 abstractC1012z0 : m4894w(arrayList, i10, i11)) {
            abstractC1012z0.m5196B(zBooleanValue2);
            abstractC1012z0.m5215x();
            abstractC1012z0.m5205l();
        }
        while (i10 < i11) {
            C0962b c0962b3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && c0962b3.f4242v >= 0) {
                c0962b3.f4242v = -1;
            }
            c0962b3.m4961F();
            i10++;
        }
        if (z11) {
            m4868m1();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m4850f1(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f4168a);
        }
        if (this.f4171d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<C0962b> arrayList3 = this.f4171d;
        C0962b c0962b = arrayList3.get(arrayList3.size() - 1);
        this.f4175h = c0962b;
        Iterator<AbstractC0994q0.a> it = c0962b.f4352c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f4370b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return m4848e1(arrayList, arrayList2, null, -1, 0);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m4851g0() {
        boolean zM4844c0 = m4844c0(true);
        m4872o0();
        return zM4844c0;
    }

    /* JADX INFO: renamed from: g1 */
    public void m4852g1() {
        m4840a0(new C0955o(), false);
    }

    /* JADX INFO: renamed from: h0 */
    public Fragment m4853h0(String str) {
        return this.f4170c.m5091f(str);
    }

    /* JADX INFO: renamed from: h1 */
    public void m4854h1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m4902y1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* JADX INFO: renamed from: i */
    public void m4855i(C0962b c0962b) {
        this.f4171d.add(c0962b);
    }

    /* JADX INFO: renamed from: i0 */
    public final int m4856i0(String str, int i10, boolean z10) {
        if (this.f4171d.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f4171d.size() - 1;
        }
        int size = this.f4171d.size() - 1;
        while (size >= 0) {
            C0962b c0962b = this.f4171d.get(size);
            if ((str != null && str.equals(c0962b.m4960E())) || (i10 >= 0 && i10 == c0962b.f4242v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f4171d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0962b c0962b2 = this.f4171d.get(size - 1);
            if ((str == null || !str.equals(c0962b2.m4960E())) && (i10 < 0 || i10 != c0962b2.f4242v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: i1 */
    public void m4857i1(AbstractC0951k abstractC0951k, boolean z10) {
        this.f4183p.m4991o(abstractC0951k, z10);
    }

    /* JADX INFO: renamed from: j */
    public C0990o0 m4858j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            C14721c.m76439e(fragment, str);
        }
        if (m4776L0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C0990o0 c0990o0M4897x = m4897x(fragment);
        fragment.mFragmentManager = this;
        this.f4170c.m5103r(c0990o0M4897x);
        if (!fragment.mDetached) {
            this.f4170c.m5086a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m4813M0(fragment)) {
                this.f4157J = true;
            }
        }
        return c0990o0M4897x;
    }

    /* JADX INFO: renamed from: j0 */
    public Fragment m4859j0(int i10) {
        return this.f4170c.m5092g(i10);
    }

    /* JADX INFO: renamed from: j1 */
    public void m4860j1(Fragment fragment) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f4170c.m5106u(fragment);
        if (m4813M0(fragment)) {
            this.f4157J = true;
        }
        fragment.mRemoving = true;
        m4893v1(fragment);
    }

    /* JADX INFO: renamed from: k */
    public void m4861k(InterfaceC0984l0 interfaceC0984l0) {
        this.f4184q.add(interfaceC0984l0);
    }

    /* JADX INFO: renamed from: k0 */
    public Fragment m4862k0(String str) {
        return this.f4170c.m5093h(str);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m4863k1(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            C18248r0.m88772a("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f4367r) {
                if (i11 != i10) {
                    m4849f0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f4367r) {
                        i11++;
                    }
                }
                m4849f0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            m4849f0(arrayList, arrayList2, i11, size);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m4864l(Fragment fragment) {
        this.f4165R.m5051a(fragment);
    }

    /* JADX INFO: renamed from: l0 */
    public Fragment m4865l0(String str) {
        return this.f4170c.m5094i(str);
    }

    /* JADX INFO: renamed from: l1 */
    public void m4866l1(Fragment fragment) {
        this.f4165R.m5048R(fragment);
    }

    /* JADX INFO: renamed from: m */
    public int m4867m() {
        return this.f4178k.getAndIncrement();
    }

    /* JADX INFO: renamed from: m1 */
    public final void m4868m1() {
        for (int i10 = 0; i10 < this.f4182o.size(); i10++) {
            this.f4182o.get(i10).onBackStackChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public void m4869n(AbstractC0960a0<?> abstractC0960a0, AbstractC1007x abstractC1007x, Fragment fragment) {
        String str;
        if (this.f4191x != null) {
            C18248r0.m88772a("Already attached");
            return;
        }
        this.f4191x = abstractC0960a0;
        this.f4192y = abstractC1007x;
        this.f4193z = fragment;
        if (fragment != null) {
            m4861k(new C0947g(fragment));
        } else if (abstractC0960a0 instanceof InterfaceC0984l0) {
            m4861k((InterfaceC0984l0) abstractC0960a0);
        }
        if (this.f4193z != null) {
            m4791A1();
        }
        if (abstractC0960a0 instanceof InterfaceC12935z) {
            InterfaceC12935z interfaceC12935z = (InterfaceC12935z) abstractC0960a0;
            C12932w onBackPressedDispatcher = interfaceC12935z.getOnBackPressedDispatcher();
            this.f4174g = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = interfaceC12935z;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.m69800h(lifecycleOwner, this.f4177j);
        }
        if (fragment != null) {
            this.f4165R = fragment.mFragmentManager.m4883s0(fragment);
        } else if (abstractC0960a0 instanceof InterfaceC1018b1) {
            this.f4165R = C0982k0.m5044g(((InterfaceC1018b1) abstractC0960a0).getViewModelStore());
        } else {
            this.f4165R = new C0982k0(false);
        }
        this.f4165R.m5049S(m4825S0());
        this.f4170c.m5084A(this.f4165R);
        Object obj = this.f4191x;
        if ((obj instanceof InterfaceC15241f) && fragment == null) {
            C15239d savedStateRegistry = ((InterfaceC15241f) obj).getSavedStateRegistry();
            savedStateRegistry.m78880g("android:support:fragments", new C15239d.c() { // from class: androidx.fragment.app.h0
                @Override // p430k5.C15239d.c
                /* JADX INFO: renamed from: e */
                public final Bundle mo1958e() {
                    return this.f4312a.m4875p1();
                }
            });
            Bundle bundleM78875b = savedStateRegistry.m78875b("android:support:fragments");
            if (bundleM78875b != null) {
                m4870n1(bundleM78875b);
            }
        }
        Object obj2 = this.f4191x;
        if (obj2 instanceof InterfaceC13454e) {
            AbstractC13453d activityResultRegistry = ((InterfaceC13454e) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + SystemInfoUtil.COLON;
            } else {
                str = "";
            }
            String strConcat = "FragmentManager:".concat(str);
            this.f4153F = activityResultRegistry.m72001m(strConcat.concat("StartActivityForResult"), new C13804f(), new C0948h());
            this.f4154G = activityResultRegistry.m72001m(strConcat.concat("StartIntentSenderForResult"), new C0950j(), new C0949i());
            this.f4155H = activityResultRegistry.m72001m(strConcat.concat("RequestPermissions"), new C13803e(), new C0941a());
        }
        Object obj3 = this.f4191x;
        if (obj3 instanceof InterfaceC14716b) {
            ((InterfaceC14716b) obj3).addOnConfigurationChangedListener(this.f4185r);
        }
        Object obj4 = this.f4191x;
        if (obj4 instanceof InterfaceC14717c) {
            ((InterfaceC14717c) obj4).addOnTrimMemoryListener(this.f4186s);
        }
        Object obj5 = this.f4191x;
        if (obj5 instanceof InterfaceC14453s) {
            ((InterfaceC14453s) obj5).addOnMultiWindowModeChangedListener(this.f4187t);
        }
        Object obj6 = this.f4191x;
        if (obj6 instanceof InterfaceC14454t) {
            ((InterfaceC14454t) obj6).addOnPictureInPictureModeChangedListener(this.f4188u);
        }
        Object obj7 = this.f4191x;
        if ((obj7 instanceof InterfaceC0846x) && fragment == null) {
            ((InterfaceC0846x) obj7).addMenuProvider(this.f4189v);
        }
    }

    /* JADX INFO: renamed from: n1 */
    public void m4870n1(Parcelable parcelable) {
        C0990o0 c0990o0;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f4191x.m4950f().getClassLoader());
                this.f4180m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f4191x.m4950f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f4170c.m5109x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        if (fragmentManagerState == null) {
            return;
        }
        this.f4170c.m5107v();
        Iterator<String> it = fragmentManagerState.f4211a.iterator();
        while (it.hasNext()) {
            Bundle bundleM5085B = this.f4170c.m5085B(it.next(), null);
            if (bundleM5085B != null) {
                Fragment fragmentM5055e = this.f4165R.m5055e(((FragmentState) bundleM5085B.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE)).f4220b);
                if (fragmentM5055e != null) {
                    if (m4776L0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM5055e);
                    }
                    c0990o0 = new C0990o0(this.f4183p, this.f4170c, fragmentM5055e, bundleM5085B);
                } else {
                    c0990o0 = new C0990o0(this.f4183p, this.f4170c, this.f4191x.m4950f().getClassLoader(), m4895w0(), bundleM5085B);
                }
                Fragment fragmentM5071k = c0990o0.m5071k();
                fragmentM5071k.mSavedFragmentState = bundleM5085B;
                fragmentM5071k.mFragmentManager = this;
                if (m4776L0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM5071k.mWho + "): " + fragmentM5071k);
                }
                c0990o0.m5075o(this.f4191x.m4950f().getClassLoader());
                this.f4170c.m5103r(c0990o0);
                c0990o0.m5080t(this.f4190w);
            }
        }
        for (Fragment fragment : this.f4165R.m5045O()) {
            if (!this.f4170c.m5088c(fragment.mWho)) {
                if (m4776L0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f4211a);
                }
                this.f4165R.m5048R(fragment);
                fragment.mFragmentManager = this;
                C0990o0 c0990o1 = new C0990o0(this.f4183p, this.f4170c, fragment);
                c0990o1.m5080t(1);
                c0990o1.m5073m();
                fragment.mRemoving = true;
                c0990o1.m5073m();
            }
        }
        this.f4170c.m5108w(fragmentManagerState.f4212b);
        if (fragmentManagerState.f4213c != null) {
            this.f4171d = new ArrayList<>(fragmentManagerState.f4213c.length);
            int i10 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f4213c;
                if (i10 >= backStackRecordStateArr.length) {
                    break;
                }
                C0962b c0962bM4745b = backStackRecordStateArr[i10].m4745b(this);
                if (m4776L0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c0962bM4745b.f4242v + "): " + c0962bM4745b);
                    PrintWriter printWriter = new PrintWriter(new C1006w0("FragmentManager"));
                    c0962bM4745b.m4956A("  ", printWriter, false);
                    printWriter.close();
                }
                this.f4171d.add(c0962bM4745b);
                i10++;
            }
        } else {
            this.f4171d = new ArrayList<>();
        }
        this.f4178k.set(fragmentManagerState.f4214d);
        String str3 = fragmentManagerState.f4215e;
        if (str3 != null) {
            Fragment fragmentM4853h0 = m4853h0(str3);
            this.f4148A = fragmentM4853h0;
            m4814N(fragmentM4853h0);
        }
        ArrayList<String> arrayList = fragmentManagerState.f4216f;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f4179l.put(arrayList.get(i11), fragmentManagerState.f4217g.get(i11));
            }
        }
        this.f4156I = new ArrayDeque<>(fragmentManagerState.f4218h);
    }

    /* JADX INFO: renamed from: o */
    public void m4871o(Fragment fragment) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f4170c.m5086a(fragment);
            if (m4776L0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m4813M0(fragment)) {
                this.f4157J = true;
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m4872o0() {
        Iterator<AbstractC1012z0> it = m4891v().iterator();
        while (it.hasNext()) {
            it.next().m5209p();
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractC0994q0 m4873p() {
        return new C0962b(this);
    }

    /* JADX INFO: renamed from: p0 */
    public Set<Fragment> m4874p0(C0962b c0962b) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c0962b.f4352c.size(); i10++) {
            Fragment fragment = c0962b.f4352c.get(i10).f4370b;
            if (fragment != null && c0962b.f4358i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: p1 */
    public Bundle m4875p1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        m4872o0();
        m4838Z();
        m4844c0(true);
        this.f4158K = true;
        this.f4165R.m5049S(true);
        ArrayList<String> arrayListM5110y = this.f4170c.m5110y();
        HashMap<String, Bundle> mapM5098m = this.f4170c.m5098m();
        if (!mapM5098m.isEmpty()) {
            ArrayList<String> arrayListM5111z = this.f4170c.m5111z();
            int size = this.f4171d.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i10 = 0; i10 < size; i10++) {
                    backStackRecordStateArr[i10] = new BackStackRecordState(this.f4171d.get(i10));
                    if (m4776L0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f4171d.get(i10));
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f4211a = arrayListM5110y;
            fragmentManagerState.f4212b = arrayListM5111z;
            fragmentManagerState.f4213c = backStackRecordStateArr;
            fragmentManagerState.f4214d = this.f4178k.get();
            Fragment fragment = this.f4148A;
            if (fragment != null) {
                fragmentManagerState.f4215e = fragment.mWho;
            }
            fragmentManagerState.f4216f.addAll(this.f4179l.keySet());
            fragmentManagerState.f4217g.addAll(this.f4179l.values());
            fragmentManagerState.f4218h = new ArrayList<>(this.f4156I);
            bundle.putParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE, fragmentManagerState);
            for (String str : this.f4180m.keySet()) {
                bundle.putBundle("result_" + str, this.f4180m.get(str));
            }
            for (String str2 : mapM5098m.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM5098m.get(str2));
            }
        } else if (m4776L0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: q */
    public void m4876q() {
        if (m4776L0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f4175h);
        }
        C0962b c0962b = this.f4175h;
        if (c0962b != null) {
            c0962b.f4241u = false;
            c0962b.m4974x();
            this.f4175h.m5122s(true, new Runnable() { // from class: androidx.fragment.app.i0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.m4779c(this.f4316a);
                }
            });
            this.f4175h.mo4963h();
            this.f4176i = true;
            m4851g0();
            this.f4176i = false;
            this.f4175h = null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m4877q0(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f4168a) {
            int i10 = 0;
            if (this.f4168a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f4168a.size();
                boolean zMo4940a = false;
                while (true) {
                    ArrayList<InterfaceC0953m> arrayList3 = this.f4168a;
                    if (i10 >= size) {
                        arrayList3.clear();
                        this.f4191x.m4952h().removeCallbacks(this.f4167T);
                        return zMo4940a;
                    }
                    zMo4940a |= arrayList3.get(i10).mo4940a(arrayList, arrayList2);
                    i10++;
                }
            } catch (Throwable th2) {
                this.f4168a.clear();
                this.f4191x.m4952h().removeCallbacks(this.f4167T);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    public Fragment.SavedState m4878q1(Fragment fragment) {
        C0990o0 c0990o0M5099n = this.f4170c.m5099n(fragment.mWho);
        if (c0990o0M5099n == null || !c0990o0M5099n.m5071k().equals(fragment)) {
            m4902y1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return c0990o0M5099n.m5077q();
    }

    /* JADX INFO: renamed from: r */
    public boolean m4879r() {
        boolean zM4813M0 = false;
        for (Fragment fragment : this.f4170c.m5097l()) {
            if (fragment != null) {
                zM4813M0 = m4813M0(fragment);
            }
            if (zM4813M0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    public int m4880r0() {
        return this.f4171d.size() + (this.f4175h != null ? 1 : 0);
    }

    /* JADX INFO: renamed from: r1 */
    public void m4881r1() {
        synchronized (this.f4168a) {
            try {
                if (this.f4168a.size() == 1) {
                    this.f4191x.m4952h().removeCallbacks(this.f4167T);
                    this.f4191x.m4952h().post(this.f4167T);
                    m4791A1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m4882s() {
        if (m4825S0()) {
            C18248r0.m88772a("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final C0982k0 m4883s0(Fragment fragment) {
        return this.f4165R.m5056f(fragment);
    }

    /* JADX INFO: renamed from: s1 */
    public void m4884s1(Fragment fragment, boolean z10) {
        ViewGroup viewGroupM4892v0 = m4892v0(fragment);
        if (viewGroupM4892v0 == null || !(viewGroupM4892v0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM4892v0).setDrawDisappearingViewsLast(!z10);
    }

    /* JADX INFO: renamed from: t */
    public final void m4885t() {
        this.f4169b = false;
        this.f4163P.clear();
        this.f4162O.clear();
    }

    /* JADX INFO: renamed from: t0 */
    public AbstractC1007x m4886t0() {
        return this.f4192y;
    }

    /* JADX INFO: renamed from: t1 */
    public void m4887t1(Fragment fragment, AbstractC1035j.b bVar) {
        if (fragment.equals(m4853h0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
        } else {
            C18113c0.m88308a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f4193z;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f4193z)));
            sb2.append("}");
        } else {
            AbstractC0960a0<?> abstractC0960a0 = this.f4191x;
            if (abstractC0960a0 != null) {
                sb2.append(abstractC0960a0.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f4191x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m4888u() {
        boolean zM5047Q;
        AbstractC0960a0<?> abstractC0960a0 = this.f4191x;
        if (abstractC0960a0 instanceof InterfaceC1018b1) {
            zM5047Q = this.f4170c.m5101p().m5047Q();
        } else {
            zM5047Q = abstractC0960a0.m4950f() instanceof Activity ? !((Activity) this.f4191x.m4950f()).isChangingConfigurations() : true;
        }
        if (zM5047Q) {
            Iterator<BackStackState> it = this.f4179l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f4098a.iterator();
                while (it2.hasNext()) {
                    this.f4170c.m5101p().m5053c(it2.next(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public Fragment m4889u0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentM4853h0 = m4853h0(string);
        if (fragmentM4853h0 == null) {
            m4902y1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentM4853h0;
    }

    /* JADX INFO: renamed from: u1 */
    public void m4890u1(Fragment fragment) {
        if (fragment != null && (!fragment.equals(m4853h0(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this))) {
            C18113c0.m88308a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
            return;
        }
        Fragment fragment2 = this.f4148A;
        this.f4148A = fragment;
        m4814N(fragment2);
        m4814N(this.f4148A);
    }

    /* JADX INFO: renamed from: v */
    public final Set<AbstractC1012z0> m4891v() {
        HashSet hashSet = new HashSet();
        Iterator<C0990o0> it = this.f4170c.m5096k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().m5071k().mContainer;
            if (viewGroup != null) {
                hashSet.add(AbstractC1012z0.m5194t(viewGroup, m4797D0()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: v0 */
    public final ViewGroup m4892v0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f4192y.mo4758d()) {
            View viewMo4757c = this.f4192y.mo4757c(fragment.mContainerId);
            if (viewMo4757c instanceof ViewGroup) {
                return (ViewGroup) viewMo4757c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m4893v1(Fragment fragment) {
        ViewGroup viewGroupM4892v0 = m4892v0(fragment);
        if (viewGroupM4892v0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupM4892v0.getTag(R$id.visible_removing_fragment_view_tag) == null) {
            viewGroupM4892v0.setTag(R$id.visible_removing_fragment_view_tag, fragment);
        }
        ((Fragment) viewGroupM4892v0.getTag(R$id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
    }

    /* JADX INFO: renamed from: w */
    public Set<AbstractC1012z0> m4894w(ArrayList<C0962b> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<AbstractC0994q0.a> it = arrayList.get(i10).f4352c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4370b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(AbstractC1012z0.m5193s(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: w0 */
    public C1011z m4895w0() {
        C1011z c1011z = this.f4149B;
        if (c1011z != null) {
            return c1011z;
        }
        Fragment fragment = this.f4193z;
        return fragment != null ? fragment.mFragmentManager.m4895w0() : this.f4150C;
    }

    /* JADX INFO: renamed from: w1 */
    public void m4896w1(Fragment fragment) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: renamed from: x */
    public C0990o0 m4897x(Fragment fragment) {
        C0990o0 c0990o0M5099n = this.f4170c.m5099n(fragment.mWho);
        if (c0990o0M5099n != null) {
            return c0990o0M5099n;
        }
        C0990o0 c0990o0 = new C0990o0(this.f4183p, this.f4170c, fragment);
        c0990o0.m5075o(this.f4191x.m4950f().getClassLoader());
        c0990o0.m5080t(this.f4190w);
        return c0990o0;
    }

    /* JADX INFO: renamed from: x0 */
    public List<Fragment> m4898x0() {
        return this.f4170c.m5100o();
    }

    /* JADX INFO: renamed from: x1 */
    public final void m4899x1() {
        Iterator<C0990o0> it = this.f4170c.m5096k().iterator();
        while (it.hasNext()) {
            m4839Z0(it.next());
        }
    }

    /* JADX INFO: renamed from: y */
    public void m4900y(Fragment fragment) {
        if (m4776L0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (m4776L0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f4170c.m5106u(fragment);
            if (m4813M0(fragment)) {
                this.f4157J = true;
            }
            m4893v1(fragment);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public AbstractC0960a0<?> m4901y0() {
        return this.f4191x;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m4902y1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1006w0("FragmentManager"));
        AbstractC0960a0<?> abstractC0960a0 = this.f4191x;
        if (abstractC0960a0 != null) {
            try {
                abstractC0960a0.mo4766i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            m4836Y("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: z */
    public void m4903z() {
        this.f4158K = false;
        this.f4159L = false;
        this.f4165R.m5049S(false);
        m4828U(4);
    }

    /* JADX INFO: renamed from: z0 */
    public LayoutInflater.Factory2 m4904z0() {
        return this.f4173f;
    }

    /* JADX INFO: renamed from: z1 */
    public void m4905z1(AbstractC0951k abstractC0951k) {
        this.f4183p.m4992p(abstractC0951k);
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new C0940a();

        /* JADX INFO: renamed from: a */
        public String f4194a;

        /* JADX INFO: renamed from: b */
        public int f4195b;

        /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$a */
        public class C0940a implements Parcelable.Creator<LaunchedFragmentInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.f4194a = parcel.readString();
            this.f4195b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f4194a);
            parcel.writeInt(this.f4195b);
        }

        public LaunchedFragmentInfo(String str, int i10) {
            this.f4194a = str;
            this.f4195b = i10;
        }
    }
}
