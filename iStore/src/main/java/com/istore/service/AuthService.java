package com.istore.service;
import com.istore.model.User;
import com.istore.model.Whitelist;
import com.istore.util.PasswordUtils;

public class AuthService {
    private User user = null;
    
    public Boolean login(String email, String password) throws Exception {
        User user = UserService.getUserByEmail(email);

        if (user == null) {
            throw new Exception("Compte inexistant pour cet email.");
        }

        if (!PasswordUtils.checkPassword(password, user.getPassword())) {
            throw new Exception("Mot de passe incorrect.");
        }

        this.user = user;
        return true;
    }

    public void register(String email, String password, String pseudo) throws Exception {
        if (UserService.getUserByEmail(email)!=null) {
            throw new Exception("Cet email est déjà utilisé.");
        }

        boolean isFirstUser = UserService.getUsers().isEmpty();
        if (!isFirstUser && !Whitelist.isAllowed(email)) {
            throw new Exception("Votre email n'est pas autorisé. Contactez un administrateur.");
        }

        String role = isFirstUser ? "ADMIN" : "USER";

        String hashedPassword = PasswordUtils.hashPassword(password);

        User newUser = new User(email, pseudo, hashedPassword, role);
        newUser.save();

        if (isFirstUser) {
            Whitelist.addEmail(email);
        }
    }

    public User getLoggedUser() {
        return this.user;
    }

    public void logout(){
        this.user = null;
    }
}