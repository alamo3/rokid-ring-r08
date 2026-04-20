package skin.support.load;

import android.content.Context;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import skin.support.utils.SkinFileUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SkinAssetsLoader extends SkinSDCardLoader {
    private String copySkinFromAssets(Context context, String str) {
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        String absolutePath = new File(SkinFileUtils.getSkinDir(context), str).getAbsolutePath();
        try {
            inputStreamOpen = context.getAssets().open("skins" + File.separator + str);
            fileOutputStream = new FileOutputStream(absolutePath);
            bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
        } catch (IOException e) {
            e.printStackTrace();
        }
        while (true) {
            int i = inputStreamOpen.read(bArr);
            if (i == -1) {
                break;
            }
            fileOutputStream.write(bArr, 0, i);
            return absolutePath;
        }
        fileOutputStream.close();
        inputStreamOpen.close();
        return absolutePath;
    }

    @Override // skin.support.load.SkinSDCardLoader
    public String getSkinPath(Context context, String str) {
        return copySkinFromAssets(context, str);
    }

    @Override // skin.support.load.SkinSDCardLoader, skin.support.SkinCompatManager.SkinLoaderStrategy
    public String getTargetResourceEntryName(Context context, String str, int i) {
        return null;
    }

    @Override // skin.support.load.SkinSDCardLoader, skin.support.SkinCompatManager.SkinLoaderStrategy
    public int getType() {
        return 0;
    }
}
