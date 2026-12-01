package com.zijun.zrun.p266ui.device.interpretation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1649aa;
import bm.AbstractC1859q1;
import bo.InterfaceC2014e;
import cm.C2267j0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.interpretation.InterpretationHistoryActivity;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p409j8.C14800v;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p583qj.C17709h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import pm.C17503n0;

/* JADX INFO: loaded from: classes5.dex */
public final class InterpretationHistoryActivity extends AbstractActivityC12349a<AbstractC1859q1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70858h = new C1066y0(C15512k0.m79893b(C17503n0.class), new C12567h(this), new InterfaceC16556a() { // from class: pm.z
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return InterpretationHistoryActivity.m68077K(this.f89316a);
        }
    }, new C12568i(null, this));

    /* JADX INFO: renamed from: i */
    public C19275e f70859i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$a */
    public static final class C12560a extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2267j0 f70861b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12560a(C2267j0 c2267j0, int i10) {
            super(i10);
            this.f70861b = c2267j0;
        }

        /* JADX INFO: renamed from: a */
        public static void m68094a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68095b(InterpretationHistoryActivity interpretationHistoryActivity, C2267j0 c2267j0, CustomDialog customDialog, View view) {
            interpretationHistoryActivity.m68087V().m85432U(c2267j0.m9471b());
            PopTip.show(interpretationHistoryActivity.getString(R.string.interpretation_history_delete_success)).iconSuccess();
            C15836a.f84054a.m80962q(interpretationHistoryActivity.getTAG()).mo80953a("删除成功: id=" + c2267j0.m9471b() + ", title=" + c2267j0.m9472c(), new Object[0]);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            TextView textView3 = (TextView) view.findViewById(R.id.title_tv);
            TextView textView4 = (TextView) view.findViewById(R.id.content_tv);
            textView3.setText(C14800v.m76699b(R.string.common_tip));
            textView4.setText(InterpretationHistoryActivity.this.getString(R.string.interpretation_history_delete_confirm, this.f70861b.m9472c()));
            textView.setOnClickListener(new View.OnClickListener() { // from class: pm.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12560a.m68094a(customDialog, view2);
                }
            });
            final InterpretationHistoryActivity interpretationHistoryActivity = InterpretationHistoryActivity.this;
            final C2267j0 c2267j0 = this.f70861b;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pm.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12560a.m68095b(interpretationHistoryActivity, c2267j0, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$b */
    public static final class C12561b extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2267j0 f70863b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12561b(C2267j0 c2267j0, int i10) {
            super(i10);
            this.f70863b = c2267j0;
        }

        /* JADX INFO: renamed from: a */
        public static void m68096a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68097b(EditText editText, InterpretationHistoryActivity interpretationHistoryActivity, C2267j0 c2267j0, CustomDialog customDialog, View view) {
            String string = C19614g0.m93920m1(editText.getText().toString()).toString();
            if (C19614g0.m93923o0(string)) {
                PopTip.show(interpretationHistoryActivity.getString(R.string.interpretation_history_name_empty)).iconError();
                return;
            }
            interpretationHistoryActivity.m68087V().m85436Y(c2267j0.m9471b(), string);
            PopTip.show(interpretationHistoryActivity.getString(R.string.interpretation_history_rename_success)).iconSuccess();
            C15836a.f84054a.m80962q(interpretationHistoryActivity.getTAG()).mo80953a("重命名成功: id=" + c2267j0.m9471b() + ", 新名称=" + string, new Object[0]);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            final EditText editText = (EditText) view.findViewById(R.id.input_et);
            TextView textView3 = (TextView) view.findViewById(R.id.title_tv);
            if (textView3 != null) {
                textView3.setText(InterpretationHistoryActivity.this.getString(R.string.input_dialog_rename_title));
            }
            editText.setInputType(1);
            editText.setText(this.f70863b.m9472c());
            editText.setSelection(this.f70863b.m9472c().length());
            textView.setOnClickListener(new View.OnClickListener() { // from class: pm.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12561b.m68096a(customDialog, view2);
                }
            });
            final InterpretationHistoryActivity interpretationHistoryActivity = InterpretationHistoryActivity.this;
            final C2267j0 c2267j0 = this.f70863b;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pm.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12561b.m68097b(editText, interpretationHistoryActivity, c2267j0, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$handleShareClick$1", m71961f = "InterpretationHistoryActivity.kt", m71962l = {141}, m71963m = "invokeSuspend")
    public static final class C12562c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70864h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2267j0 f70866j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12562c(C2267j0 c2267j0, InterfaceC2014e<? super C12562c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70866j = c2267j0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationHistoryActivity.this.new C12562c(this.f70866j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12562c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70864h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17503n0 c17503n0M68087V = InterpretationHistoryActivity.this.m68087V();
                long jM9471b = this.f70866j.m9471b();
                this.f70864h = 1;
                obj = c17503n0M68087V.m85433V(jM9471b, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            String str = (String) obj;
            if (str == null) {
                PopTip.show(InterpretationHistoryActivity.this.getString(R.string.interpretation_history_audio_not_found)).iconError();
                return C20221e0.f100007a;
            }
            File file = new File(str);
            boolean zExists = file.exists();
            InterpretationHistoryActivity interpretationHistoryActivity = InterpretationHistoryActivity.this;
            if (!zExists) {
                PopTip.show(interpretationHistoryActivity.getString(R.string.interpretation_history_audio_file_missing)).iconError();
                C15836a.f84054a.m80962q(InterpretationHistoryActivity.this.getTAG()).mo80954b("音频文件不存在: ".concat(str), new Object[0]);
                return C20221e0.f100007a;
            }
            try {
                Uri uriForFile = FileProvider.getUriForFile(interpretationHistoryActivity, interpretationHistoryActivity.getPackageName() + ".fileprovider", file);
                Intent intent = new Intent("android.intent.action.SEND");
                C2267j0 c2267j0 = this.f70866j;
                intent.setType("audio/wav");
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
                intent.putExtra("android.intent.extra.SUBJECT", c2267j0.m9472c());
                intent.addFlags(1);
                InterpretationHistoryActivity interpretationHistoryActivity2 = InterpretationHistoryActivity.this;
                interpretationHistoryActivity2.startActivity(Intent.createChooser(intent, interpretationHistoryActivity2.getString(R.string.interpretation_history_share_audio)));
                C15836a.f84054a.m80962q(InterpretationHistoryActivity.this.getTAG()).mo80953a("分享音频成功: " + file.getName(), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(InterpretationHistoryActivity.this.getTAG()).mo80955c(e10, "分享音频失败", new Object[0]);
                PopTip.show(InterpretationHistoryActivity.this.getString(R.string.interpretation_history_share_failed)).iconError();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$d */
    public static final class C12563d extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70867f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12563d(int i10) {
            super(2);
            this.f70867f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m68098b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70867f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m68098b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$e */
    public static final class C12564e extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70868f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12564e(int i10) {
            super(2);
            this.f70868f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m68099b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70868f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m68099b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$observeViewModel$1", m71961f = "InterpretationHistoryActivity.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class C12565f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70869h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationHistoryActivity f70871a;

            public a(InterpretationHistoryActivity interpretationHistoryActivity) {
                this.f70871a = interpretationHistoryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C2267j0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C19275e c19275e = this.f70871a.f70859i;
                if (c19275e == null) {
                    C15526s.m79949m("adapter");
                    c19275e = null;
                }
                c19275e.m93064a0(list);
                C15836a.f84054a.m80962q(this.f70871a.getTAG()).mo80953a("历史记录更新: " + list.size() + " 条", new Object[0]);
                return C20221e0.f100007a;
            }
        }

        public C12565f(InterfaceC2014e<? super C12565f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationHistoryActivity.this.new C12565f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12565f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70869h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C2267j0>> historyList = InterpretationHistoryActivity.this.m68087V().getHistoryList();
                a aVar = new a(InterpretationHistoryActivity.this);
                this.f70869h = 1;
                if (historyList.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$g */
    public static final class C12566g extends OnBindView<CustomDialog> {
        public C12566g(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68101a(InterpretationHistoryActivity interpretationHistoryActivity, CustomDialog customDialog, View view) {
            interpretationHistoryActivity.m68087V().m85431T();
            PopTip.show(interpretationHistoryActivity.getString(R.string.clear_success_tip)).iconSuccess();
            C15836a.f84054a.m80962q(interpretationHistoryActivity.getTAG()).mo80953a("用户确认删除所有历史记录", new Object[0]);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68102b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            TextView textView3 = (TextView) view.findViewById(R.id.title_tv);
            TextView textView4 = (TextView) view.findViewById(R.id.content_tv);
            textView3.setText(C14800v.m76699b(R.string.common_tip));
            textView4.setText(InterpretationHistoryActivity.this.getString(R.string.interpretation_history_delete_all_tip));
            textView.setOnClickListener(new View.OnClickListener() { // from class: pm.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12566g.m68102b(customDialog, view2);
                }
            });
            final InterpretationHistoryActivity interpretationHistoryActivity = InterpretationHistoryActivity.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pm.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationHistoryActivity.C12566g.m68101a(interpretationHistoryActivity, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$h */
    public static final class C12567h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70873f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12567h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70873f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70873f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$i */
    public static final class C12568i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70874f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70875g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12568i(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70874f = interfaceC16556a;
            this.f70875g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70874f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70875g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C1068z0.c m68077K(InterpretationHistoryActivity interpretationHistoryActivity) {
        return interpretationHistoryActivity.new C12569j();
    }

    /* JADX INFO: renamed from: M */
    public static void m68078M(InterpretationHistoryActivity interpretationHistoryActivity, View view) {
        interpretationHistoryActivity.m68093b0();
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68079N(final InterpretationHistoryActivity interpretationHistoryActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_interpretation_history;
        if (Modifier.isInterface(C2267j0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2267j0.class), new C12563d(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2267j0.class), new C12564e(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: pm.c0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return InterpretationHistoryActivity.m68081P((C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item_root}, new InterfaceC16571p() { // from class: pm.d0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationHistoryActivity.m68083R(this.f89104a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.ivView, new InterfaceC16571p() { // from class: pm.e0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationHistoryActivity.m68084S(this.f89107a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.ivRename, new InterfaceC16571p() { // from class: pm.f0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationHistoryActivity.m68080O(this.f89109a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.ivDelete, new InterfaceC16571p() { // from class: pm.g0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationHistoryActivity.m68082Q(this.f89111a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68080O(InterpretationHistoryActivity interpretationHistoryActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        interpretationHistoryActivity.m68089X((C2267j0) aVar.m93082k(), aVar.m93083l());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m68081P(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C2267j0 c2267j0 = (C2267j0) aVar.m93082k();
        AbstractC1649aa abstractC1649aa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1649aa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1649aa)) {
                    objInvoke = null;
                }
                AbstractC1649aa abstractC1649aa2 = (AbstractC1649aa) objInvoke;
                aVar.m93086o(abstractC1649aa2);
                abstractC1649aa = abstractC1649aa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1649aa = (AbstractC1649aa) (interfaceC18964aM93084m instanceof AbstractC1649aa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1649aa != null) {
            abstractC1649aa.mo8347Q(c2267j0);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m68082Q(InterpretationHistoryActivity interpretationHistoryActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        interpretationHistoryActivity.m68088W((C2267j0) aVar.m93082k(), aVar.m93083l());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m68083R(InterpretationHistoryActivity interpretationHistoryActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        interpretationHistoryActivity.m68091Z((C2267j0) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m68084S(InterpretationHistoryActivity interpretationHistoryActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        interpretationHistoryActivity.m68090Y((C2267j0) aVar.m93082k());
        return C20221e0.f100007a;
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12565f(null), 3, null);
    }

    /* JADX INFO: renamed from: V */
    public final C17503n0 m68087V() {
        return (C17503n0) this.f70858h.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m68088W(C2267j0 c2267j0, int i10) {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("删除记录: " + c2267j0.m9472c(), new Object[0]);
        CustomDialog.show(new C12560a(c2267j0, R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: X */
    public final void m68089X(C2267j0 c2267j0, int i10) {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("重命名记录: " + c2267j0.m9472c(), new Object[0]);
        CustomDialog.show(new C12561b(c2267j0, R.layout.input_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: Y */
    public final void m68090Y(C2267j0 c2267j0) {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("分享音频: " + c2267j0.m9472c() + ", id=" + c2267j0.m9471b(), new Object[0]);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12562c(c2267j0, null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m68091Z(C2267j0 c2267j0) {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("查看记录: " + c2267j0.m9472c() + ", id=" + c2267j0.m9471b(), new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/zrun/InterpretationDetailsActivity").m93736x("historyId", c2267j0.m9471b()), null, null, 3, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m68092a0() {
        RecyclerView recyclerView = getMBind().f8610A;
        recyclerView.getClass();
        this.f70859i = C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: pm.b0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationHistoryActivity.m68079N(this.f89103a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final void m68093b0() {
        CustomDialog.show(new C12566g(R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_interpretation_history;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.interpretation_history_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8611B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8611B.f8958A.setVisibility(0);
        getMBind().f8611B.f8958A.setImageResource(R.mipmap.clear_icon);
        getMBind().f8611B.f8958A.setOnClickListener(new View.OnClickListener() { // from class: pm.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationHistoryActivity.m68078M(this.f89100a, view);
            }
        });
        m68092a0();
        observeViewModel();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationHistoryActivity$j */
    public static final class C12569j implements C1068z0.c {
        public C12569j() {
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls) {
            cls.getClass();
            Context applicationContext = InterpretationHistoryActivity.this.getApplicationContext();
            applicationContext.getClass();
            return new C17503n0(applicationContext);
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(InterfaceC15538d<T> interfaceC15538d, AbstractC15623a abstractC15623a) {
            return (T) super.create(interfaceC15538d, abstractC15623a);
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
            return (T) super.create(cls, abstractC15623a);
        }
    }
}
