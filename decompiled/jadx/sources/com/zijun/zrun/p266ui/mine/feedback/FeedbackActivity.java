package com.zijun.zrun.p266ui.mine.feedback;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1668c1;
import bo.InterfaceC2014e;
import co.C2524c;
import com.google.android.material.textfield.TextInputEditText;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.TipDialog;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.mine.feedback.FeedbackActivity;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackActivity extends AbstractActivityC12349a<AbstractC1668c1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72054h = new C1066y0(C15512k0.m79893b(C12763a.class), new C12761e(this), new C12760d(this), new C12762f(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.feedback.FeedbackActivity$observeViewModel$1", m71961f = "FeedbackActivity.kt", m71962l = {47}, m71963m = "invokeSuspend")
    public static final class C12757a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72055h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FeedbackActivity f72057a;

            public a(FeedbackActivity feedbackActivity) {
                this.f72057a = feedbackActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12763a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f72057a.getMBind().f7551A.setText(cVar.m69029c());
                this.f72057a.getMBind().f7556F.setEnabled(cVar.m69030d());
                this.f72057a.getMBind().f7556F.setAlpha(cVar.m69030d() ? 1.0f : 0.5f);
                if (cVar.m69031e()) {
                    PopTip.show(this.f72057a.getString(R.string.feedback_length_limit)).iconWarning();
                    this.f72057a.m69011O().m69024Z();
                }
                return C20221e0.f100007a;
            }
        }

        public C12757a(InterfaceC2014e<? super C12757a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return FeedbackActivity.this.new C12757a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12757a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72055h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12763a.c> interfaceC2041k0M69021W = FeedbackActivity.this.m69011O().m69021W();
                a aVar = new a(FeedbackActivity.this);
                this.f72055h = 1;
                if (interfaceC2041k0M69021W.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.feedback.FeedbackActivity$observeViewModel$2", m71961f = "FeedbackActivity.kt", m71962l = {59}, m71963m = "invokeSuspend")
    public static final class C12758b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72058h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FeedbackActivity f72060a;

            public a(FeedbackActivity feedbackActivity) {
                this.f72060a = feedbackActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12763a.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (bVar instanceof C12763a.b.d) {
                    PopTip.show(this.f72060a.getString(((C12763a.b.d) bVar).m69026a()));
                } else if (C15526s.m79938b(bVar, C12763a.b.c.f72074a)) {
                    WaitDialog.show(this.f72060a.getString(R.string.feedback_sending_tip));
                } else if (C15526s.m79938b(bVar, C12763a.b.a.f72072a)) {
                    WaitDialog.dismiss();
                } else {
                    if (!(bVar instanceof C12763a.b.C21663b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    this.f72060a.m69012P(((C12763a.b.C21663b) bVar).m69025a());
                }
                return C20221e0.f100007a;
            }
        }

        public C12758b(InterfaceC2014e<? super C12758b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return FeedbackActivity.this.new C12758b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12758b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72058h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12763a.b> uiEvents = FeedbackActivity.this.m69011O().getUiEvents();
                a aVar = new a(FeedbackActivity.this);
                this.f72058h = 1;
                if (uiEvents.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$c */
    public static final class C12759c implements TextWatcher {
        public C12759c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C12763a c12763aM69011O = FeedbackActivity.this.m69011O();
            String string = editable != null ? editable.toString() : null;
            if (string == null) {
                string = "";
            }
            c12763aM69011O.m69022X(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$d */
    public static final class C12760d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72062f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12760d(ActivityC12919j activityC12919j) {
            super(0);
            this.f72062f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72062f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$e */
    public static final class C12761e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72063f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12761e(ActivityC12919j activityC12919j) {
            super(0);
            this.f72063f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72063f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.FeedbackActivity$f */
    public static final class C12762f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72064f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72065g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12762f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72064f = interfaceC16556a;
            this.f72065g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72064f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72065g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69008K(FeedbackActivity feedbackActivity, View view) {
        feedbackActivity.m69011O().m69023Y();
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12757a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12758b(null), 3, null);
    }

    /* JADX INFO: renamed from: O */
    public final C12763a m69011O() {
        return (C12763a) this.f72054h.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final void m69012P(String str) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:zijun202495@gmail.com"));
        intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.feedback_email_subject));
        C20221e0 c20221e0 = C20221e0.f100007a;
        intent.putExtra("android.intent.extra.TEXT", "[AppUserFeedback]\n\n" + str);
        try {
            startActivity(Intent.createChooser(intent, getString(R.string.feedback_email_chooser_title)));
            TipDialog.show(getString(R.string.feedback_email_client_opened));
        } catch (ActivityNotFoundException unused) {
            PopTip.show(getString(R.string.feedback_no_email_app)).iconError();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m69013Q() {
        TextInputEditText textInputEditText = getMBind().f7554D;
        textInputEditText.getClass();
        textInputEditText.addTextChangedListener(new C12759c());
        getMBind().f7556F.setOnClickListener(new View.OnClickListener() { // from class: en.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackActivity.m69008K(this.f75342a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_feedback;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        getMBind().mo4547H(this);
        getMBind().mo8359O(m69011O());
        String string = getString(R.string.feedback_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7557G.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m69013Q();
        observeViewModel();
    }
}
