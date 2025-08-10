package work.javiermantilla.aws.rolesanywhere;

import java.io.File;

import work.javiermantilla.aws.rolesanywhere.service.IS3Connector;
import work.javiermantilla.aws.rolesanywhere.service.S3ConnectorRolesAnyWhereImpl;


public class MainRolesAnywhere {

	public static void main(String[] args) {
		
		String url="C:\\Users\\Usuario\\Downloads\\archivo_salida.zip";
		File file = new File(url);
		IS3Connector s3 = new S3ConnectorRolesAnyWhereImpl();
		s3.transferFile("testfilesRoleDemo", file);
	}
}
