package p382i1;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p743y0.C20365c;

/* JADX INFO: renamed from: i1.p */
/* JADX INFO: loaded from: classes.dex */
public class C14450p implements InterfaceC14447m {

    /* JADX INFO: renamed from: a */
    public final Context f79373a;

    /* JADX INFO: renamed from: b */
    public final Notification.Builder f79374b;

    /* JADX INFO: renamed from: c */
    public final C14448n.e f79375c;

    /* JADX INFO: renamed from: d */
    public RemoteViews f79376d;

    /* JADX INFO: renamed from: e */
    public RemoteViews f79377e;

    /* JADX INFO: renamed from: f */
    public final List<Bundle> f79378f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final Bundle f79379g = new Bundle();

    /* JADX INFO: renamed from: h */
    public int f79380h;

    /* JADX INFO: renamed from: i */
    public RemoteViews f79381i;

    /* JADX INFO: renamed from: i1.p$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m75507a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Action.Builder m75508b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Action.Builder m75509c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Action m75510d(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m75511e(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m75512f(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        /* JADX INFO: renamed from: g */
        public static Notification.Builder m75513g(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        /* JADX INFO: renamed from: h */
        public static Notification.Builder m75514h(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: renamed from: i1.p$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m75515a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75516b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m75517c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m75518d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m75519e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m75520f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: i1.p$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m75521a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75522b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m75523c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: renamed from: i1.p$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m75524a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75525b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m75526c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m75527d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m75528e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: renamed from: i1.p$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m75529a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75530b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m75531c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m75532d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m75533e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m75534f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* JADX INFO: renamed from: g */
        public static Notification.Builder m75535g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: renamed from: i1.p$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m75536a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Action.Builder m75537b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: renamed from: i1.p$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m75538a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75539b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Action.Builder m75540c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }
    }

    /* JADX INFO: renamed from: i1.p$h */
    public static class h {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m75541a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m75542b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    public C14450p(C14448n.e eVar) {
        int i10;
        this.f79375c = eVar;
        Context context = eVar.f79333a;
        this.f79373a = context;
        Notification.Builder builderM75529a = e.m75529a(context, eVar.f79322K);
        this.f79374b = builderM75529a;
        Notification notification = eVar.f79329R;
        builderM75529a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f79341i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f79337e).setContentText(eVar.f79338f).setContentInfo(eVar.f79343k).setContentIntent(eVar.f79339g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f79340h, (notification.flags & 128) != 0).setNumber(eVar.f79344l).setProgress(eVar.f79352t, eVar.f79353u, eVar.f79354v);
        IconCompat iconCompat = eVar.f79342j;
        c.m75522b(builderM75529a, iconCompat == null ? null : iconCompat.m3791o(context));
        builderM75529a.setSubText(eVar.f79349q).setUsesChronometer(eVar.f79347o).setPriority(eVar.f79345m);
        C14448n.g gVar = eVar.f79348p;
        if (gVar instanceof C14448n.f) {
            Iterator<C14448n.a> it = ((C14448n.f) gVar).m75476h().iterator();
            while (it.hasNext()) {
                m75503b(it.next());
            }
        } else {
            Iterator<C14448n.a> it2 = eVar.f79334b.iterator();
            while (it2.hasNext()) {
                m75503b(it2.next());
            }
        }
        Bundle bundle = eVar.f79315D;
        if (bundle != null) {
            this.f79379g.putAll(bundle);
        }
        this.f79376d = eVar.f79319H;
        this.f79377e = eVar.f79320I;
        this.f79374b.setShowWhen(eVar.f79346n);
        a.m75513g(this.f79374b, eVar.f79358z);
        a.m75511e(this.f79374b, eVar.f79355w);
        a.m75514h(this.f79374b, eVar.f79357y);
        a.m75512f(this.f79374b, eVar.f79356x);
        this.f79380h = eVar.f79326O;
        b.m75516b(this.f79374b, eVar.f79314C);
        b.m75517c(this.f79374b, eVar.f79316E);
        b.m75520f(this.f79374b, eVar.f79317F);
        b.m75518d(this.f79374b, eVar.f79318G);
        b.m75519e(this.f79374b, notification.sound, notification.audioAttributes);
        List listM75501e = Build.VERSION.SDK_INT < 28 ? m75501e(m75502g(eVar.f79335c), eVar.f79332U) : eVar.f79332U;
        if (listM75501e != null && !listM75501e.isEmpty()) {
            Iterator it3 = listM75501e.iterator();
            while (it3.hasNext()) {
                b.m75515a(this.f79374b, (String) it3.next());
            }
        }
        this.f79381i = eVar.f79321J;
        if (eVar.f79336d.size() > 0) {
            Bundle bundle2 = eVar.m75454c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i11 = 0; i11 < eVar.f79336d.size(); i11++) {
                bundle4.putBundle(Integer.toString(i11), C14451q.m75543a(eVar.f79336d.get(i11)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.m75454c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f79379g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = eVar.f79331T;
        if (obj != null) {
            c.m75523c(this.f79374b, obj);
        }
        this.f79374b.setExtras(eVar.f79315D);
        d.m75528e(this.f79374b, eVar.f79351s);
        RemoteViews remoteViews = eVar.f79319H;
        if (remoteViews != null) {
            d.m75526c(this.f79374b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f79320I;
        if (remoteViews2 != null) {
            d.m75525b(this.f79374b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f79321J;
        if (remoteViews3 != null) {
            d.m75527d(this.f79374b, remoteViews3);
        }
        e.m75530b(this.f79374b, eVar.f79323L);
        e.m75533e(this.f79374b, eVar.f79350r);
        e.m75534f(this.f79374b, eVar.f79324M);
        e.m75535g(this.f79374b, eVar.f79325N);
        e.m75532d(this.f79374b, eVar.f79326O);
        if (eVar.f79313B) {
            e.m75531c(this.f79374b, eVar.f79312A);
        }
        if (!TextUtils.isEmpty(eVar.f79322K)) {
            this.f79374b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Iterator<C14456v> it4 = eVar.f79335c.iterator();
            while (it4.hasNext()) {
                f.m75536a(this.f79374b, it4.next().m75558h());
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 29) {
            g.m75538a(this.f79374b, eVar.f79328Q);
            g.m75539b(this.f79374b, C14448n.d.m75450a(null));
        }
        if (i12 >= 31 && (i10 = eVar.f79327P) != 0) {
            h.m75542b(this.f79374b, i10);
        }
        if (eVar.f79330S) {
            if (this.f79375c.f79356x) {
                this.f79380h = 2;
            } else {
                this.f79380h = 1;
            }
            this.f79374b.setVibrate(null);
            this.f79374b.setSound(null);
            int i13 = notification.defaults & (-4);
            notification.defaults = i13;
            this.f79374b.setDefaults(i13);
            if (TextUtils.isEmpty(this.f79375c.f79355w)) {
                a.m75511e(this.f79374b, "silent");
            }
            e.m75532d(this.f79374b, this.f79380h);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<String> m75501e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C20365c c20365c = new C20365c(list.size() + list2.size());
        c20365c.addAll(list);
        c20365c.addAll(list2);
        return new ArrayList(c20365c);
    }

    /* JADX INFO: renamed from: g */
    public static List<String> m75502g(List<C14456v> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C14456v> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m75557g());
        }
        return arrayList;
    }

    @Override // p382i1.InterfaceC14447m
    /* JADX INFO: renamed from: a */
    public Notification.Builder mo75425a() {
        return this.f79374b;
    }

    /* JADX INFO: renamed from: b */
    public final void m75503b(C14448n.a aVar) {
        IconCompat iconCompatM75431d = aVar.m75431d();
        Notification.Action.Builder builderM75521a = c.m75521a(iconCompatM75431d != null ? iconCompatM75431d.m3790n() : null, aVar.m75435h(), aVar.m75428a());
        if (aVar.m75432e() != null) {
            for (RemoteInput remoteInput : C14458x.m75563b(aVar.m75432e())) {
                a.m75509c(builderM75521a, remoteInput);
            }
        }
        Bundle bundle = aVar.m75430c() != null ? new Bundle(aVar.m75430c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m75429b());
        d.m75524a(builderM75521a, aVar.m75429b());
        bundle.putInt("android.support.action.semanticAction", aVar.m75433f());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            f.m75537b(builderM75521a, aVar.m75433f());
        }
        if (i10 >= 29) {
            g.m75540c(builderM75521a, aVar.m75437j());
        }
        if (i10 >= 31) {
            h.m75541a(builderM75521a, aVar.m75436i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.m75434g());
        a.m75508b(builderM75521a, bundle);
        a.m75507a(this.f79374b, a.m75510d(builderM75521a));
    }

    /* JADX INFO: renamed from: c */
    public Notification m75504c() {
        Bundle bundleM75426a;
        RemoteViews remoteViewsM75498f;
        RemoteViews remoteViewsM75496d;
        C14448n.g gVar = this.f79375c.f79348p;
        if (gVar != null) {
            gVar.mo75440b(this);
        }
        RemoteViews remoteViewsM75497e = gVar != null ? gVar.m75497e(this) : null;
        Notification notificationM75505d = m75505d();
        if (remoteViewsM75497e != null) {
            notificationM75505d.contentView = remoteViewsM75497e;
        } else {
            RemoteViews remoteViews = this.f79375c.f79319H;
            if (remoteViews != null) {
                notificationM75505d.contentView = remoteViews;
            }
        }
        if (gVar != null && (remoteViewsM75496d = gVar.m75496d(this)) != null) {
            notificationM75505d.bigContentView = remoteViewsM75496d;
        }
        if (gVar != null && (remoteViewsM75498f = this.f79375c.f79348p.m75498f(this)) != null) {
            notificationM75505d.headsUpContentView = remoteViewsM75498f;
        }
        if (gVar != null && (bundleM75426a = C14448n.m75426a(notificationM75505d)) != null) {
            gVar.mo75448a(bundleM75426a);
        }
        return notificationM75505d;
    }

    /* JADX INFO: renamed from: d */
    public Notification m75505d() {
        return this.f79374b.build();
    }

    /* JADX INFO: renamed from: f */
    public Context m75506f() {
        return this.f79373a;
    }
}
