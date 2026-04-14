package com.dj.android.learning.record;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.sun.mail.imap.IMAPSSLStore;
import com.sun.mail.imap.IMAPStore;
import com.sun.mail.pop3.POP3SSLStore;
import com.tencent.android.tpush.encrypt.Rijndael;
import com.tencent.android.tpush.logging.TLogger;
import com.tencent.wcdb.compat.*;

import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.Transport;
import jakarta.mail.URLName;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeUtility;

public class MainActivity extends AppCompatActivity {
    static {
//        System.loadLibrary("sqlcipher");
        System.loadLibrary("xgVipSecurity");
    }

    public static final String TAG = "com.dj.android.learning.record";
    private TextView mTextView;
    private MyWorkThread myWorkThread;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);

        super.onCreate(savedInstanceState);

        // android 5.0及以上
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);

            // 修改状态栏颜色
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                window.setStatusBarColor(getColor(R.color.colorPrimary));
            } else {
                window.setStatusBarColor(getResources().getColor(R.color.colorPrimary));
            }

            // 修改状态栏文字颜色
            WindowInsetsControllerCompat wic = WindowCompat.getInsetsController(window, window.getDecorView());
            // true表示Light Mode，状态栏字体呈黑色，反之呈白色
            wic.setAppearanceLightNavigationBars(false);
        }

        setContentView(R.layout.activity_main);

        mTextView = (TextView) findViewById(R.id.textView);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        Button mButtonPop3 = (Button) findViewById(R.id.button_test_pop3);
        mButtonPop3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        testPop3();
                    }
                }).start();
            }
        });

        Button mButtonImap = (Button) findViewById(R.id.button_test_imap);
        mButtonImap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        testImap();
                    }
                }).start();
            }
        });

        Button mButtonSmtp = (Button) findViewById(R.id.button_test_smtp);
        mButtonSmtp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        testSmtp();
                    }
                }).start();
            }
        });

        Button mButtonTest = (Button) findViewById(R.id.button_do_test);
        mButtonTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        test();
                    }
                }).start();
            }
        });

        /*myWorkThread = new MyWorkThread(this);
        new Thread(myWorkThread).start();*/
    }

    private static void testTencentPush() {
        String encryptedStr = "ZKh6AhOhgRO/goG6vZXder8OWbGVRgJEJESdp0o6X/6TK8TCDA7Xg8COwsrEwEKArq38MryLVo1D\n" +
                "9WCFmlV6fbahTovLHpwjfECRn0Pekz+igPsk4osrxUupxL9h8FNWTmhCSPiHSTtqILRjhEuYpn0t\n" +
                "0QrIA5s0FzMtjmaRsTAZa+Ey5s9vd1Jfp/O194lOz1t/pB3XTEM3VUHUZp0Nb4VBZcN4YvHEXty7\n" +
                "ZIkxLn3MvIjgGNiOPaEAUpGa4u8CrsbDFYi8zztiBwqm/7r1wNSLYSVRI1gq3nJuNDugJewzr9m3\n" +
                "P4qgpYDk5858ojRONczwPbTf4Dghvejbsfg9823ZEBdP3jc0VocDSywqrDt17iAuEtRnDAaFoTVH\n" +
                "KOtdbuigbS7vHKkYt4buF+U6BSDQQhI7MZ/nAWQOfMZehUvVlx4usJySYLAC/H3kPKYy04RHL5Mb\n" +
                "zMAogQGKpzSASxih2YXWXVbUksOviwd3yhGPyU9RMTzFB0i+7tvHeUOmWXSYKnN+OHsCsd6lU+9V\n" +
                "+W2Tk+VB92utdrYQZlp5Vt3o7gIva1q/qjijeppz9IHtuYINqYTYIDY5SiJIHcTBxMJmGnk2c2xq\n" +
                "uMtCMOc7nAxsojz8iUwovdLXjjeB3u3ywFRW9+w8+y3Ug2nz8G3d9guh+BeIoxbpRlcI5w3G54dv\n" +
                "UBakLnP+dYDYcuNvhhrRDS6pPXt8UQyRTF4+LTZwk4B0jaAlLOFtnrvJaOMm6DWEmTMM2AtsmsCD\n" +
                "PCGUK7Vdcwc1OXjr4wkTZ9iHHpWDI/WFSZ4+vyL5OvcJPMAld/3Q0W2UfiiAPOLhO+CVZHuLTx5g\n" +
                "g6G+WirIa/+PeAMi5zAoMPP+emey4aeQcu4iG7v/SGyfA1pMGIQ3JsPH2jhon4QxgdSxiJ8EnNHN\n" +
                "bf16DXhT7F0ysJU9MeEkjJh1KZc0ZCxWbix1+jiVuGY8jOGjFCloBxjbUaxZRtx5BdbV6yfyqs3d\n" +
                "46yK8vDUdT4RA60XlQ6VvgAM0dOrtCJcNfOtPUlZXAQKOyWTu1I+U08mTrYLPrO03CIAPe055gF5\n" +
                "d+OwOYolb97QnkPKBJWh8zLvPJoBVfXuHQmEyhmNWf2PTopZWjozNGbNurC0J+UVPNkUZUnFhP88\n" +
                "wKeARiuZtnmku//GQaYuseYJ87jIGEViWmt6pfjGT3pCM5WFci7wevIUMkeXl08BEvWH5cD8BVvm\n" +
                "eWeuUu/mnwIK80x8asOXjO56cHspwfIh4vuBkg2yy+OfmNOgGVN2gzlUXqaQ6AKAjR5P5apVWGCG\n" +
                "2R5D79bM49Gald9qSK0xdZ1TfuCG5VJQzlhiW1gVx9pxN4pjGn0dNdHTjPDV66fcC1jtw9IzcOyE\n" +
                "Em8PtT3r8CTqVTmNKHNNVPsXWx95bcPfgLG/PqSHn5I9LmKKTC6PwWipbTvfKCQKe4v0zTdJWCU6\n" +
                "LDLbhMrAne9hPxVvoLQvrWLb5kD1JotTvfA27bsCQmttuUktjG+rZSNMpSwVVdRRQWiFVtCVSuIN\n" +
                "kt07YOSPzVwa9McTkXvPpIVzxTFmzvQwp6NxMYUt9TWmtGJ1Fw2VdU2sdi0zJkVtJQlFv/PzNtqF\n" +
                "l7+z6Qd64iJ7mDGd6PdQfj/Y4dsMqsPsgvNb9cLRWVUkdMowjuqx+xC6pQweE39jAIc2jnDhnJyG\n" +
                "m11ut/zBvkL1vc4BCZb4kffIWikX+8ouxGTC+/PdxaYxou92Upt4A8aH5M6/uM9ZccdMFVp30w13\n" +
                "qwYzZ3+bvz11GCJLhsL9+RRR6V4DhxNo652l2QHceF1PRvQeU6T9KYKjzoDUs5vFFGltQC8BVKUM\n" +
                "dgnGO5LT8RQueMzK8rnbKffkpbTK+7Nwz4JfoFrWDUMJyIFqcsJ1/3WZYMd+Ppfb8ZCpsrfu/Yoc\n" +
                "Rs6mUwxOEjke2H/FCH2CtOCl4YaflBZZcguJd3R0EP+iX9+Y+jVewVIRWXG86o6fLtvhGl/lU9x7\n" +
                "52/FNkHH7F7cCJ5wT11nVBKfivuRCOBSABddy0l/AMcdxlLwkjuppAIaPOSRMICSAuwPyTvfziz5\n" +
                "yeu58p7LIpzeI0egdfe2Q1FxEDh79cXdKI8bi/QdOs17CoBF9QNjJtaceqfAgeg3c7tgJ8HqAz8m\n" +
                "IQKfb/sx+4QYB2m0YBpxQ8N/VR9frOizH0yG3bD4tqOA1iYiTCe4zE/xY3mT2/RAAmzSf1X96AYZ\n" +
                "FfQqLNntTTtLRVWo0X3MRMmXq6z7+KX8DdseVxITiDYdGiZIO0kbgOFvJVbviomp1E4Lbalasye7\n" +
                "Kn4NNn7aCl8qB1FsCCT0JqsIlLR+TNG/H6nlO9D6egIfiRJIhzTv/VCHbvxNt9dXix7l7vsqpEy2\n" +
                "HT+wf5yF3WH9QYw9MSL+rrz68UkQje/X7VS/ueUNQ9sRz6KZN8yzHRsM/2az1Bqw+LX3O5wIXqzl\n" +
                "7aUyoO6Pu3tRIT5yHGugY4T5tEAJBt0wTEE31Iknx1HR27mh3W5VNEGX05lxmbjG/vI9qR6frA44\n" +
                "kiwmHu8sejQG6JOvNvMTs7IB6MD6cHlr/g1V9fN1AHIZkabVvyz3js+u7IumS72LFeCG+hZNduIo\n" +
                "vj+vvowrOsk0+/4fpJnRqJUW3EgLYLHaRMXYqHDpMQRyWzuEtcIrQGKrb0WuFZyBTfhoEMeD0ley\n" +
                "MD4V2OxcdZ0+3v0ArtGB9JBmCxARNGbkUXMYVb/U/srdWamLy1rAXBcgW0ZOL3KbFijQDtYQPgSj\n" +
                "Uw63edX9Rl/t76qPeV68OuigeD8=";
        try {
            String decryptedStr = Rijndael.decrypt(encryptedStr);
            Intent intent = Intent.parseUri(decryptedStr, Intent.URI_INTENT_SCHEME);
            String title = intent.getStringExtra("title");
            String content = intent.getStringExtra("content");
            String decryptedContent = Rijndael.decrypt(content);
            long timestamps = intent.getLongExtra("timestamps", 0);
        } catch (URISyntaxException e12) {
            TLogger.e("MessageInfoManager", "getCacheMessages Error: " + e12);
        }
    }

    private void test() {
        testTencentPush();

        // sqlcipher
        /*SQLiteDatabase database1 = null;
        try {
            database1 = SQLiteDatabase.openOrCreateDatabase(getCacheDir() + "/test1.db", "123456", null);
        } catch (Exception e) {
            database1.execSQL("select * from sqlite_master;");
            Log.d(TAG, e.toString());
        } finally {
            if (database1 != null) {
                database1.close();
            }
        }*/

        // wcdb
        /*try (SQLiteDatabase database2 = SQLiteDatabase.openDatabase(getCacheDir() + "/test2.db")) {
            database2.execSQL("select * from sqlite_master;");
        } catch (Exception e) {
            Log.d(TAG, e.toString());
        }*/

        // sqlite
        /*SQLiteDatabase database3 = null;
        try {
            database3 = SQLiteDatabase.openOrCreateDatabase(getCacheDir() + "/test3.db", null);
            // database3.execSQL("select * from sqlite_master;");

            SQLiteQueryBuilder builder = new SQLiteQueryBuilder();
            builder.setTables("sqlite_master");
            Cursor cursor = builder.query(database3, new String[]{"name", "sql"}, null, null, null, null, null);
            if (cursor != null) {
                try {
                    while (!cursor.moveToFirst()) {
                    }
                } catch (Exception e) {
                    Log.d(TAG, e.toString());
                } finally {
                    cursor.close();
                }
            }
        } catch (Exception e) {
            Log.d(TAG, e.toString());
        } finally {
            if (database3 != null) {
                database3.close();
            }
        }*/
    }

    private void testPop3() {
        try {
            // 准备登录信息
            String host = "pop.163.com";
            int port = 995;
            String username = "danjing23615@163.com";
            String password = "UZKKNRECMGUMSCUT";

            Properties props = new Properties();
            props.setProperty("mail.store.protocol", "pop3");
            props.setProperty("mail.pop3.host", host);
            props.setProperty("mail.pop3.port", String.valueOf(port));

            // 启动SSL
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.socketFactory.port", String.valueOf(port));

            // 连接到Store
            URLName url = new URLName("pop3", host, port, "", username, password);
            Session session = Session.getInstance(props, null);

            // 显示调试信息
            session.setDebug(true);

            try (Store store = new POP3SSLStore(session, url)) {
                store.connect();

                Folder folder = store.getFolder("INBOX");
                folder.open(Folder.READ_WRITE);

                Message[] messages = folder.getMessages();
                for (Message message : messages) {
                    mTextView.append(MimeUtility.decodeText(message.getSubject()) + "\n");
                    break;
                }
            } catch (Exception e) {
                Log.d(TAG, e.toString());
            }

        } catch (Exception e) {
            Log.d(TAG, e.toString());
        }
    }

    private void testImap() {
        try {
            // 准备登录信息
            String host = "imap.163.com";
            int port = 993;
            String username = "danjing23615@163.com";
            String password = "UZKKNRECMGUMSCUT";

            Properties props = new Properties();
            props.setProperty("mail.store.protocol", "imap");
            props.setProperty("mail.imap.host", host);
            props.setProperty("mail.imap.port", String.valueOf(port));

            // 启动SSL
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.socketFactory.port", String.valueOf(port));

            // 连接到Store
            URLName url = new URLName("imap", host, port, "", username, password);
            Session session = Session.getInstance(props, null);

            // 显示调试信息
            session.setDebug(true);
            try (IMAPStore store = new IMAPSSLStore(session, url)) {
                store.connect();

                //带上IMAP ID信息，由key和value组成，例如name，version，vendor，support-email等。
                HashMap IAM = new HashMap();
                IAM.put("name","myname");
                IAM.put("version","1.0.0");
                IAM.put("vendor","myclient");
                IAM.put("support-email","testmail@test.com");
                store.id(IAM);

                Folder folder = store.getFolder("INBOX");
                folder.open(Folder.READ_WRITE);

                Message[] messages = folder.getMessages();
                for (Message message : messages) {
                    mTextView.append(MimeUtility.decodeText(message.getSubject()) + "\n");
                    break;
                }
            } catch (Exception e) {
                Log.d(TAG, e.toString());
            }
        } catch (Exception e) {
            Log.d(TAG, e.toString());
        }
    }

    private void testSmtp() {
        try {
            // 准备登录信息
            String host = "smtp.163.com";
            int port = 25;
            String username = "danjing23615@163.com";
            String password = "UZKKNRECMGUMSCUT";

            Properties props = new Properties();
            props.setProperty("mail.smtp.host", host);
            props.setProperty("mail.smtp.port", String.valueOf(port));
            props.put("mail.smtp.auth", "true"); // 是否需要用户认证
            props.put("mail.smtp.starttls.enable", "true"); // 启用TLS加密

            // 获取Session实例:
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

            // 设置debug模式便于调试
            session.setDebug(true);

            MimeMessage message = new MimeMessage(session);

            // 设置发送方地址
            message.setFrom(new InternetAddress("danjing23615@163.com"));

            // 设置接收方地址
            message.setRecipient(Message.RecipientType.TO, new InternetAddress("danjing23615@yeah.net"));

            // 设置邮件主题
            message.setSubject("Hello", "UTF-8");

            // 设置邮件正文
            message.setText("Hi danjing...", "UTF-8");

            // 发送
            Transport.send(message);

        } catch (Exception e) {
            Log.d(TAG, e.toString());
        }
    }
}