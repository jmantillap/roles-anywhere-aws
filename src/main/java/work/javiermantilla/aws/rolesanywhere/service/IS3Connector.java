package work.javiermantilla.aws.rolesanywhere.service;

import java.io.File;

public interface IS3Connector {
    void transferFile(String nameFile, File file);
}
