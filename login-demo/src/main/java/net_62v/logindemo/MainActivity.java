package net_62v.logindemo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import net_62v.external.FacebookLogin;
import net_62v.external.GoogleLogin;
import net_62v.external.SocialLogin;
import net_62v.external.TwitterLogin;

/** Small harness to verify all three OAuth flows end-to-end on a device. */
public class MainActivity extends Activity implements SocialLogin.Callback {

    private EditText googleId;
    private EditText googleSecret;
    private EditText twitterId;
    private EditText twitterSecret;
    private EditText facebookId;
    private EditText facebookToken;
    private TextView output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        googleId = findViewById(R.id.googleClientId);
        googleSecret = findViewById(R.id.googleClientSecret);
        twitterId = findViewById(R.id.twitterClientId);
        twitterSecret = findViewById(R.id.twitterClientSecret);
        facebookId = findViewById(R.id.facebookAppId);
        facebookToken = findViewById(R.id.facebookClientToken);
        output = findViewById(R.id.output);

        SocialLogin.Config g = SocialLogin.getConfig(this, SocialLogin.Provider.GOOGLE);
        if (g != null) {
            googleId.setText(g.clientId);
            googleSecret.setText(g.clientSecret);
        }
        SocialLogin.Config t = SocialLogin.getConfig(this, SocialLogin.Provider.TWITTER);
        if (t != null) {
            twitterId.setText(t.clientId);
            twitterSecret.setText(t.clientSecret);
        }
        net_62v.external.internal.OAuthPrefs.FacebookConfig fbc =
                FacebookLogin.getConfig(this);
        if (fbc != null) {
            facebookId.setText(fbc.appId);
            facebookToken.setText(fbc.clientToken);
        }

        findViewById(R.id.googleButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                GoogleLogin.configure(MainActivity.this, text(googleId), text(googleSecret));
                setOutput("Opening Google sign-in...");
                GoogleLogin.signIn(MainActivity.this, MainActivity.this);
            }
        });

        findViewById(R.id.twitterButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TwitterLogin.configure(MainActivity.this, text(twitterId), text(twitterSecret));
                setOutput("Opening X / Twitter sign-in...");
                TwitterLogin.signIn(MainActivity.this, MainActivity.this);
            }
        });

        findViewById(R.id.facebookButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    FacebookLogin.configure(MainActivity.this, text(facebookId), text(facebookToken));
                    setOutput("Opening Facebook sign-in...");
                    FacebookLogin.signIn(MainActivity.this, MainActivity.this);
                } catch (IllegalArgumentException e) {
                    setOutput("Facebook: " + e.getMessage());
                }
            }
        });

        findViewById(R.id.restoreButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StringBuilder sb = new StringBuilder();
                SocialLogin.Result gr = GoogleLogin.getLastResult(MainActivity.this);
                SocialLogin.Result tr = TwitterLogin.getLastResult(MainActivity.this);
                SocialLogin.Result fr = FacebookLogin.getLastResult(MainActivity.this);
                sb.append("Google:   ").append(gr == null ? "not signed in" : gr).append('\n');
                sb.append("Twitter:  ").append(tr == null ? "not signed in" : tr).append('\n');
                sb.append("Facebook: ").append(fr == null ? "not signed in" : fr);
                setOutput(sb.toString());
            }
        });
    }

    /** Required so LoginManager can complete the Facebook flow. */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FacebookLogin.onActivityResult(requestCode, resultCode, data);
    }

    private static String text(EditText e) {
        return e.getText() == null ? "" : e.getText().toString().trim();
    }

    private void setOutput(String s) {
        output.setText(s);
    }

    @Override
    public void onResult(SocialLogin.Result result) {
        StringBuilder sb = new StringBuilder(result.toString());
        if (result.success) {
            sb.append("\naccess token: ").append(mask(result.accessToken));
            if (result.refreshToken != null) {
                sb.append("\nrefresh token: ").append(mask(result.refreshToken));
            }
            if (result.idToken != null) {
                sb.append("\nid token: ").append(mask(result.idToken));
            }
        }
        setOutput(sb.toString());
    }

    private static String mask(String token) {
        if (token == null) return "null";
        if (token.length() <= 12) return token;
        return token.substring(0, 8) + "..." + token.substring(token.length() - 4);
    }
}
