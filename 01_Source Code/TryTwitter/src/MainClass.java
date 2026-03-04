import java.awt.List;


import twitter4j.ResponseList;
import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.conf.ConfigurationBuilder;

public class MainClass
{

	public static void main(String[] args) throws TwitterException
	{
		 
		ConfigurationBuilder cb = new ConfigurationBuilder();
		cb.setDebugEnabled(true)
		  .setOAuthConsumerKey("Ux3Wz1Y7b4KAGMVRostxN9J5W")
		  .setOAuthConsumerSecret("uXDSRh3c6aWOID3H3XnMPJLt4r2Ee8wY4CraI9nRDaMwGFzSrN")
		  .setOAuthAccessToken("2205003058-HRy6ZXMDVImsRgZEhUpeQlblY6Q5qNYWbaiq1ok")
		  .setOAuthAccessTokenSecret("s2ImVDU9AmkmWJ5sNongbPvubeOUuqS7J3WDz5zNpM2Xg");
		TwitterFactory tf = new TwitterFactory(cb.build());
		Twitter twitter = tf.getInstance();
		ResponseList<Status> status =  twitter.getHomeTimeline();
		for(Status s : status)
		{
			System.out.println(s.getUser().getName()+"-------------------"+s.getText());
		}
		
		

	}

}
