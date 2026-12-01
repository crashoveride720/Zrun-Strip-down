package p357h1;

import android.util.Pair;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import java.util.HashMap;

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: loaded from: classes.dex */
public class C14088b {

    /* JADX INFO: renamed from: f */
    public static final HashMap<Pair<Integer, Integer>, String> f77691f;

    /* JADX INFO: renamed from: g */
    public static final HashMap<String, String> f77692g;

    /* JADX INFO: renamed from: a */
    public final MotionLayout f77693a;

    /* JADX INFO: renamed from: b */
    public String f77694b = null;

    /* JADX INFO: renamed from: c */
    public String f77695c = null;

    /* JADX INFO: renamed from: d */
    public int f77696d = -1;

    /* JADX INFO: renamed from: e */
    public int f77697e = -1;

    static {
        HashMap<Pair<Integer, Integer>, String> map = new HashMap<>();
        f77691f = map;
        HashMap<String, String> map2 = new HashMap<>();
        f77692g = map2;
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", DimenAttr.DIMEN_MARGIN_BOTTOM);
        map2.put("layout_constraintBottom_toTopOf", DimenAttr.DIMEN_MARGIN_BOTTOM);
        map2.put("layout_constraintTop_toBottomOf", DimenAttr.DIMEN_MARGIN_TOP);
        map2.put("layout_constraintTop_toTopOf", DimenAttr.DIMEN_MARGIN_TOP);
        map2.put("layout_constraintStart_toStartOf", DimenAttr.DIMEN_MARGIN_START);
        map2.put("layout_constraintStart_toEndOf", DimenAttr.DIMEN_MARGIN_START);
        map2.put("layout_constraintEnd_toStartOf", DimenAttr.DIMEN_MARGIN_END);
        map2.put("layout_constraintEnd_toEndOf", DimenAttr.DIMEN_MARGIN_END);
        map2.put("layout_constraintLeft_toLeftOf", DimenAttr.DIMEN_MARGIN_LEFT);
        map2.put("layout_constraintLeft_toRightOf", DimenAttr.DIMEN_MARGIN_LEFT);
        map2.put("layout_constraintRight_toRightOf", DimenAttr.DIMEN_MARGIN_RIGHT);
        map2.put("layout_constraintRight_toLeftOf", DimenAttr.DIMEN_MARGIN_RIGHT);
    }

    public C14088b(MotionLayout motionLayout) {
        this.f77693a = motionLayout;
    }
}
