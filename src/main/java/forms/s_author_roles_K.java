package forms;

import elements.Formr_k;
import elements.Formr;
import elements.Gridr;
import prg.FF;
import prg.A;
import prg.P;
import prg.V;
import prg.A;
import prg.P;
import prg.V;
public class s_author_roles_K extends Formr_k {
    private final String AL1="s_author_roles";
    // private final String REL=A.GETVALS(AL1+".REL");
    public s_author_roles_K()  {
        super("s_author_roles_K","Редактирование записи",600,400); //Вызов конструктора от базового класса
    }

    @Override
    public void LOAD_OBJ(){
        //примеры    L[i].SETICON();-картинка книжки  F[i].SETSELECTON(true);-автовыделение текста  F[i].SETSQLUPDATE(false);-не обновляется
        //F[i].SETSPACE_LEFT(false);-без левых пробелов
        int i=-1;
        i++; L[i]=P.addobjL(this,"Lid_role", "Ид. роли:");
        F[i]=P.addobjF(this,"id_role", "", 50, 30);
        F[i].SETTHISKEY(true);      //ключевое поле ;
        F[i].SETREADONLY(true);      //только чтение ;
        F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
        F[i].SETINPUTMASK("9999999999");      //маска ввода ;
        i++; L[i]=P.addobjL(this,"Lrole", "Название роли:");
        F[i]=P.addobjF(this,"role", "", 150, 30);
        F[i].SETREADONLY(true);      //только чтение ;
        F[i].SETTYPE(V.TYPE_CHAR);      //строковые данные ;
        i++; L[i]=P.addobjL(this,"Ldescr", "Описание:");
        F[i]=P.addobjF(this,"descr", "", 450, 30);
        F[i].SETTYPE(V.TYPE_CHAR);      //строковые данные ;

        if (V.U_I_D>1){//если корректура или удаление
            GETF("id_role").SETVALUE(A.GETVAL(AL1+".id_role"));
            GETF("role").SETVALUE(A.GETVAL(AL1+".role"));
            GETF("descr").SETVALUE(A.GETVAL(AL1+".descr"));
        }
//   ORDERS(,GETF("id_role"),GETF("role"),GETF("descr")); //порядок перехода фокуса между элементами
    }

    //расположение объектов относительно друг друга выполняется также при изменении размеров формы
    @Override
    public void LOC_ABOUT() {
        LOCOBJR=null; LOCOBJD=null; int xy=10;
        locd(GETL("Lid_role"),xy);  locr(GETF("id_role"),0) ;
        locd(GETL("Lrole"),xy) ;  locr(GETF("role"),0) ;
        locd(GETL("Ldescr"),xy) ;  locr(GETF("descr"),0) ;
    }

    @Override
    public void OPEN(){
        F[0].requestFocus(); //фокус по умолчанию
    }

    @Override
    public void CLICK_ALL(String name) {
        //     if ("bok".equals(name) && V.U_I_D==1) { //выполнить до сохранения если ввод записи
        //      int REL=A.GETMAXREL(AL1)  ;// НАХОДИМ СЛЕДУЮЩИЙ НОМЕР ОТ МАКСИМАЛЬНОГО
        //      if (REL<0) {return;} //ЕСЛИ ОШИБКА ВЫПОЛНЕНИЯ
        //      GETF("REL").SETVALUE(REL);
        //     }
        super.CLICK_ALL(name);
    }
    @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM "+AL1+" WHERE id_role=" + GETF("id_role").getText();// для обновления записи
        return V.SELE;
    }
    @Override
    public void DBLCLICK_ALL(String name) {
        //  VM.DBLCLICK_ALL(THISFORM,name);
    }
    @Override
    public boolean VALID_ALL(String name) {
        // return VM.VALID_ALL(THISFORM, name);
        return true;
    }




}//окнчание класса

