package cn.yanzhonghui.moulo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.SurfaceView;

import com.aliyun.downloader.AliDownloaderFactory;
import com.aliyun.downloader.AliMediaDownloader;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.VidAuth;
import com.cicada.player.utils.Logger;
import com.youloft.bdlockscreen.R;

import java.io.File;
import java.util.List;

public class TestActivity extends AppCompatActivity {

    private static final String TAG = "TestActivity";

    AliMediaDownloader mAliDownloader = null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);


        Logger.getInstance(getBaseContext()).enableConsoleLog(true);
        Logger.getInstance(getBaseContext()).setLogLevel(Logger.LogLevel.AF_LOG_LEVEL_TRACE);

        mAliDownloader = AliDownloaderFactory.create(getApplicationContext());


        String dir = FileUtils.getDir(getApplicationContext()) + "download" + File.separator;

        mAliDownloader.setSaveDir(dir);

        mAliDownloader.setOnPreparedListener(new AliMediaDownloader.OnPreparedListener() {
            @Override
            public void onPrepared(MediaInfo mediaInfo) {

                //准备下载项成功
                List<TrackInfo> trackInfos = mediaInfo.getTrackInfos();
                //比如：下载第一个TrackInfo
                mAliDownloader.selectItem(trackInfos.get(0).getIndex());
                //开始下载
                mAliDownloader.start();

            }
        });


        mAliDownloader.setOnCompletionListener(new AliMediaDownloader.OnCompletionListener() {
            @Override
            public void onCompletion() {
                Log.d("1","onCompletion");

            }
        });
        mAliDownloader.setOnErrorListener(new AliMediaDownloader.OnErrorListener() {
            @Override
            public void onError(ErrorInfo errorInfo) {

                Log.d("1","1");

            }
        });



        //创建VidAuth
        VidAuth vidAuth = new VidAuth();
        vidAuth.setVid("7008758923a171efbfe96732b68f0102");// 视频ID（VideoId）。
        vidAuth.setPlayAuth("eyJTZWN1cml0eVRva2VuIjoiQ0FJUzFRTjFxNkZ0NUIyeWZTaklyNWJESXQ3U3QrNTA4N2VOVWhmZnRGRW5lTjBkbW9IdGtqejJJSGhNZTNscUJ1c2Z2dlV5bm14VDV2Z2FscklxRWM0VUZSMmZQWk1ndDhrTHFGNzdKb0hidk5ldTBic0hoWnY5NE5abzdZbWlqcUhvZU96Y1lJNzMwWjdQQWdtMlEwWVJySkwrY1RLOUphYk1VL21nZ29KbWFkSTZSeFN4YVNFOGF2NWRPZ3BscnIwSVZ4elBNdnIvSFJQMnVtN1pIV3R1dEEwZTgzMTQ1ZmFRejlHaTZ4YlRpM2I5ek9FVXFPYVhKNFMvUGZGb05ZWnlTZjZvd093VUVxL2R5M3hvN3hGYjFhRjRpODRpL0N2YzdQMlFDRU5BK3dtbFB2dTJpOE5vSUYxV2E3UVdJWXRncmZQeGsrWjEySmJOa0lpbDVCdFJFZHR3ZUNuRldLR216c3krYjRIUEROc2ljcXZoTUhuZ3k4MkdNb0tQMHprcGVuVUdMZ2hIQ2JGRFF6MVNjVVYyRzJDS2UvVDNvQUNUUDF2NkZ2Sy92ZnRvZ2NZdi9UTEI1c0dYSWxXRGViS2QzQnNETjRVMEIwRlNiRVpPZ2p5N0xmUmZJMTBSS1E4OFYrak5WL2xhYUJGUHRLWFdtaUgrV3lOcDAzVkxoZnI2YXVOcGJnUHIxVVFwTlhndjgvMytCUHd1MndOQ0p6eDhtMkswa09BRFh5WGp6ZUxqV2sxQjdRTmJSSnZFb1lQZEtLZU5JZE1jOFhZeEtsdXExQ0hHQW1oYmRnYWNpSkJkTHpUUmxhdmZwTVBHaUFjK2VHTkdHb0FCWTRjb1IzL05xYnJSejdzdXpibE5qUU15aFg2WUg5ZlVuWVdaeW5maUphZjlkT1NacEFEaTVCTHF6K09GanFNSlNXblVqSW5Rcll3MUJlL0pOMUNzYTBXaGdFbEl5aG5weUdBWXl0MHQxemZDRjBiLysySWppQk50RVNVTzhZdDRuNzlVVGpFRXMrdk5tdmUzSkdzSUdMWUtFbnVnQVBMYWhoTUFYNXNsWUM4Z0FBPT0iLCJBdXRoSW5mbyI6IntcIkNJXCI6XCJZMFM3cSs3WkVkaTcrOU04ektsb29qejg5ZUVETE1PN1h2Q1JLWmhRYnh4eUg5R1FkaGphOHhkbGRqQWV1VTNtRUxmaVNUVEtYN1E2NmtsM3JObkROWmV2dnhXYzg0aWRGVjQ5eUQ0c3YzVT1cIixcIkNhbGxlclwiOlwiZUlvOXYxTkVTSVFvd2FTQnR4ajV0NzNZQXlNUk1jTWV2ZjdiY0tJbjBXcz1cIixcIkV4cGlyZVRpbWVcIjpcIjIwMjQtMDYtMDdUMDc6NTY6MDVaXCIsXCJNZWRpYUlkXCI6XCI3MDA4NzU4OTIzYTE3MWVmYmZlOTY3MzJiNjhmMDEwMlwiLFwiUGxheURvbWFpblwiOlwiaGR2b2QubGlhbmdkYWNoYW5nLmNvbVwiLFwiU2lnbmF0dXJlXCI6XCJSSTh6VTlCb2NnMDZuMG9HdklaMURBd1RHbVE9XCJ9IiwiVmlkZW9NZXRhIjp7IlN0YXR1cyI6Ik5vcm1hbCIsIlZpZGVvSWQiOiI3MDA4NzU4OTIzYTE3MWVmYmZlOTY3MzJiNjhmMDEwMiIsIlRpdGxlIjoi5LiL6L295rWL6K+VIiwiQ292ZXJVUkwiOiJodHRwczovL2hkdm9kLmxpYW5nZGFjaGFuZy5jb20vNzAwODc1ODkyM2ExNzFlZmJmZTk2NzMyYjY4ZjAxMDIvc25hcHNob3RzLzZkMThjN2QxMzc2OTRiNjRiYzk2NzVlOWYyODk1OWQzLTAwMDA1LmpwZz9hdXRoX2tleT0xNzE3NzQzOTY1LWM2MTkxODE0MDU5MTQwNmE4Njk1NGZjZTZlNDBkNTc2LTAtZGIzMzNjODc4ZTFjNjhhNGM2MmIxY2Q5MDgwOGI0OWMiLCJEdXJhdGlvbiI6NTA0LjIxMX0sIkFjY2Vzc0tleUlkIjoiU1RTLk5VdmlkZloxVUR1ZlAxblBRcnRSMXVERnAiLCJQbGF5RG9tYWluIjoiaGR2b2QubGlhbmdkYWNoYW5nLmNvbSIsIkFjY2Vzc0tleVNlY3JldCI6Ijl5NVdRUXVRSFJtQkJKVVpBU0NjUHZIZlpCaEU3TWpFSFdQQkRWd01RRkVOIiwiUmVnaW9uIjoiY24tc2hhbmdoYWkiLCJDdXN0b21lcklkIjoxMjk5ODkzODA4MTU0MTUyfQ==");// 播放凭证，需要调用点播服务的GetVideoPlayAuth接口生成。
        vidAuth.setRegion("cn-shanghai");// 5.5.5.0及之后版本播放器SDK，本参数已弃用，无需设置region，播放器会自动解析region；5.5.5.0之前版本播放器SDK，本参数必选，点播服务的接入地域，默认为cn-shanghai。
//准备下载源
        mAliDownloader.prepare(vidAuth);
        


    }


}