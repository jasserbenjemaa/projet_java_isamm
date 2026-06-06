package controller;

import model.*;
import view.*;

public class LoginController {
    private LoginFrame view;
    private DataStore dataStore;

    public LoginController(LoginFrame view) {
        this.view = view;
        this.dataStore = DataStore.getInstance();
    }

    public void login(String login, String password) {
        if (login.equals("admin") && password.equals("admin")) {
            view.dispose();
            new AdminFrame();
        } else {
            Member member = dataStore.getMemberByLogin(login);
            if (member != null && member.getPassword().equals(password)) {
                view.dispose();
                if (member.isFirstLogin()) {
                    new ChangePasswordDialog(null, member);
                } else {
                    new MemberFrame(member);
                }
            } else {
                view.showError("Login ou mot de passe incorrect");
            }
        }
    }
}