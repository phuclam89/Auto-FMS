package JobOrder;
import Enum.RoleType;

public class JOController {
    RoleType Roletype;

    public static String ChoosePICDocumentStaff(String type){
        String staff;
        if(type.equals("IMPORT")){
            return "Import-autotest"; //name của staff import
        }
        if (type.equals("EXPORT")){
            return "export-autotest";
        }
        return null;
    }
    public static String ChoosePICLogStaff(){
        return "log-autotest";
    }
}
