package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;
import prg.A;
import prg.P;
import prg.V;
public class st_eq_k extends Formr_k {
 private final String AL1="st_eq";
// private final String REL=A.GETVALS(AL1+".REL"); 
  public st_eq_k()  {
    super("st_eq_K","Редактирование записи",500,400); //Вызов конструктора от базового класса 
}
    
  @Override
  public void LOAD_OBJ(){
  //примеры    L[i].SETICON();-картинка книжки  F[i].SETSELECTON(true);-автовыделение текста  F[i].SETSQLUPDATE(false);-не обновляется  
  //F[i].SETSPACE_LEFT(false);-без левых пробелов 
  int i=-1;
 i++; L[i]=P.addobjL(this,"Leq_id", "Код обрудования:");
      F[i]=P.addobjF(this,"eq_id", "", 50, 30);
      F[i].SETTHISKEY(true);      //ключевое поле ;
      F[i].SETREADONLY(true);      //только чтение ;
 i++; L[i]=P.addobjL(this,"Lname", "Модель оборудования:");
      F[i]=P.addobjF(this,"name", "", 150, 30);
      F[i].SETREADONLY(true);      //только чтение ;
 i++; L[i]=P.addobjL(this,"Linv_n", "Инвентарный номер:");
      F[i]=P.addobjF(this,"inv_n", "", 150, 30);
      F[i].SETREADONLY(true);      //только чтение ;
 i++; L[i]=P.addobjL(this,"Ltext", "Описание:");
      F[i]=P.addobjF(this,"text", "", 350, 30);
 i++; L[i]=P.addobjL(this,"Llevel", "Уровень производства:");
      F[i]=P.addobjF(this,"level", "", 30, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("99");      //маска ввода ;
 i++; L[i]=P.addobjL(this,"Lrun", "Признак участия (1-  on 0 - off):");
      F[i]=P.addobjF(this,"run", "", 30, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9");      //маска ввода ;
    
if (V.U_I_D>1){//если корректура или удаление
   GETF("eq_id").SETVALUE(A.GETVAL("ST_EQ.eq_id"));
   GETF("name").SETVALUE(A.GETVAL("ST_EQ.name"));
   GETF("inv_n").SETVALUE(A.GETVAL("ST_EQ.inv_n"));
   GETF("text").SETVALUE(A.GETVAL("ST_EQ.text"));
   GETF("level").SETVALUE(A.GETVAL("ST_EQ.level"));
   GETF("run").SETVALUE(A.GETVAL("ST_EQ.run"));
}
//  RDERS(,GETF("eq_id"),GETF("name"),GETF("inv_n"),GETF("text"),GETF("level"),GETF("run")); //порядок перехода фокуса между элементами
}
    
//расположение объектов относительно друг друга выполняется также при изменении размеров формы 
 @Override
 public void LOC_ABOUT() {
 LOCOBJR=null; LOCOBJD=null; int xy=10;
 locd(GETL("Leq_id"),xy);  locr(GETF("eq_id"),0) ;          
 locd(GETL("Lname"),xy) ;  locr(GETF("name"),0) ;        
 locd(GETL("Linv_n"),xy) ;  locr(GETF("inv_n"),0) ;        
 locd(GETL("Ltext"),xy) ;  locr(GETF("text"),0) ;        
 locd(GETL("Llevel"),xy) ;  locr(GETF("level"),0) ;        
 locd(GETL("Lrun"),xy) ;  locr(GETF("run"),0) ;        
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
        V.SELE = "SELECT *  FROM st_eq_v WHERE eq_id=" + GETF("eq_id").getText();// для обновления записи
        return V.SELE;
    }
    @Override
    public void DBLCLICK_ALL(String name) {
      //  VM.DBLCLICK_ALL(THISFORM,name);
        }
    @Override
    public boolean VALID_ALL(String name) {
        return true;
       // return VM.VALID_ALL(THISFORM, name);
    }
    
    
    
    
     }//окнчание класса
    
