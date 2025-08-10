package work.javiermantilla.aws.rolesanywhere.service;

import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.http.apache.ApacheHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import javax.net.ssl.SSLContext;
import java.io.File;
import java.net.URI;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;


public class S3ConnectorRolesAnyWhereImpl implements IS3Connector {

    private static final Logger logger = Logger.getLogger(S3ConnectorRolesAnyWhereImpl.class.getName());

	private final S3Client s3Client;
	private static final String BUCKET_NAME = "bucket-demo-roles-anywhere";
	private static final String PROFILE_AWS_CONFIG="roles-anywhere";


    /**
     * Constructor for S3ConnectorImpl that initializes the S3 client using a specific AWS profile.
     */
    public S3ConnectorRolesAnyWhereImpl() {

        this.s3Client = S3Client.builder()
                .credentialsProvider(ProfileCredentialsProvider.create(PROFILE_AWS_CONFIG))
                .endpointOverride(URI.create("https://s3.amazonaws.com"))
                .httpClient(ApacheHttpClient.builder()
                        .tlsKeyManagersProvider(() -> null)  // Dejar a Java manejar TLS
                        .tlsTrustManagersProvider(() -> null)
                        .maxConnections(50)
                        .socketFactory(this.getSSLConnection())
                        .connectionTimeout(Duration.ofSeconds(10))
                        .socketTimeout(Duration.ofSeconds(30))
                        .build())
                .region(Region.US_EAST_1)
                .build();

    }


	
	private SSLConnectionSocketFactory getSSLConnection() {
		SSLContext sslContext=null;
		try {
			sslContext = SSLContext.getInstance("TLSv1.2");
			sslContext.init(null, null, null);			
		} catch (NoSuchAlgorithmException | KeyManagementException e) {
            logger.log(Level.SEVERE, e.getMessage(),e);
		} 		
		SSLConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(
			    sslContext,
			    (hostname, session) -> true
			);
		return sslSocketFactory;
	}
	
	
	public void transferFile(String nameFile, File file){
		this.uploadObject(nameFile, file);
	}
	
	private void uploadObject(String nameFileKey, File file) {
		PutObjectRequest putRequest = PutObjectRequest.builder()
				.bucket(BUCKET_NAME)
				.key(nameFileKey)
				.build();

		PutObjectResponse response = s3Client.putObject(putRequest, file.toPath());
        logger.info("file upload . ETag: " + response.toString());
		s3Client.close();
	}
}
