package controller;

import model.*;
import view.*;

public class MemberController {
    private MemberFrame view;
    private Member currentMember;
    private DataStore dataStore;

    public MemberController(MemberFrame view, Member member) {
        this.view = view;
        this.currentMember = member;
        this.dataStore = DataStore.getInstance();
    }

    public void changePassword(String newPassword) {
        currentMember.setPassword(newPassword);
        currentMember.setFirstLogin(false);
        dataStore.updateMember(currentMember);
        view.showMessage("Mot de passe modifie avec succes");
        view.refreshData();
    }

    public void registerForActivity(int activityId) {
        // Check if already registered
        boolean already = dataStore.getRegistrationsByMember(currentMember.getId()).stream()
                .anyMatch(r -> r.getActivityId() == activityId);
        if (already) {
            view.showError("Vous etes deja inscrit a cette activite");
            return;
        }

        Activity activity = dataStore.getActivityById(activityId);
        int accepted = dataStore.getAcceptedCountForActivity(activityId);
        if (accepted >= activity.getMaxCapacity()) {
            javax.swing.JOptionPane.showMessageDialog(view,
                    " Activite complete. Vous serez place en liste d'attente (statut 'en attente').",
                    "Liste d'attente", javax.swing.JOptionPane.WARNING_MESSAGE);
        }

        Registration reg = new Registration(0, currentMember.getId(), activityId, RegistrationStatus.PENDING);
        dataStore.addRegistration(reg);
        view.showMessage("Inscription demandee. En attente de validation par l'admin.");
        view.refreshData();
    }

public void cancelRegistration(int regId) {
    Registration reg = dataStore.getRegistrationById(regId);
    if (reg == null) {
        view.showError("Inscription introuvable");
        return;
    }
    if (reg.getStatus() != RegistrationStatus.PENDING) {
        view.showError("Vous ne pouvez annuler qu'une inscription en attente");
        return;
    }
    int confirm = javax.swing.JOptionPane.showConfirmDialog(view, "Annuler cette inscription ?", "Confirmation", javax.swing.JOptionPane.YES_NO_OPTION);
    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        dataStore.deleteRegistration(regId);
        view.refreshData();
        view.showMessage("Inscription annulee");
    }
}
}