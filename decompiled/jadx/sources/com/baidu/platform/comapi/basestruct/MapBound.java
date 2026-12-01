package com.baidu.platform.comapi.basestruct;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class MapBound implements Serializable {
    public Point leftBottomPt = new Point();
    public Point rightTopPt = new Point();

    public MapBound(int i10, int i11, int i12, int i13) {
        setLeftBottomPt(i10, i11);
        setRightTopPt(i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapBound)) {
            return false;
        }
        MapBound mapBound = (MapBound) obj;
        Point point = this.leftBottomPt;
        Point point2 = mapBound.leftBottomPt;
        if (point == null ? point2 != null : !point.equals(point2)) {
            return false;
        }
        Point point3 = this.rightTopPt;
        Point point4 = mapBound.rightTopPt;
        return point3 == null ? point4 == null : point3.equals(point4);
    }

    public Point getCenterPt() {
        return new Point((this.leftBottomPt.getIntX() + this.rightTopPt.getIntX()) / 2, (this.leftBottomPt.getIntY() + this.rightTopPt.getIntY()) / 2);
    }

    public int hashCode() {
        Point point = this.leftBottomPt;
        int iHashCode = (point != null ? point.hashCode() : 0) * 31;
        Point point2 = this.rightTopPt;
        return iHashCode + (point2 != null ? point2.hashCode() : 0);
    }

    public void setLeftBottomPt(int i10, int i11) {
        this.leftBottomPt.setTo(i10, i11);
    }

    public void setRightTopPt(int i10, int i11) {
        this.rightTopPt.setTo(i10, i11);
    }

    public String toQuery() {
        return String.format("(%d,%d;%d,%d)", Integer.valueOf(this.leftBottomPt.getIntX()), Integer.valueOf(this.leftBottomPt.getIntY()), Integer.valueOf(this.rightTopPt.getIntX()), Integer.valueOf(this.rightTopPt.getIntY()));
    }

    public String toString() {
        return "MapBound{leftBottomPt=" + this.leftBottomPt + ", rightTopPt=" + this.rightTopPt + '}';
    }

    public void setLeftBottomPt(Point point) {
        this.leftBottomPt.setTo(point);
    }

    public void setRightTopPt(Point point) {
        this.rightTopPt.setTo(point);
    }

    public MapBound() {
    }
}
