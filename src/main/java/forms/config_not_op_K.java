package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;
public class config_not_op_K extends Formr_k {
 private final String AL1="config_not_op";
// private final String REL=A.GETVALS(AL1+".REL"); 
  public config_not_op_K()  {
    super("config_not_op_K","Редактирование записи",500,400); //Вызов конструктора от базового класса 
}
    
  @Override
  public void LOAD_OBJ(){
  //примеры    L[i].SETICON();-картинка книжки  F[i].SETSELECTON(true);-автовыделение текста  F[i].SETSQLUPDATE(false);-не обновляется  
  //F[i].SETSPACE_LEFT(false);-без левых пробелов 
  int i=-1;
 i++; L[i]=P.addobjL(this,"Lid", "Номер конфигурации:");
      F[i]=P.addobjF(this,"id", "", 50, 30);
      F[i].SETTHISKEY(true);      //ключевое поле ;
 i++; L[i]=P.addobjL(this,"Lcode_op", "Код тех. операции:");
      F[i]=P.addobjF(this,"code_op", "", 100, 30);
      F[i].SETTHISKEY(true);      //ключевое поле ;
    
if (V.U_I_D>1){//если корректура или удаление
   GETF("id").SETVALUE(A.GETVAL("CONFIG_NOT_OP.id"));
   GETF("code_op").SETVALUE(A.GETVAL("CONFIG_NOT_OP.code_op"));
} else {
   GETF("id").SETVALUE(A.GETVAL("CONFIG_L.id"));
}
//  RDERS(,GETF("id"),GETF("code_op")); //порядок перехода фокуса между элементами
}
    
//расположение объектов относительно друг друга выполняется также при изменении размеров формы 
 @Override
 public void LOC_ABOUT() {
 LOCOBJR=null; LOCOBJD=null; int xy=10;
 locd(GETL("Lid"),xy);  locr(GETF("id"),0) ;          
 locd(GETL("Lcode_op"),xy) ;  locr(GETF("code_op"),0) ;        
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
        V.SELE = "SELECT *  FROM "+AL1+" WHERE ID=" + GETF("ID").getText()+" AND CODE_OP="+ GETF("CODE_OP").getText();// для обновления записи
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
    
