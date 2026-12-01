package p309ej;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$attr;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13116b;
import dj.C13117c;
import dj.C13125k;
import gi.C13992b;
import java.util.List;
import p402j1.C14715a;
import vi.InterfaceC19516a;

/* JADX INFO: renamed from: ej.b */
/* JADX INFO: loaded from: classes2.dex */
public class C13388b extends PopupWindow {

    /* JADX INFO: renamed from: a */
    public Context f75283a;

    /* JADX INFO: renamed from: b */
    public View f75284b;

    /* JADX INFO: renamed from: c */
    public RecyclerView f75285c;

    /* JADX INFO: renamed from: d */
    public C13992b f75286d;

    /* JADX INFO: renamed from: e */
    public boolean f75287e = false;

    /* JADX INFO: renamed from: f */
    public ImageView f75288f;

    /* JADX INFO: renamed from: g */
    public Drawable f75289g;

    /* JADX INFO: renamed from: h */
    public Drawable f75290h;

    /* JADX INFO: renamed from: i */
    public int f75291i;

    /* JADX INFO: renamed from: j */
    public PictureSelectionConfig f75292j;

    /* JADX INFO: renamed from: k */
    public int f75293k;

    /* JADX INFO: renamed from: l */
    public View f75294l;

    public C13388b(Context context) {
        this.f75283a = context;
        PictureSelectionConfig pictureSelectionConfig = PictureSelectionConfig.getInstance();
        this.f75292j = pictureSelectionConfig;
        this.f75291i = pictureSelectionConfig.chooseMode;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.picture_window_folder, (ViewGroup) null);
        this.f75284b = viewInflate;
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R$style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        PictureSelectionConfig pictureSelectionConfig2 = this.f75292j;
        if (pictureSelectionConfig2.isWeChatStyle) {
            this.f75289g = C14715a.m76423d(context, R$drawable.picture_icon_wechat_up);
            this.f75290h = C14715a.m76423d(context, R$drawable.picture_icon_wechat_down);
        } else {
            int i10 = pictureSelectionConfig2.upResId;
            if (i10 != 0) {
                this.f75289g = C14715a.m76423d(context, i10);
            } else {
                this.f75289g = C13117c.m70493d(context, R$attr.picture_arrow_up_icon, R$drawable.picture_icon_arrow_up);
            }
            int i11 = this.f75292j.downResId;
            if (i11 != 0) {
                this.f75290h = C14715a.m76423d(context, i11);
            } else {
                this.f75290h = C13117c.m70493d(context, R$attr.picture_arrow_down_icon, R$drawable.picture_icon_arrow_down);
            }
        }
        this.f75293k = (int) (((double) C13125k.m70563b(context)) * 0.6d);
        m71911f();
    }

    /* JADX INFO: renamed from: c */
    public void m71908c(List<LocalMediaFolder> list) {
        this.f75286d.m73868j(this.f75291i);
        this.f75286d.m73863c(list);
        this.f75285c.getLayoutParams().height = (list == null || list.size() <= 8) ? -2 : this.f75293k;
    }

    /* JADX INFO: renamed from: d */
    public LocalMediaFolder m71909d(int i10) {
        if (this.f75286d.m73864f().size() <= 0 || i10 >= this.f75286d.m73864f().size()) {
            return null;
        }
        return this.f75286d.m73864f().get(i10);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.f75287e) {
            return;
        }
        this.f75294l.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(50L).start();
        this.f75288f.setImageDrawable(this.f75290h);
        C13116b.m70488b(this.f75288f, false);
        this.f75287e = true;
        super.dismiss();
        this.f75287e = false;
    }

    /* JADX INFO: renamed from: e */
    public List<LocalMediaFolder> m71910e() {
        return this.f75286d.m73864f();
    }

    /* JADX INFO: renamed from: f */
    public void m71911f() {
        this.f75294l = this.f75284b.findViewById(R$id.rootViewBg);
        this.f75286d = new C13992b(this.f75292j);
        RecyclerView recyclerView = (RecyclerView) this.f75284b.findViewById(R$id.folder_list);
        this.f75285c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f75283a));
        this.f75285c.setAdapter(this.f75286d);
        this.f75284b.findViewById(R$id.rootView);
        this.f75294l.setOnClickListener(new View.OnClickListener() { // from class: ej.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75282a.m71913h(view);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public boolean m71912g() {
        return this.f75286d.m73864f().size() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m71913h(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: i */
    public void m71914i(ImageView imageView) {
        this.f75288f = imageView;
    }

    /* JADX INFO: renamed from: j */
    public void m71915j(InterfaceC19516a interfaceC19516a) {
        this.f75286d.m73869k(interfaceC19516a);
    }

    /* JADX INFO: renamed from: k */
    public void m71916k(List<LocalMedia> list) {
        int i10;
        try {
            List<LocalMediaFolder> listM73864f = this.f75286d.m73864f();
            int size = listM73864f.size();
            int size2 = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                LocalMediaFolder localMediaFolder = listM73864f.get(i11);
                localMediaFolder.setCheckedNum(0);
                for (0; i10 < size2; i10 + 1) {
                    i10 = (localMediaFolder.getName().equals(list.get(i10).getParentFolderName()) || localMediaFolder.getBucketId() == -1) ? 0 : i10 + 1;
                    localMediaFolder.setCheckedNum(1);
                    break;
                }
            }
            this.f75286d.m73863c(listM73864f);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        try {
            super.showAsDropDown(view);
            this.f75287e = false;
            this.f75288f.setImageDrawable(this.f75289g);
            C13116b.m70488b(this.f75288f, true);
            this.f75294l.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
