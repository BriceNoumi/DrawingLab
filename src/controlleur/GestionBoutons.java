package controlleur;

import java.awt.*;

public class GestionBoutons extends CheckboxGroup {

    public  String choix(){
        return getSelectedCheckbox().getLabel();
    }

    public GestionBoutons(){
    }
}
