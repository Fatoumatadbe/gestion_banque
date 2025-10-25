package isep_dbe_gestion_banque.Configuration;

public class SecurityConstants {
    public static final String SECRET_KEY = "ton_secret_key_ici";
    public static final long EXPIRATION_TIME = 864_000_000; // 10 jours
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}
