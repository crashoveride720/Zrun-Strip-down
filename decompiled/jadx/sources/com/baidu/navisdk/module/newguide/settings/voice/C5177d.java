package com.baidu.navisdk.module.newguide.settings.voice;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.GlideRoundTransform;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;
import p687vo.C19606c0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5177d extends RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> {

    /* JADX INFO: renamed from: a */
    private Context f25165a;

    /* JADX INFO: renamed from: b */
    private final a f25166b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C5176c> f25167c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo24209a(C5176c c5176c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.d$b */
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5176c f25169b;

        public b(C5176c c5176c) {
            this.f25169b = c5176c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5177d.this.m24370a().mo24209a(this.f25169b);
        }
    }

    public C5177d(Context context, a aVar) {
        context.getClass();
        aVar.getClass();
        this.f25165a = context;
        this.f25166b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final a m24370a() {
        return this.f25166b;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C5176c> m24372b() {
        return this.f25167c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<C5176c> arrayList = this.f25167c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0108  */
    /* JADX WARN: Code duplicated, block: B:24:0x0121  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        abstractC1122d0.getClass();
        if (abstractC1122d0 instanceof C5175b) {
            ArrayList<C5176c> arrayList = this.f25167c;
            arrayList.getClass();
            C5176c c5176c = arrayList.get(i10);
            c5176c.getClass();
            C5176c c5176c2 = c5176c;
            if (TextUtils.equals("putonghua99", c5176c2.m24350c())) {
                ComponentCallbacks2C8200b.m43549u(this.f25165a).m43644m(Integer.valueOf(C4662R.drawable.nsdk_normal_head_view)).m71626m0(new GlideRoundTransform(this.f25165a, 9).setRadius(C7080b.m37804d(C4662R.dimen.navi_dimens_9dp))).m43606D0(((C5175b) abstractC1122d0).f25102a);
            } else {
                String strM24352d = c5176c2.m24352d();
                if (strM24352d == null || !C19606c0.m93814G(strM24352d, ".gif", false, 2, null)) {
                    ImageLoader.with(this.f25165a).load(c5176c2.m24352d()).placeHolder(C4662R.drawable.nsdk_icon_default_pic).rectRoundCorner(ScreenUtil.getInstance().dip2px(10)).into(((C5175b) abstractC1122d0).f25102a);
                } else {
                    ImageLoader.with(this.f25165a).load(c5176c2.m24352d()).asGif().placeHolder(C4662R.drawable.nsdk_icon_default_pic).into(((C5175b) abstractC1122d0).f25102a);
                }
            }
            C5175b c5175b = (C5175b) abstractC1122d0;
            c5175b.f25104c.setText(c5176c2.m24354f());
            c5175b.f25105d.setImage(c5176c2.m24344a());
            abstractC1122d0.itemView.setOnClickListener(new b(c5176c2));
            int iM24367a = c5176c2.m24348b().m24367a();
            if (iM24367a == 1) {
                if (C15526s.m79938b(c5175b.f25106e.getTag(), Integer.valueOf(c5176c2.m24348b().m24367a()))) {
                    return;
                }
                c5175b.f25106e.setVisibility(0);
                c5175b.f25106e.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_setting_voice_item_loading_anim));
                c5175b.f25103b.setBackgroundDrawable(null);
            } else if (iM24367a == 6) {
                c5175b.f25106e.setVisibility(0);
                c5175b.f25106e.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_setting_voice_item_status_selected));
                c5175b.f25103b.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_voice_square_adapter_icon_bg));
            } else if (iM24367a != 8) {
                c5175b.f25106e.setVisibility(8);
                c5175b.f25103b.setBackgroundDrawable(null);
            } else {
                if (C15526s.m79938b(c5175b.f25106e.getTag(), Integer.valueOf(c5176c2.m24348b().m24367a()))) {
                    return;
                }
                c5175b.f25106e.setVisibility(0);
                c5175b.f25106e.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_setting_voice_item_loading_anim));
                c5175b.f25103b.setBackgroundDrawable(null);
            }
            c5175b.f25106e.setTag(Integer.valueOf(c5176c2.m24348b().m24367a()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public RecyclerView.AbstractC1122d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        return new C5175b(C7080b.m37781a(this.f25165a, C4662R.layout.nsdk_layout_rg_setting_navi_voice_adapter_item));
    }

    /* JADX INFO: renamed from: a */
    public final void m24371a(ArrayList<C5176c> arrayList) {
        this.f25167c = arrayList;
    }
}
