import java.io.Serializable;

public class Esercizio implements Serializable {
    // Attributi dell'esercizio
    private String idExercise;
    private String muscleGroup;
    private String nameExcercise;
    private String level;
    private String uLc;
    private String modality;
    private String joint;
    private String pushOrPull;

    // Costruttore vuoto
    public Esercizio() {}

    // Getter e setter per l'attributo pushOrPull
    public String getPushOrPull() {
        return pushOrPull;
    }

    public void setPushOrPull(String pushOrPull) {
        this.pushOrPull = pushOrPull;
    }

    // Getter e setter per l'attributo joint
    public String getJoint() {
        return joint;
    }

    public void setJoint(String joint) {
        this.joint = joint;
    }

    // Getter e setter per l'attributo modality
    public String getModality() {
        return modality;
    }

    public void setModality(String modality) {
        this.modality = modality;
    }

    // Getter e setter per l'attributo uLc
    public String getuLc() {
        return uLc;
    }

    public void setuLc(String uLc) {
        this.uLc = uLc;
    }

    // Getter e setter per l'attributo level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    // Getter e setter per l'attributo nameExcercise
    public String getNameExcercise() {
        return nameExcercise;
    }

    public void setNameExcercise(String nameExcercise) {
        this.nameExcercise = nameExcercise;
    }

    // Getter e setter per l'attributo muscleGroup
    public String getMuscleGroup() {
        return muscleGroup;
    }

    public void setMuscleGroup(String muscleGroup) {
        this.muscleGroup = muscleGroup;
    }

    // Getter e setter per l'attributo idExercise
    public String getIdExercise() {
        return idExercise;
    }

    public void setIdExercise(String idExercise) {
        this.idExercise = idExercise;
    }

    // Rappresentazione dell'esercizio come stringa
    @Override
    public String toString() {
        return "-Nome Esercizio: " + nameExcercise;
    }
}
