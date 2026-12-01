package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StarsView extends LinearLayout {
    private boolean isEnableClick;
    private SeleteListener listener;
    private int seleteItem;
    private int starCount;
    private int starHeight;
    private int starIcon;
    private int starMargin;
    private int starSeleteIcon;
    private int starWidth;
    private List<ImageView> stars;

    public interface SeleteListener {
        void select(int i10);
    }

    public StarsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stars = new ArrayList();
        this.seleteItem = -1;
        this.listener = null;
        this.isEnableClick = true;
        initialize(context, attributeSet);
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.StarsView);
        this.starHeight = typedArrayObtainStyledAttributes.getLayoutDimension(C4662R.styleable.StarsView_nsdk_starHeight, this.starHeight);
        this.starWidth = typedArrayObtainStyledAttributes.getLayoutDimension(C4662R.styleable.StarsView_nsdk_starWidth, this.starWidth);
        this.starMargin = typedArrayObtainStyledAttributes.getLayoutDimension(C4662R.styleable.StarsView_nsdk_starMargin, this.starMargin);
        this.starIcon = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.StarsView_nsdk_starIcon, this.starIcon);
        this.starSeleteIcon = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.StarsView_nsdk_starSeleteIcon, this.starSeleteIcon);
        this.starCount = typedArrayObtainStyledAttributes.getInteger(C4662R.styleable.StarsView_nsdk_starCount, this.starCount);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(C4662R.layout.navi_view_startview_linearlayout, this);
        int i10 = 0;
        while (true) {
            int i11 = this.starCount;
            if (i11 == 0) {
                i11 = 5;
            }
            if (i10 >= i11) {
                return;
            }
            ImageView imageView = new ImageView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.starWidth, this.starHeight);
            if (i10 == this.starCount - 1) {
                layoutParams.setMargins(0, 0, 0, 0);
            } else {
                layoutParams.setMargins(0, 0, this.starMargin, 0);
            }
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(this.starIcon);
            imageView.setTag(Integer.valueOf(i10));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.StarsView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (StarsView.this.isEnableClick) {
                        StarsView.this.select(((Integer) view.getTag()).intValue());
                        return;
                    }
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("starsview", "star can not click");
                    }
                }
            });
            addView(imageView);
            this.stars.add(imageView);
            i10++;
        }
    }

    public int getSelectCount() {
        return this.seleteItem;
    }

    public void quietSelect(int i10) {
        if (this.stars.size() != this.starCount) {
            return;
        }
        this.seleteItem = i10 + 1;
        for (int i11 = 0; i11 < this.starCount; i11++) {
            List<ImageView> list = this.stars;
            if (i11 <= i10) {
                list.get(i11).setImageResource(this.starSeleteIcon);
            } else {
                list.get(i11).setImageResource(this.starIcon);
            }
        }
    }

    public void select(int i10) {
        quietSelect(i10);
        SeleteListener seleteListener = this.listener;
        if (seleteListener != null) {
            seleteListener.select(i10 + 1);
        }
    }

    public void setEnableClick(boolean z10) {
        this.isEnableClick = z10;
    }

    public void setSelectListener(SeleteListener seleteListener) {
        this.listener = seleteListener;
    }

    public void setSelectNum(int i10) {
        if (this.stars.size() != this.starCount) {
            return;
        }
        this.seleteItem = i10;
        for (int i11 = 0; i11 < this.starCount; i11++) {
            List<ImageView> list = this.stars;
            if (i11 < i10) {
                list.get(i11).setImageResource(this.starSeleteIcon);
            } else {
                list.get(i11).setImageResource(this.starIcon);
            }
        }
    }

    public StarsView(Context context) {
        super(context);
        this.stars = new ArrayList();
        this.seleteItem = -1;
        this.listener = null;
        this.isEnableClick = true;
    }

    public StarsView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.stars = new ArrayList();
        this.seleteItem = -1;
        this.listener = null;
        this.isEnableClick = true;
        initialize(context, attributeSet);
    }

    public StarsView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.stars = new ArrayList();
        this.seleteItem = -1;
        this.listener = null;
        this.isEnableClick = true;
        initialize(context, attributeSet);
    }
}
