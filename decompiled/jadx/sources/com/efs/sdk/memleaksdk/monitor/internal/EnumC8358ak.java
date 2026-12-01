package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.ref.PhantomReference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC8358ak {

    /* JADX INFO: renamed from: A */
    public static final EnumC8358ak f40391A;

    /* JADX INFO: renamed from: B */
    public static final EnumC8358ak f40392B;

    /* JADX INFO: renamed from: C */
    public static final EnumC8358ak f40393C;

    /* JADX INFO: renamed from: D */
    public static final EnumC8358ak f40394D;

    /* JADX INFO: renamed from: E */
    public static final EnumC8358ak f40395E;

    /* JADX INFO: renamed from: F */
    public static final EnumC8358ak f40396F;

    /* JADX INFO: renamed from: G */
    public static final EnumC8358ak f40397G;

    /* JADX INFO: renamed from: H */
    public static final EnumC8358ak f40398H;

    /* JADX INFO: renamed from: I */
    public static final EnumC8358ak f40399I;

    /* JADX INFO: renamed from: J */
    public static final EnumC8358ak f40400J;

    /* JADX INFO: renamed from: K */
    public static final EnumC8358ak f40401K;

    /* JADX INFO: renamed from: L */
    public static final EnumC8358ak f40402L;

    /* JADX INFO: renamed from: M */
    public static final EnumC8358ak f40403M;

    /* JADX INFO: renamed from: N */
    public static final EnumC8358ak f40404N;

    /* JADX INFO: renamed from: O */
    public static final EnumC8358ak f40405O;

    /* JADX INFO: renamed from: P */
    public static final EnumC8358ak f40406P;

    /* JADX INFO: renamed from: Q */
    public static final EnumC8358ak f40407Q;

    /* JADX INFO: renamed from: R */
    public static final EnumC8358ak f40408R;

    /* JADX INFO: renamed from: S */
    public static final EnumC8358ak f40409S;

    /* JADX INFO: renamed from: T */
    public static final EnumC8358ak f40410T;

    /* JADX INFO: renamed from: U */
    public static final EnumC8358ak f40411U;

    /* JADX INFO: renamed from: V */
    public static final EnumC8358ak f40412V;

    /* JADX INFO: renamed from: W */
    public static final EnumC8358ak f40413W;

    /* JADX INFO: renamed from: X */
    public static final EnumC8358ak f40414X;

    /* JADX INFO: renamed from: Y */
    public static final EnumC8358ak f40415Y;

    /* JADX INFO: renamed from: Z */
    public static final EnumC8358ak f40416Z;

    /* JADX INFO: renamed from: a */
    public static final EnumC8358ak f40417a;

    /* JADX INFO: renamed from: aa */
    public static final EnumC8358ak f40418aa;

    /* JADX INFO: renamed from: ab */
    public static final EnumC8358ak f40419ab;

    /* JADX INFO: renamed from: ac */
    public static final EnumC8358ak f40420ac;

    /* JADX INFO: renamed from: ad */
    public static final EnumC8358ak f40421ad;

    /* JADX INFO: renamed from: ae */
    public static final EnumC8358ak f40422ae;

    /* JADX INFO: renamed from: af */
    public static final EnumC8358ak f40423af;

    /* JADX INFO: renamed from: ag */
    public static final EnumC8358ak f40424ag;

    /* JADX INFO: renamed from: ah */
    public static final EnumC8358ak f40425ah;

    /* JADX INFO: renamed from: ai */
    public static final EnumC8358ak f40426ai;

    /* JADX INFO: renamed from: aj */
    public static final EnumC8358ak f40427aj;

    /* JADX INFO: renamed from: ak */
    public static final EnumC8358ak f40428ak;

    /* JADX INFO: renamed from: al */
    public static final EnumC8358ak f40429al;

    /* JADX INFO: renamed from: am */
    public static final EnumC8358ak f40430am;

    /* JADX INFO: renamed from: an */
    public static final EnumC8358ak f40431an;

    /* JADX INFO: renamed from: ao */
    public static final v f40432ao;

    /* JADX INFO: renamed from: ap */
    private static final /* synthetic */ EnumC8358ak[] f40433ap;

    /* JADX INFO: renamed from: aq */
    private static final InterfaceC16567l<C8357aj, Boolean> f40434aq;

    /* JADX INFO: renamed from: b */
    public static final EnumC8358ak f40435b;

    /* JADX INFO: renamed from: c */
    public static final EnumC8358ak f40436c;

    /* JADX INFO: renamed from: d */
    public static final EnumC8358ak f40437d;

    /* JADX INFO: renamed from: e */
    public static final EnumC8358ak f40438e;

    /* JADX INFO: renamed from: f */
    public static final EnumC8358ak f40439f;

    /* JADX INFO: renamed from: g */
    public static final EnumC8358ak f40440g;

    /* JADX INFO: renamed from: h */
    public static final EnumC8358ak f40441h;

    /* JADX INFO: renamed from: i */
    public static final EnumC8358ak f40442i;

    /* JADX INFO: renamed from: j */
    public static final EnumC8358ak f40443j;

    /* JADX INFO: renamed from: k */
    public static final EnumC8358ak f40444k;

    /* JADX INFO: renamed from: l */
    public static final EnumC8358ak f40445l;

    /* JADX INFO: renamed from: m */
    public static final EnumC8358ak f40446m;

    /* JADX INFO: renamed from: n */
    public static final EnumC8358ak f40447n;

    /* JADX INFO: renamed from: o */
    public static final EnumC8358ak f40448o;

    /* JADX INFO: renamed from: p */
    public static final EnumC8358ak f40449p;

    /* JADX INFO: renamed from: q */
    public static final EnumC8358ak f40450q;

    /* JADX INFO: renamed from: r */
    public static final EnumC8358ak f40451r;

    /* JADX INFO: renamed from: s */
    public static final EnumC8358ak f40452s;

    /* JADX INFO: renamed from: t */
    public static final EnumC8358ak f40453t;

    /* JADX INFO: renamed from: u */
    public static final EnumC8358ak f40454u;

    /* JADX INFO: renamed from: v */
    public static final EnumC8358ak f40455v;

    /* JADX INFO: renamed from: w */
    public static final EnumC8358ak f40456w;

    /* JADX INFO: renamed from: x */
    public static final EnumC8358ak f40457x;

    /* JADX INFO: renamed from: y */
    public static final EnumC8358ak f40458y;

    /* JADX INFO: renamed from: z */
    public static final EnumC8358ak f40459z;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$w */
    public static final class w extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final w f40526a = new w();

        public w() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
            c8357aj.getClass();
            return Boolean.TRUE;
        }
    }

    static {
        byte b10 = 0;
        EnumC8358ak enumC8358ak = new EnumC8358ak("IREQUEST_FINISH_CALLBACK", b10) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.af

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$af$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40471a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44151a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 29;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44151a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.app.Activity$1", "this$0", "Android Q added a new android.app.IRequestFinishCallback$Stub class. android.app.Activity creates an implementation of that interface as an anonymous subclass. That anonymous subclass has a reference to the activity. Another process is keeping the android.app.IRequestFinishCallback$Stub reference alive long after Activity.onDestroyed() has been called, causing the activity to leak. Fix: You can \"fix\" this leak by overriding Activity.onBackPressed() and calling Activity.finishAfterTransition(); instead of super if the activity is task root and the fragment stack is empty. Tracked here: https://issuetracker.google.com/issues/139738913", a.f40471a));
            }
        };
        f40417a = enumC8358ak;
        EnumC8358ak enumC8358ak2 = new EnumC8358ak("ACTIVITY_CLIENT_RECORD__NEXT_IDLE", 1) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.f

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$f$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40509a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44189a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 19 <= i10 && 27 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44189a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.app.ActivityThread$ActivityClientRecord", "nextIdle", "Android AOSP sometimes keeps a reference to a destroyed activity as a nextIdle client record in the android.app.ActivityThread.mActivities map. Not sure what's going on there, input welcome.", a.f40509a));
            }
        };
        f40435b = enumC8358ak2;
        EnumC8358ak enumC8358ak3 = new EnumC8358ak("SPAN_CONTROLLER", 2) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bc

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bc$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40491a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44171a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44171a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bc$b */
            public static final class b extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final b f40492a = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44172a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44172a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44215b("android.widget.Editor$SpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", a.f40491a));
                list2.add(vVar.m44215b("android.widget.Editor$EasyEditSpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", b.f40492a));
            }
        };
        f40436c = enumC8358ak3;
        EnumC8358ak enumC8358ak4 = new EnumC8358ak("MEDIA_SESSION_LEGACY_HELPER__SINSTANCE", 3) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aq

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aq$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40478a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44158a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 21;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44158a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.media.session.MediaSessionLegacyHelper", "sInstance", "MediaSessionLegacyHelper is a static singleton that is lazily instantiated and keeps a reference to the context it's given the first time MediaSessionLegacyHelper.getHelper() is called. This leak was introduced in android-5.0.1_r1 and fixed in Android 5.1.0_r1 by calling context.getApplicationContext(). Fix: https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091 To fix this, you could call MediaSessionLegacyHelper.getHelper() early in Application.onCreate() and pass it the application context.", a.f40478a));
            }
        };
        f40437d = enumC8358ak4;
        EnumC8358ak enumC8358ak5 = new EnumC8358ak("TEXT_LINE__SCACHED", 4) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bj

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bj$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40499a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44179a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44179a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.text.TextLine", "sCached", "TextLine.sCached is a pool of 3 TextLine instances. TextLine.recycle() has had at least two bugs that created memory leaks by not correctly clearing the recycled TextLine instances. The first was fixed in android-5.1.0_r1: https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10 The second was fixed, not released yet: https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e To fix this, you could access TextLine.sCached and clear the pool every now and then (e.g. on activity destroy).", a.f40499a));
            }
        };
        f40438e = enumC8358ak5;
        EnumC8358ak enumC8358ak6 = new EnumC8358ak("BLOCKING_QUEUE", 5) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.p
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44208b(EnumC8358ak.f40432ao, "android.os.Message", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "A thread waiting on a blocking queue will leak the last dequeued object as a stack local reference. So when a HandlerThread becomes idle, it keeps a local reference to the last message it received. That message then gets recycled and can be used again. As long as all messages are recycled after being used, this won't be a problem, because these references are cleared when being recycled. However, dialogs create template Message instances to be copied when a message needs to be sent. These Message templates holds references to the dialog listeners, which most likely leads to holding a reference onto the activity in some way. Dialogs never recycle their template Message, assuming these Message instances will get GCed when the dialog is GCed. The combination of these two things creates a high potential for memory leaks as soon as you use dialogs. These memory leaks might be temporary, but some handler threads sleep for a long time. To fix this, you could post empty messages to the idle handler threads from time to time. This won't be easy because you cannot access all handler threads, but a library that is widely used should consider doing this for its own handler threads. This leaks has been shown to happen in both Dalvik and ART.", null, 8));
            }
        };
        f40439f = enumC8358ak6;
        EnumC8358ak enumC8358ak7 = new EnumC8358ak("INPUT_METHOD_MANAGER_IS_TERRIBLE", 6) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ad

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40463a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44143a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 15 <= i10 && 27 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44143a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$b */
            public static final class b extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final b f40464a = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44144a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 15 <= i10 && 27 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44144a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$c */
            public static final class c extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final c f40465a = new c();

                public c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44145a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 15 <= i10 && 27 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44145a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$d */
            public static final class d extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final d f40466a = new d();

                public d() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44146a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "HUAWEI") && 23 <= (i10 = c8357aj.f40389b) && 28 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44146a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$e */
            public static final class e extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final e f40467a = new e();

                public e() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44147a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 15 <= i10 && 28 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44147a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$f */
            public static final class f extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final f f40468a = new f();

                public f() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44148a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44148a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$g */
            public static final class g extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final g f40469a = new g();

                public g() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44149a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 28 <= i10 && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44149a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mNextServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", a.f40463a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", b.f40464a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mServedInputConnection", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", c.f40465a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mLastSrvView", "HUAWEI added a mLastSrvView field to InputMethodManager that leaks a reference to the last served view.", d.f40466a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mCurRootView", "The singleton InputMethodManager is holding a reference to mCurRootView long after the activity has been destroyed. Observed on ICS MR1: https://github.com/square/leakcanary/issues/1#issuecomment-100579429 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", e.f40467a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mImeInsetsConsumer", "Android Q Beta has a leak where InputMethodManager.mImeInsetsConsumer isn't set to\nnull when the activity is destroyed.", f.f40468a));
                list2.add(vVar.m44215b("android.view.inputmethod.InputMethodManager", "mCurrentInputConnection", "In Android Q Beta InputMethodManager keeps its EditableInputConnection after the\nactivity has been destroyed.", g.f40469a));
            }
        };
        f40440g = enumC8358ak7;
        EnumC8358ak enumC8358ak8 = new EnumC8358ak("LAYOUT_TRANSITION", 7) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ag

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ag$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40472a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44152a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 14 <= i10 && 22 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44152a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.animation.LayoutTransition$1", "val$parent", "LayoutTransition leaks parent ViewGroup through ViewTreeObserver.OnPreDrawListener When triggered, this leaks stays until the window is destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=171830", a.f40472a));
            }
        };
        f40441h = enumC8358ak8;
        EnumC8358ak enumC8358ak9 = new EnumC8358ak("SPELL_CHECKER_SESSION", 8) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bf

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bf$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40495a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44175a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 16 <= i10 && 24 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44175a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.view.textservice.SpellCheckerSession$1", "this$0", "SpellCheckerSessionListenerImpl.mHandler is leaking destroyed Activity when the SpellCheckerSession is closed before the service is connected. Tracked here: https://code.google.com/p/android/issues/detail?id=172542", a.f40495a));
            }
        };
        f40442i = enumC8358ak9;
        EnumC8358ak enumC8358ak10 = new EnumC8358ak("SPELL_CHECKER", 9) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.be

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$be$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40494a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44174a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44174a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.widget.SpellChecker$1", "this$0", "SpellChecker holds on to a detached view that points to a destroyed activity. mSpellRunnable is being enqueued, and that callback should be removed when  closeSession() is called. Maybe closeSession() wasn't called, or maybe it was  called after the view was detached.", a.f40494a));
            }
        };
        f40443j = enumC8358ak10;
        EnumC8358ak enumC8358ak11 = new EnumC8358ak("ACTIVITY_CHOOSE_MODEL", 10) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.e

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$e$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40508a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44188a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 15 <= i10 && 22 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44188a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44215b("androidx.appcompat.internal.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", a.f40508a));
                list2.add(v.m44208b(vVar, "android.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", null, 8));
            }
        };
        f40444k = enumC8358ak11;
        EnumC8358ak enumC8358ak12 = new EnumC8358ak("MEDIA_PROJECTION_CALLBACK", 11) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ao

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ao$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40476a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44156a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 22 <= i10 && 28 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44156a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.media.projection.MediaProjection$MediaProjectionCallback", "this$0", "MediaProjectionCallback is held by another process, and holds on to MediaProjection\nwhich has an activity as its context.", a.f40476a));
            }
        };
        f40445l = enumC8358ak12;
        EnumC8358ak enumC8358ak13 = new EnumC8358ak("SPEECH_RECOGNIZER", 12) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bd

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bd$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40493a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44173a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b < 21;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44173a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.speech.SpeechRecognizer$InternalListener", "this$0", "Prior to Android 5, SpeechRecognizer.InternalListener was a non static inner class and leaked the SpeechRecognizer which leaked an activity context. Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit /b37866db469e81aca534ff6186bdafd44352329b", a.f40493a));
            }
        };
        f40446m = enumC8358ak13;
        EnumC8358ak enumC8358ak14 = new EnumC8358ak("ACCOUNT_MANAGER", 13) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.d

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$d$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40507a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44187a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 27;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44187a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.accounts.AccountManager$AmsTask$Response", "this$1", "AccountManager$AmsTask$Response is a stub and is held in memory by native code, probably because the reference to the response in the other process hasn't been cleared. AccountManager$AmsTask is holding on to the activity reference to use for launching a new sub- Activity. Tracked here: https://code.google.com/p/android/issues/detail?id=173689 Fix: Pass a null activity reference to the AccountManager methods and then deal with the returned future to to get the result and correctly start an activity when it's available.", a.f40507a));
            }
        };
        f40447n = enumC8358ak14;
        EnumC8358ak enumC8358ak15 = new EnumC8358ak("MEDIA_SCANNER_CONNECTION", 14) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ap

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ap$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40477a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44157a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44157a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.media.MediaScannerConnection", "mContext", "The static method MediaScannerConnection.scanFile() takes an activity context but the service might not disconnect after the activity has been destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=173788 Fix: Create an instance of MediaScannerConnection yourself and pass in the application context. Call connect() and disconnect() manually.", a.f40477a));
            }
        };
        f40448o = enumC8358ak15;
        EnumC8358ak enumC8358ak16 = new EnumC8358ak("USER_MANAGER__SINSTANCE", 15) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bn

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bn$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40503a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44183a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 18 <= i10 && 25 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44183a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.os.UserManager", "mContext", "UserManager has a static sInstance field that creates an instance and caches it the first time UserManager.get() is called. This instance is created with the outer context (which is an activity base context). Tracked here: https://code.google.com/p/android/issues/detail?id=173789 Introduced by: https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6 Fix: trigger a call to UserManager.get() in Application.onCreate(), so that the UserManager instance gets cached with a reference to the application context.", a.f40503a));
            }
        };
        f40449p = enumC8358ak16;
        EnumC8358ak enumC8358ak17 = new EnumC8358ak("APP_WIDGET_HOST_CALLBACKS", 16) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.i

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$i$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40512a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44192a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b < 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44192a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.appwidget.AppWidgetHost$Callbacks", "this$0", "android.appwidget.AppWidgetHost$Callbacks is a stub and is held in memory native code. The reference to the `mContext` was not being cleared, which caused the Callbacks instance to retain this reference Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765", a.f40512a));
            }
        };
        f40450q = enumC8358ak17;
        EnumC8358ak enumC8358ak18 = new EnumC8358ak("AUDIO_MANAGER", 17) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.k

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$k$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40514a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44194a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44194a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.media.AudioManager$1", "this$0", "Prior to Android M, VideoView required audio focus from AudioManager and never abandoned it, which leaks the Activity context through the AudioManager. The root of the problem is that AudioManager uses whichever context it receives, which in the case of the VideoView example is an Activity, even though it only needs the application's context. The issue is fixed in Android M, and the AudioManager now uses the application's context. Tracked here: https://code.google.com/p/android/issues/detail?id=152173 Fix: https://gist.github.com/jankovd/891d96f476f7a9ce24e2", a.f40514a));
            }
        };
        f40451r = enumC8358ak18;
        EnumC8358ak enumC8358ak19 = new EnumC8358ak("EDITTEXT_BLINK_MESSAGEQUEUE", 18) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.y

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$y$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40528a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44218a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 23;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44218a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.widget.Editor$Blink", "this$0", "The EditText Blink of the Cursor is implemented using a callback and Messages, which trigger the display of the Cursor. If an AlertDialog or DialogFragment that contains a blinking cursor is detached, a message is posted with a delay after the dialog has been closed and as a result leaks the Activity. This can be fixed manually by calling TextView.setCursorVisible(false) in the dismiss() method of the dialog. Tracked here: https://code.google.com/p/android/issues/detail?id=188551 Fixed in AOSP: https://android.googlesource.com/platform/frameworks/base/+/5b734f2430e9f26c769d6af8ea5645e390fcf5af%5E%21/", a.f40528a));
            }
        };
        f40452s = enumC8358ak19;
        EnumC8358ak enumC8358ak20 = new EnumC8358ak("CONNECTIVITY_MANAGER__SINSTANCE", 19) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.t

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$t$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40524a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44204a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b <= 23;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44204a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.net.ConnectivityManager", "sInstance", "ConnectivityManager has a sInstance field that is set when the first ConnectivityManager instance is created. ConnectivityManager has a mContext field. When calling activity.getSystemService(Context.CONNECTIVITY_SERVICE) , the first ConnectivityManager instance is created with the activity context and stored in sInstance. That activity context then leaks forever. Until this is fixed, app developers can prevent this leak by making sure the ConnectivityManager is first created with an App Context. E.g. in some static init do: context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE) Tracked here: https://code.google.com/p/android/issues/detail?id=198852 Introduced here: https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69", a.f40524a));
            }
        };
        f40453t = enumC8358ak20;
        EnumC8358ak enumC8358ak21 = new EnumC8358ak("ACCESSIBILITY_NODE_INFO__MORIGINALTEXT", 20) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.c

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$c$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40506a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44186a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 26 <= i10 && 27 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44186a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.view.accessibility.AccessibilityNodeInfo", "mOriginalText", "AccessibilityNodeInfo has a static sPool of AccessibilityNodeInfo. When AccessibilityNodeInfo instances are released back in the pool, AccessibilityNodeInfo.clear() does not clear the mOriginalText field, which causes spans to leak which in turns causes TextView.ChangeWatcher to leak and the whole view hierarchy. Introduced here: https://android.googlesource.com/platform/frameworks/base/+/193520e3dff5248ddcf8435203bf99d2ba667219%5E%21/core/java/android/view/accessibility/AccessibilityNodeInfo.java", a.f40506a));
            }
        };
        f40454u = enumC8358ak21;
        EnumC8358ak enumC8358ak22 = new EnumC8358ak("ASSIST_STRUCTURE", 21) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.j

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$j$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40513a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44193a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 24 <= i10 && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44193a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.app.assist.AssistStructure$ViewNodeText", "mText", "AssistStructure (google assistant / autofill) holds on to text spannables on the screen. TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", a.f40513a));
            }
        };
        f40455v = enumC8358ak22;
        EnumC8358ak enumC8358ak23 = new EnumC8358ak("ACCESSIBILITY_ITERATORS", 22) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.a

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$a$a, reason: collision with other inner class name */
            public static final class C21547a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final C21547a f40460a = new C21547a();

                public C21547a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44140a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 27;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44140a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.widget.AccessibilityIterators$LineTextSegmentIterator", "mLayout", "AccessibilityIterators holds on to text layouts which can hold on to spans TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", C21547a.f40460a));
            }
        };
        f40456w = enumC8358ak23;
        EnumC8358ak enumC8358ak24 = new EnumC8358ak("BIOMETRIC_PROMPT", 23) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.o

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$o$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40518a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44198a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44198a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.hardware.biometrics.BiometricPrompt", "mFingerprintManager", "BiometricPrompt holds on to a FingerprintManager which holds on to a destroyed activity.", a.f40518a));
            }
        };
        f40457x = enumC8358ak24;
        EnumC8358ak enumC8358ak25 = new EnumC8358ak("MAGNIFIER", 24) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.al

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$al$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40474a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44154a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44154a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.widget.Magnifier$InternalPopupWindow", "mCallback", "android.widget.Magnifier.InternalPopupWindow registers a frame callback on android.view.ThreadedRenderer.SimpleRenderer which holds it as a native reference. android.widget.Editor$InsertionHandleView registers an OnOperationCompleteCallback on Magnifier.InternalPopupWindow. These references are held after the activity has been destroyed.", a.f40474a));
            }
        };
        f40458y = enumC8358ak25;
        EnumC8358ak enumC8358ak26 = new EnumC8358ak("BACKDROP_FRAME_RENDERER__MDECORVIEW", 25) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.n

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$n$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40517a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44197a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 24 <= i10 && 26 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44197a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.android.internal.policy.BackdropFrameRenderer", "mDecorView", "When BackdropFrameRenderer.releaseRenderer() is called, there's an unknown case where mRenderer becomes null but mChoreographer doesn't and the thread doesn't stop and ends up leaking mDecorView which itself holds on to a destroyed activity", a.f40517a));
            }
        };
        f40459z = enumC8358ak26;
        EnumC8358ak enumC8358ak27 = new EnumC8358ak("VIEWLOCATIONHOLDER_ROOT", 26) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bo

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bo$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40504a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44184a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44184a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.view.ViewGroup$ViewLocationHolder", "mRoot", "In Android P, ViewLocationHolder has an mRoot field that is not cleared in its clear() method. Introduced in https://github.com/aosp-mirror/platform_frameworks_base/commit/86b326012813f09d8f1de7d6d26c986a909d Bug report: https://issuetracker.google.com/issues/112792715", a.f40504a));
            }
        };
        f40391A = enumC8358ak27;
        EnumC8358ak enumC8358ak28 = new EnumC8358ak("ACCESSIBILITY_NODE_ID_MANAGER", 27) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.b

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$b$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40488a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44168a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    int i10 = c8357aj.f40389b;
                    return 28 <= i10 && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44168a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.view.accessibility.AccessibilityNodeIdManager", "mIdsToViews", "Android Q Beta added AccessibilityNodeIdManager which stores all views from their\nonAttachedToWindow() call, until detached. Unfortunately it's possible to trigger\nthe view framework to call detach before attach (by having a view removing itself\nfrom its parent in onAttach, which then causes AccessibilityNodeIdManager to keep\nchildren view forever. Future releases of Q will hold weak references.", a.f40488a));
            }
        };
        f40392B = enumC8358ak28;
        EnumC8358ak enumC8358ak29 = new EnumC8358ak("TEXT_TO_SPEECH", 28) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bk

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bk$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40500a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44180a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 24;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44180a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bk$b */
            public static final class b extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final b f40501a = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44181a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 24;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44181a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44215b("android.speech.tts.TextToSpeech", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", a.f40500a));
                list2.add(vVar.m44215b("android.speech.tts.TtsEngines", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", b.f40501a));
            }
        };
        f40393C = enumC8358ak29;
        EnumC8358ak enumC8358ak30 = new EnumC8358ak("CONTROLLED_INPUT_CONNECTION_WRAPPER", 29) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.u
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44206a(EnumC8358ak.f40432ao, "android.view.inputmethod.InputMethodManager$ControlledInputConnectionWrapper", "ControlledInputConnectionWrapper is held by a global variable in native code. ", null, 4));
            }
        };
        f40394D = enumC8358ak30;
        EnumC8358ak enumC8358ak31 = new EnumC8358ak("TOAST_TN", 30) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bm
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44206a(EnumC8358ak.f40432ao, "android.widget.Toast$TN", "Toast.TN is held by a global variable in native code due to an IPC call to show the toast.", null, 4));
            }
        };
        f40395E = enumC8358ak31;
        EnumC8358ak enumC8358ak32 = new EnumC8358ak("APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY", 31) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.h

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$h$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40511a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44191a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return c8357aj.f40389b == 29;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44191a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.app.ApplicationPackageManager$HasSystemFeatureQuery", "this$0", "In Android 11 DP 2 ApplicationPackageManager.HasSystemFeatureQuery was an inner class.\nIntroduced in https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578\nFixed in https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353\nRelated blog: https://dev.to/pyricau/beware-packagemanager-leaks-223g", a.f40511a));
            }
        };
        f40396F = enumC8358ak32;
        EnumC8358ak enumC8358ak33 = new EnumC8358ak("SPEN_GESTURE_MANAGER", 32) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bg

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bg$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40496a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44176a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44176a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("com.samsung.android.smartclip.SpenGestureManager", "mContext", "SpenGestureManager has a static mContext field that leaks a reference to the activity. Yes, a STATIC mContext field.", a.f40496a));
            }
        };
        f40397G = enumC8358ak33;
        EnumC8358ak enumC8358ak34 = new EnumC8358ak("CLIPBOARD_UI_MANAGER__SINSTANCE", 33) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.s

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$s$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40523a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44203a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 19 <= (i10 = c8357aj.f40389b) && 21 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44203a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.sec.clipboard.ClipboardUIManager", "mContext", "ClipboardUIManager is a static singleton that leaks an activity context. Fix: trigger a call to ClipboardUIManager.getInstance() in Application.onCreate() , so that the ClipboardUIManager instance gets cached with a reference to the application context. Example: https://gist.github.com/cypressious/91c4fb1455470d803a602838dfcd5774", a.f40523a));
            }
        };
        f40398H = enumC8358ak34;
        EnumC8358ak enumC8358ak35 = new EnumC8358ak("SEM_CLIPBOARD_MANAGER__MCONTEXT", 34) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ay

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ay$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40485a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44165a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 19 <= (i10 = c8357aj.f40389b) && 28 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44165a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ay$b */
            public static final class b extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final b f40486a = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44166a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 19 <= (i10 = c8357aj.f40389b) && 28 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44166a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44212a("com.samsung.android.content.clipboard.SemClipboardManager$1", "SemClipboardManager inner classes are held by native references due to IPC calls ", a.f40485a));
                list2.add(vVar.m44212a("com.samsung.android.content.clipboard.SemClipboardManager$3", "SemClipboardManager inner classes are held by native references due to IPC calls ", b.f40486a));
            }
        };
        f40399I = enumC8358ak35;
        EnumC8358ak enumC8358ak36 = new EnumC8358ak("CLIPBOARD_EX_MANAGER", 35) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.r

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40520a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44200a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 23;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44200a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$b */
            public static final class b extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final b f40521a = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44201a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 23;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44201a(c8357aj));
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$c */
            public static final class c extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final c f40522a = new c();

                public c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44202a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44202a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44215b("android.sec.clipboard.ClipboardExManager", "mContext", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which has a destroyed activity as mContext", a.f40520a));
                list2.add(vVar.m44215b("android.sec.clipboard.ClipboardExManager", "mPersonaManager", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which holds PersonaManager which has a destroyed activity as mContext", b.f40521a));
                list2.add(vVar.m44215b("android.widget.TextView$IClipboardDataPasteEventImpl", "this$0", "TextView$IClipboardDataPasteEventImpl$1 is held by a native ref, and IClipboardDataPasteEventImpl ends up leaking a detached textview", c.f40522a));
            }
        };
        f40400J = enumC8358ak36;
        EnumC8358ak enumC8358ak37 = new EnumC8358ak("SEM_EMERGENCY_MANAGER__MCONTEXT", 36) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.az

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$az$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40487a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44167a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 19 <= (i10 = c8357aj.f40389b) && 24 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44167a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.samsung.android.emergencymode.SemEmergencyManager", "mContext", "SemEmergencyManager is a static singleton that leaks a DecorContext. Fix: https://gist.github.com/jankovd/a210460b814c04d500eb12025902d60d", a.f40487a));
            }
        };
        f40401K = enumC8358ak37;
        EnumC8358ak enumC8358ak38 = new EnumC8358ak("SEM_PERSONA_MANAGER", 37) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ba

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ba$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40489a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44169a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 24;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44169a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44208b(EnumC8358ak.f40432ao, "com.samsung.android.knox.SemPersonaManager", "mContext", null, a.f40489a, 4));
            }
        };
        f40402L = enumC8358ak38;
        EnumC8358ak enumC8358ak39 = new EnumC8358ak("SEM_APP_ICON_SOLUTION", 38) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ax

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ax$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40484a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44164a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 28 <= (i10 = c8357aj.f40389b) && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44164a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44208b(EnumC8358ak.f40432ao, "android.app.SemAppIconSolution", "mContext", null, a.f40484a, 4));
            }
        };
        f40403M = enumC8358ak39;
        EnumC8358ak enumC8358ak40 = new EnumC8358ak("AW_RESOURCE__SRESOURCES", 39) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.m

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$m$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40516a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44196a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44196a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(v.m44205a(EnumC8358ak.f40432ao, "com.android.org.chromium.android_webview.AwResource", "sResources", null, a.f40516a, 4));
            }
        };
        f40404N = enumC8358ak40;
        EnumC8358ak enumC8358ak41 = new EnumC8358ak("TEXT_VIEW__MLAST_HOVERED_VIEW", 40) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bl

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bl$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40502a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44182a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 19 <= (i10 = c8357aj.f40389b) && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44182a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.widget.TextView", "mLastHoveredView", "mLastHoveredView is a static field in TextView that leaks the last hovered view.", a.f40502a));
            }
        };
        f40405O = enumC8358ak41;
        EnumC8358ak enumC8358ak42 = new EnumC8358ak("PERSONA_MANAGER", 41) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.at

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$at$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40481a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44161a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44161a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.os.PersonaManager", "mContext", "android.app.LoadedApk.mResources has a reference to android.content.res.Resources.mPersonaManager which has a reference to android.os.PersonaManager.mContext which is an activity.", a.f40481a));
            }
        };
        f40406P = enumC8358ak42;
        EnumC8358ak enumC8358ak43 = new EnumC8358ak("RESOURCES__MCONTEXT", 42) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aw

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aw$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40483a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44163a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44163a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.content.res.Resources", "mContext", "In AOSP the Resources class does not have a context. Here we have ZygoteInit.mResources (static field) holding on to a Resources instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issue-74450184", a.f40483a));
            }
        };
        f40407Q = enumC8358ak43;
        EnumC8358ak enumC8358ak44 = new EnumC8358ak("VIEW_CONFIGURATION__MCONTEXT", 43) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bp

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bp$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40505a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44185a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44185a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.view.ViewConfiguration", "mContext", "In AOSP the ViewConfiguration class does not have a context. Here we have ViewConfiguration.sConfigurations (static field) holding on to a ViewConfiguration instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issuecomment-100324683", a.f40505a));
            }
        };
        f40408R = enumC8358ak44;
        EnumC8358ak enumC8358ak45 = new EnumC8358ak("AUDIO_MANAGER__MCONTEXT_STATIC", 44) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.l

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$l$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40515a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44195a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44195a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.media.AudioManager", "mContext_static", "Samsung added a static mContext_static field to AudioManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/32", a.f40515a));
            }
        };
        f40409S = enumC8358ak45;
        EnumC8358ak enumC8358ak46 = new EnumC8358ak("ACTIVITY_MANAGER_MCONTEXT", 45) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.g

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$g$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40510a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44190a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 22 <= (i10 = c8357aj.f40389b) && 23 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44190a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.app.ActivityManager", "mContext", "Samsung added a static mContext field to ActivityManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/177 Fix in comment: https://github.com/square/leakcanary/issues/177#issuecomment-222724283", a.f40510a));
            }
        };
        f40410T = enumC8358ak46;
        EnumC8358ak enumC8358ak47 = new EnumC8358ak("STATIC_MTARGET_VIEW", 46) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bh

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bh$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40497a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44177a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && c8357aj.f40389b == 27;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44177a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.widget.TextView", "mTargetView", "Samsung added a static mTargetView field to TextView which holds on to detached views.", a.f40497a));
            }
        };
        f40411U = enumC8358ak47;
        EnumC8358ak enumC8358ak48 = new EnumC8358ak("MULTI_WINDOW_DECOR_SUPPORT__MWINDOW", 47) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ar

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ar$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40479a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44159a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "samsung") && 26 <= (i10 = c8357aj.f40389b) && 29 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44159a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.android.internal.policy.MultiWindowDecorSupport", "mWindow", "DecorView isn't leaking but its mDecorViewSupport field holds\na MultiWindowDecorSupport which has a mWindow field which holds a leaking PhoneWindow.\nDecorView.mDecorViewSupport doesn't exist in AOSP.\nFiled here: https://github.com/square/leakcanary/issues/1819", a.f40479a));
            }
        };
        f40412V = enumC8358ak48;
        EnumC8358ak enumC8358ak49 = new EnumC8358ak("GESTURE_BOOST_MANAGER", 48) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ac

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ac$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40462a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44142a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "HUAWEI") && 24 <= (i10 = c8357aj.f40389b) && 25 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44142a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.gestureboost.GestureBoostManager", "mContext", "GestureBoostManager is a static singleton that leaks an activity context. Fix: https://github.com/square/leakcanary/issues/696#issuecomment-296420756", a.f40462a));
            }
        };
        f40413W = enumC8358ak49;
        EnumC8358ak enumC8358ak50 = new EnumC8358ak("BUBBLE_POPUP_HELPER__SHELPER", 49) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.q

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$q$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40519a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44199a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "LGE") && 19 <= (i10 = c8357aj.f40389b) && 22 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44199a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.widget.BubblePopupHelper", "sHelper", "A static helper for EditText bubble popups leaks a reference to the latest focused view.", a.f40519a));
            }
        };
        f40414X = enumC8358ak50;
        EnumC8358ak enumC8358ak51 = new EnumC8358ak("LGCONTEXT__MCONTEXT", 50) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ak

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ak$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40473a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44153a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "LGE") && c8357aj.f40389b == 21;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44153a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.lge.systemservice.core.LGContext", "mContext", "LGContext is a static singleton that leaks an activity context.", a.f40473a));
            }
        };
        f40415Y = enumC8358ak51;
        EnumC8358ak enumC8358ak52 = new EnumC8358ak("SMART_COVER_MANAGER", 51) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bb

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bb$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40490a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44170a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "LGE") && c8357aj.f40389b == 27;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44170a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.lge.systemservice.core.SmartCoverManager", "mContext", "SmartCoverManager$CallbackRegister is a callback held by a native ref, and SmartCoverManager ends up leaking an activity context.", a.f40490a));
            }
        };
        f40416Z = enumC8358ak52;
        EnumC8358ak enumC8358ak53 = new EnumC8358ak("MAPPER_CLIENT", 52) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.an

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$an$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40475a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44155a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "NVIDIA") && c8357aj.f40389b == 19;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44155a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("com.nvidia.ControllerMapper.MapperClient$ServiceClient", "this$0", "Not sure exactly what ControllerMapper is about, but there is an anonymous Handler in ControllerMapper.MapperClient.ServiceClient, which leaks ControllerMapper.MapperClient which leaks the activity context.", a.f40475a));
            }
        };
        f40418aa = enumC8358ak53;
        EnumC8358ak enumC8358ak54 = new EnumC8358ak("SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL", 53) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bi

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bi$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40498a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44178a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    if (C15526s.m79938b(c8357aj.f40388a, "LENOVO") && c8357aj.f40389b == 19) {
                        return true;
                    }
                    return C15526s.m79938b(c8357aj.f40388a, "vivo") && c8357aj.f40389b == 22;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44178a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.hardware.SystemSensorManager", "mAppContextImpl", "SystemSensorManager stores a reference to context in a static field in its constructor. Fix: use application context to get SensorManager", a.f40498a));
            }
        };
        f40419ab = enumC8358ak54;
        EnumC8358ak enumC8358ak55 = new EnumC8358ak("INSTRUMENTATION_RECOMMEND_ACTIVITY", 54) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ae

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ae$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40470a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44150a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "Meizu") && 21 <= (i10 = c8357aj.f40389b) && 22 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44150a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.app.Instrumentation", "mRecommendActivity", "Instrumentation would leak com.android.internal.app.RecommendActivity (in framework.jar) in Meizu FlymeOS 4.5 and above, which is based on Android 5.0 and  above", a.f40470a));
            }
        };
        f40420ac = enumC8358ak55;
        EnumC8358ak enumC8358ak56 = new EnumC8358ak("DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER", 55) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.x

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$x$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40527a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44217a(C8357aj c8357aj) {
                    int i10;
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "motorola") && 19 <= (i10 = c8357aj.f40389b) && 22 >= i10;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44217a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.app.admin.DevicePolicyManager$SettingsObserver", "this$0", "DevicePolicyManager keeps a reference to the context it has been created with instead of extracting the application context. In this Motorola build, DevicePolicyManager has an inner SettingsObserver class that is a content observer, which is held into memory by a binder transport object.", a.f40527a));
            }
        };
        f40421ad = enumC8358ak56;
        EnumC8358ak enumC8358ak57 = new EnumC8358ak("EXTENDED_STATUS_BAR_MANAGER", 56) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aa

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aa$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40461a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44141a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "SHARP") && c8357aj.f40389b == 29;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44141a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("android.app.ExtendedStatusBarManager", "sInstance", "ExtendedStatusBarManager is held in a static sInstance field and has a mContext\nfield which references a decor context which references a destroyed activity.", a.f40461a));
            }
        };
        f40422ae = enumC8358ak57;
        EnumC8358ak enumC8358ak58 = new EnumC8358ak("OEM_SCENE_CALL_BLOCKER", 57) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.as

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$as$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40480a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44160a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "OnePlus") && c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44160a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44211a("com.oneplus.util.OemSceneCallBlocker", "sContext", "OemSceneCallBlocker has a sContext static field which holds on to an activity instance.", a.f40480a));
            }
        };
        f40423af = enumC8358ak58;
        EnumC8358ak enumC8358ak59 = new EnumC8358ak("RAZER_TEXT_KEY_LISTENER__MCONTEXT", 58) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.au

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$au$a */
            public static final class a extends AbstractC15528u implements InterfaceC16567l<C8357aj, Boolean> {

                /* JADX INFO: renamed from: a */
                public static final a f40482a = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final boolean m44162a(C8357aj c8357aj) {
                    c8357aj.getClass();
                    return C15526s.m79938b(c8357aj.f40388a, "Razer") && c8357aj.f40389b == 28;
                }

                @Override // no.InterfaceC16567l
                public /* synthetic */ Boolean invoke(C8357aj c8357aj) {
                    return Boolean.valueOf(m44162a(c8357aj));
                }
            }

            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44215b("android.text.method.TextKeyListener", "mContext", "In AOSP, TextKeyListener instances are held in a TextKeyListener.sInstances static\narray. The Razer implementation added a mContext field, creating activity leaks.", a.f40482a));
            }
        };
        f40424ag = enumC8358ak59;
        EnumC8358ak enumC8358ak60 = new EnumC8358ak("REFERENCES", 59) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.av
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                List<AbstractC8398bw> list2 = list;
                v vVar = EnumC8358ak.f40432ao;
                list2.add(vVar.m44210a(WeakReference.class.getName(), "referent"));
                list2.add(vVar.m44210a("leakcanary.KeyedWeakReference", "referent"));
                list2.add(vVar.m44210a(SoftReference.class.getName(), "referent"));
                list2.add(vVar.m44210a(PhantomReference.class.getName(), "referent"));
                list2.add(vVar.m44210a("java.lang.ref.Finalizer", "prev"));
                list2.add(vVar.m44210a("java.lang.ref.Finalizer", "element"));
                list2.add(vVar.m44210a("java.lang.ref.Finalizer", "next"));
                list2.add(vVar.m44210a("java.lang.ref.FinalizerReference", "prev"));
                list2.add(vVar.m44210a("java.lang.ref.FinalizerReference", "element"));
                list2.add(vVar.m44210a("java.lang.ref.FinalizerReference", "next"));
                list2.add(vVar.m44210a("sun.misc.Cleaner", "prev"));
                list2.add(vVar.m44210a("sun.misc.Cleaner", "next"));
            }
        };
        f40425ah = enumC8358ak60;
        EnumC8358ak enumC8358ak61 = new EnumC8358ak("FINALIZER_WATCHDOG_DAEMON", 60) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ab
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44209a("FinalizerWatchdogDaemon"));
            }
        };
        f40426ai = enumC8358ak61;
        EnumC8358ak enumC8358ak62 = new EnumC8358ak("MAIN", 61) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.am
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44209a("main"));
            }
        };
        f40427aj = enumC8358ak62;
        EnumC8358ak enumC8358ak63 = new EnumC8358ak("LEAK_CANARY_THREAD", 62) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aj
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44209a("LeakCanary-Heap-Dump"));
            }
        };
        f40428ak = enumC8358ak63;
        EnumC8358ak enumC8358ak64 = new EnumC8358ak("LEAK_CANARY_HEAP_DUMPER", 63) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ah
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44210a("leakcanary.internal.AndroidHeapDumper", "resumedActivity"));
            }
        };
        f40429al = enumC8358ak64;
        EnumC8358ak enumC8358ak65 = new EnumC8358ak("LEAK_CANARY_INTERNAL", 64) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ai
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44210a("leakcanary.internal.InternalLeakCanary", "application"));
            }
        };
        f40430am = enumC8358ak65;
        EnumC8358ak enumC8358ak66 = new EnumC8358ak("EVENT_RECEIVER__MMESSAGE_QUEUE", 65) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.z
            {
                byte b11 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak
            /* JADX INFO: renamed from: a */
            public void mo44139a(List<AbstractC8398bw> list) {
                list.getClass();
                list.add(EnumC8358ak.f40432ao.m44210a("android.view.Choreographer$FrameDisplayEventReceiver", "mMessageQueue"));
            }
        };
        f40431an = enumC8358ak66;
        f40433ap = new EnumC8358ak[]{enumC8358ak, enumC8358ak2, enumC8358ak3, enumC8358ak4, enumC8358ak5, enumC8358ak6, enumC8358ak7, enumC8358ak8, enumC8358ak9, enumC8358ak10, enumC8358ak11, enumC8358ak12, enumC8358ak13, enumC8358ak14, enumC8358ak15, enumC8358ak16, enumC8358ak17, enumC8358ak18, enumC8358ak19, enumC8358ak20, enumC8358ak21, enumC8358ak22, enumC8358ak23, enumC8358ak24, enumC8358ak25, enumC8358ak26, enumC8358ak27, enumC8358ak28, enumC8358ak29, enumC8358ak30, enumC8358ak31, enumC8358ak32, enumC8358ak33, enumC8358ak34, enumC8358ak35, enumC8358ak36, enumC8358ak37, enumC8358ak38, enumC8358ak39, enumC8358ak40, enumC8358ak41, enumC8358ak42, enumC8358ak43, enumC8358ak44, enumC8358ak45, enumC8358ak46, enumC8358ak47, enumC8358ak48, enumC8358ak49, enumC8358ak50, enumC8358ak51, enumC8358ak52, enumC8358ak53, enumC8358ak54, enumC8358ak55, enumC8358ak56, enumC8358ak57, enumC8358ak58, enumC8358ak59, enumC8358ak60, enumC8358ak61, enumC8358ak62, enumC8358ak63, enumC8358ak64, enumC8358ak65, enumC8358ak66};
        f40432ao = new v(b10);
        f40434aq = w.f40526a;
    }

    private EnumC8358ak(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public static final List<AbstractC8398bw> m44138b() {
        return f40432ao.m44213a();
    }

    public static EnumC8358ak valueOf(String str) {
        return (EnumC8358ak) Enum.valueOf(EnumC8358ak.class, str);
    }

    public static EnumC8358ak[] values() {
        return (EnumC8358ak[]) f40433ap.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo44139a(List<AbstractC8398bw> list);

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$v */
    public static final class v {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$v$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l<InterfaceC8368au, Boolean> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC16567l f40525a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l) {
                super(1);
                this.f40525a = interfaceC16567l;
            }

            /* JADX INFO: renamed from: a */
            public final boolean m44216a(InterfaceC8368au interfaceC8368au) {
                interfaceC8368au.getClass();
                return ((Boolean) this.f40525a.invoke(C8357aj.f40387c.m44135a(interfaceC8368au))).booleanValue();
            }

            @Override // no.InterfaceC16567l
            public /* synthetic */ Boolean invoke(InterfaceC8368au interfaceC8368au) {
                return Boolean.valueOf(m44216a(interfaceC8368au));
            }
        }

        private v() {
        }

        /* JADX INFO: renamed from: a */
        public final List<AbstractC8398bw> m44214a(Set<? extends EnumC8358ak> set) {
            set.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((EnumC8358ak) it.next()).mo44139a(arrayList);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final C8389bn m44215b(String str, String str2, String str3, InterfaceC16567l<? super C8357aj, Boolean> interfaceC16567l) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            interfaceC16567l.getClass();
            return m44207a(new AbstractC8399bx.b(str, str2), str3, interfaceC16567l);
        }

        public /* synthetic */ v(byte b10) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ C8389bn m44208b(v vVar, String str, String str2, String str3, InterfaceC16567l interfaceC16567l, int i10) {
            if ((i10 & 4) != 0) {
                str3 = "";
            }
            if ((i10 & 8) != 0) {
                interfaceC16567l = EnumC8358ak.f40434aq;
            }
            return vVar.m44215b(str, str2, str3, interfaceC16567l);
        }

        /* JADX INFO: renamed from: a */
        public final List<AbstractC8398bw> m44213a() {
            v vVar = EnumC8358ak.f40432ao;
            EnumSet enumSetAllOf = EnumSet.allOf(EnumC8358ak.class);
            enumSetAllOf.getClass();
            return vVar.m44214a(enumSetAllOf);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ C8389bn m44205a(v vVar, String str, String str2, String str3, InterfaceC16567l interfaceC16567l, int i10) {
            if ((i10 & 4) != 0) {
                str3 = "";
            }
            if ((i10 & 8) != 0) {
                interfaceC16567l = EnumC8358ak.f40434aq;
            }
            return vVar.m44211a(str, str2, str3, interfaceC16567l);
        }

        /* JADX INFO: renamed from: a */
        public final C8389bn m44211a(String str, String str2, String str3, InterfaceC16567l<? super C8357aj, Boolean> interfaceC16567l) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            interfaceC16567l.getClass();
            return m44207a(new AbstractC8399bx.e(str, str2), str3, interfaceC16567l);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ C8389bn m44206a(v vVar, String str, String str2, InterfaceC16567l interfaceC16567l, int i10) {
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                interfaceC16567l = EnumC8358ak.f40434aq;
            }
            return vVar.m44212a(str, str2, (InterfaceC16567l<? super C8357aj, Boolean>) interfaceC16567l);
        }

        /* JADX INFO: renamed from: a */
        public final C8389bn m44212a(String str, String str2, InterfaceC16567l<? super C8357aj, Boolean> interfaceC16567l) {
            str.getClass();
            str2.getClass();
            interfaceC16567l.getClass();
            return m44207a(new AbstractC8399bx.d(str), str2, interfaceC16567l);
        }

        /* JADX INFO: renamed from: a */
        private final C8389bn m44207a(AbstractC8399bx abstractC8399bx, String str, InterfaceC16567l<? super C8357aj, Boolean> interfaceC16567l) {
            return new C8389bn(abstractC8399bx, str, new a(interfaceC16567l));
        }

        /* JADX INFO: renamed from: a */
        public final C8380be m44210a(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new C8380be(new AbstractC8399bx.b(str, str2));
        }

        /* JADX INFO: renamed from: a */
        public final C8380be m44209a(String str) {
            str.getClass();
            return new C8380be(new AbstractC8399bx.c(str));
        }
    }

    public /* synthetic */ EnumC8358ak(String str, int i10, byte b10) {
        this(str, i10);
    }
}
