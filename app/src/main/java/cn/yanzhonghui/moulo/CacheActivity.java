package cn.yanzhonghui.moulo;

import static com.aliyun.player.IPlayer.RotateMode.ROTATE_0;
import static com.aliyun.player.IPlayer.ScaleMode.SCALE_ASPECT_FILL;
import static com.aliyun.player.IPlayer.ScaleMode.SCALE_ASPECT_FIT;
import static com.aliyun.player.IPlayer.ScaleMode.SCALE_TO_FILL;
import static com.aliyun.player.nativeclass.TrackInfo.AUTO_SELECT_INDEX;
import static com.cicada.player.utils.FrameInfo.FrameType_audio;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Context;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.aliyun.dns.DomainProcessor;
import com.aliyun.player.AliListPlayer;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.aliyun.player.IPlayer;
import com.aliyun.player.VidPlayerConfigGen;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.LiveSts;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;
import com.aliyun.player.videoview.AliDisplayView;
import com.aliyun.private_service.PrivateService;
import com.cicada.player.utils.FrameInfo;
import com.cicada.player.utils.Logger;
import com.youloft.bdlockscreen.R;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

public class CacheActivity extends AppCompatActivity {

    private TextView subtitle;

    private AliPlayer aliPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_cache);
        SurfaceView surfaceView=findViewById(R.id.surface_view);
        ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.WRITE_EXTERNAL_STORAGE,

                Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);
        Logger.getInstance(getBaseContext()).enableConsoleLog(true);
        Logger.getInstance(getBaseContext()).setLogLevel(Logger.LogLevel.AF_LOG_LEVEL_TRACE);

//        System.loadLibrary("RtsSDK");
        File externalFilesDir = this.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
        }

        aliPlayer = AliPlayerFactory.createAliPlayer(getApplicationContext());

//        String path = FileUtils.getDir(getApplicationContext()) + "download" + File.separator;
//        AliPlayerGlobalSettings.enableLocalCache(true,2000000,path);

        Button local = findViewById(R.id.local);

        local.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                UrlSource urlSource=new UrlSource();

                urlSource.setUri("https://player.alicdn.com/video/editor.mp4");
                aliPlayer.setDataSource(urlSource);

                aliPlayer.prepare();
                aliPlayer.start();

            }
        });

        Button change = findViewById(R.id.networks);
        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                aliPlayer.stop();

                UrlSource urlSource=new UrlSource();
                urlSource.setUri("https://player.alicdn.com/video/editor.mp4");
                aliPlayer.setDataSource(urlSource);
                aliPlayer.prepare();
                aliPlayer.start();


            }
        });


        final Button network = findViewById(R.id.network);
        network.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



//                VidAuth vidAuth = new VidAuth();
//                VidPlayerConfigGen vidPlayerConfigGen = new VidPlayerConfigGen();
//                vidPlayerConfigGen.setEncryptType(VidPlayerConfigGen.EncryptType.AliyunVodEncryption);// 可选参数，设置加密类型为AliyunVoDEncryption时，则只会返回经过私有加密的视频流。
//                vidAuth.setPlayConfig(vidPlayerConfigGen);
//                vidAuth.setVid("c0b082b1144071f0801f5017f0f80102");//视频ID（VideoId）
//                vidAuth.setPlayAuth("eyJTZWN1cml0eVRva2VuIjoiQ0FJUzFRTjFxNkZ0NUIyeWZTaklyNVNDRWZtRG5ZOXZ3cmFJWlJPQ25UYytlZGQrdlluSzBEejJJSGhNZTNscUJ1c2Z2dlV5bm14VDV2Z2FscklxRWM0VUZSMmZQWk1ndDhrTHFGNzdKb0hidk5ldTBic0hoWnY5aGZzWWw1ZWhqcUhvZU96Y1lJNzMwWjdQQWdtMlEwWVJySkwrY1RLOUphYk1VL21nZ29KbWFkSTZSeFN4YVNFOGF2NWRPZ3BscnIwSVZ4elBNdnIvSFJQMnVtN1pIV3R1dEEwZTgzMTQ1ZmFRejlHaTZ4YlRpM2I5ek9FVXFPYVhKNFMvUGZGb05ZWnlTZjZvd093VUVxL2R5M3hvN3hGYjFhRjRpODRpL0N2YzdQMlFDRU5BK3dtbFB2dTJpOE5vSUYxV2E3UVdJWXRncmZQeGsrWjEySmJOa0lpbDVCdFJFZHR3ZUNuRldLR216c3krYjRIUEROc2ljcXZoTUhuZ3k4MkdNb0tQMHprcGVuVUdMZ2hIQ2JGRFF6MVNjVVYyRzJDS2UvVDNvQUNUUDF2NkZ2Sy92ZnRvZ2NZdi9UTEI1c0dYSWxXRGViS2QzQnNETjRVMEIwRlNiRVpPZ2p5N0xmUmZJMTBSS1E4OFYrak5WL2xhYUJGUHRLWFdtaUgrV3lOcDAzVkxoZnI2YXVOcGJnUHIxVVFwTlhndjgvMytCUHd1MndOQ0p6eDgrNmc0RTRqN1drYlI0S2VFZmRnTUtCN09DVTYvdXBHM1M4VG81QTZKbEtzMGYxNmY0WVNqWi8zK0k4T1RndjluWFQ2eW42SjFwQnZPbjZFK2VHTkdHb0FCb3kzYzZha3ZDMG5YOGc4VkdrdFduZGVDa2xvQ2VIRFRJckEwNTVjb1RXeHNuU09FQW9nTlh5eVhRY2FRa2xzalVpOHJMM1lsU3NCQkRJOGdnTEpHWmY5VE1QZWF6bURJSk1zakpWN0ttdmdldnJ3NWZndkdDMWhZVTlUa2R0ZTVSYmJ3anoxcjdvNnNldFJlMVpONkdCUTR2MHpvSVlsWVBka1JxUFhRRTJrZ0FBPT0iLCJBdXRoSW5mbyI6IntcIkNJXCI6XCJLR0o2T3ZGdmNyK1BwenpMNW4zc2dlb0xFS3Q0dlk0NThOV2NtTlRhYmlzeko1UEEwK3ZuZFBqOHhNeW05dmw3ck9IdjJXUk5tbUFvVzgwSG94RHBRdjQ1QXgxbk9rQ1I1MjIrSGY0VFF3ND1cIixcIkNhbGxlclwiOlwiQjg4UDBwS1FlN1hJZFk0RUlRaDFiQW85US94aUtCLzg2dWRrWnM4Q1pIcz1cIixcIkV4cGlyZVRpbWVcIjpcIjIwMjUtMDQtMTBUMDc6MDc6NDVaXCIsXCJNZWRpYUlkXCI6XCJjMGIwODJiMTE0NDA3MWYwODAxZjUwMTdmMGY4MDEwMlwiLFwiUGxheURvbWFpblwiOlwiXCIsXCJTaWduYXR1cmVcIjpcIkxEMTAxaWZlMnNMRWEzTzZlbHpiSDd6bnNucz1cIn0iLCJWaWRlb01ldGEiOnsiU3RhdHVzIjoiTm9ybWFsIiwiVmlkZW9JZCI6ImMwYjA4MmIxMTQ0MDcxZjA4MDFmNTAxN2YwZjgwMTAyIiwiVGl0bGUiOiJhbGl5dW5tZWRpYS5tcDQiLCJDb3ZlclVSTCI6Imh0dHA6Ly9vdXRpbi1hMjk0ODc3ZTRjN2QxMWVlYTFhYTAwMTYzZTMxYWY4YS5vc3MtY24tc2hhbmdoYWkuYWxpeXVuY3MuY29tL2MwYjA4MmIxMTQ0MDcxZjA4MDFmNTAxN2YwZjgwMTAyL3NuYXBzaG90cy8yMmE3NmU4MGFjYTY0MmMwYjk3YTg3MDQ2ODM1ODIyYi0wMDAwNC5qcGc/RXhwaXJlcz0xNzQ0MjY5NDY1Jk9TU0FjY2Vzc0tleUlkPUxUQUlWVmZZeDZEMEhlTDImU2lnbmF0dXJlPTlBRGNoV05Ud1Z6V0UyTFRLb2d4Mk9GUWpuSSUzRCIsIkR1cmF0aW9uIjoyNjIuMDh9LCJBY2Nlc3NLZXlJZCI6IlNUUy5OVzdaQzdwUE51dGNnNTN5N2t1WFJSTGEyIiwiQWNjZXNzS2V5U2VjcmV0IjoiN2hZb3FtcjROejU2bkxZTXhVc3A4OFdqTXFDbkVLZ25XNWVrcW1zTW96bTkiLCJSZWdpb24iOiJjbi1zaGFuZ2hhaSIsIkN1c3RvbWVySWQiOjEyOTk4OTM4MDgxNTQxNTJ9");//播放凭证
//                vidAuth.setRegion("cn-shanghai");//点播服务的接入地域，默认为cn-shanghai
//
//                vidAuth.setAuthTimeout(864000);
//
//                aliPlayer.setDataSource(vidAuth);
//
//                aliPlayer.prepare();
//                aliPlayer.start();

//                VidSts sts = new VidSts();
//                sts.setVid("a0473a147a5471ef866d5017f0f90102");
//                sts.setAccessKeyId("STS.NUSRySyysAFQ2WgQmcT35NA1Q");
//                sts.setAccessKeySecret("BffjB6sknrvV8AYKmhJM4XNmqLqn987MowWzaMgR1Set");
//                sts.setSecurityToken("CAIS3wJ1q6Ft5B2yfSjIr5bmGcPnlKZS9oS6MHHWtW02WLwZoYSaszz2IHhMeXdqBO8csfw0nW1Y6PcdlopiQplLTGSdPZogsMUIrlr8Mtae5JDlq7sCgZmkCHWVTRX82ZcUh2gZgImPFM22YnXoywVRo9KjBxjAMnWhNZqW8+0FCv0cQgi/axdfGd5SPXEMgcQGNHzXR53PW1yQ9Qi2NkdzvRdmgm5S8Lm2xtbmiiDTl1rn0OQY1e+TS9qGF5A8bcchAojqhbEnKvWejH5qhkIUpPssvstt4izau9yROV5V7iidPvDcmt8Vd1chO/ZgRvEe86CnzKAo5L2Mjfz+zxdcIOdSSD/WXoa6x8/JCG9wyinhxnGQ0R3vpTPvXvGd22tMCfkr69WRbjvYUmBq/xo1ZDvsOIGtNqymDfxbs1FsOWz7HHu8IrwFDDtb/rVigt9yq0Vn0efXBBhApCfvZzKJGscagAFqp6V6W4hCf89ADwJePCpSDBKgDNXvUmh/OWZcpRdDwnny3+iFJH79wlaGldBm78CJYmG6dcaPvjc1Itc+uGRaJS22ne09IAr2D2iEd6igXXzxbf5kcDz0CfRW0ohR0JcSXC+Yh0y7qyvbRLXxfmfZ+nVjOmnTldrObKIqahy/hyAA");
//                aliPlayer.addExtSubtitle("https://feed-oss-image.sofasp.com/pro/drama/srt/drama121/drama121_01_zh.srt");
//
//                aliPlayer.setDataSource(sts);
//                aliPlayer.prepare();


                // 创建LiveSts，EncryptionType需要设置为AliEncryption
//                LiveSts liveSts = new LiveSts();
//                liveSts.setUrl("http://livepull.gxqunlei.top/douniu/464525a9-b2ab-48ab-ba11-1d52bc31d803_lud.flv?aliyunols=on&auth_key=1741841063-0-0-8090e35b802e0f4b455083af747ccbda");// 必选参数，播放地址为经过私有加密的HLS直播流地址。
//                liveSts.setAccessKeyId("STS.NTUprxE9GA5x7C3fiDXf64bze");// 必选参数，STS临时AK对的访问密钥ID，需要调用STS服务的AssumeRole接口生成。
//                liveSts.setAccessKeySecret("CWCQ6xaL81wubF823vHVyAXvxgBtyzgqaJMjc2j5nhiw");// 必选参数，STS临时AK对的访问密钥，需要调用STS服务的AssumeRole接口生成。
//                liveSts.setSecurityToken("CAISuAJ1q6Ft5B2yfSjIr5fgO8jMqOZm9veTNWWCgmkRVOka26fRhzz2IHhMfHVoCO8Xsv4/mWhZ6f8elq9/TIJDRFGc8wnRaSQNo22beIPkl5Gfz95t0e+IewW6Dxr8w7WhAYHQR8/cffGAck3NkjQJr5LxaTSlWS7OU/TL8+kFCO4aRQ6ldzFLKc5LLw950q8gOGDWKOymP2yB4AOSLjIx5lMl1zgmsPrkkpbEsEWAtjCglL9J/baWC4O/csxhMK14V9qIx+FsfsLDqnUIs0AWrPYp3fAeqWqf747EX0M/7xKbNevJ4jHnj5f+9QBQ8cdm2xuc/ZUQ0oS7/w9n1YjIjpJ7eZB+VVINsSrVmZJIx+xDAZLREVqj3H5BWDcb3c3Kj/zVSo00dbhFCDtEbTZILJWyG+svrg6iCm8agAFCyebFFuBKpPr8kGl2e+KaGV1V9zDctkdJ0WXBix+o/4sOCQv1wyDBSq15DPxCcsxc2mrsQRw+YbLNBnyBxLP4bwQSKfB5OmFF6WdCgZIQF7AD61GOXHRXaZppIiZV0VpvQkKTXoldWBizX3/nQGqpvqKCkFHjyq8tcWhBMZqpkCAA\n");// 必选参数，STS安全令牌，需要调用STS服务的AssumeRole接口生成。
//                liveSts.setDomain("livepull.gxqunlei.top");// 必选参数，直播流的播流域名。
//                liveSts.setApp("douniu");// 必选参数，直播流的AppNam。
//                liveSts.setStream("464525a9-b2ab-48ab-ba11-1d52bc31d803");// 必选参数，直播流的StreamName。
//                liveSts.setEncryptionType(LiveSts.LiveEncryptionType.AliEncryption);// 必选参数，设置加密类型为AliEncryption。
//                liveSts.setRegion("cn-shenzhen");// 必选参数，服务地域。如cn-shanghai等。
//
//                aliPlayer.setDataSource(liveSts);
//
//                aliPlayer.prepare();
//
//                aliPlayer.start();


                Log.d("debug","播放时长：" + aliPlayer.getPlayedDuration() + "总时长：" + aliPlayer.getDuration());
            }
        });

        //先获取配置
        PlayerConfig config = aliPlayer.getConfig();

        config.mPreferAudio = true;
//        config.mEnableVideoTunnelRender = true;
//        config.mEnableVideoBufferRender = true;
//        config.mUserAgent = "android";
//        config.mEnableSEI = true;

//        config.mReferrer = "https://player.alicdn.com/";

//        config.mEnableLocalCache = true;
        //设置配置给播放器
        aliPlayer.setConfig(config);

        aliPlayer.enableHardwareDecoder(false);

//        config.mNetworkRetryCount = 1; //重试次数
//        config.mNetworkTimeout= 15;//15秒

        aliPlayer.setVideoBackgroundColor(0x00000000);

//        IPlayer.RenderFrameCallbackConfig config = new IPlayer.RenderFrameCallbackConfig();
//        config.mAudioDataAddr = true;
//
//        aliPlayer.setRenderFrameCallbackConfig(config);

//        FilterConfig filterConfig = new FilterConfig();
//        FilterConfig.Filter filter = new FilterConfig.Filter("normal_sr");
//        FilterConfig.FilterOptions filterOptions = new FilterConfig.FilterOptions();
//
//        filterOptions.setOption("options",null);
//
//        filter.setOptions(filterOptions);
//
//
//        filterConfig.addFilter(filter);
//        aliPlayer.setFilterConfig(filterConfig);
//        aliPlayer.setFilterInvalid("normal_sr", false);

        aliPlayer.setTraceId("hedong");

        aliPlayer.setAutoPlay(true);

        //错误信息
        aliPlayer.setOnErrorListener(new IPlayer.OnErrorListener() {
            @Override
            public void onError(ErrorInfo errorInfo) {
                ErrorCode errorCode=errorInfo.getCode();
                String errorMsg=errorInfo.getMsg();
                aliPlayer.stop();
            }
        });

        //开始播放
        aliPlayer.setOnPreparedListener(new IPlayer.OnPreparedListener() {
            @Override
            public void onPrepared() {

             aliPlayer.start();

            }
        });
        //播放完成
        aliPlayer.setOnCompletionListener(new IPlayer.OnCompletionListener() {
            @Override
            public void onCompletion() {
                aliPlayer.stop();
                Toast.makeText(getApplicationContext(), "播放完成",
                        Toast.LENGTH_SHORT).show();
            }
        });


        //播放中的视频监听
        aliPlayer.setOnInfoListener(new IPlayer.OnInfoListener() {
            @Override
            public void onInfo(InfoBean infoBean) {
                if(infoBean.getCode() == InfoCode.CacheSuccess){
                    Toast.makeText(getApplicationContext(), "缓存成功事件",
                            Toast.LENGTH_SHORT).show();
                }else if(infoBean.getCode() == InfoCode.CacheError){
                    Toast.makeText(getApplicationContext(), "缓存失败事件",
                            Toast.LENGTH_SHORT).show();
                }else if(infoBean.getCode() == InfoCode.CurrentPosition){


                    Toast.makeText(getApplicationContext(), "当前进度:" + infoBean.getExtraValue(),
                            Toast.LENGTH_SHORT).show();

                    Log.d("debug","当前进度" + infoBean.getExtraValue());


                }else if(infoBean.getCode() == InfoCode.SwitchToSoftwareVideoDecoder) {

                    Toast.makeText(getApplicationContext(), "切换到软解",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        //加载监听
        aliPlayer.setOnLoadingStatusListener(new IPlayer.OnLoadingStatusListener() {
            @Override
            public void onLoadingBegin() {

                

            }

            @Override
            public void onLoadingProgress(int i, float v) {

            }

            @Override
            public void onLoadingEnd() {

            }
        });

        aliPlayer.setOnTrackChangedListener(new IPlayer.OnTrackChangedListener() {
            @Override
            public void onChangedSuccess(TrackInfo trackInfo) {

                Toast.makeText(getApplicationContext(), "onChangedSuccess",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {

                Toast.makeText(getApplicationContext(), "onChangedFail",
                        Toast.LENGTH_SHORT).show();
            }
        });

        aliPlayer.setOnTrackReadyListener(new IPlayer.OnTrackReadyListener() {
            @Override
            public void onTrackReady(MediaInfo mediaInfo) {

                List<TrackInfo> trackInfos = mediaInfo.getTrackInfos();
                for (TrackInfo trackInfo : trackInfos) {
                    if(trackInfo.getType() == TrackInfo.Type.TYPE_VOD){
                        //获取视频清晰度
                        String vodDefinition = trackInfo.getVodDefinition();

                        Log.d("debug","视频清晰度" + vodDefinition);
                        
                    }
                }


            }
        });

        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() {
            @Override
            public void surfaceCreated(@NonNull SurfaceHolder holder) {
                aliPlayer.setSurface(holder.getSurface());

            }

            @Override
            public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {
                aliPlayer.surfaceChanged();
            }

            @Override
            public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
                aliPlayer.setSurface(null);
            }
        });


    }


    @Override
    protected void onDestroy() {
        aliPlayer.stop();
        aliPlayer.release();
        aliPlayer = null;
        super.onDestroy();
    }

    public static String getDir(Context context) {
        String dir;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            dir = context.getExternalFilesDir("") + File.separator + "Media" + File.separator;
        } else {
            dir = Environment.getExternalStorageDirectory() + File.separator + "DCIM"
                    + File.separator + "Camera" + File.separator;
        }
        File file = new File(dir);
        if (!file.exists()) {
            //noinspection ResultOfMethodCallIgnored
            file.mkdirs();
        }
        return dir;
    }
}