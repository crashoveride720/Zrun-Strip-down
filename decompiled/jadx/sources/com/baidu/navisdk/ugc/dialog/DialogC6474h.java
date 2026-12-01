package com.baidu.navisdk.ugc.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.media.MediaRecorder;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC6474h extends DialogC6472f {

    /* JADX INFO: renamed from: s */
    private static WeakReference<DialogC6474h> f29911s;

    /* JADX INFO: renamed from: c */
    private TextView f29912c;

    /* JADX INFO: renamed from: d */
    private TextView f29913d;

    /* JADX INFO: renamed from: e */
    private ImageView f29914e;

    /* JADX INFO: renamed from: f */
    private ImageView f29915f;

    /* JADX INFO: renamed from: g */
    private TextView f29916g;

    /* JADX INFO: renamed from: h */
    private boolean f29917h;

    /* JADX INFO: renamed from: i */
    private RotateAnimation f29918i;

    /* JADX INFO: renamed from: j */
    private int f29919j;

    /* JADX INFO: renamed from: k */
    private int f29920k;

    /* JADX INFO: renamed from: l */
    private Timer f29921l;

    /* JADX INFO: renamed from: m */
    private MediaRecorder f29922m;

    /* JADX INFO: renamed from: n */
    private i f29923n;

    /* JADX INFO: renamed from: o */
    private h f29924o;

    /* JADX INFO: renamed from: p */
    private String f29925p;

    /* JADX INFO: renamed from: q */
    private HandlerC7426a f29926q;

    /* JADX INFO: renamed from: r */
    private final HandlerC7426a f29927r;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (DialogC6474h.this.f29917h) {
                int i10 = message.what;
                DialogC6474h dialogC6474h = DialogC6474h.this;
                if (i10 == 1000) {
                    dialogC6474h.m31631k();
                    return;
                }
                DialogC6474h.m31616d(dialogC6474h);
                if (DialogC6474h.this.f29919j > 3) {
                    DialogC6474h.this.f29919j = 1;
                }
                String strConcat = "";
                for (int i11 = 0; i11 < DialogC6474h.this.f29919j; i11++) {
                    strConcat = strConcat.concat(".");
                }
                if (DialogC6474h.this.f29912c == null || DialogC6474h.this.f29913d == null) {
                    return;
                }
                DialogC6474h.this.f29912c.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_sounds_record_title) + strConcat);
                DialogC6474h.this.f29913d.setText("剩下" + i10 + "\"");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$b */
    public class b extends HandlerC7426a {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.arg1;
            if (message.what == 5556) {
                if (i10 == 1 || i10 == 3) {
                    DialogC6474h.m31627i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            DialogC6474h.this.m31631k();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$d */
    public class d implements DialogInterface.OnShowListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (DialogC6474h.this.f29924o == null || !DialogC6474h.this.f29924o.mo31634a()) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Sound", "onShow dismiss");
            }
            DialogC6474h.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC6474h.this.m31619e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC6474h.this.m31619e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$g */
    public class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (DialogC6474h.this.f29917h) {
                DialogC6474h.m31628j(DialogC6474h.this);
                int i10 = DialogC6474h.this.f29920k;
                DialogC6474h dialogC6474h = DialogC6474h.this;
                if (i10 <= 0) {
                    if (dialogC6474h.f29926q != null) {
                        DialogC6474h.this.f29926q.sendEmptyMessage(1000);
                    }
                } else if (dialogC6474h.f29926q != null) {
                    DialogC6474h.this.f29926q.sendEmptyMessage(DialogC6474h.this.f29920k);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        boolean mo31634a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.h$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo31635a(int i10, String str, boolean z10);
    }

    public DialogC6474h(Activity activity, int i10) {
        super(activity, C4662R.style.BNDialog);
        this.f29912c = null;
        this.f29913d = null;
        this.f29914e = null;
        this.f29915f = null;
        this.f29916g = null;
        this.f29917h = false;
        this.f29919j = 0;
        this.f29920k = 20;
        this.f29925p = null;
        this.f29926q = new a("UGCSRD");
        this.f29927r = new b("UgcModule_Sound");
        f29911s = new WeakReference<>(this);
        this.f29903a = i10 != 1;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_ugc_report_sounds_dialog, null);
        setContentView(viewInflate);
        this.f29912c = (TextView) viewInflate.findViewById(C4662R.id.nsdk_ugc_report_sounds_title);
        this.f29913d = (TextView) viewInflate.findViewById(C4662R.id.nsdk_ugc_report_sounds_lefttime);
        this.f29914e = (ImageView) viewInflate.findViewById(C4662R.id.nsdk_ugc_report_sounds_record_process);
        this.f29915f = (ImageView) viewInflate.findViewById(C4662R.id.nsdk_ugc_report_sounds_start_iview);
        TextView textView = (TextView) viewInflate.findViewById(C4662R.id.nsdk_ugc_report_sounds_startorstop_tview);
        this.f29916g = textView;
        textView.setText("点击开始");
        this.f29913d.setVisibility(4);
        this.f29914e.setVisibility(8);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_269dp);
        attributes.height = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_255dp);
        window.setAttributes(attributes);
        window.setGravity(17);
        setCarLifeDialogGravity(17);
        m31617d();
        m31615c();
    }

    /* JADX INFO: renamed from: a */
    public static DialogC6474h m31610a() {
        WeakReference<DialogC6474h> weakReference = f29911s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m31612b() {
        return C7285q0.m38240j().m38245b() + WatchConstant.FAT_FS_ROOT + new Object().hashCode() + ".amr";
    }

    /* JADX INFO: renamed from: c */
    private void m31615c() {
        if (this.f29918i == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(LlmConfig.TEMPERATURE_MIN, 360.0f, 1, 0.5f, 1, 0.5f);
            this.f29918i = rotateAnimation;
            rotateAnimation.setDuration(1000L);
            this.f29918i.setRepeatMode(1);
            this.f29918i.setRepeatCount(-1);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m31617d() {
        setOnDismissListener(new c());
        setOnShowListener(new d());
        ImageView imageView = this.f29915f;
        if (imageView != null) {
            imageView.setOnClickListener(new e());
        }
        TextView textView = this.f29916g;
        if (textView != null) {
            textView.setOnClickListener(new f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m31619e() {
        if (this.f29917h) {
            m31631k();
        } else {
            m31624h();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m31621f() {
        m31623g();
        try {
            try {
                Timer timer = this.f29921l;
                if (timer != null) {
                    timer.cancel();
                }
                MediaRecorder mediaRecorder = this.f29922m;
                if (mediaRecorder != null) {
                    try {
                        mediaRecorder.stop();
                    } catch (Exception unused) {
                    }
                    this.f29922m.release();
                    this.f29922m = null;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f29922m = null;
            this.f29921l = null;
            this.f29918i = null;
            C7089k.m37849b(this.f29915f);
            C7089k.m37849b(this.f29914e);
            ImageView imageView = this.f29914e;
            if (imageView != null) {
                imageView.clearAnimation();
                this.f29914e = null;
            }
        } catch (Throwable th2) {
            this.f29922m = null;
            this.f29921l = null;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31623g() {
        C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
        TTSPlayerControl.resumeVoiceTTSOutput();
    }

    /* JADX INFO: renamed from: h */
    private void m31624h() {
        C6615f.f31298a.m33268b(C4665a.m20958c().m20959a());
        this.f29917h = true;
        TTSPlayerControl.stopVoiceTTSOutput();
        TTSPlayerControl.pauseVoiceTTSOutput();
        TTSPlayerControl.cancelAudio();
        TextView textView = this.f29912c;
        if (textView != null && this.f29913d != null && this.f29914e != null && this.f29915f != null && this.f29916g != null) {
            textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_sounds_record_title));
            this.f29913d.setVisibility(0);
            this.f29914e.setVisibility(0);
            this.f29916g.setText("点击停止");
            if (this.f29918i == null) {
                m31615c();
            }
            this.f29913d.setText("剩下20\"");
            this.f29914e.startAnimation(this.f29918i);
        }
        if (this.f29921l == null) {
            this.f29921l = new Timer("UgcSoundsRecordDialog");
        }
        this.f29920k = 20;
        this.f29921l.schedule(new g(), 1000L, 1000L);
        try {
            if (this.f29922m == null) {
                this.f29922m = new MediaRecorder();
            }
            this.f29922m = new MediaRecorder();
            this.f29925p = m31612b();
            this.f29922m.setAudioSource(1);
            this.f29922m.setOutputFormat(1);
            this.f29922m.setOutputFile(this.f29925p);
            this.f29922m.setAudioEncoder(1);
            this.f29922m.prepare();
            this.f29922m.start();
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_Sound", "MediaRecorder error:" + e10);
            }
        } catch (NoSuchFieldError e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m31627i() {
        DialogC6474h dialogC6474h;
        WeakReference<DialogC6474h> weakReference = f29911s;
        if (weakReference == null || (dialogC6474h = weakReference.get()) == null || !dialogC6474h.f29917h) {
            return;
        }
        dialogC6474h.m31631k();
    }

    /* JADX INFO: renamed from: j */
    public static void m31629j() {
        DialogC6474h dialogC6474h;
        m31627i();
        WeakReference<DialogC6474h> weakReference = f29911s;
        if (weakReference == null || (dialogC6474h = weakReference.get()) == null) {
            return;
        }
        dialogC6474h.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m31631k() {
        if (this.f29917h) {
            m31621f();
            i iVar = this.f29923n;
            if (iVar != null) {
                iVar.mo31635a(20 - this.f29920k, this.f29925p, true);
                this.f29923n = null;
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f29903a && this.f29904b) {
            C4338e.m19198E().m19240c(true);
        }
        super.cancel();
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        HandlerC7426a handlerC7426a = this.f29926q;
        if (handlerC7426a != null) {
            handlerC7426a.removeCallbacksAndMessages(null);
            this.f29926q = null;
        }
        m31621f();
        f29911s = null;
        this.f29923n = null;
        this.f29924o = null;
    }

    @Override // android.app.Dialog
    public void hide() {
        super.hide();
        C7354a.m38626b(this.f29927r);
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        C7354a.m38622a(this.f29927r);
    }

    /* JADX INFO: renamed from: a */
    public void m31633a(i iVar) {
        this.f29923n = iVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31632a(h hVar) {
        this.f29924o = hVar;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m31628j(DialogC6474h dialogC6474h) {
        int i10 = dialogC6474h.f29920k;
        dialogC6474h.f29920k = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m31616d(DialogC6474h dialogC6474h) {
        int i10 = dialogC6474h.f29919j;
        dialogC6474h.f29919j = i10 + 1;
        return i10;
    }
}
