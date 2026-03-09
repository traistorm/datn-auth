package vnpt.tech.umgr.services;

import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.models.User;

public interface AuthenticationProvider {
    User authenticate(String email, String password);
}
