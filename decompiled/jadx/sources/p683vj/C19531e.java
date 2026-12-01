package p683vj;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.baidu.navisdk.util.jar.C7347a;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.therouter.router.RouteItem;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p583qj.C17705d;
import p583qj.C17709h;
import p583qj.C17710i;
import p583qj.C17711j;
import p614rp.C18237m;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p708wj.C19720b;
import p739xn.C20221e0;
import p787zj.AbstractC21257c;
import p787zj.AbstractC21258d;
import p787zj.AbstractC21259e;
import p787zj.C21256b;
import tj.C18893b;
import tj.C18897f;

/* JADX INFO: renamed from: vj.e */
/* JADX INFO: loaded from: classes3.dex */
public class C19531e {

    /* JADX INFO: renamed from: a */
    public String f97991a;

    /* JADX INFO: renamed from: b */
    public final Intent f97992b;

    /* JADX INFO: renamed from: c */
    public final String f97993c;

    /* JADX INFO: renamed from: d */
    public String f97994d;

    /* JADX INFO: renamed from: e */
    public final Bundle f97995e;

    /* JADX INFO: renamed from: f */
    public final HashMap<String, String> f97996f;

    /* JADX INFO: renamed from: g */
    public Bundle f97997g;

    /* JADX INFO: renamed from: h */
    public boolean f97998h;

    /* JADX INFO: renamed from: i */
    public String f97999i;

    /* JADX INFO: renamed from: j */
    public Uri f98000j;

    /* JADX INFO: renamed from: k */
    public ClipData f98001k;

    /* JADX INFO: renamed from: vj.e$a */
    public static final class a extends AbstractC15528u implements InterfaceC16571p<String, String, String> {

        /* JADX INFO: renamed from: f */
        public static final a f98002f = new a();

        public a() {
            super(2);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            str.getClass();
            str2.getClass();
            return str + "=" + str2;
        }
    }

    /* JADX INFO: renamed from: vj.e$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Context f98004g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Fragment f98005h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f98006i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C21256b f98007j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Fragment fragment, int i10, C21256b c21256b) {
            super(0);
            this.f98004g = context;
            this.f98005h = fragment;
            this.f98006i = i10;
            this.f98007j = c21256b;
        }

        /* JADX INFO: renamed from: b */
        public final void m93740b() {
            C19531e.this.f97998h = false;
            C19531e.this.m93730o(this.f98004g, this.f98005h, this.f98006i, this.f98007j);
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m93740b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: vj.e$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l<RouteItem, C20221e0> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Context f98009g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Fragment f98010h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f98011i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C21256b f98012j;

        /* JADX INFO: renamed from: vj.e$c$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l<Activity, C20221e0> {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ RouteItem f98013f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C21256b f98014g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ C19531e f98015h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RouteItem routeItem, C21256b c21256b, C19531e c19531e) {
                super(1);
                this.f98013f = routeItem;
                this.f98014g = c21256b;
                this.f98015h = c19531e;
            }

            /* JADX INFO: renamed from: b */
            public final void m93742b(Activity activity) {
                activity.getClass();
                if (C15526s.m79938b(activity.getClass().getName(), this.f98013f.getClassName())) {
                    this.f98014g.m99097a(this.f98015h, activity);
                    if (TextUtils.isEmpty(this.f98013f.getAction())) {
                        return;
                    }
                    C17709h.m86336c(this.f98013f.getAction()).m93737y("therouter_object_navigator", this.f98015h).m93737y("therouter_object_current_activity", activity).m93724i(activity);
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ C20221e0 invoke(Activity activity) {
                m93742b(activity);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Fragment fragment, int i10, C21256b c21256b) {
            super(1);
            this.f98009g = context;
            this.f98010h = fragment;
            this.f98011i = i10;
            this.f98012j = c21256b;
        }

        /* JADX INFO: renamed from: b */
        public final void m93741b(RouteItem routeItem) {
            ComponentName componentName;
            routeItem.getClass();
            Intent intentM93725j = C19531e.this.m93725j();
            if (intentM93725j == null) {
                intentM93725j = new Intent();
            }
            Uri uri = C19531e.this.f98000j;
            if (uri != null) {
                intentM93725j.setData(uri);
            }
            ClipData clipData = C19531e.this.f98001k;
            if (clipData != null) {
                intentM93725j.setClipData(clipData);
            }
            if (Build.VERSION.SDK_INT >= 29 && C19531e.this.f97999i != null) {
                intentM93725j.setIdentifier(C19531e.this.f97999i);
            }
            Context context = this.f98009g;
            if (context != null) {
                componentName = new ComponentName(context.getPackageName(), routeItem.getClassName());
            } else {
                C19531e c19531e = C19531e.this;
                if (C17709h.m86344l()) {
                    C7347a.m38592a("context is null, path is -> ", c19531e.m93727l());
                    return;
                }
                C17710i.m86351d("Navigator::navigation", "context is null, path is -> " + c19531e.m93727l(), null, 4, null);
                componentName = null;
            }
            intentM93725j.setComponent(componentName);
            if (!(this.f98009g instanceof Activity) && this.f98010h == null) {
                intentM93725j.addFlags(268435456);
            }
            C17711j.f90440a.m86358a(routeItem.getClassName(), new a(routeItem, this.f98012j, C19531e.this));
            intentM93725j.putExtra("therouter_action", routeItem.getAction());
            intentM93725j.putExtra("therouter_path", C19531e.this.m93727l());
            intentM93725j.putExtra("therouter_description", routeItem.getDescription());
            Bundle extras = routeItem.getExtras();
            Bundle bundle = extras.getBundle("therouter_bundle");
            if (bundle != null) {
                extras.remove("therouter_bundle");
                intentM93725j.putExtra("therouter_bundle", bundle);
            }
            intentM93725j.putExtras(extras);
            intentM93725j.addFlags(routeItem.getExtras().getInt("therouter_intent_flags"));
            int i10 = this.f98011i;
            Fragment fragment = this.f98010h;
            if (i10 == -1008600) {
                if (fragment != null) {
                    C17710i.m86351d("Navigator::navigation", "fragment.startActivity " + routeItem.getClassName(), null, 4, null);
                    this.f98010h.startActivity(intentM93725j, C19531e.this.f97997g);
                } else {
                    C17710i.m86351d("Navigator::navigation", "startActivity " + routeItem.getClassName(), null, 4, null);
                    Context context2 = this.f98009g;
                    if (context2 != null) {
                        context2.startActivity(intentM93725j, C19531e.this.f97997g);
                    }
                }
            } else if (fragment != null) {
                C17710i.m86351d("Navigator::navigation", "fragment.startActivityForResult " + routeItem.getClassName(), null, 4, null);
                this.f98010h.startActivityForResult(intentM93725j, this.f98011i, C19531e.this.f97997g);
            } else if (this.f98009g instanceof Activity) {
                C17710i.m86351d("Navigator::navigation", "startActivityForResult " + routeItem.getClassName(), null, 4, null);
                ((Activity) this.f98009g).startActivityForResult(intentM93725j, this.f98011i, C19531e.this.f97997g);
            } else if (C17709h.m86344l()) {
                C3552j.m15396a("TheRouter::Navigator context is not Activity or Fragment");
                return;
            } else {
                Context context3 = this.f98009g;
                if (context3 != null) {
                    context3.startActivity(intentM93725j, C19531e.this.f97997g);
                }
            }
            int i11 = routeItem.getExtras().getInt("therouter_intent_animation_in");
            int i12 = routeItem.getExtras().getInt("therouter_intent_animation_out");
            if (i11 != 0 || i12 != 0) {
                if (this.f98009g instanceof Activity) {
                    C17710i.m86351d("Navigator::navigation", "overridePendingTransition " + routeItem.getClassName(), null, 4, null);
                    ((Activity) this.f98009g).overridePendingTransition(routeItem.getExtras().getInt("therouter_intent_animation_in"), routeItem.getExtras().getInt("therouter_intent_animation_out"));
                } else {
                    Fragment fragment2 = this.f98010h;
                    if (fragment2 != null) {
                        FragmentActivity activity = fragment2.getActivity();
                        if (activity != null) {
                            activity.overridePendingTransition(routeItem.getExtras().getInt("therouter_intent_animation_in"), routeItem.getExtras().getInt("therouter_intent_animation_out"));
                        }
                    } else if (C17709h.m86344l()) {
                        C3552j.m15396a("TheRouter::Navigator context is not Activity, ignore animation");
                        return;
                    }
                }
            }
            C18897f.m91847c(new C18893b(C19531e.this.m93727l()));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(RouteItem routeItem) {
            m93741b(routeItem);
            return C20221e0.f100007a;
        }
    }

    public C19531e(String str, Intent intent) {
        this.f97991a = str;
        this.f97992b = intent;
        this.f97993c = str;
        this.f97994d = "";
        this.f97995e = new Bundle();
        this.f97996f = new HashMap<>();
        C17710i.m86355h(!TextUtils.isEmpty(this.f97991a), "Navigator", "Navigator constructor parameter url is empty");
        for (AbstractC21257c abstractC21257c : C19533g.f98018c) {
            if (abstractC21257c != null && abstractC21257c.m99101b(this.f97991a)) {
                this.f97991a = abstractC21257c.m99100a(this.f97991a);
            }
        }
        String str2 = this.f97991a;
        this.f97994d = str2 == null ? "" : str2;
        Uri uri = Uri.parse(str2 != null ? str2 : "");
        m93715c(this, uri.getEncodedFragment());
        m93715c(this, uri.getEncodedQuery());
    }

    /* JADX INFO: renamed from: a */
    public static final void m93713a(C19531e c19531e, String str, String str2) {
        String str3;
        String strSubstring;
        if (str == null || C19614g0.m93923o0(str) || C15526s.m79938b(C19614g0.m93920m1(str).toString(), "=")) {
            return;
        }
        int iM93919m0 = C19614g0.m93919m0(str, "=", 0, false, 6, null);
        String strSubstring2 = "";
        if (iM93919m0 != -1) {
            if (iM93919m0 != 0) {
                strSubstring2 = str.substring(0, iM93919m0);
                strSubstring = str.substring(iM93919m0 + 1);
            } else {
                strSubstring = str.substring(1);
            }
            String str4 = strSubstring2;
            strSubstring2 = strSubstring;
            str3 = str4;
        } else {
            str3 = str;
        }
        if (!TextUtils.isEmpty(str2 != null ? C19614g0.m93920m1(str2).toString() : null)) {
            strSubstring2 = strSubstring2 + str2;
        }
        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(strSubstring2)) {
            return;
        }
        c19531e.f97996f.put(str3, strSubstring2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m93714b(C19531e c19531e, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: _init_$parser");
            return;
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        m93713a(c19531e, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m93715c(C19531e c19531e, String str) {
        List listM93879P0;
        if (str != null) {
            if (C19614g0.m93893Z(str, '?', false, 2, null)) {
                int iM93917l0 = C19614g0.m93917l0(str, '?', 0, false, 6, null);
                if (iM93917l0 > -1) {
                    String strSubstring = str.substring(0, iM93917l0);
                    String strSubstring2 = str.substring(iM93917l0 + 1);
                    List listM93878O0 = C19614g0.m93878O0(strSubstring, new char[]{'&'}, false, 0, 6, null);
                    if (listM93878O0.isEmpty()) {
                        return;
                    }
                    int size = listM93878O0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (i10 == listM93878O0.size() - 1) {
                            m93713a(c19531e, (String) listM93878O0.get(i10), strSubstring2);
                        } else {
                            m93714b(c19531e, (String) listM93878O0.get(i10), null, 4, null);
                        }
                    }
                    return;
                }
                return;
            }
        }
        if (str == null || (listM93879P0 = C19614g0.m93879P0(str, new String[]{"&"}, false, 0, 6, null)) == null) {
            return;
        }
        Iterator it = listM93879P0.iterator();
        while (it.hasNext()) {
            m93714b(c19531e, (String) it.next(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m93721r(C19531e c19531e, Context context, int i10, C21256b c21256b, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: navigation");
            return;
        }
        if ((i11 & 4) != 0) {
            c21256b = null;
        }
        c19531e.m93729n(context, i10, c21256b);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m93722s(C19531e c19531e, Context context, C21256b c21256b, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: navigation");
            return;
        }
        if ((i10 & 1) != 0) {
            context = C17705d.m86331c();
        }
        if ((i10 & 2) != 0) {
            c21256b = null;
        }
        c19531e.m93731p(context, c21256b);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m93723t(C19531e c19531e, Fragment fragment, int i10, C21256b c21256b, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: navigation");
            return;
        }
        if ((i11 & 4) != 0) {
            c21256b = null;
        }
        c19531e.m93732q(fragment, i10, c21256b);
    }

    /* JADX INFO: renamed from: i */
    public final void m93724i(Context context) {
        if (C19720b.f98423a.m94229c(this)) {
            m93722s(this, context, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: j */
    public final Intent m93725j() {
        return this.f97992b;
    }

    /* JADX INFO: renamed from: k */
    public final String m93726k() {
        String str = this.f97991a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        return C19614g0.m93895a0(str2, "?", false, 2, null) ? str2.substring(0, C19614g0.m93917l0(str2, '?', 0, false, 6, null)) : str2;
    }

    /* JADX INFO: renamed from: l */
    public final String m93727l() {
        return m93728m(a.f98002f);
    }

    /* JADX INFO: renamed from: m */
    public final String m93728m(InterfaceC16571p<? super String, ? super String, String> interfaceC16571p) {
        String strM93824Q;
        String string;
        String string2;
        interfaceC16571p.getClass();
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f97995e.keySet().iterator();
        boolean z10 = true;
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!this.f97996f.containsKey(next)) {
                next.getClass();
                Object obj = this.f97995e.get(next);
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                String strInvoke = interfaceC16571p.invoke(next, string);
                if (!TextUtils.isEmpty(strInvoke)) {
                    if (z10) {
                        sb2.append(strInvoke);
                        z10 = false;
                    } else {
                        sb2.append('&');
                        Object obj2 = this.f97995e.get(next);
                        if (obj2 != null && (string2 = obj2.toString()) != null) {
                            str = string2;
                        }
                        sb2.append(interfaceC16571p.invoke(next, str));
                    }
                }
            }
        }
        Uri uri = Uri.parse(this.f97994d);
        String encodedQuery = uri.getEncodedQuery();
        String str2 = encodedQuery == null ? "" : encodedQuery;
        String encodedFragment = uri.getEncodedFragment();
        String str3 = encodedFragment == null ? "" : encodedFragment;
        if (TextUtils.isEmpty(sb2)) {
            strM93824Q = this.f97994d;
        } else if (TextUtils.isEmpty(str2)) {
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            String str4 = this.f97994d;
            if (zIsEmpty) {
                boolean zM93893Z = C19614g0.m93893Z(str4, '?', false, 2, null);
                String str5 = this.f97994d;
                strM93824Q = zM93893Z ? C19606c0.m93824Q(str5, "?", "?" + ((Object) sb2), false, 4, null) : str5 + "?" + ((Object) sb2);
            } else {
                int iM93919m0 = C19614g0.m93919m0(str4, str3, 0, false, 6, null);
                String str6 = this.f97994d;
                if (iM93919m0 > -1) {
                    boolean zM93893Z2 = C19614g0.m93893Z(str6.substring(0, iM93919m0), '?', false, 2, null);
                    String str7 = this.f97994d;
                    strM93824Q = zM93893Z2 ? C19606c0.m93824Q(str7, "?", "?" + ((Object) sb2), false, 4, null) : C19606c0.m93824Q(str7, "#", "?" + ((Object) sb2) + "#", false, 4, null);
                } else {
                    strM93824Q = str6;
                }
            }
        } else {
            if (!C19614g0.m93882S0(str2, '&', false, 2, null)) {
                sb2.append('&');
            }
            sb2.append(str2);
            strM93824Q = C19606c0.m93824Q(this.f97994d, str2, sb2.toString(), false, 4, null);
        }
        Set<String> setKeySet = this.f97996f.keySet();
        setKeySet.getClass();
        while (true) {
            String str8 = strM93824Q;
            for (String str9 : setKeySet) {
                if (this.f97995e.containsKey(str9)) {
                    strM93824Q = C19606c0.m93824Q(str8, str9 + "=" + ((Object) this.f97996f.get(str9)), str9 + "=" + this.f97995e.get(str9), false, 4, null);
                }
            }
            return str8;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m93729n(Context context, int i10, C21256b c21256b) {
        m93730o(context, null, i10, c21256b);
    }

    /* JADX INFO: renamed from: o */
    public final void m93730o(Context context, Fragment fragment, int i10, C21256b c21256b) {
        Context activity;
        Bundle extras;
        if (!C19538l.m93770g() || this.f97998h) {
            this.f97998h = true;
            C17710i.m86351d("Navigator::navigation", "add pending navigator " + m93726k(), null, 4, null);
            C19533g.f98016a.addLast(new C19534h(this, new b(context, fragment, i10, c21256b)));
            return;
        }
        C17710i.m86351d("Navigator::navigation", "begin navigate " + m93726k(), null, 4, null);
        if (context == null) {
            activity = fragment != null ? fragment.getActivity() : null;
            if (activity == null) {
                activity = C17705d.m86331c();
            }
        } else {
            activity = context;
        }
        C21256b c21256b2 = c21256b == null ? C19533g.f98021f : c21256b;
        String strM93726k = m93726k();
        for (AbstractC21258d abstractC21258d : C19533g.f98019d) {
            if (abstractC21258d != null && abstractC21258d.m99103b(strM93726k)) {
                String strM99102a = abstractC21258d.m99102a(strM93726k);
                C17710i.m86351d("Navigator::navigation", strM93726k + " replace to " + ((Object) strM99102a), null, 4, null);
                strM93726k = strM99102a;
            }
        }
        RouteItem routeItemM93772i = C19538l.m93772i(strM93726k);
        C19720b c19720b = C19720b.f98423a;
        if (c19720b.m94229c(this) && routeItemM93772i == null) {
            c19720b.m94228b(this, activity);
            return;
        }
        if (routeItemM93772i != null && (extras = routeItemM93772i.getExtras()) != null) {
            extras.putAll(this.f97995e);
            Set<String> setKeySet = this.f97996f.keySet();
            setKeySet.getClass();
            for (String str : setKeySet) {
                if (!extras.containsKey(str)) {
                    extras.putString(str, this.f97996f.get(str));
                }
            }
        }
        if (routeItemM93772i != null) {
            C17710i.m86351d("Navigator::navigation", "match route " + routeItemM93772i, null, 4, null);
        }
        for (AbstractC21259e abstractC21259e : C19533g.f98020e) {
            if (abstractC21259e != null && abstractC21259e.m99105b(routeItemM93772i) && (routeItemM93772i = abstractC21259e.m99104a(routeItemM93772i)) != null) {
                C17710i.m86351d("Navigator::navigation", "route replace to " + routeItemM93772i, null, 4, null);
            }
        }
        if (routeItemM93772i == null) {
            c21256b2.m99099d(this, i10);
            return;
        }
        String className = routeItemM93772i.getClassName();
        if (className == null) {
            className = "";
        }
        if (!C19529c.m93711a(className)) {
            C17710i.m86351d("Navigator::navigation", "NavigationCallback on found", null, 4, null);
            c21256b2.mo66899c(this);
            C19533g.f98022g.invoke(routeItemM93772i, new c(activity, fragment, i10, c21256b2));
            c21256b2.m99098b(this);
            return;
        }
        if (C17709h.m86344l()) {
            throw new RuntimeException("TheRouter::Navigator " + routeItemM93772i.getClassName() + " is Fragment");
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m93731p(Context context, C21256b c21256b) {
        m93729n(context, -1008600, c21256b);
    }

    /* JADX INFO: renamed from: q */
    public final void m93732q(Fragment fragment, int i10, C21256b c21256b) {
        m93730o(fragment != null ? fragment.getActivity() : null, fragment, i10, c21256b);
    }

    /* JADX INFO: renamed from: u */
    public final C19531e m93733u(String str, boolean z10) {
        this.f97995e.putBoolean(str, z10);
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final C19531e m93734v(int i10) {
        this.f97995e.putInt("therouter_intent_flags", i10);
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final C19531e m93735w(String str, int i10) {
        this.f97995e.putInt(str, i10);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final C19531e m93736x(String str, long j10) {
        this.f97995e.putLong(str, j10);
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final C19531e m93737y(String str, Object obj) {
        str.getClass();
        obj.getClass();
        C19533g.m93751h().put(str, new SoftReference<>(obj));
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final C19531e m93738z(String str, String str2) {
        this.f97995e.putString(str, str2);
        return this;
    }

    public C19531e(String str) {
        this(str, null);
    }
}
