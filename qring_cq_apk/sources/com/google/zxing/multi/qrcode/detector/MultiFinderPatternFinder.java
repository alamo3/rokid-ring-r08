package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.detector.FinderPattern;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.google.zxing.qrcode.detector.FinderPatternInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MultiFinderPatternFinder extends FinderPatternFinder {
    public static final FinderPatternInfo[] g = new FinderPatternInfo[0];
    public static final FinderPattern[] h = new FinderPattern[0];
    public static final FinderPattern[][] i = new FinderPattern[0][];

    public static final class ModuleSizeComparator implements Comparator<FinderPattern>, Serializable {
        private ModuleSizeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(FinderPattern finderPattern, FinderPattern finderPattern2) {
            double estimatedModuleSize = finderPattern2.getEstimatedModuleSize() - finderPattern.getEstimatedModuleSize();
            if (estimatedModuleSize < 0.0d) {
                return -1;
            }
            return estimatedModuleSize > 0.0d ? 1 : 0;
        }
    }

    public MultiFinderPatternFinder(BitMatrix bitMatrix, ResultPointCallback resultPointCallback) {
        super(bitMatrix, resultPointCallback);
    }

    private FinderPattern[][] selectMultipleBestPatterns() throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        for (FinderPattern finderPattern : getPossibleCenters()) {
            if (finderPattern.getCount() >= 2) {
                arrayList.add(finderPattern);
            }
        }
        int size = arrayList.size();
        if (size < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (size == 3) {
            return new FinderPattern[][]{(FinderPattern[]) arrayList.toArray(h)};
        }
        Collections.sort(arrayList, new ModuleSizeComparator());
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < size - 2; i2++) {
            FinderPattern finderPattern2 = (FinderPattern) arrayList.get(i2);
            if (finderPattern2 != null) {
                for (int i3 = i2 + 1; i3 < size - 1; i3++) {
                    FinderPattern finderPattern3 = (FinderPattern) arrayList.get(i3);
                    if (finderPattern3 != null) {
                        float estimatedModuleSize = (finderPattern2.getEstimatedModuleSize() - finderPattern3.getEstimatedModuleSize()) / Math.min(finderPattern2.getEstimatedModuleSize(), finderPattern3.getEstimatedModuleSize());
                        float f = 0.5f;
                        float f2 = 0.05f;
                        if (Math.abs(finderPattern2.getEstimatedModuleSize() - finderPattern3.getEstimatedModuleSize()) <= 0.5f || estimatedModuleSize < 0.05f) {
                            int i4 = i3 + 1;
                            while (i4 < size) {
                                FinderPattern finderPattern4 = (FinderPattern) arrayList.get(i4);
                                if (finderPattern4 != null) {
                                    float estimatedModuleSize2 = (finderPattern3.getEstimatedModuleSize() - finderPattern4.getEstimatedModuleSize()) / Math.min(finderPattern3.getEstimatedModuleSize(), finderPattern4.getEstimatedModuleSize());
                                    if (Math.abs(finderPattern3.getEstimatedModuleSize() - finderPattern4.getEstimatedModuleSize()) <= f || estimatedModuleSize2 < f2) {
                                        FinderPattern[] finderPatternArr = {finderPattern2, finderPattern3, finderPattern4};
                                        ResultPoint.orderBestPatterns(finderPatternArr);
                                        FinderPatternInfo finderPatternInfo = new FinderPatternInfo(finderPatternArr);
                                        float fDistance = ResultPoint.distance(finderPatternInfo.getTopLeft(), finderPatternInfo.getBottomLeft());
                                        float fDistance2 = ResultPoint.distance(finderPatternInfo.getTopRight(), finderPatternInfo.getBottomLeft());
                                        float fDistance3 = ResultPoint.distance(finderPatternInfo.getTopLeft(), finderPatternInfo.getTopRight());
                                        float estimatedModuleSize3 = (fDistance + fDistance3) / (finderPattern2.getEstimatedModuleSize() * 2.0f);
                                        if (estimatedModuleSize3 <= 180.0f && estimatedModuleSize3 >= 9.0f && Math.abs((fDistance - fDistance3) / Math.min(fDistance, fDistance3)) < 0.1f) {
                                            double d = fDistance;
                                            double d2 = fDistance3;
                                            float fSqrt = (float) Math.sqrt((d * d) + (d2 * d2));
                                            if (Math.abs((fDistance2 - fSqrt) / Math.min(fDistance2, fSqrt)) < 0.1f) {
                                                arrayList2.add(finderPatternArr);
                                            }
                                        }
                                    }
                                }
                                i4++;
                                f = 0.5f;
                                f2 = 0.05f;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (FinderPattern[][]) arrayList2.toArray(i);
    }

    public FinderPatternInfo[] findMulti(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        BitMatrix image = getImage();
        int height = image.getHeight();
        int width = image.getWidth();
        int i2 = (height * 3) / 388;
        if (i2 < 3 || z) {
            i2 = 3;
        }
        int[] iArr = new int[5];
        for (int i3 = i2 - 1; i3 < height; i3 += i2) {
            FinderPatternFinder.doClearCounts(iArr);
            int i4 = 0;
            for (int i5 = 0; i5 < width; i5++) {
                if (image.get(i5, i3)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (FinderPatternFinder.foundPatternCross(iArr) && handlePossibleCenter(iArr, i3, i5)) {
                    FinderPatternFinder.doClearCounts(iArr);
                    i4 = 0;
                } else {
                    FinderPatternFinder.doShiftCounts2(iArr);
                    i4 = 3;
                }
            }
            if (FinderPatternFinder.foundPatternCross(iArr)) {
                handlePossibleCenter(iArr, i3, width);
            }
        }
        FinderPattern[][] finderPatternArrSelectMultipleBestPatterns = selectMultipleBestPatterns();
        ArrayList arrayList = new ArrayList();
        for (FinderPattern[] finderPatternArr : finderPatternArrSelectMultipleBestPatterns) {
            ResultPoint.orderBestPatterns(finderPatternArr);
            arrayList.add(new FinderPatternInfo(finderPatternArr));
        }
        return arrayList.isEmpty() ? g : (FinderPatternInfo[]) arrayList.toArray(g);
    }
}
