package controller;

import model.*;
import view.*;

public class AdminController {
    private AdminFrame view;
    private DataStore dataStore;

    public AdminController(AdminFrame view) {
        this.view = view;
        this.dataStore = DataStore.getInstance();
    }

    // ---------- Member operations ----------
    public void addMember(Member member) {
        if (dataStore.getMemberByLogin(member.getLogin()) != null) {
            view.showError("Ce login existe deja");
            return;
        }
        dataStore.addMember(member);
        view.refreshMembersTable();
        view.showMessage("Membre ajoute avec succes");
    }

    public void updateMember(Member member) {
        dataStore.updateMember(member);
        view.refreshMembersTable();
        view.showMessage("Membre modifie avec succes");
    }

    public void deleteMember(int id) {
        int confirm = javax.swing.JOptionPane.showConfirmDialog(view, "Supprimer ce membre ?", "Confirmation", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            dataStore.deleteMember(id);
            view.refreshMembersTable();
            view.showMessage("Membre supprime");
        }
    }

    // ---------- Activity operations ----------
    public void addActivity(Activity activity) {
        dataStore.addActivity(activity);
        view.refreshActivitiesTable();
        view.showMessage("Activite ajoutee");
    }

    public void updateActivity(Activity activity) {
        dataStore.updateActivity(activity);
        view.refreshActivitiesTable();
        view.showMessage("Activite modifiee");
    }

    public void deleteActivity(int id) {
        int confirm = javax.swing.JOptionPane.showConfirmDialog(view, "Supprimer cette activite ?", "Confirmation", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            dataStore.deleteActivity(id);
            view.refreshActivitiesTable();
            view.refreshRegistrationsTable();
            view.showMessage("Activite supprimee");
        }
    }

    // ---------- Registration operations ----------
    public void acceptRegistration(int regId) {
        Registration reg = dataStore.getRegistrationById(regId);
        Activity activity = dataStore.getActivityById(reg.getActivityId());
        int accepted = dataStore.getAcceptedCountForActivity(activity.getId());
        if (accepted >= activity.getMaxCapacity()) {
            view.showError("Activite deja complete !");
            javax.swing.JOptionPane.showMessageDialog(view, " Activite complete ! Inscription non acceptee.", "Notification", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        reg.setStatus(RegistrationStatus.ACCEPTED);
        dataStore.updateRegistration(reg);
        view.refreshRegistrationsTable();
        view.showMessage("Inscription acceptee");

        // Notification bonus
        Member member = dataStore.getMemberById(reg.getMemberId());
        javax.swing.JOptionPane.showMessageDialog(view,
                " Notification: L'inscription de " + member.getFirstName() + " " + member.getLastName() +
                        " a " + activity.getName() + " a ete ACCEPTeE.",
                "Notification", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    public void refuseRegistration(int regId) {
        Registration reg = dataStore.getRegistrationById(regId);
        reg.setStatus(RegistrationStatus.REFUSED);
        dataStore.updateRegistration(reg);
        view.refreshRegistrationsTable();
        view.showMessage("Inscription refusee");

        Member member = dataStore.getMemberById(reg.getMemberId());
        Activity activity = dataStore.getActivityById(reg.getActivityId());
        javax.swing.JOptionPane.showMessageDialog(view,
                " Notification: L'inscription de " + member.getFirstName() + " " + member.getLastName() +
                        " a " + activity.getName() + " a ete REFUSeE.",
                "Notification", javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    public void deleteRegistration(int regId) {
        int confirm = javax.swing.JOptionPane.showConfirmDialog(view, "Supprimer cette inscription ?", "Confirmation", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            dataStore.deleteRegistration(regId);
            view.refreshRegistrationsTable();
            view.showMessage("Inscription supprimee");
        }
    }
}