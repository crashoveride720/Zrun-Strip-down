package com.baidu.navisdk.framework.statemachine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.npc.C3389a;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4779d {

    /* JADX INFO: renamed from: a */
    private String f22461a;

    /* JADX INFO: renamed from: b */
    private e f22462b;

    /* JADX INFO: renamed from: c */
    private HandlerThread f22463c;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private C4779d f22466a;

        /* JADX INFO: renamed from: b */
        private long f22467b;

        /* JADX INFO: renamed from: c */
        private int f22468c;

        /* JADX INFO: renamed from: d */
        private String f22469d;

        /* JADX INFO: renamed from: e */
        private InterfaceC4776a f22470e;

        /* JADX INFO: renamed from: f */
        private InterfaceC4776a f22471f;

        /* JADX INFO: renamed from: g */
        private InterfaceC4776a f22472g;

        public c(C4779d c4779d, Message message, String str, InterfaceC4776a interfaceC4776a, InterfaceC4776a interfaceC4776a2, InterfaceC4776a interfaceC4776a3) {
            m21463a(c4779d, message, str, interfaceC4776a, interfaceC4776a2, interfaceC4776a3);
        }

        /* JADX INFO: renamed from: a */
        public void m21463a(C4779d c4779d, Message message, String str, InterfaceC4776a interfaceC4776a, InterfaceC4776a interfaceC4776a2, InterfaceC4776a interfaceC4776a3) {
            this.f22466a = c4779d;
            this.f22467b = System.currentTimeMillis();
            this.f22468c = message != null ? message.what : 0;
            this.f22469d = str;
            this.f22470e = interfaceC4776a;
            this.f22471f = interfaceC4776a2;
            this.f22472g = interfaceC4776a3;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("time=");
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.f22467b);
            sb2.append(String.format("%tm-%td %tH:%tM:%tS.%tL", calendar, calendar, calendar, calendar, calendar, calendar));
            sb2.append(" processed=");
            InterfaceC4776a interfaceC4776a = this.f22470e;
            sb2.append(interfaceC4776a == null ? "<null>" : interfaceC4776a.mo21420a());
            sb2.append(" org=");
            InterfaceC4776a interfaceC4776a2 = this.f22471f;
            sb2.append(interfaceC4776a2 == null ? "<null>" : interfaceC4776a2.mo21420a());
            sb2.append(" dest=");
            InterfaceC4776a interfaceC4776a3 = this.f22472g;
            sb2.append(interfaceC4776a3 != null ? interfaceC4776a3.mo21420a() : "<null>");
            sb2.append(" what=");
            C4779d c4779d = this.f22466a;
            String strM21437a = c4779d != null ? c4779d.m21437a(this.f22468c) : "";
            if (TextUtils.isEmpty(strM21437a)) {
                sb2.append(this.f22468c);
                sb2.append("(0x");
                sb2.append(Integer.toHexString(this.f22468c));
                sb2.append(")");
            } else {
                sb2.append(strM21437a);
            }
            if (!TextUtils.isEmpty(this.f22469d)) {
                sb2.append(" ");
                sb2.append(this.f22469d);
            }
            return sb2.toString();
        }
    }

    public C4779d(String str, Looper looper) {
        m21433a(str, looper);
    }

    /* JADX INFO: renamed from: a */
    public final void m21439a(InterfaceC4776a interfaceC4776a) {
        if (this.f22462b.f22480b && EnumC7268i.COMMON.m38120d()) {
            StringBuilder sb2 = new StringBuilder("transitionTo: curState=");
            sb2.append(m21436a() == null ? "null" : m21436a().mo21420a());
            sb2.append(", destState=");
            sb2.append(interfaceC4776a == null ? null : interfaceC4776a.mo21420a());
            m21447b(sb2.toString());
        }
        this.f22462b.m21473a(interfaceC4776a);
    }

    /* JADX INFO: renamed from: b */
    public void m21447b(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22461a, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21450c(C4778c c4778c) {
        this.f22462b.m21490b(c4778c);
    }

    /* JADX INFO: renamed from: d */
    public final void m21451d() {
        e eVar = this.f22462b;
        if (eVar == null) {
            return;
        }
        eVar.m21501f();
    }

    /* JADX INFO: renamed from: e */
    public void m21453e() {
        e eVar = this.f22462b;
        if (eVar == null) {
            return;
        }
        eVar.m21489b();
    }

    /* JADX INFO: renamed from: f */
    public void m21455f(Message message) {
        if (EnumC7268i.COMMON.m38117c()) {
            m21442a("unhandledMessage: msg.what=" + message.what);
        }
    }

    public String toString() {
        String str;
        String strMo21420a = "(null)";
        try {
            str = this.f22461a;
            try {
                strMo21420a = this.f22462b.m21493c().mo21420a();
            } catch (NullPointerException unused) {
            }
        } catch (NullPointerException unused2) {
            str = "(null)";
        }
        return "name=" + str + " state=" + strMo21420a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private boolean f22464a;

        /* JADX INFO: renamed from: b */
        private final AnimatorSet f22465b;

        private b() {
            this.f22464a = false;
            this.f22465b = new AnimatorSet();
        }

        /* JADX INFO: renamed from: a */
        public void m21456a() {
            this.f22465b.end();
        }

        /* JADX INFO: renamed from: b */
        public boolean m21460b() {
            return this.f22465b.isRunning();
        }

        /* JADX INFO: renamed from: c */
        public boolean m21461c() {
            return this.f22464a;
        }

        /* JADX INFO: renamed from: d */
        public void m21462d() {
            this.f22464a = true;
            this.f22465b.start();
        }

        /* JADX INFO: renamed from: a */
        public void m21457a(long j10) {
            this.f22465b.setDuration(j10);
        }

        /* JADX INFO: renamed from: a */
        public void m21459a(Collection<Animator> collection) {
            this.f22465b.playTogether(collection);
        }

        /* JADX INFO: renamed from: a */
        public void m21458a(Animator.AnimatorListener animatorListener) {
            this.f22465b.addListener(animatorListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21449c(Message message) {
    }

    /* JADX INFO: renamed from: c */
    public void m21448c() {
    }

    /* JADX INFO: renamed from: d */
    public void m21452d(Message message) {
    }

    /* JADX INFO: renamed from: e */
    public boolean m21454e(Message message) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m21446b(Message message) {
    }

    /* JADX INFO: renamed from: b */
    public final C4778c m21443b(C4778c c4778c) {
        e eVar = this.f22462b;
        if (eVar == null) {
            return null;
        }
        return eVar.m21467a(c4778c);
    }

    /* JADX INFO: renamed from: b */
    public void m21445b(int i10, int i11, int i12, Object obj) {
        e eVar = this.f22462b;
        if (eVar == null) {
            return;
        }
        eVar.sendMessage(m21435a(i10, i11, i12, obj));
    }

    /* JADX INFO: renamed from: b */
    public void m21444b() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e */
    public static class e extends Handler {

        /* JADX INFO: renamed from: u */
        private static final Object f22478u = new Object();

        /* JADX INFO: renamed from: a */
        private boolean f22479a;

        /* JADX INFO: renamed from: b */
        private boolean f22480b;

        /* JADX INFO: renamed from: c */
        private Message f22481c;

        /* JADX INFO: renamed from: d */
        private final d f22482d;

        /* JADX INFO: renamed from: e */
        private boolean f22483e;

        /* JADX INFO: renamed from: f */
        private f[] f22484f;

        /* JADX INFO: renamed from: g */
        private int f22485g;

        /* JADX INFO: renamed from: h */
        private f[] f22486h;

        /* JADX INFO: renamed from: i */
        private int f22487i;

        /* JADX INFO: renamed from: j */
        private final d f22488j;

        /* JADX INFO: renamed from: k */
        private final C21514e f22489k;

        /* JADX INFO: renamed from: l */
        private C4779d f22490l;

        /* JADX INFO: renamed from: m */
        private final HashMap<C4778c, f> f22491m;

        /* JADX INFO: renamed from: n */
        private C4778c f22492n;

        /* JADX INFO: renamed from: o */
        private C4778c f22493o;

        /* JADX INFO: renamed from: p */
        private boolean f22494p;

        /* JADX INFO: renamed from: q */
        private final ArrayList<Message> f22495q;

        /* JADX INFO: renamed from: r */
        private C4777b f22496r;

        /* JADX INFO: renamed from: s */
        private b f22497s;

        /* JADX INFO: renamed from: t */
        private b f22498t;

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$a */
        public class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ List f22499a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C4778c f22500b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C4778c f22501c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C4777b f22502d;

            public a(e eVar, List list, C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
                this.f22499a = list;
                this.f22500b = c4778c;
                this.f22501c = c4778c2;
                this.f22502d = c4777b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                for (C4778c c4778c : this.f22499a) {
                    c4778c.m21429c();
                    c4778c.m21427b(this.f22500b);
                    c4778c.mo21428b(this.f22501c, this.f22500b, this.f22502d);
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$b */
        public class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ List f22503a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C4778c f22504b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C4778c f22505c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C4777b f22506d;

            public b(List list, C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
                this.f22503a = list;
                this.f22504b = c4778c;
                this.f22505c = c4778c2;
                this.f22506d = c4777b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                for (C4778c c4778c : this.f22503a) {
                    c4778c.m21426b();
                    c4778c.m21422a(this.f22504b);
                    c4778c.mo21423a(this.f22504b, this.f22505c, this.f22506d);
                }
                e.this.f22494p = false;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$c */
        public class c extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ List f22508a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C4778c f22509b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C4778c f22510c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C4777b f22511d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ List f22512e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ long f22513f;

            /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$c$a */
            public class a extends AnimatorListenerAdapter {
                public a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    for (C4778c c4778c : c.this.f22512e) {
                        c4778c.m21426b();
                        c4778c.m21422a(c.this.f22510c);
                        c cVar = c.this;
                        c4778c.mo21423a(cVar.f22510c, cVar.f22509b, cVar.f22511d);
                    }
                    e.this.f22494p = false;
                }
            }

            public c(List list, C4778c c4778c, C4778c c4778c2, C4777b c4777b, List list2, long j10) {
                this.f22508a = list;
                this.f22509b = c4778c;
                this.f22510c = c4778c2;
                this.f22511d = c4777b;
                this.f22512e = list2;
                this.f22513f = j10;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                for (C4778c c4778c : this.f22508a) {
                    c4778c.m21429c();
                    c4778c.m21427b(this.f22509b);
                    c4778c.mo21428b(this.f22510c, this.f22509b, this.f22511d);
                }
                e.this.m21484a((List<C4778c>) this.f22512e, this.f22510c, this.f22509b, this.f22513f, this.f22511d, new a());
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$d */
        public class d extends C4778c {
            private d() {
            }

            @Override // com.baidu.navisdk.framework.statemachine.C4778c
            /* JADX INFO: renamed from: a */
            public boolean mo21424a(Message message) {
                e.this.f22490l.m21446b(message);
                return true;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$e, reason: collision with other inner class name */
        public class C21514e extends C4778c {
            private C21514e(e eVar) {
            }

            @Override // com.baidu.navisdk.framework.statemachine.C4778c
            /* JADX INFO: renamed from: a */
            public boolean mo21424a(Message message) {
                return false;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$e$f */
        public class f {

            /* JADX INFO: renamed from: a */
            C4778c f22517a;

            /* JADX INFO: renamed from: b */
            f f22518b;

            /* JADX INFO: renamed from: c */
            boolean f22519c;

            private f(e eVar) {
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("state=");
                sb2.append(this.f22517a.mo21420a());
                sb2.append(",active=");
                sb2.append(this.f22519c);
                sb2.append(",parent=");
                f fVar = this.f22518b;
                sb2.append(fVar == null ? "null" : fVar.f22517a.mo21420a());
                return sb2.toString();
            }
        }

        private e(Looper looper, C4779d c4779d) {
            super(looper);
            this.f22479a = false;
            this.f22480b = true;
            this.f22482d = new d();
            this.f22485g = -1;
            d dVar = new d();
            this.f22488j = dVar;
            C21514e c21514e = new C21514e();
            this.f22489k = c21514e;
            this.f22491m = new HashMap<>();
            this.f22494p = false;
            this.f22495q = new ArrayList<>();
            this.f22490l = c4779d;
            m21468a(dVar, (C4778c) null);
            m21468a(c21514e, (C4778c) null);
        }

        /* JADX INFO: renamed from: a */
        private void m21475a(C4778c c4778c, Message message) {
            C4779d c4779d;
            C4778c c4778c2 = this.f22484f[this.f22485g].f22517a;
            boolean z10 = this.f22490l.m21454e(this.f22481c) && message.obj != f22478u;
            if (this.f22482d.m21466b()) {
                if (this.f22493o != null) {
                    d dVar = this.f22482d;
                    C4779d c4779d2 = this.f22490l;
                    Message message2 = this.f22481c;
                    dVar.m21465a(c4779d2, message2, c4779d2.m21438a(message2), c4778c, c4778c2, this.f22493o);
                }
            } else if (z10) {
                d dVar2 = this.f22482d;
                C4779d c4779d3 = this.f22490l;
                Message message3 = this.f22481c;
                dVar2.m21465a(c4779d3, message3, c4779d3.m21438a(message3), c4778c, c4778c2, this.f22493o);
            }
            C4778c c4778c3 = this.f22493o;
            C4777b c4777b = this.f22496r;
            if (c4778c3 != null) {
                while (true) {
                    if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                        c4779d.m21447b("handleMessage: new destination call exit/enter");
                    }
                    int i10 = c4777b == null ? 0 : c4777b.f22457a;
                    if (c4777b == null || c4777b.f22460d) {
                        b bVar = this.f22497s;
                        if (bVar != null && (!bVar.m21461c() || this.f22497s.m21460b())) {
                            this.f22497s.m21456a();
                        }
                        b bVar2 = this.f22498t;
                        if (bVar2 != null && (!bVar2.m21461c() || this.f22498t.m21460b())) {
                            this.f22498t.m21456a();
                        }
                    }
                    if (i10 == 1) {
                        m21491b(c4778c2, c4778c3, c4777b);
                    } else if (i10 != 2) {
                        m21496c(c4778c2, c4778c3, c4777b);
                    } else {
                        m21477a(c4778c2, c4778c3, c4777b);
                    }
                    m21498d();
                    C4778c c4778c4 = this.f22493o;
                    if (c4778c3 == c4778c4) {
                        break;
                    } else {
                        c4778c3 = c4778c4;
                    }
                }
                this.f22493o = null;
                this.f22496r = null;
            }
            if (c4778c3 != null) {
                if (c4778c3 == this.f22489k) {
                    this.f22490l.m21448c();
                    m21472a();
                } else if (c4778c3 == this.f22488j) {
                    this.f22490l.m21444b();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m21489b() {
            C4779d c4779d;
            C4779d c4779d2;
            C4779d c4779d3;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d3 = this.f22490l) != null) {
                c4779d3.m21447b("completeConstruction: E");
            }
            int i10 = 0;
            for (f fVar : this.f22491m.values()) {
                int i11 = 0;
                while (fVar != null) {
                    fVar = fVar.f22518b;
                    i11++;
                }
                if (i10 < i11) {
                    i10 = i11;
                }
            }
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                c4779d2.m21447b("completeConstruction: maxDepth=" + i10);
            }
            this.f22484f = new f[i10];
            this.f22486h = new f[i10];
            m21502g();
            sendMessageAtFrontOfQueue(obtainMessage(-2, f22478u));
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("completeConstruction: X");
            }
        }

        /* JADX INFO: renamed from: c */
        private f m21494c(C4778c c4778c) {
            C4779d c4779d;
            this.f22487i = 0;
            f fVar = this.f22491m.get(c4778c);
            do {
                f[] fVarArr = this.f22486h;
                int i10 = this.f22487i;
                this.f22487i = i10 + 1;
                fVarArr[i10] = fVar;
                fVar = fVar.f22518b;
                if (fVar == null) {
                    break;
                }
            } while (!fVar.f22519c);
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("setupTempStateStackWithStatesToEnter: X mTempStateStackCount=" + this.f22487i + ",curStateInfo: " + fVar);
            }
            return fVar;
        }

        /* JADX INFO: renamed from: d */
        private void m21498d() {
            C4779d c4779d;
            int size = this.f22495q.size();
            while (true) {
                size--;
                ArrayList<Message> arrayList = this.f22495q;
                if (size < 0) {
                    arrayList.clear();
                    return;
                }
                Message message = arrayList.get(size);
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                    c4779d.m21447b("moveDeferredMessageAtFrontOfQueue; what=" + message.what);
                }
                sendMessageAtFrontOfQueue(message);
            }
        }

        /* JADX INFO: renamed from: e */
        private int m21499e() {
            C4779d c4779d;
            C4779d c4779d2;
            int i10 = this.f22485g + 1;
            int i11 = i10;
            for (int i12 = this.f22487i - 1; i12 >= 0; i12--) {
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                    c4779d2.m21447b("moveTempStackToStateStack: i=" + i12 + ",j=" + i11);
                }
                this.f22484f[i11] = this.f22486h[i12];
                i11++;
            }
            this.f22485g = i11 - 1;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("moveTempStackToStateStack: X mStateStackTop=" + this.f22485g + ",startingIndex=" + i10 + ",Top=" + this.f22484f[this.f22485g].f22517a.mo21420a());
            }
            return i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m21501f() {
            C4779d c4779d;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("quitImmediately:");
            }
            handleMessage(obtainMessage(-1, f22478u));
        }

        /* JADX INFO: renamed from: g */
        private void m21502g() {
            C4779d c4779d;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("setupInitialStateStack: E mInitialState=" + this.f22492n.mo21420a());
            }
            f fVar = this.f22491m.get(this.f22492n);
            this.f22487i = 0;
            while (fVar != null) {
                f[] fVarArr = this.f22486h;
                int i10 = this.f22487i;
                fVarArr[i10] = fVar;
                fVar = fVar.f22518b;
                this.f22487i = i10 + 1;
            }
            this.f22485g = -1;
            m21499e();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C4778c c4778cM21487b;
            int i10;
            C4779d c4779d;
            int i11;
            C4779d c4779d2;
            int i12;
            C4779d c4779d3;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d3 = this.f22490l) != null) {
                c4779d3.m21447b("handleMessage msg.what=" + message.what + ", msg=" + message);
            }
            if (this.f22479a) {
                return;
            }
            C4779d c4779d4 = this.f22490l;
            if (c4779d4 != null && (i12 = message.what) != -2 && i12 != -1) {
                c4779d4.m21452d(message);
            }
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                c4779d2.m21447b("handleMessage: E msg.what=" + message.what);
            }
            this.f22481c = message;
            if (this.f22483e || (i11 = message.what) == -1) {
                c4778cM21487b = m21487b(message);
            } else if (i11 != -2 || message.obj != f22478u) {
                C3389a.m14818a("StateMachine.handleMessage: The start method not called, received msg: ", message);
                return;
            } else {
                this.f22483e = true;
                c4778cM21487b = null;
                m21476a((C4778c) null, this.f22492n, 0, (C4777b) null);
            }
            m21475a(c4778cM21487b, message);
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("handleMessage: X");
            }
            C4779d c4779d5 = this.f22490l;
            if (c4779d5 == null || (i10 = message.what) == -2 || i10 == -1) {
                return;
            }
            c4779d5.m21449c(message);
        }

        /* JADX INFO: renamed from: c */
        private void m21496c(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
            f fVarM21494c = m21494c(c4778c2);
            this.f22494p = true;
            m21478a(c4778c, c4778c2, fVarM21494c, c4777b);
            m21476a(c4778c, c4778c2, m21499e(), c4777b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public C4778c m21493c() {
            return this.f22484f[this.f22485g].f22517a;
        }

        /* JADX INFO: renamed from: b */
        private void m21491b(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
            f fVarM21494c = m21494c(c4778c2);
            this.f22494p = true;
            long j10 = c4777b == null ? -1L : c4777b.f22458b;
            long j11 = c4777b != null ? c4777b.f22459c : -1L;
            List<C4778c> listM21471a = m21471a(fVarM21494c);
            List<C4778c> listM21470a = m21470a(c4778c, m21499e());
            m21479a(c4778c, c4778c2, listM21471a, j10, c4777b, new a(this, listM21471a, c4778c2, c4778c, c4777b));
            m21484a(listM21470a, c4778c, c4778c2, j11, c4777b, new b(listM21470a, c4778c, c4778c2, c4777b));
        }

        /* JADX INFO: renamed from: b */
        private C4778c m21487b(Message message) {
            C4779d c4779d;
            C4779d c4779d2;
            f fVar = this.f22484f[this.f22485g];
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                c4779d2.m21447b("processMsg: " + fVar.f22517a.mo21420a());
            }
            if (m21485a(message)) {
                m21473a((InterfaceC4776a) this.f22489k);
            } else {
                while (!fVar.f22517a.mo21424a(message)) {
                    fVar = fVar.f22518b;
                    if (fVar == null) {
                        this.f22490l.m21455f(message);
                        break;
                    }
                    if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                        c4779d.m21447b("processMsg: " + fVar.f22517a.mo21420a());
                    }
                }
            }
            if (fVar != null) {
                return fVar.f22517a;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m21490b(C4778c c4778c) {
            C4779d c4779d;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("setInitialState: initialState=" + c4778c.mo21420a());
            }
            this.f22492n = c4778c;
        }

        /* JADX INFO: renamed from: a */
        private void m21477a(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
            f fVarM21494c = m21494c(c4778c2);
            this.f22494p = true;
            long j10 = c4777b == null ? -1L : c4777b.f22458b;
            long j11 = c4777b != null ? c4777b.f22459c : -1L;
            List<C4778c> listM21471a = m21471a(fVarM21494c);
            m21479a(c4778c, c4778c2, listM21471a, j10, c4777b, new c(listM21471a, c4778c2, c4778c, c4777b, m21470a(c4778c, m21499e()), j11));
        }

        /* JADX INFO: renamed from: a */
        private void m21472a() {
            if (this.f22490l.f22463c != null) {
                getLooper().quit();
                this.f22490l.f22463c = null;
            }
            if (this.f22490l.f22462b != null) {
                this.f22490l.f22462b.removeCallbacksAndMessages(null);
            }
            this.f22490l.f22462b = null;
            this.f22490l = null;
            this.f22481c = null;
            this.f22482d.m21464a();
            this.f22484f = null;
            this.f22486h = null;
            this.f22491m.clear();
            this.f22492n = null;
            this.f22493o = null;
            this.f22496r = null;
            this.f22495q.clear();
            this.f22479a = true;
        }

        /* JADX INFO: renamed from: a */
        private List<C4778c> m21471a(f fVar) {
            f fVar2;
            C4779d c4779d;
            ArrayList arrayList = new ArrayList();
            while (true) {
                int i10 = this.f22485g;
                if (i10 < 0 || (fVar2 = this.f22484f[i10]) == fVar) {
                    break;
                }
                C4778c c4778c = fVar2.f22517a;
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                    c4779d.m21447b("invokeExitMethods: " + c4778c.mo21420a());
                }
                arrayList.add(c4778c);
                f[] fVarArr = this.f22484f;
                int i11 = this.f22485g;
                fVarArr[i11].f22519c = false;
                this.f22485g = i11 - 1;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        private List<C4778c> m21470a(C4778c c4778c, int i10) {
            C4779d c4779d;
            ArrayList arrayList = new ArrayList();
            while (i10 <= this.f22485g) {
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                    c4779d.m21447b("obtainEnterStates: " + this.f22484f[i10].f22517a.mo21420a());
                }
                arrayList.add(this.f22484f[i10].f22517a);
                this.f22484f[i10].f22519c = true;
                i10++;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        private void m21478a(C4778c c4778c, C4778c c4778c2, f fVar, C4777b c4777b) {
            f fVar2;
            C4779d c4779d;
            while (true) {
                int i10 = this.f22485g;
                if (i10 < 0 || (fVar2 = this.f22484f[i10]) == fVar) {
                    return;
                }
                C4778c c4778c3 = fVar2.f22517a;
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                    c4779d.m21447b("invokeExitMethods: " + c4778c3.mo21420a());
                }
                c4778c3.m21429c();
                c4778c3.m21427b(c4778c2);
                c4778c3.mo21428b(c4778c, c4778c2, c4777b);
                f[] fVarArr = this.f22484f;
                int i11 = this.f22485g;
                fVarArr[i11].f22519c = false;
                this.f22485g = i11 - 1;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m21479a(C4778c c4778c, C4778c c4778c2, List<C4778c> list, long j10, C4777b c4777b, Animator.AnimatorListener animatorListener) {
            ArrayList arrayList = new ArrayList();
            Iterator<C4778c> it = list.iterator();
            while (it.hasNext()) {
                C4778c c4778c3 = c4778c;
                C4778c c4778c4 = c4778c2;
                long j11 = j10;
                C4777b c4777b2 = c4777b;
                List<Animator> listMo21425b = it.next().mo21425b(c4778c3, c4778c4, j11, c4777b2);
                if (j11 > 0 && listMo21425b != null && !listMo21425b.isEmpty()) {
                    arrayList.addAll(listMo21425b);
                }
                c4778c = c4778c3;
                c4778c2 = c4778c4;
                j10 = j11;
                c4777b = c4777b2;
            }
            long j12 = j10;
            if (arrayList.isEmpty()) {
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(null);
                    return;
                }
                return;
            }
            b bVar = new b();
            this.f22497s = bVar;
            bVar.m21457a(j12);
            this.f22497s.m21459a(arrayList);
            if (animatorListener != null) {
                this.f22497s.m21458a(animatorListener);
            }
            this.f22497s.m21462d();
        }

        /* JADX INFO: renamed from: a */
        private void m21476a(C4778c c4778c, C4778c c4778c2, int i10, C4777b c4777b) {
            C4779d c4779d;
            int i11 = i10;
            while (true) {
                int i12 = this.f22485g;
                if (i11 <= i12) {
                    if (i10 == i12) {
                        this.f22494p = false;
                    }
                    if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                        c4779d.m21447b("invokeEnterMethods: " + this.f22484f[i11].f22517a.mo21420a());
                    }
                    this.f22484f[i11].f22517a.mo21423a(c4778c, c4778c2, c4777b);
                    this.f22484f[i11].f22517a.m21422a(c4778c);
                    this.f22484f[i11].f22517a.m21426b();
                    this.f22484f[i11].f22519c = true;
                    i11++;
                } else {
                    this.f22494p = false;
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21484a(List<C4778c> list, C4778c c4778c, C4778c c4778c2, long j10, C4777b c4777b, Animator.AnimatorListener animatorListener) {
            ArrayList arrayList = new ArrayList();
            Iterator<C4778c> it = list.iterator();
            while (it.hasNext()) {
                C4778c c4778c3 = c4778c;
                C4778c c4778c4 = c4778c2;
                long j11 = j10;
                C4777b c4777b2 = c4777b;
                List<Animator> listMo21421a = it.next().mo21421a(c4778c3, c4778c4, j11, c4777b2);
                if (j11 > 0 && listMo21421a != null && !listMo21421a.isEmpty()) {
                    arrayList.addAll(listMo21421a);
                }
                c4778c = c4778c3;
                c4778c2 = c4778c4;
                j10 = j11;
                c4777b = c4777b2;
            }
            long j12 = j10;
            if (arrayList.isEmpty()) {
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(null);
                    return;
                }
                return;
            }
            b bVar = new b();
            this.f22498t = bVar;
            bVar.m21457a(j12);
            this.f22498t.m21459a(arrayList);
            if (animatorListener != null) {
                this.f22498t.m21458a(animatorListener);
            }
            this.f22498t.m21462d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public C4778c m21467a(C4778c c4778c) {
            f fVar;
            f fVar2;
            if (c4778c == null || (fVar = this.f22491m.get(c4778c)) == null || (fVar2 = fVar.f22518b) == null) {
                return null;
            }
            return fVar2.f22517a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public f m21468a(C4778c c4778c, C4778c c4778c2) {
            f fVarM21468a;
            C4779d c4779d;
            C4779d c4779d2;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                StringBuilder sb2 = new StringBuilder("addStateInternal: E state=");
                sb2.append(c4778c.mo21420a());
                sb2.append(",parent=");
                sb2.append(c4778c2 == null ? "" : c4778c2.mo21420a());
                c4779d2.m21447b(sb2.toString());
            }
            if (c4778c2 != null) {
                fVarM21468a = this.f22491m.get(c4778c2);
                if (fVarM21468a == null) {
                    fVarM21468a = m21468a(c4778c2, (C4778c) null);
                }
            } else {
                fVarM21468a = null;
            }
            f fVar = this.f22491m.get(c4778c);
            if (fVar == null) {
                fVar = new f();
                this.f22491m.put(c4778c, fVar);
            }
            f fVar2 = fVar.f22518b;
            if (fVar2 != null && fVar2 != fVarM21468a) {
                C3552j.m15396a("state already added");
                return null;
            }
            fVar.f22517a = c4778c;
            fVar.f22518b = fVarM21468a;
            fVar.f22519c = false;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("addStateInternal: X stateInfo: " + fVar);
            }
            return fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21473a(InterfaceC4776a interfaceC4776a) {
            m21474a(interfaceC4776a, (C4777b) null);
        }

        /* JADX INFO: renamed from: a */
        private void m21474a(InterfaceC4776a interfaceC4776a, C4777b c4777b) {
            C4779d c4779d;
            C4779d c4779d2;
            C4779d c4779d3;
            if (this.f22494p && this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d3 = this.f22490l) != null) {
                c4779d3.m21447b("transitionTo called while transition already in progress to " + this.f22493o + ", new target state=" + interfaceC4776a + ", params=" + c4777b);
            }
            if (interfaceC4776a == null) {
                if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d2 = this.f22490l) != null) {
                    c4779d2.m21447b("transitionTo: destState is null!");
                    return;
                }
                return;
            }
            this.f22493o = (C4778c) interfaceC4776a;
            this.f22496r = c4777b;
            if (this.f22480b && EnumC7268i.COMMON.m38120d() && (c4779d = this.f22490l) != null) {
                c4779d.m21447b("transitionTo: destState=" + this.f22493o.mo21420a());
                this.f22490l.m21447b("transitionTo: params=" + this.f22496r);
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m21485a(Message message) {
            return message.what == -1 && message.obj == f22478u;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.statemachine.d$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final Vector<c> f22473a;

        /* JADX INFO: renamed from: b */
        private int f22474b;

        /* JADX INFO: renamed from: c */
        private int f22475c;

        /* JADX INFO: renamed from: d */
        private int f22476d;

        /* JADX INFO: renamed from: e */
        private boolean f22477e;

        private d() {
            this.f22473a = new Vector<>();
            this.f22474b = 20;
            this.f22475c = 0;
            this.f22476d = 0;
            this.f22477e = false;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m21465a(C4779d c4779d, Message message, String str, InterfaceC4776a interfaceC4776a, InterfaceC4776a interfaceC4776a2, InterfaceC4776a interfaceC4776a3) {
            try {
                this.f22476d++;
                int size = this.f22473a.size();
                int i10 = this.f22474b;
                Vector<c> vector = this.f22473a;
                if (size < i10) {
                    vector.add(new c(c4779d, message, str, interfaceC4776a, interfaceC4776a2, interfaceC4776a3));
                } else {
                    c cVar = vector.get(this.f22475c);
                    int i11 = this.f22475c + 1;
                    this.f22475c = i11;
                    if (i11 >= this.f22474b) {
                        this.f22475c = 0;
                    }
                    cVar.m21463a(c4779d, message, str, interfaceC4776a, interfaceC4776a2, interfaceC4776a3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized boolean m21466b() {
            return this.f22477e;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m21464a() {
            this.f22473a.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m21438a(Message message) {
        return "";
    }

    /* JADX INFO: renamed from: a */
    private void m21433a(String str, Looper looper) {
        this.f22461a = str;
        this.f22462b = new e(looper, this);
    }

    /* JADX INFO: renamed from: a */
    public void m21441a(C4778c c4778c, C4778c c4778c2) {
        this.f22462b.m21468a(c4778c, c4778c2);
    }

    /* JADX INFO: renamed from: a */
    public void m21440a(C4778c c4778c) {
        this.f22462b.m21468a(c4778c, (C4778c) null);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends C4778c> T m21436a() {
        e eVar = this.f22462b;
        if (eVar == null) {
            return null;
        }
        return (T) eVar.m21493c();
    }

    /* JADX INFO: renamed from: a */
    public String m21437a(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Message m21435a(int i10, int i11, int i12, Object obj) {
        return Message.obtain(this.f22462b, i10, i11, i12, obj);
    }

    /* JADX INFO: renamed from: a */
    public void m21442a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c(this.f22461a, str);
        }
    }
}
