

package com.project.rto.util;

import io.github.cdimascio.dotenv.Dotenv;

public class DbCred {
    private static final Dotenv dotenv = Dotenv.configure()
            .directory(System.getProperty("user.dir")) // project root
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();

    public static final String URL = dotenv.get("DB_URL");
    public static final String USER = dotenv.get("DB_USER");
    public static final String PASSWORD = dotenv.get("DB_PASSWORD");
}
