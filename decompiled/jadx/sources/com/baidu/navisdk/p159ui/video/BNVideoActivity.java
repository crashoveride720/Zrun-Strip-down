package com.baidu.navisdk.p159ui.video;

import android.app.Activity;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNCommonTitleBar;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.video.BNCloudVideoView;
import com.baidu.navisdk.video.IVoiceVideoPlayCallback;
import com.jieli.component.audio.AudioConfig;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: loaded from: classes3.dex */
public class BNVideoActivity extends Activity implements IVoiceVideoPlayCallback, View.OnClickListener, InterfaceC1018b1, LifecycleOwner, View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private BNCloudVideoView f34567a;

    /* JADX INFO: renamed from: b */
    private BNCommonTitleBar f34568b;

    /* JADX INFO: renamed from: c */
    private SeekBar f34569c;

    /* JADX INFO: renamed from: d */
    private View f34570d;

    /* JADX INFO: renamed from: e */
    private View f34571e;

    /* JADX INFO: renamed from: f */
    private TextView f34572f;

    /* JADX INFO: renamed from: g */
    private C7095b f34573g;

    /* JADX INFO: renamed from: h */
    private C1015a1 f34574h;

    /* JADX INFO: renamed from: i */
    private C1051r f34575i;

    /* JADX INFO: renamed from: j */
    private String f34576j;

    /* JADX INFO: renamed from: k */
    private String f34577k;

    /* JADX INFO: renamed from: l */
    private boolean f34578l;

    /* JADX INFO: renamed from: m */
    private int f34579m;

    /* JADX INFO: renamed from: n */
    private boolean f34580n;

    /* JADX INFO: renamed from: o */
    private long f34581o;

    /* JADX INFO: renamed from: p */
    private long f34582p;

    /* JADX INFO: renamed from: q */
    private GestureDetector f34583q;

    /* JADX INFO: renamed from: r */
    private C4751a.a f34584r = new C7093d();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.video.BNVideoActivity$a */
    public class C7090a implements InterfaceC1017b0<C7094a> {
        public C7090a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C7094a c7094a) {
            if (BNVideoActivity.this.f34567a != null) {
                BNVideoActivity.this.f34567a.setVideoPath(c7094a.m37872f());
                BNVideoActivity.this.f34567a.setVideoScalingMode(c7094a.m37870d());
            }
            if (BNVideoActivity.this.f34569c != null) {
                BNVideoActivity.this.f34569c.setVisibility(c7094a.m37867b() ? 0 : 8);
            }
            if (BNVideoActivity.this.f34568b != null) {
                BNVideoActivity.this.f34568b.setMiddleText(c7094a.m37871e());
                BNVideoActivity.this.f34568b.setVisibility(c7094a.m37869c() ? 0 : 8);
            }
            if (BNVideoActivity.this.f34572f != null) {
                BNVideoActivity.this.f34572f.setVisibility(c7094a.m37865a() ? 0 : 8);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.video.BNVideoActivity$b */
    public class ViewOnClickListenerC7091b implements View.OnClickListener {
        public ViewOnClickListenerC7091b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39087a("20.0.1.1387", "0", BNVideoActivity.this.f34576j, BNVideoActivity.this.f34577k);
            BNVideoActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.video.BNVideoActivity$c */
    public class C7092c extends GestureDetector.SimpleOnGestureListener {
        public C7092c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            boolean z10 = false;
            boolean z11 = motionEvent.getX() < 100.0f && motionEvent2.getX() - motionEvent.getX() > 100.0f;
            if (motionEvent.getX() - motionEvent2.getX() > 100.0f && ScreenUtil.getInstance().getWidthPixels() - motionEvent.getX() < 100.0f) {
                z10 = true;
            }
            if (z11 || z10) {
                BNVideoActivity.this.finish();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            boolean zIsPlaying = BNVideoActivity.this.f34567a.isPlaying();
            BNVideoActivity bNVideoActivity = BNVideoActivity.this;
            if (zIsPlaying) {
                bNVideoActivity.f34567a.pause();
                BNVideoActivity.this.f34580n = true;
            } else {
                bNVideoActivity.f34567a.start();
                BNVideoActivity.this.f34580n = false;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.video.BNVideoActivity$d */
    public class C7093d implements C4751a.a {

        /* JADX INFO: renamed from: a */
        private boolean f34588a = true;

        public C7093d() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4766n) {
                int i10 = ((C4766n) obj).f22449a;
                EnumC7268i enumC7268i = EnumC7268i.VOICE_PAGE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNVideoActivity", "NetworkChangeEvent-> " + i10);
                }
                boolean z10 = i10 == 2 || i10 == 3;
                if (this.f34588a && !z10) {
                    BNVideoActivity bNVideoActivity = BNVideoActivity.this;
                    if (i10 == 0) {
                        TipTool.onCreateToastDialog(bNVideoActivity, "当前无网络，请检查网络设置");
                    } else {
                        TipTool.onCreateToastDialog(bNVideoActivity, "当前为非wifi环境，请注意流量消耗");
                    }
                }
                this.f34588a = z10;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37851a() {
        this.f34583q = new GestureDetector(this, new C7092c());
    }

    /* JADX INFO: renamed from: b */
    private void m37854b() {
        this.f34568b.setLeftOnClickedListener(new ViewOnClickListenerC7091b());
        this.f34567a.setVideoPlayCallback(this);
        this.f34567a.setOnTouchListener(this);
        this.f34572f.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: c */
    private void m37856c() {
        BNCommonTitleBar bNCommonTitleBar = (BNCommonTitleBar) findViewById(C4662R.id.title_bar);
        this.f34568b = bNCommonTitleBar;
        bNCommonTitleBar.setTitleBarDivideLineVisibility(8);
        this.f34568b.setMiddleTextColor(Color.parseColor("#ffffff"));
        this.f34570d = findViewById(C4662R.id.iv_loading);
        this.f34567a = findViewById(C4662R.id.videoView);
        this.f34569c = (SeekBar) findViewById(C4662R.id.seekbar);
        this.f34571e = findViewById(C4662R.id.iv_play);
        this.f34572f = (TextView) findViewById(C4662R.id.pass_btn);
    }

    /* JADX INFO: renamed from: d */
    private void m37858d() {
        String stringExtra = getIntent().getStringExtra("url");
        String stringExtra2 = getIntent().getStringExtra(MessageBundle.TITLE_ENTRY);
        int intExtra = getIntent().getIntExtra("scaleMode", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("hasSeekBar", true);
        boolean booleanExtra2 = getIntent().getBooleanExtra("hasPassBtn", false);
        boolean booleanExtra3 = getIntent().getBooleanExtra("hasTitleBar", true);
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        C7094a c7094a = new C7094a(stringExtra);
        c7094a.m37862a(intExtra);
        c7094a.m37864a(booleanExtra2);
        c7094a.m37866b(booleanExtra);
        c7094a.m37868c(booleanExtra3);
        if (stringExtra2 == null) {
            stringExtra2 = "视频播放";
        }
        c7094a.m37863a(stringExtra2);
        this.f34573g.m37873a().setValue(c7094a);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f34575i;
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        if (this.f34574h == null) {
            this.f34574h = new C1015a1();
        }
        return this.f34574h;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.pass_btn) {
            finish();
            setResult(this.f34579m);
            C7411b.m39083r().m39087a("20.0.1.1387", "1", this.f34576j, this.f34577k);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C4751a.m21395a().m21400a(this.f34584r, C4766n.class, new Class[0]);
        setContentView(C4662R.layout.nsdk_activity_video);
        m37856c();
        m37854b();
        m37851a();
        this.f34574h = new C1015a1();
        C1051r c1051r = new C1051r(this);
        this.f34575i = c1051r;
        c1051r.m5342n(AbstractC1035j.b.CREATED);
        C7095b c7095b = (C7095b) new C1068z0(this).m5379a(C7095b.class);
        this.f34573g = c7095b;
        c7095b.m37873a().observe(this, new C7090a());
        m37858d();
        this.f34576j = getIntent().getStringExtra(MessageBundle.TITLE_ENTRY);
        this.f34577k = getIntent().getStringExtra("comfrom");
        this.f34579m = getIntent().getIntExtra("video_end_code", 0);
        C7411b.m39083r().m39087a("23.0.1.1364", "1", this.f34576j, this.f34577k);
        if (C7259d0.m38035c(this) || !C7259d0.m38033a(this)) {
            return;
        }
        TipTool.onCreateToastDialog(this, "当前为非wifi网络，请注意流量");
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (!this.f34578l) {
            this.f34582p = System.currentTimeMillis();
            C7411b.m39083r().m39087a("20.0.2.1386", String.valueOf((this.f34582p - this.f34581o) / 1000), this.f34576j, this.f34577k);
        }
        this.f34575i.m5342n(AbstractC1035j.b.DESTROYED);
        BNCloudVideoView bNCloudVideoView = this.f34567a;
        if (bNCloudVideoView != null) {
            bNCloudVideoView.release();
        }
        C1015a1 c1015a1 = this.f34574h;
        if (c1015a1 != null) {
            c1015a1.m5248a();
        }
        C4751a.m21395a().m21399a(this.f34584r);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f34567a.pause();
        AudioManager audioManager = (AudioManager) getSystemService(AudioConfig.DIR_AUDIO);
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f34575i.m5342n(AbstractC1035j.b.RESUMED);
        if (!this.f34580n) {
            this.f34567a.start();
        }
        AudioManager audioManager = (AudioManager) getSystemService(AudioConfig.DIR_AUDIO);
        if (audioManager != null) {
            audioManager.requestAudioFocus(null, 3, 2);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f34575i.m5342n(AbstractC1035j.b.STARTED);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f34583q;
        if (gestureDetector == null) {
            return true;
        }
        gestureDetector.onTouchEvent(motionEvent);
        return true;
    }
}
