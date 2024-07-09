package forms;

import aplclass.SerialPortRKV;
import elements.*;
import prg.*;

/**
 *
 * @author DaN
 */
public class Config_MES extends Formr {
 private static SerialPortRKV port;
    public Config_MES() {
        super("Cofig_Label", "Настройка принтеров для печати и портов считывания", 900, 600); //Вызов конструктора от базового класса FormMod  
    }

    @Override
    public void DESCPROP() {
        SETRESIZABLE(0); //1-Признак фиксированного размера 0- не фиксированный
        SETMODAL(1);    //1-Модальная форма 0-не модальная
    }

    @Override
    public void LOAD_OBJ() {
        int i=-1;

        L[i+1] = P.addobjL(this, "L"+(i+1), "Номер конфигурации: "); L[i+1].SETICON(); //0
        F[i+1] = P.addobjF(this, "F"+(i+1), Var_Apl.idConfig, 50, 30); F[i+1].SETREADONLY(true);
/*
        L[i+2] = P.addobjL(this, "L"+(i+2), "Вызов формы на входе: ");//1
        F[i+2] = P.addobjF(this, "F"+(i+2), VMES.DO_FORM, 150, 30);
        L[i+3] = P.addobjL(this, "L"+(i+3), "Размер шрифта меню: ");//2
        F[i+3] = P.addobjF(this, "F"+(i+3), FF.STR(V.FONT_MENU), 40, 30);
*/

        

        B[0] = P.addobjB(this, "bok", "Сохранить", 100, 30, "Записать параметры для последующего использования");
        B[1] = P.addobjB(this, "besc", "Отмена", 100, 30, "Не сохранять изменения");
        
         
        


    }

    //расположение объектов относительно друг друга выполняется также при изменении размеров формы 
    @Override
    public void LOC_ABOUT() {
          LOCOBJR=null; LOCOBJD=null; int xy=10;
         for (int i=0;i<1;i++) {
           locd(L[i],xy);  locr(F[i],0) ; 
         }
        locate(B[0], null, V.LOC_LEFT, V.LOC_SPACE, null, V.LOC_DOWN, V.LOC_SPACE);
        locate(B[1], null, V.LOC_RIGHT, V.LOC_SPACE, null, V.LOC_DOWN, V.LOC_SPACE);


    }

    @Override
    public void OPEN() {
        F[0].requestFocusInWindow();
    }

    @Override
    public void CLICK_ALL(String name) {
        if ("bok".equals(name)) {
            //сохранение в файле
        //VMES.idConfig=GETF("F0").getText();
            Var_Apl.idConfig=GETF("F0").getText();
/*
        VMES.DO_FORM=GETF("F1").getText();
        V.FONT_MENU=FF.VAL(GETF("F2").getText() );
*/
        //VMES.SAVE_FILE_MES();
           Var_Apl.SAVE_FILE_APL(0);
        //P.MESS("Сохранено. Для вступления в силу перегрузите приложение.");
           MES.run_start(); //применить
        this.DESTROY();
        }
        if ("besc".equals(name)) {
            this.DESTROY();
        }
    }
    @Override
    public void DBLCLICK_ALL(String name) {
        if ("F0".equals(name)) {//загрузить справочник оборудования из статусов контроллера
         String AL="UD_config";
         V.SELE="SELECT id,text FROM CONFIG ORDER BY ID  ";             
         P.SQLEXECT(V.SELE, AL);
            Boolean tf =P.DOVIEW(0, "Выбрать конфигурацию", "Выход без изменения", AL, "Выберите вид конфигурации", 0, 0,
                    "Номер","Название конфигурации","id","text", 40,460);

             if (!tf) {return;}
             GETF("F0").SETVALUE(A.GETVALS(AL+".ID"));
        }
        }
    
    @Override
    public void DESTROY() {
    //   if (port!=null) {
        if (port instanceof SerialPortRKV)   {
            port.closePort();
            port=null;
            
        }
        super.DESTROY(); //To change body of generated methods, choose Tools | Templates.
    }
    
    
     
}
