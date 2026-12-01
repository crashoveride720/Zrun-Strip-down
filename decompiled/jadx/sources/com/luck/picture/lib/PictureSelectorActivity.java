package com.luck.picture.lib;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1154b0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bj.C1608b;
import com.hjq.permissions.Permission;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.yalantis.ucrop.C12158b;
import com.yalantis.ucrop.R$string;
import com.yalantis.ucrop.model.CutInfo;
import dj.C13117c;
import dj.C13118d;
import dj.C13119e;
import dj.C13120f;
import dj.C13121g;
import dj.C13122h;
import dj.C13123i;
import dj.C13125k;
import dj.C13126l;
import dj.C13127m;
import dj.C13128n;
import dj.C13129o;
import fi.AbstractActivityC13690c;
import fi.C13719w;
import gi.C13997g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p050cj.C2199a;
import p309ej.C13388b;
import p374hi.C14373a;
import p374hi.C14375c;
import p402j1.C14715a;
import p520oi.C16867a;
import p560pi.C17464a;
import p582qi.DialogC17700b;
import p582qi.ViewOnClickListenerC17699a;
import p707wi.C19718a;
import p734xi.C20198b;
import p734xi.C20200d;
import p760yi.C20687a;
import p786zi.C21254a;
import vi.InterfaceC19516a;
import vi.InterfaceC19521f;
import vi.InterfaceC19522g;
import vi.InterfaceC19523h;
import vi.InterfaceC19524i;

/* JADX INFO: loaded from: classes2.dex */
public class PictureSelectorActivity extends AbstractActivityC13690c implements View.OnClickListener, InterfaceC19516a, InterfaceC19522g<LocalMedia>, InterfaceC19521f, InterfaceC19524i {

    /* JADX INFO: renamed from: A */
    public TextView f65974A;

    /* JADX INFO: renamed from: B */
    public TextView f65975B;

    /* JADX INFO: renamed from: C */
    public RecyclerPreloadView f65976C;

    /* JADX INFO: renamed from: D */
    public RelativeLayout f65977D;

    /* JADX INFO: renamed from: E */
    public C13997g f65978E;

    /* JADX INFO: renamed from: F */
    public C13388b f65979F;

    /* JADX INFO: renamed from: I */
    public MediaPlayer f65982I;

    /* JADX INFO: renamed from: J */
    public SeekBar f65983J;

    /* JADX INFO: renamed from: L */
    public DialogC17700b f65985L;

    /* JADX INFO: renamed from: M */
    public CheckBox f65986M;

    /* JADX INFO: renamed from: N */
    public int f65987N;

    /* JADX INFO: renamed from: O */
    public boolean f65988O;

    /* JADX INFO: renamed from: Q */
    public int f65990Q;

    /* JADX INFO: renamed from: R */
    public int f65991R;

    /* JADX INFO: renamed from: m */
    public ImageView f65993m;

    /* JADX INFO: renamed from: n */
    public ImageView f65994n;

    /* JADX INFO: renamed from: o */
    public View f65995o;

    /* JADX INFO: renamed from: p */
    public View f65996p;

    /* JADX INFO: renamed from: q */
    public TextView f65997q;

    /* JADX INFO: renamed from: r */
    public TextView f65998r;

    /* JADX INFO: renamed from: s */
    public TextView f65999s;

    /* JADX INFO: renamed from: t */
    public TextView f66000t;

    /* JADX INFO: renamed from: u */
    public TextView f66001u;

    /* JADX INFO: renamed from: v */
    public TextView f66002v;

    /* JADX INFO: renamed from: w */
    public TextView f66003w;

    /* JADX INFO: renamed from: x */
    public TextView f66004x;

    /* JADX INFO: renamed from: y */
    public TextView f66005y;

    /* JADX INFO: renamed from: z */
    public TextView f66006z;

    /* JADX INFO: renamed from: G */
    public Animation f65980G = null;

    /* JADX INFO: renamed from: H */
    public boolean f65981H = false;

    /* JADX INFO: renamed from: K */
    public boolean f65984K = false;

    /* JADX INFO: renamed from: P */
    public long f65989P = 0;

    /* JADX INFO: renamed from: S */
    public Runnable f65992S = new RunnableC11587d();

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$a */
    public class C11584a extends C2199a.c<List<LocalMediaFolder>> {
        public C11584a() {
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<LocalMediaFolder> mo9326b() {
            return new C20198b(PictureSelectorActivity.this.m73037G()).m95481k();
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(List<LocalMediaFolder> list) {
            PictureSelectorActivity.this.m63402D0(list);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$b */
    public class C11585b extends C2199a.c<Boolean> {
        public C11585b() {
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo9326b() {
            int size = PictureSelectorActivity.this.f65979F.m71910e().size();
            for (int i10 = 0; i10 < size; i10++) {
                LocalMediaFolder localMediaFolderM71909d = PictureSelectorActivity.this.f65979F.m71909d(i10);
                if (localMediaFolderM71909d != null) {
                    localMediaFolderM71909d.setFirstImagePath(C20200d.m95506u(PictureSelectorActivity.this.m73037G()).m95514r(localMediaFolderM71909d.getBucketId()));
                }
            }
            return Boolean.TRUE;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(Boolean bool) {
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$c */
    public class C11586c implements SeekBar.OnSeekBarChangeListener {
        public C11586c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                PictureSelectorActivity.this.f65982I.seekTo(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$d */
    public class RunnableC11587d implements Runnable {
        public RunnableC11587d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                MediaPlayer mediaPlayer = pictureSelectorActivity.f65982I;
                if (mediaPlayer != null) {
                    pictureSelectorActivity.f65975B.setText(C13119e.m70500b(mediaPlayer.getCurrentPosition()));
                    PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                    pictureSelectorActivity2.f65983J.setProgress(pictureSelectorActivity2.f65982I.getCurrentPosition());
                    PictureSelectorActivity pictureSelectorActivity3 = PictureSelectorActivity.this;
                    pictureSelectorActivity3.f65983J.setMax(pictureSelectorActivity3.f65982I.getDuration());
                    PictureSelectorActivity pictureSelectorActivity4 = PictureSelectorActivity.this;
                    pictureSelectorActivity4.f65974A.setText(C13119e.m70500b(pictureSelectorActivity4.f65982I.getDuration()));
                    PictureSelectorActivity pictureSelectorActivity5 = PictureSelectorActivity.this;
                    Handler handler = pictureSelectorActivity5.f76512h;
                    if (handler != null) {
                        handler.postDelayed(pictureSelectorActivity5.f65992S, 200L);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$e */
    public class C11588e extends C2199a.c<LocalMedia> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f66011f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Intent f66012g;

        public C11588e(boolean z10, Intent intent) {
            this.f66011f = z10;
            this.f66012g = intent;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public LocalMedia mo9326b() throws Throwable {
            LocalMedia localMedia = new LocalMedia();
            boolean z10 = this.f66011f;
            String strM84260d = z10 ? "audio/mpeg" : "";
            if (!z10) {
                long jM70509d = 0;
                if (C16867a.m84261e(PictureSelectorActivity.this.f76505a.cameraPath)) {
                    String strM70545n = C13123i.m70545n(PictureSelectorActivity.this.m73037G(), Uri.parse(PictureSelectorActivity.this.f76505a.cameraPath));
                    if (!TextUtils.isEmpty(strM70545n)) {
                        File file = new File(strM70545n);
                        String strM84260d2 = C16867a.m84260d(PictureSelectorActivity.this.f76505a.cameraMimeType);
                        localMedia.setSize(file.length());
                        strM84260d = strM84260d2;
                    }
                    if (C16867a.m84265i(strM84260d)) {
                        int[] iArrM70516k = C13122h.m70516k(PictureSelectorActivity.this.m73037G(), PictureSelectorActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70516k[0]);
                        localMedia.setHeight(iArrM70516k[1]);
                    } else if (C16867a.m84266j(strM84260d)) {
                        C13122h.m70521p(PictureSelectorActivity.this.m73037G(), Uri.parse(PictureSelectorActivity.this.f76505a.cameraPath), localMedia);
                        jM70509d = C13122h.m70509d(PictureSelectorActivity.this.m73037G(), C13126l.m70566a(), PictureSelectorActivity.this.f76505a.cameraPath);
                    }
                    int iLastIndexOf = PictureSelectorActivity.this.f76505a.cameraPath.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1;
                    localMedia.setId(iLastIndexOf > 0 ? C13129o.m70579c(PictureSelectorActivity.this.f76505a.cameraPath.substring(iLastIndexOf)) : -1L);
                    localMedia.setRealPath(strM70545n);
                    Intent intent = this.f66012g;
                    localMedia.setAndroidQToPath(intent != null ? intent.getStringExtra("mediaPath") : null);
                } else {
                    File file2 = new File(PictureSelectorActivity.this.f76505a.cameraPath);
                    strM84260d = C16867a.m84260d(PictureSelectorActivity.this.f76505a.cameraMimeType);
                    localMedia.setSize(file2.length());
                    if (C16867a.m84265i(strM84260d)) {
                        C13118d.m70496a(C13123i.m70554w(PictureSelectorActivity.this.m73037G(), PictureSelectorActivity.this.f76505a.cameraPath), PictureSelectorActivity.this.f76505a.cameraPath);
                        int[] iArrM70515j = C13122h.m70515j(PictureSelectorActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70515j[0]);
                        localMedia.setHeight(iArrM70515j[1]);
                    } else if (C16867a.m84266j(strM84260d)) {
                        int[] iArrM70522q = C13122h.m70522q(PictureSelectorActivity.this.f76505a.cameraPath);
                        jM70509d = C13122h.m70509d(PictureSelectorActivity.this.m73037G(), C13126l.m70566a(), PictureSelectorActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70522q[0]);
                        localMedia.setHeight(iArrM70522q[1]);
                    }
                    localMedia.setId(System.currentTimeMillis());
                }
                localMedia.setPath(PictureSelectorActivity.this.f76505a.cameraPath);
                localMedia.setDuration(jM70509d);
                localMedia.setMimeType(strM84260d);
                if (C13126l.m70566a() && C16867a.m84266j(localMedia.getMimeType())) {
                    localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                } else {
                    localMedia.setParentFolderName("Camera");
                }
                localMedia.setChooseModel(PictureSelectorActivity.this.f76505a.chooseMode);
                localMedia.setBucketId(C13122h.m70511f(PictureSelectorActivity.this.m73037G()));
                Context contextM73037G = PictureSelectorActivity.this.m73037G();
                PictureSelectionConfig pictureSelectionConfig = PictureSelectorActivity.this.f76505a;
                C13122h.m70527v(contextM73037G, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH);
            }
            return localMedia;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(LocalMedia localMedia) {
            int iM70512g;
            PictureSelectorActivity.this.m73034D();
            if (!C13126l.m70566a()) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                if (pictureSelectorActivity.f76505a.isFallbackVersion3) {
                    new C11592a(pictureSelectorActivity.m73037G(), PictureSelectorActivity.this.f76505a.cameraPath);
                } else {
                    pictureSelectorActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(PictureSelectorActivity.this.f76505a.cameraPath))));
                }
            }
            PictureSelectorActivity.this.m63423f1(localMedia);
            if (C13126l.m70566a() || !C16867a.m84265i(localMedia.getMimeType()) || (iM70512g = C13122h.m70512g(PictureSelectorActivity.this.m73037G())) == -1) {
                return;
            }
            C13122h.m70525t(PictureSelectorActivity.this.m73037G(), iM70512g);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorActivity$f */
    public class ViewOnClickListenerC11589f implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public String f66014a;

        public ViewOnClickListenerC11589f(String str) {
            this.f66014a = str;
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m63459b() {
            PictureSelectorActivity.this.m63408R0(this.f66014a);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Handler handler;
            int id2 = view.getId();
            if (id2 == R$id.tv_PlayPause) {
                PictureSelectorActivity.this.m63390k1();
            }
            if (id2 == R$id.tv_Stop) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                pictureSelectorActivity.f66006z.setText(pictureSelectorActivity.getString(R$string.picture_stop_audio));
                PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                pictureSelectorActivity2.f66003w.setText(pictureSelectorActivity2.getString(R$string.picture_play_audio));
                PictureSelectorActivity.this.m63408R0(this.f66014a);
            }
            if (id2 != R$id.tv_Quit || (handler = PictureSelectorActivity.this.f76512h) == null) {
                return;
            }
            handler.postDelayed(new Runnable() { // from class: fi.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76537a.m63459b();
                }
            }, 30L);
            try {
                DialogC17700b dialogC17700b = PictureSelectorActivity.this.f65985L;
                if (dialogC17700b != null && dialogC17700b.isShowing()) {
                    PictureSelectorActivity.this.f65985L.dismiss();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            PictureSelectorActivity pictureSelectorActivity3 = PictureSelectorActivity.this;
            pictureSelectorActivity3.f76512h.removeCallbacks(pictureSelectorActivity3.f65992S);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void m63407Q0(String str) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f65982I = mediaPlayer;
        try {
            mediaPlayer.setDataSource(str);
            this.f65982I.prepare();
            this.f65982I.setLooping(true);
            m63390k1();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public /* synthetic */ void m63380U0(CompoundButton compoundButton, boolean z10) {
        this.f76505a.isCheckOriginalImage = z10;
    }

    /* JADX INFO: renamed from: b1 */
    private void m63381b1() {
        if (this.f65978E == null || !this.f76514j) {
            return;
        }
        this.f76515k++;
        final long jM70579c = C13129o.m70579c(this.f65997q.getTag(R$id.view_tag));
        C20200d.m95506u(m73037G()).m95510G(jM70579c, this.f76515k, m63448y0(), new InterfaceC19523h() { // from class: fi.b0
            @Override // vi.InterfaceC19523h
            /* JADX INFO: renamed from: a */
            public final void mo73027a(List list, int i10, boolean z10) {
                this.f76503a.m63411V0(jM70579c, list, i10, z10);
            }
        });
    }

    /* JADX INFO: renamed from: h1 */
    private void m63386h1() {
        int i10;
        int i11;
        List<LocalMedia> listM73888p = this.f65978E.m73888p();
        int size = listM73888p.size();
        LocalMedia localMedia = listM73888p.size() > 0 ? listM73888p.get(0) : null;
        String mimeType = localMedia != null ? localMedia.getMimeType() : "";
        boolean zM84265i = C16867a.m84265i(mimeType);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isWithVideoImage) {
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                if (C16867a.m84266j(listM73888p.get(i14).getMimeType())) {
                    i13++;
                } else {
                    i12++;
                }
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
            if (pictureSelectionConfig2.selectionMode == 2) {
                int i15 = pictureSelectionConfig2.minSelectNum;
                if (i15 > 0 && i12 < i15) {
                    m73050Z(getString(R$string.picture_min_img_num, Integer.valueOf(i15)));
                    return;
                }
                int i16 = pictureSelectionConfig2.minVideoSelectNum;
                if (i16 > 0 && i13 < i16) {
                    m73050Z(getString(R$string.picture_min_video_num, Integer.valueOf(i16)));
                    return;
                }
            }
        } else if (pictureSelectionConfig.selectionMode == 2) {
            if (C16867a.m84265i(mimeType) && (i11 = this.f76505a.minSelectNum) > 0 && size < i11) {
                m73050Z(getString(R$string.picture_min_img_num, Integer.valueOf(i11)));
                return;
            } else if (C16867a.m84266j(mimeType) && (i10 = this.f76505a.minVideoSelectNum) > 0 && size < i10) {
                m73050Z(getString(R$string.picture_min_video_num, Integer.valueOf(i10)));
                return;
            }
        }
        PictureSelectionConfig pictureSelectionConfig3 = this.f76505a;
        if (!pictureSelectionConfig3.returnEmpty || size != 0) {
            if (pictureSelectionConfig3.isCheckOriginalImage) {
                m73045U(listM73888p);
                return;
            } else if (pictureSelectionConfig3.chooseMode == C16867a.m84270n() && this.f76505a.isWithVideoImage) {
                m63438s0(zM84265i, listM73888p);
                return;
            } else {
                m63433o1(zM84265i, listM73888p);
                return;
            }
        }
        if (pictureSelectionConfig3.selectionMode == 2) {
            int i17 = pictureSelectionConfig3.minSelectNum;
            if (i17 > 0 && size < i17) {
                m73050Z(getString(R$string.picture_min_img_num, Integer.valueOf(i17)));
                return;
            }
            int i18 = pictureSelectionConfig3.minVideoSelectNum;
            if (i18 > 0 && size < i18) {
                m73050Z(getString(R$string.picture_min_video_num, Integer.valueOf(i18)));
                return;
            }
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        setResult(-1, C13719w.m73097g(listM73888p));
        m73035E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m63390k1() {
        MediaPlayer mediaPlayer = this.f65982I;
        if (mediaPlayer != null) {
            this.f65983J.setProgress(mediaPlayer.getCurrentPosition());
            this.f65983J.setMax(this.f65982I.getDuration());
        }
        boolean zEquals = this.f66003w.getText().toString().equals(getString(R$string.picture_play_audio));
        TextView textView = this.f66003w;
        if (zEquals) {
            textView.setText(getString(R$string.picture_pause_audio));
            this.f66006z.setText(getString(R$string.picture_play_audio));
            m63430l1();
        } else {
            textView.setText(getString(R$string.picture_play_audio));
            this.f66006z.setText(getString(R$string.picture_pause_audio));
            m63430l1();
        }
        if (this.f65984K) {
            return;
        }
        Handler handler = this.f76512h;
        if (handler != null) {
            handler.post(this.f65992S);
        }
        this.f65984K = true;
    }

    /* JADX INFO: renamed from: s1 */
    private void m63397s1(Intent intent) {
        Uri uriM66681d;
        if (intent == null || (uriM66681d = C12158b.m66681d(intent)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String path = uriM66681d.getPath();
        if (this.f65978E != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList");
            if (parcelableArrayListExtra != null) {
                this.f65978E.m73882j(parcelableArrayListExtra);
                this.f65978E.notifyDataSetChanged();
            }
            List<LocalMedia> listM73888p = this.f65978E.m73888p();
            LocalMedia localMedia = null;
            LocalMedia localMedia2 = (listM73888p == null || listM73888p.size() <= 0) ? null : listM73888p.get(0);
            if (localMedia2 != null) {
                this.f76505a.originalPath = localMedia2.getPath();
                localMedia2.setCutPath(path);
                localMedia2.setChooseModel(this.f76505a.chooseMode);
                boolean zIsEmpty = TextUtils.isEmpty(path);
                boolean z10 = !zIsEmpty;
                if (C13126l.m70566a() && C16867a.m84261e(localMedia2.getPath())) {
                    if (zIsEmpty) {
                        localMedia2.setSize(TextUtils.isEmpty(localMedia2.getRealPath()) ? 0L : new File(localMedia2.getRealPath()).length());
                    } else {
                        localMedia2.setSize(new File(path).length());
                    }
                    localMedia2.setAndroidQToPath(path);
                } else {
                    localMedia2.setSize(zIsEmpty ? 0L : new File(path).length());
                }
                localMedia2.setCut(z10);
                arrayList.add(localMedia2);
                m73040K(arrayList);
                return;
            }
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                localMedia = (LocalMedia) parcelableArrayListExtra.get(0);
            }
            if (localMedia != null) {
                this.f76505a.originalPath = localMedia.getPath();
                localMedia.setCutPath(path);
                localMedia.setChooseModel(this.f76505a.chooseMode);
                boolean zIsEmpty2 = TextUtils.isEmpty(path);
                boolean z11 = !zIsEmpty2;
                if (C13126l.m70566a() && C16867a.m84261e(localMedia.getPath())) {
                    if (zIsEmpty2) {
                        localMedia.setSize(TextUtils.isEmpty(localMedia.getRealPath()) ? 0L : new File(localMedia.getRealPath()).length());
                    } else {
                        localMedia.setSize(new File(path).length());
                    }
                    localMedia.setAndroidQToPath(path);
                } else {
                    localMedia.setSize(zIsEmpty2 ? 0L : new File(path).length());
                }
                localMedia.setCut(z11);
                arrayList.add(localMedia);
                m73040K(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m63398v0(Intent intent) {
        PictureSelectionConfig pictureSelectionConfig = intent != null ? (PictureSelectionConfig) intent.getParcelableExtra("PictureSelectorConfig") : null;
        if (pictureSelectionConfig != null) {
            this.f76505a = pictureSelectionConfig;
        }
        boolean z10 = this.f76505a.chooseMode == C16867a.m84271o();
        PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
        pictureSelectionConfig2.cameraPath = z10 ? m73036F(intent) : pictureSelectionConfig2.cameraPath;
        if (TextUtils.isEmpty(this.f76505a.cameraPath)) {
            return;
        }
        m73049Y();
        C2199a.m9315h(new C11588e(z10, intent));
    }

    /* JADX INFO: renamed from: A0 */
    public void m63399A0(int i10) {
        if (this.f76505a.selectionMode == 1) {
            if (i10 <= 0) {
                C1608b c1608b = PictureSelectionConfig.uiStyle;
                return;
            } else {
                C1608b c1608b2 = PictureSelectionConfig.uiStyle;
                return;
            }
        }
        if (i10 <= 0) {
            C1608b c1608b3 = PictureSelectionConfig.uiStyle;
        } else {
            C1608b c1608b4 = PictureSelectionConfig.uiStyle;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final void m63400A1(List<LocalMediaFolder> list, LocalMedia localMedia) {
        File parentFile = new File(localMedia.getRealPath()).getParentFile();
        if (parentFile == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMediaFolder localMediaFolder = list.get(i10);
            String name = localMediaFolder.getName();
            if (!TextUtils.isEmpty(name) && name.equals(parentFile.getName())) {
                localMediaFolder.setFirstImagePath(this.f76505a.cameraPath);
                localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                localMediaFolder.setCheckedNum(1);
                localMediaFolder.getData().add(0, localMedia);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m63401B0(List<LocalMediaFolder> list) {
        if (list == null) {
            m63435q1(getString(R$string.picture_data_exception), R$drawable.picture_icon_data_error);
            m73034D();
            return;
        }
        this.f65979F.m71908c(list);
        this.f76515k = 1;
        LocalMediaFolder localMediaFolderM71909d = this.f65979F.m71909d(0);
        this.f65997q.setTag(R$id.view_count_tag, Integer.valueOf(localMediaFolderM71909d != null ? localMediaFolderM71909d.getImageNum() : 0));
        this.f65997q.setTag(R$id.view_index_tag, 0);
        long bucketId = localMediaFolderM71909d != null ? localMediaFolderM71909d.getBucketId() : -1L;
        this.f65976C.setEnabledLoadMore(true);
        C20200d.m95506u(m73037G()).m95511H(bucketId, this.f76515k, new InterfaceC19523h() { // from class: fi.c0
            @Override // vi.InterfaceC19523h
            /* JADX INFO: renamed from: a */
            public final void mo73027a(List list2, int i10, boolean z10) {
                this.f76523a.m63410T0(list2, i10, z10);
            }
        });
    }

    /* JADX INFO: renamed from: D0 */
    public final void m63402D0(List<LocalMediaFolder> list) {
        if (list == null) {
            m63435q1(getString(R$string.picture_data_exception), R$drawable.picture_icon_data_error);
        } else if (list.size() > 0) {
            this.f65979F.m71908c(list);
            LocalMediaFolder localMediaFolder = list.get(0);
            localMediaFolder.setChecked(true);
            this.f65997q.setTag(R$id.view_count_tag, Integer.valueOf(localMediaFolder.getImageNum()));
            List<LocalMedia> data = localMediaFolder.getData();
            C13997g c13997g = this.f65978E;
            if (c13997g != null) {
                int iM73890r = c13997g.m73890r();
                int size = data.size();
                int i10 = this.f65987N + iM73890r;
                this.f65987N = i10;
                if (size >= iM73890r) {
                    if (iM73890r <= 0 || iM73890r >= size || i10 == size) {
                        this.f65978E.m73881i(data);
                    } else {
                        this.f65978E.m73886n().addAll(data);
                        LocalMedia localMedia = this.f65978E.m73886n().get(0);
                        localMediaFolder.setFirstImagePath(localMedia.getPath());
                        localMediaFolder.getData().add(0, localMedia);
                        localMediaFolder.setCheckedNum(1);
                        localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                        m63400A1(this.f65979F.m71910e(), localMedia);
                    }
                }
                if (this.f65978E.m73891s()) {
                    m63435q1(getString(R$string.picture_empty), R$drawable.picture_icon_no_data);
                } else {
                    m63450z0();
                }
            }
        } else {
            m63435q1(getString(R$string.picture_empty), R$drawable.picture_icon_no_data);
        }
        m73034D();
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m63403E0(int i10) {
        int i11;
        return i10 != 0 && (i11 = this.f65990Q) > 0 && i11 < i10;
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m63404F0(int i10) {
        this.f65997q.setTag(R$id.view_index_tag, Integer.valueOf(i10));
        LocalMediaFolder localMediaFolderM71909d = this.f65979F.m71909d(i10);
        if (localMediaFolderM71909d == null || localMediaFolderM71909d.getData() == null || localMediaFolderM71909d.getData().size() <= 0) {
            return false;
        }
        this.f65978E.m73881i(localMediaFolderM71909d.getData());
        this.f76515k = localMediaFolderM71909d.getCurrentDataPage();
        this.f76514j = localMediaFolderM71909d.isHasMore();
        this.f65976C.smoothScrollToPosition(0);
        return true;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_selector;
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m63405J0(LocalMedia localMedia) {
        LocalMedia localMediaM73887o = this.f65978E.m73887o(0);
        if (localMediaM73887o != null && localMedia != null) {
            if (localMediaM73887o.getPath().equals(localMedia.getPath())) {
                return true;
            }
            if (C16867a.m84261e(localMedia.getPath()) && C16867a.m84261e(localMediaM73887o.getPath()) && !TextUtils.isEmpty(localMedia.getPath()) && !TextUtils.isEmpty(localMediaM73887o.getPath()) && localMedia.getPath().substring(localMedia.getPath().lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1).equals(localMediaM73887o.getPath().substring(localMediaM73887o.getPath().lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m63406N0(boolean z10) {
        if (z10) {
            m63399A0(0);
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        int iM70491b = C13117c.m70491b(m73037G(), R$attr.picture_title_textColor);
        if (iM70491b != 0) {
            this.f65997q.setTextColor(iM70491b);
        }
        int iM70491b2 = C13117c.m70491b(m73037G(), R$attr.picture_right_textColor);
        if (iM70491b2 != 0) {
            this.f65998r.setTextColor(iM70491b2);
        }
        int iM70491b3 = C13117c.m70491b(m73037G(), R$attr.picture_container_backgroundColor);
        if (iM70491b3 != 0) {
            this.f76513i.setBackgroundColor(iM70491b3);
        }
        this.f65993m.setImageDrawable(C13117c.m70493d(m73037G(), R$attr.picture_leftBack_icon, R$drawable.picture_icon_back));
        int i10 = this.f76505a.downResId;
        if (i10 != 0) {
            this.f65994n.setImageDrawable(C14715a.m76423d(this, i10));
        } else {
            this.f65994n.setImageDrawable(C13117c.m70493d(m73037G(), R$attr.picture_arrow_down_icon, R$drawable.picture_icon_arrow_down));
        }
        int iM70491b4 = C13117c.m70491b(m73037G(), R$attr.picture_bottom_bg);
        if (iM70491b4 != 0) {
            this.f65977D.setBackgroundColor(iM70491b4);
        }
        ColorStateList colorStateListM70492c = C13117c.m70492c(m73037G(), R$attr.picture_complete_textColor);
        if (colorStateListM70492c != null) {
            this.f65999s.setTextColor(colorStateListM70492c);
        }
        ColorStateList colorStateListM70492c2 = C13117c.m70492c(m73037G(), R$attr.picture_preview_textColor);
        if (colorStateListM70492c2 != null) {
            this.f66002v.setTextColor(colorStateListM70492c2);
        }
        int iM70495f = C13117c.m70495f(m73037G(), R$attr.picture_titleRightArrow_LeftPadding);
        if (iM70495f != 0) {
            ((RelativeLayout.LayoutParams) this.f65994n.getLayoutParams()).leftMargin = iM70495f;
        }
        this.f66001u.setBackground(C13117c.m70493d(m73037G(), R$attr.picture_num_style, R$drawable.picture_num_oval));
        int iM70495f2 = C13117c.m70495f(m73037G(), R$attr.picture_titleBar_height);
        if (iM70495f2 > 0) {
            this.f65995o.getLayoutParams().height = iM70495f2;
        }
        if (this.f76505a.isOriginalControl) {
            this.f65986M.setButtonDrawable(C13117c.m70493d(m73037G(), R$attr.picture_original_check_style, R$drawable.picture_original_wechat_checkbox));
            int iM70491b5 = C13117c.m70491b(m73037G(), R$attr.picture_original_text_color);
            if (iM70491b5 != 0) {
                this.f65986M.setTextColor(iM70491b5);
            }
        }
        this.f65995o.setBackgroundColor(this.f76508d);
        this.f65978E.m73882j(this.f76511g);
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f76513i = findViewById(R$id.container);
        this.f65995o = findViewById(R$id.titleBar);
        this.f65993m = (ImageView) findViewById(R$id.pictureLeftBack);
        this.f65997q = (TextView) findViewById(R$id.picture_title);
        this.f65998r = (TextView) findViewById(R$id.picture_right);
        this.f65999s = (TextView) findViewById(R$id.picture_tv_ok);
        this.f65986M = (CheckBox) findViewById(R$id.cb_original);
        this.f65994n = (ImageView) findViewById(R$id.ivArrow);
        this.f65996p = findViewById(R$id.viewClickMask);
        this.f66002v = (TextView) findViewById(R$id.picture_id_preview);
        this.f66001u = (TextView) findViewById(R$id.tv_media_num);
        this.f65976C = (RecyclerPreloadView) findViewById(R$id.picture_recycler);
        this.f65977D = (RelativeLayout) findViewById(R$id.select_bar_layout);
        this.f66000t = (TextView) findViewById(R$id.tv_empty);
        m63406N0(this.f76507c);
        if (!this.f76507c) {
            this.f65980G = AnimationUtils.loadAnimation(this, R$anim.picture_anim_modal_in);
        }
        this.f66002v.setOnClickListener(this);
        if (this.f76505a.isAutomaticTitleRecyclerTop) {
            this.f65995o.setOnClickListener(this);
        }
        this.f66002v.setVisibility((this.f76505a.chooseMode == C16867a.m84271o() || !this.f76505a.enablePreview) ? 8 : 0);
        RelativeLayout relativeLayout = this.f65977D;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        relativeLayout.setVisibility((pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.isSingleDirectReturn) ? 8 : 0);
        this.f65993m.setOnClickListener(this);
        this.f65998r.setOnClickListener(this);
        this.f65999s.setOnClickListener(this);
        this.f65996p.setOnClickListener(this);
        this.f66001u.setOnClickListener(this);
        this.f65997q.setOnClickListener(this);
        this.f65994n.setOnClickListener(this);
        this.f65997q.setText(getString(this.f76505a.chooseMode == C16867a.m84271o() ? R$string.picture_all_audio : R$string.picture_camera_roll));
        this.f65997q.setTag(R$id.view_tag, -1);
        C13388b c13388b = new C13388b(this);
        this.f65979F = c13388b;
        c13388b.m71914i(this.f65994n);
        this.f65979F.m71915j(this);
        RecyclerPreloadView recyclerPreloadView = this.f65976C;
        int i10 = this.f76505a.imageSpanCount;
        if (i10 <= 0) {
            i10 = 4;
        }
        recyclerPreloadView.addItemDecoration(new C17464a(i10, C13125k.m70562a(this, 2.0f), false));
        RecyclerPreloadView recyclerPreloadView2 = this.f65976C;
        Context contextM73037G = m73037G();
        int i11 = this.f76505a.imageSpanCount;
        recyclerPreloadView2.setLayoutManager(new GridLayoutManager(contextM73037G, i11 > 0 ? i11 : 4));
        boolean z10 = this.f76505a.isPageStrategy;
        RecyclerPreloadView recyclerPreloadView3 = this.f65976C;
        if (z10) {
            recyclerPreloadView3.setReachBottomRow(2);
            this.f65976C.setOnRecyclerViewPreloadListener(this);
        } else {
            recyclerPreloadView3.setHasFixedSize(true);
        }
        RecyclerView.AbstractC1131m itemAnimator = this.f65976C.getItemAnimator();
        if (itemAnimator != null) {
            ((AbstractC1154b0) itemAnimator).m6164R(false);
            this.f65976C.setItemAnimator(null);
        }
        m63417a1();
        this.f66000t.setText(this.f76505a.chooseMode == C16867a.m84271o() ? getString(R$string.picture_audio_empty) : getString(R$string.picture_empty));
        C13127m.m70574g(this.f66000t, this.f76505a.chooseMode);
        C13997g c13997g = new C13997g(m73037G(), this.f76505a);
        this.f65978E = c13997g;
        c13997g.m73876A(this);
        int i12 = this.f76505a.animationMode;
        if (i12 != 1) {
            RecyclerPreloadView recyclerPreloadView4 = this.f65976C;
            if (i12 != 2) {
                recyclerPreloadView4.setAdapter(this.f65978E);
            } else {
                recyclerPreloadView4.setAdapter(new C14375c(this.f65978E));
            }
        } else {
            this.f65976C.setAdapter(new C14373a(this.f65978E));
        }
        if (this.f76505a.isOriginalControl) {
            this.f65986M.setVisibility(0);
            this.f65986M.setChecked(this.f76505a.isCheckOriginalImage);
            this.f65986M.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fi.a0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    this.f76502a.m63380U0(compoundButton, z11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final /* synthetic */ void m63409S0(final String str, DialogInterface dialogInterface) {
        Handler handler = this.f76512h;
        if (handler != null) {
            handler.removeCallbacks(this.f65992S);
        }
        new Handler().postDelayed(new Runnable() { // from class: fi.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f76534a.m63408R0(str);
            }
        }, 30L);
        try {
            DialogC17700b dialogC17700b = this.f65985L;
            if (dialogC17700b == null || !dialogC17700b.isShowing()) {
                return;
            }
            this.f65985L.dismiss();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final /* synthetic */ void m63410T0(List list, int i10, boolean z10) {
        if (isFinishing()) {
            return;
        }
        m73034D();
        if (this.f65978E != null) {
            this.f76514j = true;
            if (z10 && list.size() == 0) {
                mo63426i();
                return;
            }
            int iM73890r = this.f65978E.m73890r();
            int size = list.size();
            int i11 = this.f65987N + iM73890r;
            this.f65987N = i11;
            if (size >= iM73890r) {
                if (iM73890r <= 0 || iM73890r >= size || i11 == size) {
                    this.f65978E.m73881i(list);
                } else {
                    boolean zM63405J0 = m63405J0((LocalMedia) list.get(0));
                    C13997g c13997g = this.f65978E;
                    if (zM63405J0) {
                        c13997g.m73881i(list);
                    } else {
                        c13997g.m73886n().addAll(list);
                    }
                }
            }
            if (this.f65978E.m73891s()) {
                m63435q1(getString(R$string.picture_empty), R$drawable.picture_icon_no_data);
            } else {
                m63450z0();
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final /* synthetic */ void m63411V0(long j10, List list, int i10, boolean z10) {
        if (isFinishing()) {
            return;
        }
        this.f76514j = z10;
        if (!z10) {
            if (this.f65978E.m73891s()) {
                m63435q1(getString(j10 == -1 ? R$string.picture_empty : R$string.picture_data_null), R$drawable.picture_icon_no_data);
                return;
            }
            return;
        }
        m63450z0();
        int size = list.size();
        if (size > 0) {
            int iM73890r = this.f65978E.m73890r();
            this.f65978E.m73886n().addAll(list);
            this.f65978E.notifyItemRangeChanged(iM73890r, this.f65978E.getItemCount());
        } else {
            mo63426i();
        }
        if (size < 10) {
            RecyclerPreloadView recyclerPreloadView = this.f65976C;
            recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.f65976C.getScrollY());
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final /* synthetic */ void m63412W0(List list, int i10, boolean z10) {
        this.f76514j = z10;
        if (isFinishing()) {
            return;
        }
        if (list.size() == 0) {
            this.f65978E.m73884l();
        }
        this.f65978E.m73881i(list);
        this.f65976C.onScrolled(0, 0);
        this.f65976C.smoothScrollToPosition(0);
        m73034D();
    }

    /* JADX INFO: renamed from: X0 */
    public final /* synthetic */ void m63413X0(List list, int i10, boolean z10) {
        if (isFinishing()) {
            return;
        }
        this.f76514j = true;
        m63401B0(list);
        m63451z1();
    }

    /* JADX INFO: renamed from: Y0 */
    public final /* synthetic */ void m63414Y0(DialogC17700b dialogC17700b, boolean z10, View view) {
        if (!isFinishing()) {
            dialogC17700b.dismiss();
        }
        if (z10) {
            return;
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        m73035E();
    }

    /* JADX INFO: renamed from: Z0 */
    public final /* synthetic */ void m63415Z0(DialogC17700b dialogC17700b, View view) {
        if (!isFinishing()) {
            dialogC17700b.dismiss();
        }
        C21254a.m99095c(m73037G());
        this.f65988O = true;
    }

    @Override // vi.InterfaceC19521f
    /* JADX INFO: renamed from: a */
    public void mo63416a(View view, int i10) {
        if (i10 == 0) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            m73052b0();
        } else {
            if (i10 != 1) {
                return;
            }
            C1608b c1608b2 = PictureSelectionConfig.uiStyle;
            m73054d0();
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m63417a1() {
        m63432n1();
    }

    /* JADX INFO: renamed from: c1 */
    public final void m63418c1(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolder;
        try {
            boolean zM71912g = this.f65979F.m71912g();
            int imageNum = this.f65979F.m71909d(0) != null ? this.f65979F.m71909d(0).getImageNum() : 0;
            C13388b c13388b = this.f65979F;
            if (zM71912g) {
                m73033C(c13388b.m71910e());
                localMediaFolder = this.f65979F.m71910e().size() > 0 ? this.f65979F.m71910e().get(0) : null;
                if (localMediaFolder == null) {
                    localMediaFolder = new LocalMediaFolder();
                    this.f65979F.m71910e().add(0, localMediaFolder);
                }
            } else {
                localMediaFolder = c13388b.m71910e().get(0);
            }
            localMediaFolder.setFirstImagePath(localMedia.getPath());
            localMediaFolder.setData(this.f65978E.m73886n());
            localMediaFolder.setBucketId(-1L);
            localMediaFolder.setImageNum(m63403E0(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
            LocalMediaFolder localMediaFolderM73038H = m73038H(localMedia.getPath(), localMedia.getRealPath(), this.f65979F.m71910e());
            if (localMediaFolderM73038H != null) {
                localMediaFolderM73038H.setImageNum(m63403E0(imageNum) ? localMediaFolderM73038H.getImageNum() : localMediaFolderM73038H.getImageNum() + 1);
                if (!m63403E0(imageNum)) {
                    localMediaFolderM73038H.getData().add(0, localMedia);
                }
                localMediaFolderM73038H.setBucketId(localMedia.getBucketId());
                localMediaFolderM73038H.setFirstImagePath(this.f76505a.cameraPath);
            }
            C13388b c13388b2 = this.f65979F;
            c13388b2.m71908c(c13388b2.m71910e());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m63420d1(LocalMedia localMedia) {
        if (localMedia == null) {
            return;
        }
        int size = this.f65979F.m71910e().size();
        LocalMediaFolder localMediaFolder = size > 0 ? this.f65979F.m71910e().get(0) : new LocalMediaFolder();
        if (localMediaFolder != null) {
            int imageNum = localMediaFolder.getImageNum();
            localMediaFolder.setFirstImagePath(localMedia.getPath());
            localMediaFolder.setImageNum(m63403E0(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
            if (size == 0) {
                localMediaFolder.setName(getString(this.f76505a.chooseMode == C16867a.m84271o() ? R$string.picture_all_audio : R$string.picture_camera_roll));
                localMediaFolder.setOfAllType(this.f76505a.chooseMode);
                localMediaFolder.setCameraFolder(true);
                localMediaFolder.setChecked(true);
                localMediaFolder.setBucketId(-1L);
                this.f65979F.m71910e().add(0, localMediaFolder);
                LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                localMediaFolder2.setName(localMedia.getParentFolderName());
                localMediaFolder2.setImageNum(m63403E0(imageNum) ? localMediaFolder2.getImageNum() : localMediaFolder2.getImageNum() + 1);
                localMediaFolder2.setFirstImagePath(localMedia.getPath());
                localMediaFolder2.setBucketId(localMedia.getBucketId());
                this.f65979F.m71910e().add(this.f65979F.m71910e().size(), localMediaFolder2);
            } else {
                String str = (C13126l.m70566a() && C16867a.m84266j(localMedia.getMimeType())) ? Environment.DIRECTORY_MOVIES : "Camera";
                for (int i10 = 0; i10 < size; i10++) {
                    LocalMediaFolder localMediaFolder3 = this.f65979F.m71910e().get(i10);
                    if (!TextUtils.isEmpty(localMediaFolder3.getName()) && localMediaFolder3.getName().startsWith(str)) {
                        localMedia.setBucketId(localMediaFolder3.getBucketId());
                        localMediaFolder3.setFirstImagePath(this.f76505a.cameraPath);
                        localMediaFolder3.setImageNum(m63403E0(imageNum) ? localMediaFolder3.getImageNum() : localMediaFolder3.getImageNum() + 1);
                        if (localMediaFolder3.getData() != null && localMediaFolder3.getData().size() > 0) {
                            localMediaFolder3.getData().add(0, localMedia);
                        }
                    }
                }
                LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                localMediaFolder4.setName(localMedia.getParentFolderName());
                localMediaFolder4.setImageNum(m63403E0(imageNum) ? localMediaFolder4.getImageNum() : localMediaFolder4.getImageNum() + 1);
                localMediaFolder4.setFirstImagePath(localMedia.getPath());
                localMediaFolder4.setBucketId(localMedia.getBucketId());
                this.f65979F.m71910e().add(localMediaFolder4);
                m73051a0(this.f65979F.m71910e());
            }
            C13388b c13388b = this.f65979F;
            c13388b.m71908c(c13388b.m71910e());
        }
    }

    /* JADX INFO: renamed from: e1 */
    public void m63421e1(Intent intent) {
        List<CutInfo> listM66680c;
        if (intent == null || (listM66680c = C12158b.m66680c(intent)) == null || listM66680c.size() == 0) {
            return;
        }
        int size = listM66680c.size();
        boolean zM70566a = C13126l.m70566a();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList");
        if (parcelableArrayListExtra != null) {
            this.f65978E.m73882j(parcelableArrayListExtra);
            this.f65978E.notifyDataSetChanged();
        }
        C13997g c13997g = this.f65978E;
        int i10 = 0;
        if ((c13997g != null ? c13997g.m73888p().size() : 0) == size) {
            List<LocalMedia> listM73888p = this.f65978E.m73888p();
            while (i10 < size) {
                CutInfo cutInfo = listM66680c.get(i10);
                LocalMedia localMedia = listM73888p.get(i10);
                localMedia.setCut(!TextUtils.isEmpty(cutInfo.getCutPath()));
                localMedia.setPath(cutInfo.getPath());
                localMedia.setMimeType(cutInfo.getMimeType());
                localMedia.setCutPath(cutInfo.getCutPath());
                localMedia.setWidth(cutInfo.getImageWidth());
                localMedia.setHeight(cutInfo.getImageHeight());
                localMedia.setAndroidQToPath(zM70566a ? cutInfo.getCutPath() : localMedia.getAndroidQToPath());
                localMedia.setSize(!TextUtils.isEmpty(cutInfo.getCutPath()) ? new File(cutInfo.getCutPath()).length() : localMedia.getSize());
                i10++;
            }
            m73040K(listM73888p);
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i10 < size) {
            CutInfo cutInfo2 = listM66680c.get(i10);
            LocalMedia localMedia2 = new LocalMedia();
            localMedia2.setId(cutInfo2.getId());
            localMedia2.setCut(!TextUtils.isEmpty(cutInfo2.getCutPath()));
            localMedia2.setPath(cutInfo2.getPath());
            localMedia2.setCutPath(cutInfo2.getCutPath());
            localMedia2.setMimeType(cutInfo2.getMimeType());
            localMedia2.setWidth(cutInfo2.getImageWidth());
            localMedia2.setHeight(cutInfo2.getImageHeight());
            localMedia2.setDuration(cutInfo2.getDuration());
            localMedia2.setChooseModel(this.f76505a.chooseMode);
            localMedia2.setAndroidQToPath(zM70566a ? cutInfo2.getCutPath() : cutInfo2.getAndroidQToPath());
            if (!TextUtils.isEmpty(cutInfo2.getCutPath())) {
                localMedia2.setSize(new File(cutInfo2.getCutPath()).length());
            } else if (C13126l.m70566a() && C16867a.m84261e(cutInfo2.getPath())) {
                localMedia2.setSize(!TextUtils.isEmpty(cutInfo2.getRealPath()) ? new File(cutInfo2.getRealPath()).length() : 0L);
            } else {
                localMedia2.setSize(new File(cutInfo2.getPath()).length());
            }
            arrayList.add(localMedia2);
            i10++;
        }
        m73040K(arrayList);
    }

    @Override // vi.InterfaceC19522g
    /* JADX INFO: renamed from: f */
    public void mo63422f(List<LocalMedia> list) {
        mo63439t0(list);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f1 */
    public final void m63423f1(LocalMedia localMedia) {
        if (this.f65978E != null) {
            if (!m63403E0(this.f65979F.m71909d(0) != null ? this.f65979F.m71909d(0).getImageNum() : 0)) {
                this.f65978E.m73886n().add(0, localMedia);
                this.f65991R++;
            }
            if (m63441u0(localMedia)) {
                if (this.f76505a.selectionMode == 1) {
                    m63446x0(localMedia);
                } else {
                    m63444w0(localMedia);
                }
            }
            this.f65978E.notifyItemInserted(this.f76505a.isCamera ? 1 : 0);
            C13997g c13997g = this.f65978E;
            c13997g.notifyItemRangeChanged(this.f76505a.isCamera ? 1 : 0, c13997g.m73890r());
            if (this.f76505a.isPageStrategy) {
                m63420d1(localMedia);
            } else {
                m63418c1(localMedia);
            }
            this.f66000t.setVisibility((this.f65978E.m73890r() > 0 || this.f76505a.isSingleDirectReturn) ? 8 : 0);
            if (this.f65979F.m71909d(0) != null) {
                this.f65997q.setTag(R$id.view_count_tag, Integer.valueOf(this.f65979F.m71909d(0).getImageNum()));
            }
            this.f65990Q = 0;
        }
    }

    /* JADX INFO: renamed from: g1 */
    public void mo63424g1(List<LocalMedia> list) {
    }

    @Override // vi.InterfaceC19522g
    /* JADX INFO: renamed from: h */
    public void mo63425h() {
        if (C21254a.m99093a(this, Permission.CAMERA)) {
            m63443v1();
        } else {
            C21254a.m99096d(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    @Override // vi.InterfaceC19524i
    /* JADX INFO: renamed from: i */
    public void mo63426i() {
        m63381b1();
    }

    @Override // vi.InterfaceC19522g
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public void mo63419d(LocalMedia localMedia, int i10) {
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.selectionMode != 1 || !pictureSelectionConfig.isSingleDirectReturn) {
            m63447x1(this.f65978E.m73886n(), i10);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localMedia);
        if (!this.f76505a.enableCrop || !C16867a.m84265i(localMedia.getMimeType()) || this.f76505a.isCheckOriginalImage) {
            m73040K(arrayList);
        } else {
            this.f65978E.m73882j(arrayList);
            C19718a.m94225b(this, localMedia.getPath(), localMedia.getMimeType());
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m63428j1() {
        List<LocalMedia> listM73888p = this.f65978E.m73888p();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int size = listM73888p.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(listM73888p.get(i10));
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("previewSelectList", arrayList);
        bundle.putParcelableArrayList("selectList", (ArrayList) listM73888p);
        bundle.putBoolean("bottom_preview", true);
        bundle.putBoolean("isOriginal", this.f76505a.isCheckOriginalImage);
        bundle.putBoolean("isShowCamera", this.f65978E.m73893u());
        bundle.putString("currentDirectory", this.f65997q.getText().toString());
        Context contextM73037G = m73037G();
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        C13121g.m70504a(contextM73037G, pictureSelectionConfig.isWeChatStyle, bundle, pictureSelectionConfig.selectionMode == 1 ? 69 : 609);
        overridePendingTransition(PictureSelectionConfig.windowAnimationStyle.activityPreviewEnterAnimation, R$anim.picture_anim_fade_in);
    }

    @Override // vi.InterfaceC19516a
    /* JADX INFO: renamed from: k */
    public void mo63429k(int i10, boolean z10, long j10, String str, List<LocalMedia> list) {
        this.f65978E.m73877B(this.f76505a.isCamera && z10);
        this.f65997q.setText(str);
        long jM70579c = C13129o.m70579c(this.f65997q.getTag(R$id.view_tag));
        this.f65997q.setTag(R$id.view_count_tag, Integer.valueOf(this.f65979F.m71909d(i10) != null ? this.f65979F.m71909d(i10).getImageNum() : 0));
        if (!this.f76505a.isPageStrategy) {
            this.f65978E.m73881i(list);
            this.f65976C.smoothScrollToPosition(0);
        } else if (jM70579c != j10) {
            m63434p1();
            if (!m63404F0(i10)) {
                this.f76515k = 1;
                m73049Y();
                C20200d.m95506u(m73037G()).m95511H(j10, this.f76515k, new InterfaceC19523h() { // from class: fi.f0
                    @Override // vi.InterfaceC19523h
                    /* JADX INFO: renamed from: a */
                    public final void mo73027a(List list2, int i11, boolean z11) {
                        this.f76532a.m63412W0(list2, i11, z11);
                    }
                });
            }
        }
        this.f65997q.setTag(R$id.view_tag, Long.valueOf(j10));
        this.f65979F.dismiss();
    }

    /* JADX INFO: renamed from: l1 */
    public void m63430l1() {
        try {
            MediaPlayer mediaPlayer = this.f65982I;
            if (mediaPlayer != null) {
                boolean zIsPlaying = mediaPlayer.isPlaying();
                MediaPlayer mediaPlayer2 = this.f65982I;
                if (zIsPlaying) {
                    mediaPlayer2.pause();
                } else {
                    mediaPlayer2.start();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m63431m1(Intent intent) {
        if (intent == null) {
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isOriginalControl) {
            pictureSelectionConfig.isCheckOriginalImage = intent.getBooleanExtra("isOriginal", pictureSelectionConfig.isCheckOriginalImage);
            this.f65986M.setChecked(this.f76505a.isCheckOriginalImage);
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList");
        if (this.f65978E == null || parcelableArrayListExtra == null) {
            return;
        }
        if (intent.getBooleanExtra("isCompleteOrSelected", false)) {
            mo63424g1(parcelableArrayListExtra);
            if (this.f76505a.isWithVideoImage) {
                int size = parcelableArrayListExtra.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (C16867a.m84265i(parcelableArrayListExtra.get(i10).getMimeType())) {
                        PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
                        if (!pictureSelectionConfig2.isCompress || pictureSelectionConfig2.isCheckOriginalImage) {
                            break;
                        } else {
                            m73031A(parcelableArrayListExtra);
                        }
                    }
                }
                m73045U(parcelableArrayListExtra);
            } else {
                String mimeType = parcelableArrayListExtra.size() > 0 ? parcelableArrayListExtra.get(0).getMimeType() : "";
                if (this.f76505a.isCompress && C16867a.m84265i(mimeType) && !this.f76505a.isCheckOriginalImage) {
                    m73031A(parcelableArrayListExtra);
                } else {
                    m73045U(parcelableArrayListExtra);
                }
            }
        } else {
            this.f65981H = true;
        }
        this.f65978E.m73882j(parcelableArrayListExtra);
        this.f65978E.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: n1 */
    public void m63432n1() {
        m73049Y();
        if (this.f76505a.isPageStrategy) {
            C20200d.m95506u(m73037G()).m95508E(new InterfaceC19523h() { // from class: fi.x
                @Override // vi.InterfaceC19523h
                /* JADX INFO: renamed from: a */
                public final void mo73027a(List list, int i10, boolean z10) {
                    this.f76566a.m63413X0(list, i10, z10);
                }
            });
        } else {
            C2199a.m9315h(new C11584a());
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m63433o1(boolean z10, List<LocalMedia> list) {
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia == null) {
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (!pictureSelectionConfig.enableCrop || !z10) {
            if (pictureSelectionConfig.isCompress && z10) {
                m73031A(list);
                return;
            } else {
                m73045U(list);
                return;
            }
        }
        if (pictureSelectionConfig.selectionMode == 1) {
            pictureSelectionConfig.originalPath = localMedia.getPath();
            C19718a.m94225b(this, this.f76505a.originalPath, localMedia.getMimeType());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMedia localMedia2 = list.get(i10);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.getId());
                cutInfo.setPath(localMedia2.getPath());
                cutInfo.setImageWidth(localMedia2.getWidth());
                cutInfo.setImageHeight(localMedia2.getHeight());
                cutInfo.setMimeType(localMedia2.getMimeType());
                cutInfo.setDuration(localMedia2.getDuration());
                cutInfo.setRealPath(localMedia2.getRealPath());
                arrayList.add(cutInfo);
            }
        }
        C19718a.m94226c(this, arrayList);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Throwable th2;
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1) {
            if (i11 == 0) {
                m63431m1(intent);
                return;
            } else {
                if (i11 != 96 || intent == null || (th2 = (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error")) == null) {
                    return;
                }
                C13128n.m70576b(m73037G(), th2.getMessage());
                return;
            }
        }
        if (i10 == 69) {
            m63397s1(intent);
            return;
        }
        if (i10 == 166) {
            if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList")) == null || parcelableArrayListExtra.size() <= 0) {
                return;
            }
            m73045U(parcelableArrayListExtra);
            return;
        }
        if (i10 == 609) {
            m63421e1(intent);
        } else {
            if (i10 != 909) {
                return;
            }
            m63398v0(intent);
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        super.m63284t0();
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        m73035E();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.pictureLeftBack || id2 == R$id.picture_right) {
            C13388b c13388b = this.f65979F;
            if (c13388b == null || !c13388b.isShowing()) {
                m63284t0();
                return;
            } else {
                this.f65979F.dismiss();
                return;
            }
        }
        if (id2 == R$id.picture_title || id2 == R$id.ivArrow || id2 == R$id.viewClickMask) {
            boolean zIsShowing = this.f65979F.isShowing();
            C13388b c13388b2 = this.f65979F;
            if (zIsShowing) {
                c13388b2.dismiss();
                return;
            }
            if (c13388b2.m71912g()) {
                return;
            }
            this.f65979F.showAsDropDown(this.f65995o);
            if (this.f76505a.isSingleDirectReturn) {
                return;
            }
            this.f65979F.m71916k(this.f65978E.m73888p());
            return;
        }
        if (id2 == R$id.picture_id_preview) {
            m63428j1();
            return;
        }
        if (id2 == R$id.picture_tv_ok || id2 == R$id.tv_media_num) {
            m63386h1();
            return;
        }
        if (id2 == R$id.titleBar && this.f76505a.isAutomaticTitleRecyclerTop) {
            if (SystemClock.uptimeMillis() - this.f65989P >= 500) {
                this.f65989P = SystemClock.uptimeMillis();
            } else if (this.f65978E.getItemCount() > 0) {
                this.f65976C.scrollToPosition(0);
            }
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f65990Q = bundle.getInt("all_folder_size");
            this.f65987N = bundle.getInt("oldCurrentListSize", 0);
            List<LocalMedia> listM73096e = C13719w.m73096e(bundle);
            if (listM73096e == null) {
                listM73096e = this.f76511g;
            }
            this.f76511g = listM73096e;
            C13997g c13997g = this.f65978E;
            if (c13997g != null) {
                this.f65981H = true;
                c13997g.m73882j(listM73096e);
            }
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler;
        super.onDestroy();
        Animation animation = this.f65980G;
        if (animation != null) {
            animation.cancel();
            this.f65980G = null;
        }
        if (this.f65982I == null || (handler = this.f76512h) == null) {
            return;
        }
        handler.removeCallbacks(this.f65992S);
        this.f65982I.release();
        this.f65982I = null;
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 != 2) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            m63437r1(true, getString(R$string.picture_camera));
        } else {
            mo63425h();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        CheckBox checkBox;
        super.onResume();
        if (this.f65988O) {
            if (this.f65978E.m73891s()) {
                m63432n1();
            }
            this.f65988O = false;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (!pictureSelectionConfig.isOriginalControl || (checkBox = this.f65986M) == null) {
            return;
        }
        checkBox.setChecked(pictureSelectionConfig.isCheckOriginalImage);
    }

    @Override // fi.AbstractActivityC13690c, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C13997g c13997g = this.f65978E;
        if (c13997g != null) {
            bundle.putInt("oldCurrentListSize", c13997g.m73890r());
            if (this.f65979F.m71910e().size() > 0) {
                bundle.putInt("all_folder_size", this.f65979F.m71909d(0).getImageNum());
            }
            if (this.f65978E.m73888p() != null) {
                C13719w.m73098h(bundle, this.f65978E.m73888p());
            }
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m63434p1() {
        LocalMediaFolder localMediaFolderM71909d = this.f65979F.m71909d(C13129o.m70577a(this.f65997q.getTag(R$id.view_index_tag)));
        localMediaFolderM71909d.setData(this.f65978E.m73886n());
        localMediaFolderM71909d.setCurrentDataPage(this.f76515k);
        localMediaFolderM71909d.setHasMore(this.f76514j);
    }

    /* JADX INFO: renamed from: q1 */
    public final void m63435q1(String str, int i10) {
        if (this.f66000t.getVisibility() == 8 || this.f66000t.getVisibility() == 4) {
            this.f66000t.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i10, 0, 0);
            this.f66000t.setText(str);
            this.f66000t.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m63436r0(final String str) {
        if (isFinishing()) {
            return;
        }
        DialogC17700b dialogC17700b = new DialogC17700b(m73037G(), R$layout.picture_audio_dialog);
        this.f65985L = dialogC17700b;
        if (dialogC17700b.getWindow() != null) {
            this.f65985L.getWindow().setWindowAnimations(R$style.Picture_Theme_Dialog_AudioStyle);
        }
        this.f66006z = (TextView) this.f65985L.findViewById(R$id.tv_musicStatus);
        this.f65975B = (TextView) this.f65985L.findViewById(R$id.tv_musicTime);
        this.f65983J = (SeekBar) this.f65985L.findViewById(R$id.musicSeekBar);
        this.f65974A = (TextView) this.f65985L.findViewById(R$id.tv_musicTotal);
        this.f66003w = (TextView) this.f65985L.findViewById(R$id.tv_PlayPause);
        this.f66004x = (TextView) this.f65985L.findViewById(R$id.tv_Stop);
        this.f66005y = (TextView) this.f65985L.findViewById(R$id.tv_Quit);
        Handler handler = this.f76512h;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: fi.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76524a.m63407Q0(str);
                }
            }, 30L);
        }
        this.f66003w.setOnClickListener(new ViewOnClickListenerC11589f(str));
        this.f66004x.setOnClickListener(new ViewOnClickListenerC11589f(str));
        this.f66005y.setOnClickListener(new ViewOnClickListenerC11589f(str));
        this.f65983J.setOnSeekBarChangeListener(new C11586c());
        this.f65985L.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fi.e0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f76528a.m63409S0(str, dialogInterface);
            }
        });
        Handler handler2 = this.f76512h;
        if (handler2 != null) {
            handler2.post(this.f65992S);
        }
        this.f65985L.show();
    }

    /* JADX INFO: renamed from: r1 */
    public void m63437r1(final boolean z10, String str) {
        if (isFinishing()) {
            return;
        }
        final DialogC17700b dialogC17700b = new DialogC17700b(m73037G(), R$layout.picture_wind_base_dialog);
        dialogC17700b.setCancelable(false);
        dialogC17700b.setCanceledOnTouchOutside(false);
        Button button = (Button) dialogC17700b.findViewById(R$id.btn_cancel);
        Button button2 = (Button) dialogC17700b.findViewById(R$id.btn_commit);
        button2.setText(getString(R$string.picture_go_setting));
        TextView textView = (TextView) dialogC17700b.findViewById(R$id.tvTitle);
        TextView textView2 = (TextView) dialogC17700b.findViewById(R$id.tv_content);
        textView.setText(getString(R$string.picture_prompt));
        textView2.setText(str);
        button.setOnClickListener(new View.OnClickListener() { // from class: fi.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76567a.m63414Y0(dialogC17700b, z10, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: fi.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76570a.m63415Z0(dialogC17700b, view);
            }
        });
        dialogC17700b.show();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m63438s0(boolean z10, List<LocalMedia> list) {
        int i10 = 0;
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia == null) {
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (!pictureSelectionConfig.enableCrop) {
            if (!pictureSelectionConfig.isCompress) {
                m73045U(list);
                return;
            }
            int size = list.size();
            while (i10 < size) {
                if (C16867a.m84265i(list.get(i10).getMimeType())) {
                    m73031A(list);
                    return;
                }
                i10++;
            }
            m73045U(list);
            return;
        }
        if (pictureSelectionConfig.selectionMode == 1 && z10) {
            pictureSelectionConfig.originalPath = localMedia.getPath();
            C19718a.m94225b(this, this.f76505a.originalPath, localMedia.getMimeType());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size2 = list.size();
        int i11 = 0;
        while (i10 < size2) {
            LocalMedia localMedia2 = list.get(i10);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                if (C16867a.m84265i(localMedia2.getMimeType())) {
                    i11++;
                }
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.getId());
                cutInfo.setPath(localMedia2.getPath());
                cutInfo.setImageWidth(localMedia2.getWidth());
                cutInfo.setImageHeight(localMedia2.getHeight());
                cutInfo.setMimeType(localMedia2.getMimeType());
                cutInfo.setDuration(localMedia2.getDuration());
                cutInfo.setRealPath(localMedia2.getRealPath());
                arrayList.add(cutInfo);
            }
            i10++;
        }
        if (i11 <= 0) {
            m73045U(list);
        } else {
            C19718a.m94226c(this, arrayList);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void mo63439t0(List<LocalMedia> list) {
        int size = list.size();
        TextView textView = this.f65999s;
        if (size == 0) {
            textView.setEnabled(this.f76505a.returnEmpty);
            this.f65999s.setSelected(false);
            this.f66002v.setEnabled(false);
            this.f66002v.setSelected(false);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            if (this.f76507c) {
                m63399A0(list.size());
                return;
            } else {
                this.f66001u.setVisibility(4);
                this.f65999s.setText(getString(R$string.picture_please_select));
                return;
            }
        }
        textView.setEnabled(true);
        this.f65999s.setSelected(true);
        this.f66002v.setEnabled(true);
        this.f66002v.setSelected(true);
        C1608b c1608b2 = PictureSelectionConfig.uiStyle;
        if (this.f76507c) {
            m63399A0(list.size());
            return;
        }
        if (!this.f65981H) {
            this.f66001u.startAnimation(this.f65980G);
        }
        this.f66001u.setVisibility(0);
        this.f66001u.setText(String.valueOf(list.size()));
        this.f65999s.setText(getString(R$string.picture_completed));
        this.f65981H = false;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m63440t1(String str) {
        boolean zM84265i = C16867a.m84265i(str);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.enableCrop && zM84265i) {
            String str2 = pictureSelectionConfig.cameraPath;
            pictureSelectionConfig.originalPath = str2;
            C19718a.m94225b(this, str2, str);
        } else if (pictureSelectionConfig.isCompress && zM84265i) {
            m73031A(this.f65978E.m73888p());
        } else {
            m73045U(this.f65978E.m73888p());
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m63441u0(LocalMedia localMedia) {
        if (!C16867a.m84266j(localMedia.getMimeType())) {
            return true;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        int i10 = pictureSelectionConfig.videoMinSecond;
        if (i10 > 0 && pictureSelectionConfig.videoMaxSecond > 0) {
            if (localMedia.getDuration() >= this.f76505a.videoMinSecond && localMedia.getDuration() <= this.f76505a.videoMaxSecond) {
                return true;
            }
            m73050Z(getString(R$string.picture_choose_limit_seconds, Integer.valueOf(this.f76505a.videoMinSecond / 1000), Integer.valueOf(this.f76505a.videoMaxSecond / 1000)));
            return false;
        }
        if (i10 > 0) {
            long duration = localMedia.getDuration();
            int i11 = this.f76505a.videoMinSecond;
            if (duration >= i11) {
                return true;
            }
            m73050Z(getString(R$string.picture_choose_min_seconds, Integer.valueOf(i11 / 1000)));
            return false;
        }
        if (pictureSelectionConfig.videoMaxSecond <= 0) {
            return true;
        }
        long duration2 = localMedia.getDuration();
        int i12 = this.f76505a.videoMaxSecond;
        if (duration2 <= i12) {
            return true;
        }
        m73050Z(getString(R$string.picture_choose_max_seconds, Integer.valueOf(i12 / 1000)));
        return false;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m63442u1() {
        List<LocalMedia> listM73888p = this.f65978E.m73888p();
        if (listM73888p == null || listM73888p.size() <= 0) {
            return;
        }
        int position = listM73888p.get(0).getPosition();
        listM73888p.clear();
        this.f65978E.notifyItemChanged(position);
    }

    /* JADX INFO: renamed from: v1 */
    public void m63443v1() {
        if (C13120f.m70503a()) {
            return;
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isUseCustomCamera) {
            m63445w1();
            return;
        }
        int i10 = pictureSelectionConfig.chooseMode;
        if (i10 == 0) {
            ViewOnClickListenerC17699a viewOnClickListenerC17699aM86317l = ViewOnClickListenerC17699a.m86317l();
            viewOnClickListenerC17699aM86317l.m86319m(this);
            viewOnClickListenerC17699aM86317l.show(getSupportFragmentManager(), "PhotoItemSelectedDialog");
        } else if (i10 == 1) {
            m73052b0();
        } else if (i10 == 2) {
            m73054d0();
        } else {
            if (i10 != 3) {
                return;
            }
            m73053c0();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m63444w0(LocalMedia localMedia) {
        int i10;
        List<LocalMedia> listM73888p = this.f65978E.m73888p();
        int size = listM73888p.size();
        String mimeType = size > 0 ? listM73888p.get(0).getMimeType() : "";
        boolean zM84268l = C16867a.m84268l(mimeType, localMedia.getMimeType());
        if (!this.f76505a.isWithVideoImage) {
            if (!C16867a.m84266j(mimeType) || (i10 = this.f76505a.maxVideoSelectNum) <= 0) {
                if (size >= this.f76505a.maxSelectNum) {
                    m73050Z(C13127m.m70569b(m73037G(), mimeType, this.f76505a.maxSelectNum));
                    return;
                } else {
                    if (zM84268l || size == 0) {
                        listM73888p.add(0, localMedia);
                        this.f65978E.m73882j(listM73888p);
                        return;
                    }
                    return;
                }
            }
            if (size >= i10) {
                m73050Z(C13127m.m70569b(m73037G(), mimeType, this.f76505a.maxVideoSelectNum));
                return;
            } else {
                if ((zM84268l || size == 0) && listM73888p.size() < this.f76505a.maxVideoSelectNum) {
                    listM73888p.add(0, localMedia);
                    this.f65978E.m73882j(listM73888p);
                    return;
                }
                return;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            if (C16867a.m84266j(listM73888p.get(i12).getMimeType())) {
                i11++;
            }
        }
        if (!C16867a.m84266j(localMedia.getMimeType())) {
            if (listM73888p.size() >= this.f76505a.maxSelectNum) {
                m73050Z(C13127m.m70569b(m73037G(), localMedia.getMimeType(), this.f76505a.maxSelectNum));
                return;
            } else {
                listM73888p.add(0, localMedia);
                this.f65978E.m73882j(listM73888p);
                return;
            }
        }
        int i13 = this.f76505a.maxVideoSelectNum;
        if (i13 <= 0) {
            m73050Z(getString(R$string.picture_rule));
        } else if (i11 >= i13) {
            m73050Z(getString(R$string.picture_message_max_num, Integer.valueOf(i13)));
        } else {
            listM73888p.add(0, localMedia);
            this.f65978E.m73882j(listM73888p);
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final void m63445w1() {
        startActivityForResult(new Intent(this, (Class<?>) PictureCustomCameraActivity.class), 909);
        overridePendingTransition(PictureSelectionConfig.windowAnimationStyle.activityEnterAnimation, R$anim.picture_anim_fade_in);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m63446x0(LocalMedia localMedia) {
        boolean z10 = this.f76505a.isSingleDirectReturn;
        C13997g c13997g = this.f65978E;
        if (z10) {
            List<LocalMedia> listM73888p = c13997g.m73888p();
            listM73888p.add(localMedia);
            this.f65978E.m73882j(listM73888p);
            m63440t1(localMedia.getMimeType());
            return;
        }
        List<LocalMedia> listM73888p2 = c13997g.m73888p();
        if (C16867a.m84268l(listM73888p2.size() > 0 ? listM73888p2.get(0).getMimeType() : "", localMedia.getMimeType()) || listM73888p2.size() == 0) {
            m63442u1();
            listM73888p2.add(localMedia);
            this.f65978E.m73882j(listM73888p2);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public void m63447x1(List<LocalMedia> list, int i10) {
        LocalMedia localMedia = list.get(i10);
        String mimeType = localMedia.getMimeType();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        if (C16867a.m84266j(mimeType)) {
            PictureSelectionConfig pictureSelectionConfig = this.f76505a;
            if (pictureSelectionConfig.selectionMode == 1 && !pictureSelectionConfig.enPreviewVideo) {
                arrayList.add(localMedia);
                m73045U(arrayList);
                return;
            } else {
                C1608b c1608b = PictureSelectionConfig.uiStyle;
                bundle.putParcelable("mediaKey", localMedia);
                C13121g.m70505b(m73037G(), bundle, Command.CMD_SPORTS_INFO_STATUS_SYNC);
                return;
            }
        }
        if (C16867a.m84263g(mimeType)) {
            if (this.f76505a.selectionMode != 1) {
                m63436r0(localMedia.getPath());
                return;
            } else {
                arrayList.add(localMedia);
                m73045U(arrayList);
                return;
            }
        }
        C1608b c1608b2 = PictureSelectionConfig.uiStyle;
        List<LocalMedia> listM73888p = this.f65978E.m73888p();
        C20687a.m97279b().m97282d(new ArrayList(list));
        bundle.putParcelableArrayList("selectList", (ArrayList) listM73888p);
        bundle.putInt("position", i10);
        bundle.putBoolean("isOriginal", this.f76505a.isCheckOriginalImage);
        bundle.putBoolean("isShowCamera", this.f65978E.m73893u());
        bundle.putLong("bucket_id", C13129o.m70579c(this.f65997q.getTag(R$id.view_tag)));
        bundle.putInt("page", this.f76515k);
        bundle.putParcelable("PictureSelectorConfig", this.f76505a);
        bundle.putInt("count", C13129o.m70577a(this.f65997q.getTag(R$id.view_count_tag)));
        bundle.putString("currentDirectory", this.f65997q.getText().toString());
        Context contextM73037G = m73037G();
        PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
        C13121g.m70504a(contextM73037G, pictureSelectionConfig2.isWeChatStyle, bundle, pictureSelectionConfig2.selectionMode == 1 ? 69 : 609);
        overridePendingTransition(PictureSelectionConfig.windowAnimationStyle.activityPreviewEnterAnimation, R$anim.picture_anim_fade_in);
    }

    /* JADX INFO: renamed from: y0 */
    public final int m63448y0() {
        if (C13129o.m70577a(this.f65997q.getTag(R$id.view_tag)) != -1) {
            return this.f76505a.pageSize;
        }
        int i10 = this.f65991R;
        int i11 = this.f76505a.pageSize;
        if (i10 > 0) {
            i11 -= i10;
        }
        this.f65991R = 0;
        return i11;
    }

    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public void m63408R0(String str) {
        MediaPlayer mediaPlayer = this.f65982I;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.f65982I.reset();
                this.f65982I.setDataSource(str);
                this.f65982I.prepare();
                this.f65982I.seekTo(0);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m63450z0() {
        if (this.f66000t.getVisibility() == 0) {
            this.f66000t.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public final void m63451z1() {
        if (this.f76505a.chooseMode == C16867a.m84270n()) {
            C2199a.m9315h(new C11585b());
        }
    }
}
