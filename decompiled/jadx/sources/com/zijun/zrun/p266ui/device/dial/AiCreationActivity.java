package com.zijun.zrun.p266ui.device.dial;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1778k;
import bm.AbstractC1917u7;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.UIMsg;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopMenu;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnMenuItemClickListener;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.dial.AiCreationActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import nl.C16497a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import om.C16961p;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p288dl.AbstractC13154h;
import p300e7.C13291b;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class AiCreationActivity extends AbstractActivityC12349a<AbstractC1778k> {

    /* JADX INFO: renamed from: i */
    public CustomDialog f70219i;

    /* JADX INFO: renamed from: j */
    public CustomDialog f70220j;

    /* JADX INFO: renamed from: k */
    public int f70221k;

    /* JADX INFO: renamed from: l */
    public int f70222l;

    /* JADX INFO: renamed from: n */
    public ValueAnimator f70224n;

    /* JADX INFO: renamed from: o */
    public boolean f70225o;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70218h = new C1066y0(C15512k0.m79893b(C16961p.class), new C12457k(this), new C12456j(this), new C12458l(null, this));

    /* JADX INFO: renamed from: m */
    public CharSequence f70223m = "";

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$a */
    public static final class C12447a extends AnimatorListenerAdapter {
        public C12447a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            if (AiCreationActivity.this.f70225o) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = AiCreationActivity.this.getMBind().f8230A.getLayoutParams();
            layoutParams.width = 0;
            AiCreationActivity.this.getMBind().f8230A.setLayoutParams(layoutParams);
            AiCreationActivity.this.getMBind().f8230A.setText(AiCreationActivity.this.f70223m);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$downloadImage$1", m71961f = "AiCreationActivity.kt", m71962l = {295}, m71963m = "invokeSuspend")
    public static final class C12448b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70227h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f70229j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$downloadImage$1$success$1", m71961f = "AiCreationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70230h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f70231i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AiCreationActivity f70232j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AiCreationActivity aiCreationActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70231i = str;
                this.f70232j = aiCreationActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70231i, this.f70232j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70230h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                boolean z10 = false;
                try {
                    File file = new File(this.f70231i);
                    if (!file.exists()) {
                        return C13431b.m71954a(false);
                    }
                    String str = "AI_Dial_" + System.currentTimeMillis() + ".png";
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/png");
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 29) {
                        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/AIDial");
                        contentValues.put("is_pending", C13431b.m71958e(1));
                    }
                    Uri uriInsert = this.f70232j.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert == null) {
                        return C13431b.m71954a(false);
                    }
                    OutputStream outputStreamOpenOutputStream = this.f70232j.getContentResolver().openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                long jM78091b = C15098b.m78091b(fileInputStream, outputStreamOpenOutputStream, 0, 2, null);
                                C15099c.m78093a(fileInputStream, null);
                                C13431b.m71959f(jM78091b);
                                C15099c.m78093a(outputStreamOpenOutputStream, null);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    C15099c.m78093a(fileInputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                C15099c.m78093a(outputStreamOpenOutputStream, th4);
                                throw th5;
                            }
                        }
                    }
                    if (i10 >= 29) {
                        contentValues.clear();
                        contentValues.put("is_pending", C13431b.m71958e(0));
                        this.f70232j.getContentResolver().update(uriInsert, contentValues, null, null);
                    }
                    z10 = true;
                } catch (Exception e10) {
                    C15836a.f84054a.mo80955c(e10, "保存图片失败", new Object[0]);
                }
                return C13431b.m71954a(z10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12448b(String str, InterfaceC2014e<? super C12448b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70229j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12448b(this.f70229j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12448b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70227h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f70229j, AiCreationActivity.this, null);
                this.f70227h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AiCreationActivity aiCreationActivity = AiCreationActivity.this;
            if (zBooleanValue) {
                PopTip.show(aiCreationActivity.getString(R.string.image_saved)).iconSuccess();
            } else {
                PopTip.show(aiCreationActivity.getString(R.string.image_save_failed)).iconError();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$init$1", m71961f = "AiCreationActivity.kt", m71962l = {PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12449c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70233h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$init$1$1", m71961f = "AiCreationActivity.kt", m71962l = {PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70235h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiCreationActivity f70236i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$init$1$1$1", m71961f = "AiCreationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21601a extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70237h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ int f70238i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AiCreationActivity f70239j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21601a(AiCreationActivity aiCreationActivity, InterfaceC2014e<? super C21601a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70239j = aiCreationActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21601a c21601a = new C21601a(this.f70239j, interfaceC2014e);
                    c21601a.f70238i = ((Number) obj).intValue();
                    return c21601a;
                }

                @Override // no.InterfaceC16571p
                public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return m67623j(num.intValue(), interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    int i10 = this.f70238i;
                    C2524c.m10689f();
                    if (this.f70237h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    if (i10 == 0) {
                        this.f70239j.finish();
                    }
                    return C20221e0.f100007a;
                }

                /* JADX INFO: renamed from: j */
                public final Object m67623j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21601a) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiCreationActivity aiCreationActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70236i = aiCreationActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70236i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70235h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<Integer> interfaceC2021a0M86763A1 = C17762r.f90892k1.m86958a().m86763A1();
                    C21601a c21601a = new C21601a(this.f70236i, null);
                    this.f70235h = 1;
                    if (C2030f.m8702h(interfaceC2021a0M86763A1, c21601a, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public C12449c(InterfaceC2014e<? super C12449c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12449c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12449c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70233h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiCreationActivity aiCreationActivity = AiCreationActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
                a aVar = new a(aiCreationActivity, null);
                this.f70233h = 1;
                if (C1030g0.m5278b(aiCreationActivity, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$observePushState$1", m71961f = "AiCreationActivity.kt", m71962l = {405}, m71963m = "invokeSuspend")
    public static final class C12450d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70240h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiCreationActivity f70242a;

            public a(AiCreationActivity aiCreationActivity) {
                this.f70242a = aiCreationActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67624a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (i10 == 0) {
                    this.f70242a.m67621p0();
                } else if (i10 == 2) {
                    CustomDialog customDialog = this.f70242a.f70219i;
                    if (customDialog != null) {
                        customDialog.dismiss();
                    }
                    PopTip.show(this.f70242a.getString(R.string.push_dial_success)).iconSuccess();
                } else if (i10 == 3) {
                    CustomDialog customDialog2 = this.f70242a.f70219i;
                    if (customDialog2 != null) {
                        customDialog2.dismiss();
                    }
                    PopTip.show(this.f70242a.getString(R.string.push_dial_failed)).iconError();
                } else if (i10 == 4) {
                    CustomDialog customDialog3 = this.f70242a.f70219i;
                    if (customDialog3 != null) {
                        customDialog3.dismiss();
                    }
                    PopTip.show(this.f70242a.getString(R.string.badge_error_send_timeout)).iconError();
                } else if (i10 == 5) {
                    CustomDialog customDialog4 = this.f70242a.f70219i;
                    if (customDialog4 != null) {
                        customDialog4.dismiss();
                    }
                    PopTip.show(this.f70242a.getString(R.string.common_disconnected)).iconError();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67624a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12450d(InterfaceC2014e<? super C12450d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12450d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12450d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70240h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M84355j0 = AiCreationActivity.this.m67616j0().m84355j0();
                a aVar = new a(AiCreationActivity.this);
                this.f70240h = 1;
                if (interfaceC2041k0M84355j0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$observeViewModel$1", m71961f = "AiCreationActivity.kt", m71962l = {363}, m71963m = "invokeSuspend")
    public static final class C12451e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70243h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiCreationActivity f70245a;

            public a(AiCreationActivity aiCreationActivity) {
                this.f70245a = aiCreationActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67625a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70245a.getMBind().f8234E.setVisibility(z10 ? 0 : 8);
                this.f70245a.getMBind().f8230A.setEnabled(true);
                this.f70245a.getMBind().f8230A.setClickable(!z10);
                this.f70245a.m67622s0(z10);
                if (z10) {
                    this.f70245a.getMBind().f8234E.setText("正在生成中...");
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67625a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12451e(InterfaceC2014e<? super C12451e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12451e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12451e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70243h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M84356k0 = AiCreationActivity.this.m67616j0().m84356k0();
                a aVar = new a(AiCreationActivity.this);
                this.f70243h = 1;
                if (interfaceC2041k0M84356k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$observeViewModel$2", m71961f = "AiCreationActivity.kt", m71962l = {376}, m71963m = "invokeSuspend")
    public static final class C12452f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70246h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiCreationActivity f70248a;

            public a(AiCreationActivity aiCreationActivity) {
                this.f70248a = aiCreationActivity;
            }

            /* JADX INFO: renamed from: a */
            public static void m67626a(AiCreationActivity aiCreationActivity) {
                aiCreationActivity.getMBind().f8234E.setVisibility(8);
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC13154h abstractC13154h, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (abstractC13154h instanceof AbstractC13154h.c) {
                    C15836a.f84054a.mo80953a("Generated image: " + ((AbstractC13154h.c) abstractC13154h).m70655a(), new Object[0]);
                    this.f70248a.getMBind().f8234E.setVisibility(8);
                    this.f70248a.getMBind().f8234E.setText("生成成功");
                    TextView textView = this.f70248a.getMBind().f8234E;
                    final AiCreationActivity aiCreationActivity = this.f70248a;
                    C13431b.m71954a(textView.postDelayed(new Runnable() { // from class: om.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            AiCreationActivity.C12452f.a.m67626a(aiCreationActivity);
                        }
                    }, 2000L));
                } else if (abstractC13154h instanceof AbstractC13154h.b) {
                    AbstractC13154h.b bVar = (AbstractC13154h.b) abstractC13154h;
                    C15836a.f84054a.mo80954b("Generate error: " + bVar.m70654a(), new Object[0]);
                    Toast.makeText(this.f70248a, "生成失败: " + bVar.m70654a(), 0).show();
                    this.f70248a.getMBind().f8234E.setText("生成失败");
                } else if (abstractC13154h instanceof AbstractC13154h.g) {
                    AbstractC13154h.g gVar = (AbstractC13154h.g) abstractC13154h;
                    this.f70248a.getMBind().f8233D.setText(gVar.m70656a());
                    this.f70248a.getMBind().f8233D.setSelection(gVar.m70656a().length());
                    this.f70248a.m67611r0();
                }
                return C20221e0.f100007a;
            }
        }

        public C12452f(InterfaceC2014e<? super C12452f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12452f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12452f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70246h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC13154h> interfaceC2021a0M84353h0 = AiCreationActivity.this.m67616j0().m84353h0();
                a aVar = new a(AiCreationActivity.this);
                this.f70246h = 1;
                if (interfaceC2021a0M84353h0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$setupRecyclerView$2", m71961f = "AiCreationActivity.kt", m71962l = {248}, m71963m = "invokeSuspend")
    public static final class C12453g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70249h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiCreationActivity f70251a;

            public a(AiCreationActivity aiCreationActivity) {
                this.f70251a = aiCreationActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16497a> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                while (arrayList.size() < 4) {
                    arrayList.add("");
                }
                RecyclerView recyclerView = this.f70251a.getMBind().f8235F;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, arrayList, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12453g(InterfaceC2014e<? super C12453g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiCreationActivity.this.new C12453g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12453g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70249h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C16497a>> interfaceC2026dM84352g0 = AiCreationActivity.this.m67616j0().m84352g0();
                a aVar = new a(AiCreationActivity.this);
                this.f70249h = 1;
                if (interfaceC2026dM84352g0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$h */
    public static final class C12454h extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationActivity$showProgressDialog$1$onBind$1", m71961f = "AiCreationActivity.kt", m71962l = {471}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70253h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiCreationActivity f70254i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70255j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70256k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$h$a$a, reason: collision with other inner class name */
            public static final class C21602a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70257a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70258b;

                public C21602a(ProgressBar progressBar, TextView textView) {
                    this.f70257a = progressBar;
                    this.f70258b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67629a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70257a.setProgress(i10);
                    this.f70258b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67629a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiCreationActivity aiCreationActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70254i = aiCreationActivity;
                this.f70255j = progressBar;
                this.f70256k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70254i, this.f70255j, this.f70256k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70253h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M84354i0 = this.f70254i.m67616j0().m84354i0();
                    C21602a c21602a = new C21602a(this.f70255j, this.f70256k);
                    this.f70253h = 1;
                    if (interfaceC2041k0M84354i0.mo1397a(c21602a, this) == objM10689f) {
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

        public C12454h(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            C20852i.m97865d(C1049q.m5330a(AiCreationActivity.this), null, null, new a(AiCreationActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$i */
    public static final class C12455i extends OnBindView<CustomDialog> {
        public C12455i(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m67630a(AiCreationActivity aiCreationActivity, View view) {
            aiCreationActivity.m67611r0();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.stop_record_btn);
            final AiCreationActivity aiCreationActivity = AiCreationActivity.this;
            textView.setOnClickListener(new View.OnClickListener() { // from class: om.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AiCreationActivity.C12455i.m67630a(aiCreationActivity, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$j */
    public static final class C12456j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70260f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12456j(ActivityC12919j activityC12919j) {
            super(0);
            this.f70260f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70260f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$k */
    public static final class C12457k extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70261f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12457k(ActivityC12919j activityC12919j) {
            super(0);
            this.f70261f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70261f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiCreationActivity$l */
    public static final class C12458l extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70262f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70263g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12458l(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70262f = interfaceC16556a;
            this.f70263g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70262f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70263g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m67589K(String str, int i10) {
        str.getClass();
        return R.layout.item_ai_result;
    }

    /* JADX INFO: renamed from: M */
    public static void m67590M(AiCreationActivity aiCreationActivity) {
        aiCreationActivity.m67614h0();
    }

    /* JADX INFO: renamed from: N */
    public static void m67591N(AiCreationActivity aiCreationActivity) {
        aiCreationActivity.getMBind().f8231B.setVisibility(8);
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67592O(final AiCreationActivity aiCreationActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.j
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AiCreationActivity.m67594Q((C16497a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16497a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16497a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16497a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: om.k
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AiCreationActivity.m67589K((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.l
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AiCreationActivity.m67598U(this.f87374a, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m67593P(AiCreationActivity aiCreationActivity, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = aiCreationActivity.getMBind().f8230A.getLayoutParams();
        layoutParams.width = iIntValue;
        aiCreationActivity.getMBind().f8230A.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: Q */
    public static int m67594Q(C16497a c16497a, int i10) {
        c16497a.getClass();
        return R.layout.item_ai_result;
    }

    /* JADX INFO: renamed from: R */
    public static void m67595R(AiCreationActivity aiCreationActivity, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = aiCreationActivity.getMBind().f8230A.getLayoutParams();
        layoutParams.width = iIntValue;
        aiCreationActivity.getMBind().f8230A.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: S */
    public static boolean m67596S(AiCreationActivity aiCreationActivity, String str, PopMenu popMenu, CharSequence charSequence, int i10) {
        if (i10 == 0) {
            aiCreationActivity.m67618l0(str);
            return false;
        }
        if (i10 != 1) {
            return false;
        }
        aiCreationActivity.m67615i0(str);
        return false;
    }

    /* JADX INFO: renamed from: T */
    public static void m67597T(AiCreationActivity aiCreationActivity, View view) {
        aiCreationActivity.m67610q0();
        aiCreationActivity.m67616j0().m84363r0();
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m67598U(final AiCreationActivity aiCreationActivity, C19275e.a aVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC1917u7 abstractC1917u7;
        aVar.getClass();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1917u7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemAiResultBinding");
                return null;
            }
            abstractC1917u7 = (AbstractC1917u7) objInvoke;
            aVar.m93086o(abstractC1917u7);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemAiResultBinding");
                return null;
            }
            abstractC1917u7 = (AbstractC1917u7) interfaceC18964aM93084m;
        }
        final Object objM93082k = aVar.m93082k();
        boolean z10 = objM93082k instanceof C16497a;
        ImageView imageView = abstractC1917u7.f8866A;
        if (z10) {
            imageView.setBackground(null);
            ImageView imageView2 = abstractC1917u7.f8866A;
            imageView2.getClass();
            File file = new File(((C16497a) objM93082k).m82901c());
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView2.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(file), imageView2);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(12.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            abstractC1917u7.m4557s().setOnClickListener(new View.OnClickListener() { // from class: om.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiCreationActivity.m67601X(this.f87313a, objM93082k, view);
                }
            });
        } else {
            imageView.setImageDrawable(null);
            abstractC1917u7.f8866A.setBackgroundResource(R.drawable.bg_ai_result_placeholder);
            abstractC1917u7.m4557s().setOnClickListener(null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V */
    public static void m67599V(AiCreationActivity aiCreationActivity, View view) {
        String string = C19614g0.m93920m1(aiCreationActivity.getMBind().f8233D.getText().toString()).toString();
        if (string.length() == 0) {
            Toast.makeText(aiCreationActivity, "请输入提示词", 0).show();
        } else {
            aiCreationActivity.m67616j0().m84351f0(string);
        }
    }

    /* JADX INFO: renamed from: W */
    public static void m67600W(AiCreationActivity aiCreationActivity, boolean z10) {
        aiCreationActivity.m67622s0(z10);
    }

    /* JADX INFO: renamed from: X */
    public static void m67601X(AiCreationActivity aiCreationActivity, Object obj, View view) {
        view.getClass();
        aiCreationActivity.m67620o0(view, ((C16497a) obj).m82901c());
    }

    /* JADX INFO: renamed from: m0 */
    private final void m67609m0() {
        getMBind().f8230A.setOnClickListener(new View.OnClickListener() { // from class: om.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiCreationActivity.m67599V(this.f87348a, view);
            }
        });
        getMBind().f8237H.setOnClickListener(new View.OnClickListener() { // from class: om.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiCreationActivity.m67597T(this.f87352a, view);
            }
        });
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12451e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12452f(null), 3, null);
    }

    /* JADX INFO: renamed from: q0 */
    private final void m67610q0() {
        this.f70220j = CustomDialog.show(new C12455i(R.layout.record_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final void m67611r0() {
        CustomDialog customDialog = this.f70220j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f70220j = null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67612f0() {
        this.f70225o = true;
        ValueAnimator valueAnimator = this.f70224n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        getMBind().f8230A.setText("");
        ProgressBar progressBar = getMBind().f8231B;
        progressBar.setAlpha(LlmConfig.TEMPERATURE_MIN);
        progressBar.setVisibility(0);
        progressBar.animate().alpha(1.0f).setDuration(120L).start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getMBind().f8230A.getWidth(), getMBind().f8230A.getHeight());
        valueAnimatorOfInt.setDuration(240L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: om.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AiCreationActivity.m67593P(this.f87365a, valueAnimator2);
            }
        });
        this.f70224n = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m67613g0() {
        this.f70225o = false;
        ValueAnimator valueAnimator = this.f70224n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        getMBind().f8231B.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(120L).withEndAction(new Runnable() { // from class: om.m
            @Override // java.lang.Runnable
            public final void run() {
                AiCreationActivity.m67591N(this.f87378a);
            }
        }).start();
        int width = getMBind().f8230A.getWidth();
        int i10 = this.f70221k;
        if (i10 <= 0) {
            i10 = width;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, i10);
        valueAnimatorOfInt.setDuration(240L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: om.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AiCreationActivity.m67595R(this.f87310a, valueAnimator2);
            }
        });
        valueAnimatorOfInt.addListener(new C12447a());
        this.f70224n = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_ai_creation;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m67614h0() {
        if (getMBind().f8230A.getWidth() <= 0 || getMBind().f8230A.getHeight() <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getMBind().f8230A.getLayoutParams();
        boolean z10 = false;
        int i10 = layoutParams != null ? layoutParams.width : 0;
        if (!this.f70225o && i10 == 0) {
            CharSequence text = getMBind().f8230A.getText();
            text.getClass();
            if (text.length() > 0) {
                z10 = true;
            }
        }
        if (this.f70221k <= 0 || this.f70222l <= 0 || z10) {
            this.f70221k = getMBind().f8230A.getWidth();
            this.f70222l = getMBind().f8230A.getHeight();
            CharSequence text2 = getMBind().f8230A.getText();
            text2.getClass();
            this.f70223m = text2;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m67615i0(String str) {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12448b(str, null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f8236G.f8961D;
        toolbar.getClass();
        m66921J("AI表盘", toolbar);
        BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 6);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12449c(null), 3, null);
        m67619n0();
        m67609m0();
        observeViewModel();
        m67617k0();
        getMBind().f8230A.post(new Runnable() { // from class: om.a
            @Override // java.lang.Runnable
            public final void run() {
                AiCreationActivity.m67590M(this.f87307a);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final C16961p m67616j0() {
        return (C16961p) this.f70218h.getValue();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m67617k0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12450d(null), 3, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m67618l0(String str) {
        C15836a.f84054a.mo80953a("设为表盘: " + str, new Object[0]);
        m67616j0().m84359n0(str);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m67619n0() {
        RecyclerView recyclerView = getMBind().f8235F;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8225j(recyclerView, 2, 0, false, false, 14, null), new InterfaceC16571p() { // from class: om.h
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AiCreationActivity.m67592O(this.f87360a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12453g(null), 3, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m67620o0(View view, final String str) {
        PopMenu.show(view, new String[]{getString(R.string.set_as_watch_face), getString(R.string.download_image)}).setOverlayBaseView(false).setWidth(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE).setAlignGravity(81).setOnMenuItemClickListener(new OnMenuItemClickListener() { // from class: om.d
            @Override // com.kongzue.dialogx.interfaces.OnMenuItemClickListener
            public final boolean onClick(Object obj, CharSequence charSequence, int i10) {
                return AiCreationActivity.m67596S(this.f87344a, str, (PopMenu) obj, charSequence, i10);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ValueAnimator valueAnimator = this.f70224n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f70224n = null;
        CustomDialog customDialog = this.f70220j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f70220j = null;
        BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 7);
        super.onDestroy();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m67621p0() {
        this.f70219i = CustomDialog.show(new C12454h(R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m67622s0(final boolean z10) {
        if (getMBind().f8230A.getWidth() <= 0 || getMBind().f8230A.getHeight() <= 0) {
            getMBind().f8230A.post(new Runnable() { // from class: om.g
                @Override // java.lang.Runnable
                public final void run() {
                    AiCreationActivity.m67600W(this.f87356a, z10);
                }
            });
            return;
        }
        m67614h0();
        boolean z11 = this.f70225o;
        if (z10) {
            if (z11) {
                return;
            }
            m67612f0();
        } else if (z11) {
            m67613g0();
        }
    }
}
